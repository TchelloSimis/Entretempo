package com.tchellosimis.entretempo

import kotlin.math.*

/** Software rasterization of the 240 x 234 lake; all coordinates are logical pixels. */
class Lake {
    private val W = 240
    private val H = 234
    private val map = intArrayOf(0, 8, 2, 10, 12, 4, 14, 6, 3, 11, 1, 9, 15, 7, 13, 5)

    private data class Ripple(val x: Double, val y: Double, val t: Double)

    private data class Sun(
        val x: Int,
        val y: Int,
        val night: Boolean,
        val r: Int,
        val beam: Double,
    )

    private val ripples = mutableListOf<Ripple>()
    private lateinit var pixels: IntArray

    // Only the nearest trees occupy this plane. Paint them once, above the path
    // and also into the source from which the water takes its reflection.
    private val leaves = IntArray(W * H)
    private val branches = IntArray(W * 154)
    private var leafCount = 0
    private var lastPalette: Palette? = null
    private var lastSeason = -1
    private var lastSway = Int.MIN_VALUE
    private var lastNight = false

    fun behindLeaves(x: Double, y: Double): Boolean {
        val ix = r(x)
        val iy = r(y)
        return ix in 0 until W && iy in 0..153 && leaves[iy * W + ix] != 0
    }

    private fun foliage(v: Scene, p: Palette, s: Sun) {
        val sway = sway(v)
        if (lastPalette == p && lastSeason == v.season && lastSway == sway && lastNight == s.night)
            return
        val base = pixels
        leaves.fill(0)
        pixels = leaves
        grove(v, p, true, s)
        pixels = base
        leafCount = 0
        for (i in 0 until W * 154) if (leaves[i] != 0) branches[leafCount++] = i
        lastPalette = p
        lastSeason = v.season
        lastSway = sway
        lastNight = s.night
    }

    private fun drape() {
        for (i in 0 until leafCount) {
            val k = branches[i]
            pixels[k] = leaves[k]
        }
    }

    private fun r(x: Double) = floor(x + .5).toInt()

    private fun f(x: Double) = floor(x).toInt()

    private fun clamp(x: Double) = max(0.0, min(1.0, x))

    private fun ease(x: Double): Double {
        val a = clamp(x)
        return a * a * (3 - 2 * a)
    }

    private fun cut(x: Int, y: Int, q: Double) = map[(x and 3) + (y and 3) * 4] + .5 < 16 * q

    private fun dice(x: Int, y: Int = 1): Double {
        var n = x * 374761393 + y * 668265263
        n = (n xor (n ushr 13)) * 1274126177
        return ((n xor (n ushr 16)).toLong() and 0xffffffffL) / 4294967296.0
    }

    private fun rgb(s: String) = 0xff000000.toInt() or s.toInt(16)

    private fun mix(a: Int, b: Int, t0: Double): Int {
        val t = clamp(t0)
        var z = 0xff000000.toInt()
        for (i in 0..16 step 8) z =
            z or (r(((a ushr i) and 255) * (1 - t) + ((b ushr i) and 255) * t) shl i)
        return z
    }

    private fun colors(s: String) = s.split(' ').map { rgb(it) }

    private val midnight =
        colors(
            "070f23 112347 223962 495782 27395b 162c4c 142641 0f1f36 15314a 385473 203f61 101e39 577896 8ac3db fff0be f8bc73 ee8666 0b172a"
        )
    private val sunset =
        colors(
            "232b51 694970 ea6e68 ffc271 d77061 9b5361 583e58 353750 395061 87616d da7264 4b405c ffb16c ffca82 fff3bd ffa64e f25336 101e2e"
        )
    private val sunrise =
        colors(
            "313666 735584 e49793 ffdfa2 b0808a 736884 485579 343e5b 425e68 98788b e39985 525776 f9c08e ffdfab fff4d6 ffc35d ea7353 112333"
        )
    private val noon =
        colors(
            "093f65 247fac 70c7ce ffe6ac 73aeb6 4988a0 336380 153f55 1b625f 51948b 469daa 1b5568 8fd7c8 b1e5db fff5d6 ffce64 e75337 0b2634"
        )
    private val storm =
        colors(
            "152338 344960 5d7988 b1beb5 657f8a 486073 344963 1b3347 1c484d 527572 5b8390 203b51 89adb1 bfd4cc e4e4d3 ecbe71 e06d4f 102236"
        )

