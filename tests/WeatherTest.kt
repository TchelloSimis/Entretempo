package com.tchellosimis.entretempo

import java.io.File
import java.time.*
import org.json.JSONObject

fun main(args: Array<String>) {
    val seed = File("assets/seed.json").readText()
    val fetched = Instant.parse("2026-12-23T19:46:53Z")
    val d = Weather.parse(seed, fetched)
    check(d.today(LocalDate.parse("2026-12-24")) == 1 && d.today(LocalDate.parse("2027-01-01")) < 0)
    check(!d.stale(fetched.atZone(SP)) && d.stale(fetched.plusSeconds(10801).atZone(SP)))
    val raw = JSONObject(seed).getJSONObject("hourly")
    val all = d.days.flatMap { it.hours }
    check(all.size == 168)
    all.forEachIndexed { i, v ->
        check(v.t == raw.getJSONArray("temperature_2m").getDouble(i))
        check(v.mm == raw.getJSONArray("precipitation").getDouble(i + 1))
        check(v.prob == raw.getJSONArray("precipitation_probability").getDouble(i + 1))
        check(v.uv == raw.getJSONArray("uv_index").getDouble(i))
    }
    for (n in 0 until 4096) {
        val u = List(6) { listOf(null, 2.95, 3.0, 3.05)[(n shr (2 * it)) and 3] }
        val g = ranges(u) { it >= 3 }
        check(g.flatMap { it.toList() } == u.indices.filter { (u[it] ?: 0.0) >= 3 })
        check(g.zipWithNext().none { it.first.last + 1 == it.second.first })
    }
    for (key in
        listOf(
            "temperature_2m",
            "weather_code",
            "cloud_cover",
            "precipitation",
            "precipitation_probability",
            "uv_index",
            "wind_speed_10m",
            "time",
        )) {
        val j = JSONObject(seed)
        j.getJSONObject("hourly")
            .getJSONArray(key)
            .put(42, if (key == "temperature_2m") JSONObject.NULL else -42)
        check(runCatching { Weather.parse(j.toString(), fetched) }.isFailure)
    }
    val j = JSONObject(seed)
    j.getJSONObject("hourly").getJSONArray("precipitation").put(168, JSONObject.NULL)
    check(Weather.parse(j.toString(), fetched).days.last().volume == null)
    check(listOf(9..13, 15..15).label() == "9h–13h, 15h" && listOf(23..23).label(true) == "23h–24h")
    println("PASS 168 amostras / 4096 séries UV / 8 respostas inválidas / cache e chuva ausente")
    if ("live" in args) {
        val r = Weather.parse(Weather.download(), Instant.now())
        check(r.today(clock().toLocalDate()) == 0)
        println("Live 200 ${r.received} ${r.days.size} dias")
    }
}
