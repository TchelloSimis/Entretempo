package com.tchellosimis.entretempo

import java.net.URL
import java.time.*
import java.time.format.DateTimeFormatter
import java.util.Locale
import javax.net.ssl.HttpsURLConnection
import kotlin.math.*
import org.json.JSONObject

val SP: ZoneId = ZoneId.of("America/Sao_Paulo")
val BR = Locale.forLanguageTag("pt-BR")

data class Point(val lat: Double, val lon: Double) {
    init {
        require(lat in -90.0..90.0 && lon in -180.0..180.0)
    }

    // Grid centres can differ from the requested point. Compare across the dateline too.
    internal fun near(other: Point): Boolean {
        fun hav(degrees: Double) = sin(Math.toRadians(degrees) / 2).pow(2)
        val h = hav(lat - other.lat) +
            cos(Math.toRadians(lat)) * cos(Math.toRadians(other.lat)) * hav(lon - other.lon)
        return h <= hav(0.3) // about 33 km
    }
}

fun clock(): ZonedDateTime = ZonedDateTime.now(SP)

fun Double?.fmt(digits: Int = 1): String =
    if (this == null) "—"
    else
        java.text.NumberFormat.getNumberInstance(BR)
            .apply { maximumFractionDigits = digits }
            .format(this)

fun Double?.mm() = this?.let { "${it.fmt(2)} mm" } ?: "—"

fun Double?.pct() = this?.let { "${it.roundToInt()}%" } ?: "—"

fun Double?.uv() = fmt(2)

fun solarTime(h: Double): String {
    val n = (h * 60).roundToInt()
    return "%dh%02d".format(BR, n / 60, n % 60)
}

fun grade(u: Double) =
    when {
        u >= 11 -> "extremo"
        u >= 8 -> "muito alto"
        u >= 6 -> "alto"
        u >= 3 -> "moderado"
        else -> "baixo"
    }

fun ranges(values: List<Double?>, test: (Double) -> Boolean): List<IntRange> = buildList {
    values.forEachIndexed { h, v ->
        if (v != null && test(v)) {
            val last = lastOrNull()
            if (last != null && last.last == h - 1) set(lastIndex, last.first..h) else add(h..h)
        }
    }
}

fun List<IntRange>.label(rain: Boolean = false) =
    joinToString(", ") {
        if (!rain && it.first == it.last) "${it.first}h"
        else "${it.first}h–${it.last+if(rain)1 else 0}h"
    }

data class Hour(
    val t: Double,
    val feel: Double?,
    val mm: Double?,
    val prob: Double?,
    val uv: Double?,
    val code: Int?,
    val cloud: Double?,
    val wind: Double?,
) {
    val rain: Double
        get() = if (mm == null || mm <= 0) 0.0 else min(1.0, .22 + sqrt(mm) * .38)

    val kind
        get() = codes[code]?.first ?: "unknown"

    fun condition(night: Boolean) =
        when {
            night && code == 0 -> "Céu limpo"
            night && code == 2 -> "Parcialmente nublado"
            else -> codes[code]?.second ?: "Sem informação"
        }
}

private val codes =
    mapOf(
        0 to ("clear" to "Ensolarado"),
        1 to ("partly" to "Poucas nuvens"),
        2 to ("partly" to "Sol entre nuvens"),
        3 to ("cloud" to "Encoberto"),
        45 to ("fog" to "Nevoeiro"),
        48 to ("fog" to "Nevoeiro com gelo"),
        51 to ("rain" to "Garoa leve"),
        53 to ("rain" to "Garoa"),
        55 to ("rain" to "Garoa forte"),
        56 to ("rain" to "Garoa congelante"),
        57 to ("rain" to "Garoa congelante"),
        61 to ("rain" to "Chuva fraca"),
        63 to ("rain" to "Chuva moderada"),
        65 to ("rain" to "Chuva forte"),
        66 to ("rain" to "Chuva congelante"),
        67 to ("rain" to "Chuva congelante"),
        71 to ("snow" to "Neve fraca"),
        73 to ("snow" to "Neve"),
        75 to ("snow" to "Neve forte"),
        77 to ("snow" to "Neve granular"),
        80 to ("rain" to "Pancadas leves"),
        81 to ("rain" to "Pancadas de chuva"),
        82 to ("rain" to "Pancadas fortes"),
        85 to ("snow" to "Pancadas de neve"),
        86 to ("snow" to "Neve forte"),
        95 to ("storm" to "Trovoadas"),
        96 to ("storm" to "Trovoadas e granizo"),
        99 to ("storm" to "Trovoadas e granizo forte"),
    )