    private fun light(v: Scene): Palette {
        val d = v.hour - v.rise
        val e = v.set - v.hour
        val m = min(d, e)
        val sun = if (d < e) sunrise else sunset
        val frost = ease((m + 1.1) / 1.5)
        val day = ease((m - .7) / 2.75)
        val grey = clamp(.25 * v.cloud + .27 * ease((v.cloud - .6) / .4) + v.rain * .66)
        val p =
            IntArray(18) { i ->
                mix(
                    mix(midnight[i], mix(sun[i], noon[i], day), frost),
                    storm[i],
                    grey * (.22 + .78 * frost),
                )
            }
        for ((i, n) in
            listOf(17 to .65, 0 to .37, 1 to .18, 11 to .42, 7 to .36, 6 to .3, 8 to .21)) p[i] =
            mix(p[i], v.tone.deep, n)
        for ((i, n) in listOf(10 to .26, 12 to .42, 9 to .28, 2 to .10, 13 to .15)) p[i] =
            mix(
                p[i],
                if (i == 10) mix(v.tone.strong, v.tone.side, .45) else v.tone.key,
                n * (.62 + .38 * frost),
            )
        return Palette(
            p[0],
            p[1],
            p[2],
            p[3],
            p[4],
            p[5],
            p[6],
            p[7],
            p[8],
            p[9],
            p[10],
            p[11],
            p[12],
            p[13],
            p[14],
            p[15],
            p[16],
            p[17],
        )
    }

    // Keep pixel and scanline coordinates primitive. Most of the skyline is
    // already on the integer grid; boxing every window made a scrub expensive.
    private fun dot(x: Int, y: Int, k: Int) {
        if (x in 0 until W && y in 0 until H) pixels[y * W + x] = k
    }

    private fun dot(x: Double, y: Double, k: Int) = dot(r(x), r(y), k)

    private fun rect(x: Int, y: Int, w: Int, h: Int, k: Int) {
        val left = max(0, x)
        val right = min(W, x + w)
        if (right <= left) return
        for (j in max(0, y) until min(H, y + h)) {
            val start = j * W
            for (i in start + left until start + right) pixels[i] = k
        }
    }

    private fun rect(x: Int, y: Int, w: Double, h: Int, k: Int) = rect(x, y, r(w), h, k)

    private fun rect(x: Double, y: Double, w: Double, h: Int, k: Int) =
        rect(r(x), r(y), r(w), h, k)

    private fun line(x: Int, y: Int, X: Int, Y: Int, k: Int, w: Int = 1) =
        line(x.toDouble(), y.toDouble(), X.toDouble(), Y.toDouble(), k, w)

    private fun line(x: Double, y: Double, X: Double, Y: Double, k: Int, w: Int = 1) {
        val dx = X - x
        val dy = Y - y
        val n = max(1.0, max(abs(dx), abs(dy)))
        var j = 0
        while (j <= n) {
            val xx = r(x + dx * j / n)
            val yy = r(y + dy * j / n)
            if (w == 1) dot(xx, yy, k) else rect(xx, yy, w, w, k)
            j++
        }
    }

    private fun ellipse(x: Int, y: Int, a: Int, b: Int, k: Int) {
        for (i in -b..b) {
            val w = r(a * sqrt(1 - (i.toDouble() / b).pow(2)))
            rect(x - w, y + i, w * 2 + 1, 1, k)
        }
    }

    private fun band(y0: Int, y1: Int, k: Int, l: Int, steps: Int) {
        val ramp = IntArray(steps + 1) { mix(k, l, it.toDouble() / steps) }
        for (y in y0 until y1) {
            val n = steps.toDouble() * (y - y0) / (y1 - y0)
            val a = f(n)
            val q = n - a
            rect(0, y, W, 1, ramp[a])
            for (x in 0..3) if (cut(x, y, q)) for (j in x until W step 4) dot(j, y, ramp[a + 1])
        }
    }

    // All motion above the water consists of integer cloud displacements,
    // leaf sway and individual light switches. Cache those exact states rather
    // than quantising the clock: the lake, actors, rain and reeds still run on
    // every frame. The copy never contains a visitor, a drop or a touch ring.
    private val skyline = IntArray(W * 154)
    private val cloudX = IntArray(10)
    private val beacons = listOf(34 to 87, 46 to 78, 93 to 98)
    private var lights = -1
    private var previous: Scene? = null
    private lateinit var sun: Sun
    private lateinit var hues: Palette

