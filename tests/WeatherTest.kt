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
    check(d.zone == SP)
    for ((lat, lon) in listOf(90.01 to 0.0, 0.0 to -180.01, Double.NaN to 0.0, 0.0 to Double.POSITIVE_INFINITY)) {
        check(runCatching { Point(lat, lon) }.exceptionOrNull() is IllegalArgumentException)
    }
    val tower = Point(35.66, 139.75) // Tokyo Tower
    val tokyo = ZoneId.of("Asia/Tokyo")
    val at = Instant.parse("2026-12-22T19:00:00Z")
    val local = JSONObject(seed).put("latitude", tower.lat).put("longitude", tower.lon)
        .put("timezone", tokyo.id).put("utc_offset_seconds", 32400).toString()
    val forecast = Weather.parse(local, at, tower)
    check(forecast.zone == tokyo && !forecast.stale(at.atZone(SP)))
    check(forecast.today(at.atZone(tokyo).toLocalDate()) == 0)
    check(runCatching { Weather.parse(local, at) }.isFailure)
    fun reject(change: (JSONObject) -> Unit) {
        val bad = JSONObject(local).also(change).toString()
        check(runCatching { Weather.parse(bad, at, tower) }.exceptionOrNull() is IllegalArgumentException)
    }
    reject { it.put("longitude", 120.0) }
    reject { it.put("latitude", "35.66") }
    reject { it.put("timezone", "Bad/Zone") }
    reject { it.put("utc_offset_seconds", 32400.5) }
    reject { it.put("utc_offset_seconds", 28800) }
    reject { it.getJSONObject("daily").getJSONArray("time").put(2, "2026-12-24") }
    reject { it.getJSONObject("daily").getJSONArray("sunrise").put(0, JSONObject.NULL) }
    reject { it.getJSONObject("daily").getJSONArray("sunrise").put(0, "2026-12-23T00:00") }
    reject { it.getJSONObject("hourly").getJSONArray("time").put(168, "2026-12-29T23:00") }
    reject { it.getJSONObject("hourly").getJSONArray("uv_index").remove(0) }
    println("PASS fuso local, domínio, distância, offset, datas e séries corrompidas")
    if ("live" in args) {
        for ((point, zone) in listOf(null to SP, tower to tokyo)) {
            val r = Weather.parse(Weather.download(point), Instant.now(), point)
            check(r.zone == zone && r.today(r.received.atZone(zone).toLocalDate()) == 0)
            check(r.days.size == 7 && r.days.all { it.hours.size == 24 })
        }
        println("PASS live: padrão e outro fuso")
    }
}