class Day(val date: LocalDate, val rise: Double, val set: Double, val hours: List<Hour>) {
    val dateText = date.toString()
    val low = hours.minOf { it.t }
    val high = hours.maxOf { it.t }
    val maxHour = hours.indexOfFirst { it.t == high }
    val peak = hours.mapNotNull { it.uv }.maxOrNull()
    val peakHour = hours.indexOfFirst { it.uv == peak }
    val maxRain = hours.mapNotNull { it.mm }.maxOrNull()
    val chance = hours.mapNotNull { it.prob }.maxOrNull()
    val volume = if (hours.all { it.mm != null }) hours.sumOf { it.mm!! } else null
    val wet = ranges(hours.map { it.mm }) { it > 0 }
    val guard = ranges(hours.map { it.uv }) { it >= 3 }
    val protection =
        if (guard.isNotEmpty()) guard.label()
        else if (hours.any { it.uv == null }) "UV incompleto" else "UV abaixo de 3"
    val rainText =
        if (wet.isNotEmpty()) wet.label(true)
        else if (volume == null) "Incompleto" else "Sem acúmulo"
    val icon: String

    init {
        val icons = hours.slice(ceil(rise).toInt() until ceil(set).toInt()).map { it.kind }
        icon =
            when {
                "storm" in icons -> "storm"
                hours.count { (it.mm ?: 0.0) > 0 } >= 4 || (maxRain ?: 0.0) >= 1 -> "rain"
                else ->
                    icons.groupingBy { it }.eachCount().maxByOrNull { it.value }?.key ?: "unknown"
            }
    }

    fun goal(mode: Int, h: Int) =
        when {
            mode == 2 && (peak ?: 0.0) > 0 -> peakHour
            mode == 1 && (maxRain ?: 0.0) > 0 -> hours.indexOfFirst { it.mm == maxRain }
            mode == 1 && (chance ?: 0.0) > 0 -> hours.indexOfFirst { it.prob == chance }
            else -> h
        }

    fun name(today: LocalDate, full: Boolean = false): String {
        val nick =
            when (date) {
                today -> "Hoje"
                today.plusDays(1) -> "Amanhã"
                else -> null
            }
        val label =
            nick
                ?: date
                    .format(DateTimeFormatter.ofPattern(if (full) "EEEE" else "EEE", BR))
                    .trimEnd('.')
                    .replaceFirstChar { it.titlecase(BR) }
        return when {
            full ->
                label + ", " + date.format(DateTimeFormatter.ofPattern("d MMM", BR)).trimEnd('.')
            nick != null -> nick
            else -> "$label, ${date.dayOfMonth}"
        }
    }
}

data class Forecast(val days: List<Day>, val received: Instant, val zone: ZoneId = SP) {
    fun today(now: LocalDate) = days.indexOfFirst { it.date == now }

    fun stale(now: ZonedDateTime) =
        today(now.withZoneSameInstant(zone).toLocalDate()) != 0 || now.toInstant().isAfter(received.plusSeconds(10800))
}

object Weather {
    private const val base = "https://api.open-meteo.com/v1/forecast?"
    private const val fields = "&hourly=temperature_2m,apparent_temperature,precipitation,precipitation_probability,uv_index,weather_code,cloud_cover,wind_speed_10m&daily=sunrise,sunset&forecast_days=8&timezone="
    const val url = "${base}latitude=-23.588&longitude=-46.658${fields}America/Sao_Paulo"
    private val time = DateTimeFormatter.ofPattern("uuuu-MM-dd'T'HH:mm", Locale.ROOT)