    private fun twinkle(t: Double, i: Int) = sin(t * 1.4 + i) > .6
    private fun beacon(t: Double, x: Int) = sin(t * 2 + x) > .22
    private fun sway(v: Scene) = r(sin(v.time * 1.6) * (v.rain + .5))

    private fun background(v: Scene) {
        val t = v.time
        val old = previous
        var same = old != null && v.hour == old.hour && v.rise == old.rise &&
            v.set == old.set && v.cloud == old.cloud && v.rain == old.rain &&
            v.season == old.season && v.tone == old.tone && sway(v) == lastSway
        var bits = 0
        for (j in 0 until 6) if (twinkle(t, j*13)) bits = bits or (1 shl j)
        for (i in beacons.indices) if (beacon(t, beacons[i].first)) bits = bits or (64 shl i)
        for (j in cloudX.indices) {
            val x = when (j) {
                0 -> r(15 + 20 * sin(t * .04))
                1 -> r(211 + 24 * sin(t * .024))
                2 -> r(83 + 11 * sin(t * .062))
                3 -> r(163 + 13 * sin(t * .036))
                else -> r((j * 127 + 16 + t * (.42 + .24 * (j % 3)) + v.hour * 1.2) % 420 - 90)
            }
            if (cloudX[j] != x) same = false
            cloudX[j] = x
        }
        if (same && lights == bits) {
            skyline.copyInto(pixels)
            return
        }
        lights = bits
        previous = v
        hues = light(v)
        sun = sky(v, hues)
        clouds(v, hues, sun)
        city(v, hues, sun)
        grove(v, hues, false, sun)
        foliage(v, hues, sun)
        drape()
        pixels.copyInto(skyline, endIndex = skyline.size)
    }

    private fun sky(v: Scene, p: Palette): Sun {
        val h = v.hour
        val t = v.time
        val zenith = mix(p.top, p.sky, .46)
        band(0, 57, p.top, zenith, 4)
        band(57, 101, zenith, p.haze, 1)
        band(101, 143, p.haze, p.rim, 1)
        val day = (h - v.rise) / (v.set - v.rise).coerceAtLeast(.001)
        val moon =
            (h + (if (h < v.rise) 24 else 0) - v.set) / (24 - v.set + v.rise).coerceAtLeast(.001)
        val night = day < 0 || day > 1
        val show = if (night) moon else day
        val x = r(52 + 123 * show)
        val y = r(157 - 86 * max(0.0, sin(PI * show)).pow(.46))
        val radius = if (night) 10 else 17
        if (night) {
            var j = 0
            while (j < 78 * (1 - v.cloud) * ease(min(abs(h - v.rise), abs(h - v.set)) / 1.25)) {
                val a = f(240 * dice(j, 22))
                val b = f(105 * dice(j, 65))
                if (!(b < 63 && (a < 100 || a > 152))) {
                    dot(a, b, if (j % 5 != 0) p.mid else p.light)
                    if (j % 13 == 0 && twinkle(t, j)) {
                        rect(a - 1, b, 3, 1, p.light)
                        rect(a, b - 1, 1, 3, p.light)
                    }
                }
                j++
            }
        }
        val luminous = 1 - ease((v.cloud - .54) / .43)
        val halo = mix(p.haze, if (night) p.mid else p.rim, .6)
        if (luminous > .02)
            for (j in -radius - 17..radius + 17) for (i in -radius - 17..radius + 17) {
                val l = sqrt((j * j + i * i).toDouble())
                if (l > radius && j + y > 51 && j + y < 144) {
                    val a = (1 - (l - radius) / 17) * luminous * ease((j + y - 51) / 13.0)
                    if (a > 0 && cut(i, j, a * .79))
                        dot(
                            i + x,
                            j + y,
                            if (a > .82 && !night) mix(p.light, p.cream, .28)
                            else if (night) p.sky else halo,
                        )
                }
                if (l > radius) continue
                if (night && (i - 5) * (i - 5) + (j + 4) * (j + 4) < radius * radius * .84) continue
                dot(
                    i + x,
                    j + y,
                    mix(
                        if (cut(i, j, (j.toDouble() / radius - .25) * .95)) p.gold else p.cream,
                        p.haze,
                        1 - luminous,
                    ),
                )
            }
        return Sun(x, y, night, radius, luminous * clamp((134 - y) / 18.0))
    }

