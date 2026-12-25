package com.tchellosimis.entretempo

import java.io.File
import java.security.MessageDigest

fun main(args: Array<String>) {
    val output = args.firstOrNull()?.let { File(it).apply { mkdirs() } }
    val tone =
        Tone(
            0xfffdb9d3.toInt(),
            0xff933955.toInt(),
            0xffd3b9dd.toInt(),
            0xff442638.toInt(),
            0xfff4dce7.toInt(),
        )
    val rows =
        File("tests/baseline.tsv").readLines().filter { it.isNotBlank() }.map { it.split("\t") }
    check(rows.size == 55)
    // Reviewed Kotlin raster, 0.22. The event/timing oracle is unchanged.
    var same = 0
    var states = 0
    rows
        .groupBy { it[0] }
        .forEach { (name, frames) ->
            val cast = Cast(15)
            val lake = Lake()
            val pixels = IntArray(240 * 234)
            for (r in frames) {
                val x = r[5].toDouble()
                val y = r[6].toDouble()
                val t = r[7].toDouble()
                val v =
                    Scene(
                        t,
                        r[1].toDouble(),
                        "2026-12-23",
                        r[4].toInt(),
                        r[3].toDouble(),
                        false,
                        5.35,
                        18.85,
                        r[2].toDouble(),
                        tone,
                    )
                lake.paint(pixels, v, cast)
                if (t == 0.0 && x != 0.0) {
                    check(cast.explore(x, y))
                    if (y >= 154) lake.touch(x, y, t)
                }
                if (name == "ship" && t in listOf(.6, 1.6, 2.9)) check(cast.tap(94.0, 183.0))
                if (name == "boat" && t == 5.5) cast.explore(126.0, 172.0)
                if (name == "owl" && t == 5.0) cast.explore(61.0, 137.0)
                if (name == "capy" && t == 8.0) cast.explore(103.0, 143.0)
                if ((cast.scene() ?: "-") == r[8]) states++
                else println("State differs: $name $t ${cast.scene()} expected ${r[8]}")
                check(pixels.all { (it ushr 24) == 255 })
                val rgb =
                    ByteArray(pixels.size * 3) {
                        (pixels[it / 3] ushr (16 - 8 * (it % 3))).toByte()
                    }
                val hex =
                    MessageDigest.getInstance("SHA-256").digest(rgb).joinToString("") {
                        "%02x".format(it)
                    }
                check(hex == r[9]) { "RGB mismatch $name $t" }
                same++
                if (output != null) File(output, "native-$name-$t.rgb").writeBytes(rgb)
            }
        }
    println("${rows.size} frames; $same identical RGB, $states matching interaction states")
    check(states == rows.size)
}