    fun parse(data: String, received: Instant, point: Point? = null): Forecast {
        val raw = JSONObject(data)
        fun number(key: String) = requireNotNull(raw.opt(key) as? Number).toDouble()
        val id = raw.getString("timezone")
        val zone = if (point == null) {
            require(id == SP.id && number("utc_offset_seconds") == -10800.0)
            SP
        } else {
            require(point.near(Point(number("latitude"), number("longitude"))))
            require(id in ZoneId.getAvailableZoneIds())
            ZoneId.of(id).also {
                require(number("utc_offset_seconds") == it.rules.getOffset(received).totalSeconds.toDouble())
            }
        }
        val daily = raw.getJSONObject("daily")
        val units = raw.getJSONObject("hourly_units")
        val hourly = raw.getJSONObject("hourly")
        val dates = daily.getJSONArray("time")
        val stamps = hourly.getJSONArray("time")
        require(dates.length() in 7..8 && stamps.length() in 169..192)
        for (k in listOf("time", "sunrise", "sunset")) require(
            raw.getJSONObject("daily_units").getString(k) == "iso8601" &&
                daily.getJSONArray(k).length() == dates.length()
        )
        for ((key, unit) in
            mapOf(
                "time" to "iso8601",
                "temperature_2m" to "°C",
                "apparent_temperature" to "°C",
                "weather_code" to "wmo code",
                "cloud_cover" to "%",
                "precipitation" to "mm",
                "precipitation_probability" to "%",
                "uv_index" to "",
                "wind_speed_10m" to "km/h",
            )) require(units.getString(key) == unit && hourly.getJSONArray(key).length() == stamps.length())
        val start = LocalDate.parse(dates.getString(0))
        for (i in 0..168) require(
            stamps.getString(i) == start.atStartOfDay().plusHours(i.toLong()).format(time)
        )
        fun n(key: String, i: Int, min: Double = 0.0, max: Double = Double.MAX_VALUE): Double? {
            val v = hourly.getJSONArray(key).get(i)
            if (v === JSONObject.NULL) return null
            require(v is Number)
            return v.toDouble().also { require(it.isFinite() && it in min..max) }
        }
        return Forecast(
            List(7) { d ->
                val date = start.plusDays(d.toLong())
                require(dates.getString(d) == date.toString())
                fun sun(k: String): Double {
                    val stamp = requireNotNull(daily.getJSONArray(k).opt(d) as? String)
                    val t = LocalDateTime.parse(stamp, time)
                    require(t.toLocalDate() == date && t.format(time) == stamp)
                    return t.hour + t.minute / 60.0
                }
                val rise = sun("sunrise")
                val set = sun("sunset")
                // The renderer needs two real events; reject polar midnight placeholders.
                require(rise > 0.0 && rise < set)
                Day(
                    date,
                    rise,
                    set,
                    List(24) { h ->
                        val i = d * 24 + h
                        val code = n("weather_code", i, 0.0, 99.0)
                        require(code == null || code % 1 == 0.0)
                        // Open-Meteo timestamps accumulations at the END of the preceding hour.
                        Hour(
                            requireNotNull(n("temperature_2m", i, -99.0, 99.0)),
                            n("apparent_temperature", i, -150.0, 150.0),
                            n("precipitation", i + 1),
                            n("precipitation_probability", i + 1, 0.0, 100.0),
                            n("uv_index", i),
                            code?.toInt(),
                            n("cloud_cover", i, 0.0, 100.0),
                            n("wind_speed_10m", i),
                        )
                    },
                )
            },
            received,
            zone,
        )
    }

    fun download(point: Point? = null): String {
        val target = if (point == null) url
            else "${base}latitude=${point.lat}&longitude=${point.lon}${fields}auto"
        val c = URL(target).openConnection() as HttpsURLConnection
        try {
            c.connectTimeout = 5500
            c.readTimeout = 7500
            c.instanceFollowRedirects = false
            c.useCaches = false
            require(c.responseCode == 200)
            return c.inputStream.bufferedReader().use { reader ->
                val buffer = CharArray(4096)
                val s = StringBuilder()
                val deadline = System.nanoTime() + 11000000000L
                while (true) {
                    val n = reader.read(buffer)
                    if (n < 0) break
                    require(s.length + n < 524288 && System.nanoTime() < deadline)
                    s.append(buffer, 0, n)
                }
                s.toString()
            }
        } finally {
            c.disconnect()
        }
    }
}