    private fun clouds(v: Scene, p: Palette, s: Sun) {
        val q = v.cloud
        val dark = mix(p.sky, p.shade, .28 + q * .38)
        val body = if (s.night) p.sky else p.haze
        val lit = mix(p.cream, p.haze, q * .42)
        val lobes =
            arrayOf(
                intArrayOf(-34, 3, 7),
                intArrayOf(-26, 4, 7),
                intArrayOf(-18, 7, 7),
                intArrayOf(-11, 6, 8),
                intArrayOf(-4, 11, 8),
                intArrayOf(4, 16, 11),
                intArrayOf(14, 8, 7),
                intArrayOf(21, 5, 7),
                intArrayOf(29, 3, 8),
                intArrayOf(38, 1, 3),
            )
        for (j in 0 until 10) {
            val z = j % 3
            var sc = (.73 + z * .19) * (.85 + q * .55)
            val u = cloudX[j]
            val b = when (j) {
                0 -> 90
                1 -> 89
                2 -> 92
                3 -> 104
                else -> r(112 - (j * 37 % 32) + (1 - q) * 13)
            }
            if (j < 4) sc *= ease((q + .025 - (if (j == 1 || j == 3) .035 else 0.0)) / .24)
            if (j > 3) sc *= .65 * ease((q - .22 - (j - 4) * .055) / .38)
            if (sc < .04) continue
            if (j == 3) sc *= .52 + .48 * ease((q - .45) / .42)
            if (j == 2) sc *= .54 * ease((q - .16) / .19)
            for (a in -44..44) {
                val x = u + r(a * sc)
                if (x < 0 || x >= W) continue
                var height = 0.0
                for (lobe in lobes) {
                    val dx = (a - lobe[0]).toDouble() / lobe[2]
                    if (abs(dx) > 1) continue
                    val l = lobe[1] * (.62 + dice(j, lobe[0]) * .7)
                    height = max(height, l * (.30 + .70 * sqrt(1 - dx * dx)))
                }
                val hh = min(b - 70, r(height * sc * (if (j == 1) 1.09 else 1.0)))
                val bot = b - f(dice(f(a / 6.0), j) * 2)
                if (hh <= 0) continue
                for (n in 0 until hh) {
                    val y = bot - n
                    val edge = hh - n
                    val scallop = r(1.3 * sin(a * .21) + 1.6 * cos(a * .32))
                    val k =
                        if (!s.night && (edge <= 1 || cut(a, n, 1.28 - edge * .104 - q * .56))) lit
                        else if (cut(a, n, .61 - (n - scallop) * .112)) dark else body
                    rect(x, y, if (sc > 1) 2 else 1, 1, k)
                }
            }
            for (i in 0 until 2) {
                val x = r(u + (dice(i, j + 63) - .5) * 102 * sc)
                rect(
                    x,
                    b + r(dice(i, j + 332) * 5),
                    2 + f(dice(j, i) * 11),
                    1,
                    if (i % 2 != 0) body else dark,
                )
            }
        }
    }

    // Ibirapuera: retain the original roof lines. Dots describe light on a plane,
    // not a screen-space filter. A window is a solid interruption in that plane.
    private fun city(v: Scene, p: Palette, s: Sun) {
        val t = v.time
        val lights = ease((1.12 - min(v.set - v.hour, v.hour - v.rise)) / 1.72)
        val rim = if (s.night) p.back else mix(p.light, p.cream, .58 * (1 - v.cloud * .65))
        val dusk = p.shade
        val stone = p.far
        val haze = p.haze
        for (x in 0 until W) {
            val y = r(122 + 4 * sin(x / 15.0) + 4 * cos(x / 42.0) + dice(f(x / 4.0)) * 2)
            rect(x, y, 1, 32, p.back)
            if (x % 4 == 0) {
                val h = f(1 + dice(x, 37) * 9)
                rect(x, y - h, 3 + dice(x, 80) * 4, h + 3, p.back)
            }
        }
        for (x in 0 until W step 6) {
            val w = r(4 + dice(x, 3) * 7)
            val y = r(119 + sin(x * .06) * 7 + dice(x, 113) * 13)
            for (j in 0..23) for (i in 0 until w) {
                val lit = if (x < 117) i >= w - 2 else i < 2
                dot(
                    x + i,
                    y + j,
                    if (cut(i, j, (if (lit) .70 else .30) - j * .031)) haze else stone,
                )
            }
            if (x % 4 == 0) rect(x + 1, y - 2, 2, 3, stone)
        }
        fun block(x: Int, y: Int, w: Int, n: Int) {
            val right = x + w / 2 < 120
            val side = f(w * .3)
            val start = if (right) 0 else side
            val wall = if (n == 1) p.tower else dusk
            val sunFace = if (n == 1) p.back else p.far
            val shadow = if (n == 1) p.far else p.tower
            rect(x + 2, y - 2, w - 5, 2, wall)
            rect(x + 3, y - 3, 2, 1, sunFace)
            for (j in 0 until 144 - y) for (i in 0 until w) {
                val k = if (right) w - 1 - i else i
                val c =
                    when {
                        k == 0 && n != 1 && j < 15 && !cut(i, j, (j - 6) * .11) -> rim
                        k < side -> if (cut(i, j, (y + j - 107) * .044)) shadow else sunFace
                        cut(i, j, (j - 5) * .046 + (k - side) * .032) -> shadow
                        else -> wall
                    }
                dot(x + i, y + j, c)
            }
            for (a in y + 2 until 135 step 4) {
                if (n == 2 && a < y + 15) rect(x + start, a, w - side - 1, 1, p.tower)
                for (i in x + start + 1 until x + start + w - side - 1 step 3) {
                    val z = dice(i, a)
                    if (z < .48 * lights + .009)
                        rect(
                            i,
                            a,
                            if (n == 2) 2 else 1,
                            if (n == 2 && z > .19) 2 else 1,
                            if (z < .17) p.cream else p.gold,
                        )
                    else if (n == 0 && a < y + 9 && z > .42) dot(i, a, p.far)
                }
            }
        }
        for (z in
            arrayOf(
                intArrayOf(14, 115, 11, 2),
                intArrayOf(28, 108, 12, 1),
                intArrayOf(41, 99, 11, 2),
                intArrayOf(52, 115, 8, 1),
                intArrayOf(61, 111, 10, 0),
                intArrayOf(75, 120, 12, 1),
                intArrayOf(88, 112, 9, 0),
                intArrayOf(109, 129, 11, 1),
                intArrayOf(132, 122, 9, 1),
                intArrayOf(153, 117, 8, 1),
                intArrayOf(166, 111, 11, 2),
                intArrayOf(183, 106, 8, 0),
                intArrayOf(192, 115, 13, 1),
                intArrayOf(206, 98, 9, 2),
                intArrayOf(216, 112, 11, 2),
            )) block(z[0], z[1], z[2], z[3])
        for ((x, y) in beacons) {
            line(x - 3, y + 29, x, y + 6, p.tower)
            line(x + 3, y + 29, x, y + 6, p.tower)
            rect(x, y, 1, 23, p.tower)
            for (i in 4 until 22 step 4) rect(x - f(i / 8.0), y + i, 2 * f(i / 8.0) + 1, 1, p.tower)
            rect(x - 1, y + 10, 3, 2, p.shade)
            dot(x, y, if (beacon(t, x)) p.red else p.light)
        }
        // Copan, obelisk, park trees and the auditorium stand where they did in 0.19.
        for (x in 0 until 26) {
            val y = r(115 + 1.7 * sin(x * .24 + .3))
            rect(x + 66, y, 1, 22, dusk)
            for (n in 0 until 21 step 3) {
                val side = if (x > 14) p.far else p.back
                dot(
                    66 + x,
                    y + n,
                    if (cut(x, n, (n - 5) * .069)) p.tower
                    else if (lights > .65 && dice(x / 3, n) < .17) p.gold else side,
                )
            }
        }
        for (y in 98 until 142) {
            val w = f((y - 98) / 17.0) + 1
            rect(175 - w, y, w + 1, 1, if (s.night) p.far else rim)
            rect(176, y, w, 1, p.tower)
            for (i in 0..w) if (cut(i, y - 98, (y - 109) * .032)) dot(175 - i, y, stone)
        }
        dot(175, 97, if (s.night) p.light else p.cream)
        for (x in 0 until 240 step 3) {
            val y = r(137 + 2 * sin(x / 17.0) + dice(x, 27) * 3)
            val a = r(3 + dice(x, 38) * 4)
            val b = r(3 + dice(x, 44) * 4)
            ellipse(x, y, a, b, dusk)
            for (i in -a..a) {
                val h = r(b * sqrt(1 - (i.toDouble() / a).pow(2)))
                for (j in 0..h) if (cut(x + i, y - j, (h - j) * .11)) dot(x + i, y - j, p.leaf)
            }
        }
        val stucco = if (s.night) p.far else mix(p.cream, p.light, v.cloud * .38)
        for (x in 0 until 39) {
            val y = r(145 - x * .43)
            for (j in y..146) {
                val c =
                    when {
                        x >= 36 -> p.tower
                        j == y -> if (s.night) p.light else p.cream
                        cut(x, j - 128, (j - 137) * .085) -> p.back
                        else -> stucco
                    }
                dot(127 + x, j, c)
            }
            if (x % 3 == 0) dot(127 + x, 145, if (s.night) p.gold else p.mid)
        }
        for (x in 0 until 20) {
            val y = 146 - r(5.4 * sin(PI * x / 20))
            rect(133 + x, y, 1, 147 - y, p.red)
            if (x > 4 && x < 17) rect(133 + x, y + 2, 1, 147 - y, p.shade)
        }
        rect(0, 147, W, 7, p.shade)
        rect(0, 148, W, 3, mix(p.mid, p.shade, .50))
        rect(0, 151, W, 1, p.ink)
        for (i in 0 until 30) {
            val x = f(dice(i, 24) * 239)
            rect(x, 146, 2 + dice(i, 12) * 4, 1, p.leaf)
        }
        for (x in 0 until 240 step 3) rect(x, 150, 1 + dice(x, 45) * 2, 1, p.shade)
        for (x in listOf(32, 66, 103, 121, 165, 187, 214)) {
            rect(x, 141, 1, 8, p.ink)
            rect(x - 1, 140, 3, 2, p.ink)
            if (lights > .34) {
                rect(x - 1, 141, 3, 1, p.gold)
                dot(x, 141, p.cream)
                rect(x - 2, 148, 5, 1, p.back)
            }
        }
    }

    private fun grove(v: Scene, p: Palette, near: Boolean, s: Sun) {
        val sway = sway(v)
        fun tuft(x: Int, y: Int, w: Int, h: Int, j: Int, deep: Int, body: Int, light: Int) {
            for (i in -w..w) {
                val dx = i.toDouble() / w
                val cap = sqrt(1 - dx * dx)
                val a = r(h * cap + 1.7 * dice(f(i / 2.0), j) + sin((i + j).toDouble()))
                val b = r(h * cap * .7 + 2 * dice(i, j))
                rect(x + i, y - a, 1, a + b, deep)
                val z = r(a * .53 + sin(i * .54 + j) * 2 + dice(i, j) * 2)
                rect(x + i, y - a, 1, max(1, z), body)
                for (k in 0 until z + 3) if (cut(i, k, .87 - k * .14 + sin(i * .8 + j) * .16))
                    dot(x + i, y - a + k, if (k < z) light else body)
                if (dice(j, i) > .78) dot(x + i + sway, y - a - 2, light)
            }
        }
        for (d in listOf(-1, 1)) {
            fun X(i: Int) = if (d == 1) 239 - i else i
            if (!near) {
                for (i in 0 until 13) {
                    val x = r(i * 3.5)
                    val y = r(115 + x * .63 + sin(i * 2.0) * 4)
                    tuft(X(x), y, 9, 7, i, p.ink, p.leaf, p.mid)
                    rect(X(x), y + 5, 1, 146 - y, p.ink)
                }
                continue
            }
            val spring = v.season == 4
            val flower = d < 0 && (spring || v.season == 3)
            val leaf =
                if (flower)
                    mix(p.mid, rgb(if (spring) "b576be" else "ffb440"), if (s.night) .32 else .66)
                else mix(p.leaf, p.mid, if (v.season == 2) .54 else .18)
            val highlight =
                if (flower)
                    mix(p.light, rgb(if (spring) "fda2cc" else "ffd464"), if (s.night) .16 else .73)
                else mix(p.mid, p.light, .32)
            val base = if (d == 1) 108 else 83
            for (i in 0 until 6) {
                val a = r(i * 3.7 + 3)
                val b = base + r(7 * sin(i * 3.7) + i * .6)
                line(X(2), base + 49, X(11), base + 24, p.ink, 5)
                line(X(12), base + 25, X(a), b, p.ink, 2)
                line(X(1), base + 41, X(a), b + 8, p.ink, 2)
            }
            for (i in 0 until 19) {
                val x = r(dice(i, d + 70) * (if (d == 1) 29 else 34))
                val y = base + r(dice(i, d + 93) * 27) + r(x * .23) - 9
                tuft(
                    X(x),
                    y,
                    r(8 + dice(i, 5) * 9),
                    6 + r(dice(i, 88) * 6),
                    i + 42,
                    p.ink,
                    if (i % 3 != 0) p.shade else leaf,
                    if (i % 3 != 0) leaf else highlight,
                )
            }
            // Lower boughs bridge the gap between canopy and scrub. Tall
            // hats emerge with their owners rather than drifting in isolation.
            if (d < 0) {
                tuft(X(8), 122, 12, 13, 31, p.ink, p.shade, leaf)
                tuft(X(19), 127, 11, 10, 32, p.ink, p.leaf, leaf)
                tuft(X(28), 132, 8, 8, 33, p.ink, p.shade, leaf)
            }
            for (j in 0 until 8) {
                val x = r(j * 4.6)
                val y = r(137 + x * .36 + 4 * sin(j.toDouble()))
                tuft(X(x), y, 8, 9, j, p.ink, p.leaf, leaf)
                rect(X(x), y + 6, 1, 148 - y, p.ink)
            }
            // Roots and low ground cover at the mouths of the path. The top
            // thins out into separate leaves; no feet poking out below a hedge.
            for (x in 0..35) {
                val h = r(12 * (1 - ease((x - 4) / 31.0)) + dice(x, 597) * 3)
                if (h == 0) continue
                rect(X(x), 154 - h, 1, h, p.ink)
                if (x < 31 && dice(x, 371) > .5) {
                    val y = 152 - h / 2
                    line(X(x), 152, X(x + 2), y, p.leaf)
                    dot(X(x + 2), y, leaf)
                }
            }
        }
    }

    private val shiftA = DoubleArray(724) { 3 * sin((it - 16) * .038) }
    private val shiftB = DoubleArray(560) { 1.5 * sin((it - 270) * .09) }

    private fun water(v: Scene, p: Palette, s: Sun) {
        val t = v.time
        val base = mix(p.water, p.depth, .36)
        val surf = if (s.night) p.far else mix(p.haze, p.light, .55)
        val glow = p.cream
        val shadow = p.shade
        val silk = if (s.night) p.back else mix(p.light, p.cream, .32)
        val warm = mix(p.gold, p.cream, .62)
        for (j in 0..74) {
            val y = j + 154
            val swell = sin(j * 1.7 + t * 1.6) * (.45 + j * .041) + sin(j * 3.2 + t * .83) * 1.25
            val from = 153 - r(j * .87 + swell * .6).coerceAtLeast(0)
            val offset = r(swell)
            val shimmer = s.beam * (1 - j * .005)
            val ribbon = 2 + j * .18
            val bankWidth = 35 - j * .53 + 4 * sin(j * .8)
            val bankDepth = .2 + .18 * sin(j * .4)
            var cursor = y * W
            for (x in 0 until W) {
                val i = x + offset
                val bank = min(i, W - i) < bankWidth
                val wave = dice((i + j % 5 * 2) / 7, j)
                val edgeShift = shiftA[i + 16 + j * 6] + shiftB[i + 270 - j * 3] + wave * 4
                val centre = 1 - abs(i - s.x) / 140.0
                val reflection = pixels[from * W + i.coerceIn(0, 239)]
                val ink =
                    when {
                        j < 2 || j < 38 && wave < .79 - j * .02 && !cut(x, y, (j - 8) * .023) ->
                            reflection
                        bank -> if (cut(x, y, bankDepth)) p.depth else shadow
                        j < 26 ->
                            if (cut(x, y, (j + edgeShift - 8) * .033 + centre * .28)) surf else base
                        else ->
                            if (j > 45 + edgeShift) {
                                if (cut(x, y, (j - edgeShift - 45) * .048 + wave * .28)) p.depth
                                else base
                            } else if (
                                cut(x, y, (j - edgeShift - 20) * .046 + wave * .23 - centre * .19)
                            )
                                base
                            else surf
                    }
                pixels[cursor] = ink
                val dist = abs(i - s.x)
                if (
                    dist < ribbon * 2 + 5 &&
                        cut(x, y, (1 - dist / (ribbon * 2 + 5)) * .66 * shimmer)
                )
                    pixels[cursor] = silk
                cursor++
            }
            for (i in 0..10) {
                val x = f(dice(i + 19, j) * 268) - 14 + offset
                val wide = f(2 + dice(i, j + 76) * (2 + j * .14))
                if (dice(j, i) < .52)
                    rect(
                        x,
                        y,
                        wide,
                        1,
                        when {
                            x < 22 || x > 215 -> shadow
                            i % 4 == 0 -> silk
                            i % 3 == 0 -> p.depth
                            else -> base
                        },
                    )
            }
            if (shimmer > .03) {
                val span = ribbon * (.8 + dice(j, 54) * .93)
                val at = s.x + offset + r(sin(j * .6 + t) * ribbon * .45)
                for (i in 0..3) {
                    val a = sin(t * (1.15 + i * .26) + j * 4 + i * 19)
                    val w = r(span * (.54 + a * .35) * shimmer)
                    if (a > -.75 && w > 0)
                        rect(
                            at + r((dice(j, i) - .5) * span * 1.9) - w / 2,
                            y,
                            w,
                            1,
                            if (i == 0) glow else if (i == 1 && !s.night) warm else p.cream,
                        )
                }
            }
        }
    }

    private fun reeds(v: Scene, p: Palette) {
        for (x in 0 until W) {
            val a = min(x, 239 - x)
            val y = r(223 - 21 * exp(-a / 25.0) + sin(x * .08) * 2 + dice(x, 912) * 2)
            rect(x, y, 1, H - y, p.ink)
            if (a > 63 && dice(x, 1) < .76) continue
            val h = r((.2 + dice(x, 33)) * (2 + 19 * exp(-a / 36.0)))
            val l = r((dice(x, 81) - .5) * h * .85 + sin(v.time * 2 + x / 17.0) * h * .18)
            line(x, y, x + l, y - h, p.ink)
            if (a < 41 && x % 5 == 1) {
                rect(x + l - 1, y - h - 4, 2, 6, p.ink)
                dot(x + l - 1, y - h - 4, p.mid)
            }
            if (a < 56 && x % 3 == 0) line(x, y + 1, x - l, y - r(h * .6), p.shade)
        }
    }

    fun paint(pixels: IntArray, v: Scene, cast: Actors?): Palette {
        require(pixels.size >= W * H)
        this.pixels = pixels
        background(v)
        val p = hues
        val s = sun
        water(v, p, s)
        for (i in ripples.size - 1 downTo 0) {
            val ripple = ripples[i]
            val age = v.time - ripple.t
            if (age > 1.85) {
                ripples.removeAt(i)
                continue
            }
            for (j in 0 until 3) {
                val a = age - j * .22
                if (a < 0 || a > 1.4) continue
                for (k in 0 until 84) {
                    if (dice(k, j) < a * .7) continue
                    val angle = k * 2 * PI / 84
                    dot(ripple.x + cos(angle) * a * 18, ripple.y + sin(angle) * a * 5, p.light)
                }
            }
        }
        if (cast != null) {
            if (cast is Cast) cast.program?.scenery = this
            cast.draw(pixels, v, p, s.night)
            drape()
        }
        var i = 0
        while (i < v.rain * 103) {
            val x = (dice(i, 5) * 270 + 270 - (v.time * 31) % 270) % 270 - 10
            val y = 54 + (dice(i, 91) * 181 + v.time * (138 + i % 3 * 23)) % 181
            line(x, y, x - 1, y + 3, if (i % 3 != 0) p.foam else p.light)
            if (i % 4 == 0) {
                val phase = (v.time * 2 + dice(i)) % 1
                rect(dice(i, 23) * W, 156 + dice(i, 20) * 60, 1 + phase * 4, 1, p.light)
            }
            i++
        }
        reeds(v, p)
        return p
    }

    fun touch(x: Double, y: Double, t: Double) {
        if (y >= 154 && y < 222) {
            if (ripples.size > 6) ripples.removeAt(0)
            ripples.add(Ripple(x, y, t))
        }
    }
}