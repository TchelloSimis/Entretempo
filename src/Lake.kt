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
    private var lastDaylight = -1.0

    // Two disjoint planes share the mask: cached trees above the water,
    // live reeds below it. Neither reflections nor rain intercept a tap.
    fun behindLeaves(x: Double, y: Double): Boolean {
        if (!x.isFinite() || !y.isFinite()) return false
        val ix = r(x)
        val iy = r(y)
        return ix in 0 until W && iy in 0 until H && leaves[iy * W + ix] != 0
    }

    private fun foliage(v: Scene, p: Palette) {
        val day = daylight(v)
        val sway = sway(v)
        if (lastPalette == p && lastSeason == v.season && lastSway == sway && lastDaylight == day)
            return
        val base = pixels
        leaves.fill(0, 0, W * 154)
        pixels = leaves
        grove(v, p, true, day)
        pixels = base
        leafCount = 0
        for (i in 0 until W * 154) if (leaves[i] != 0) branches[leafCount++] = i
        lastPalette = p
        lastSeason = v.season
        lastSway = sway
        lastDaylight = day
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

    private val skyInks = IntArray(18)
    private val deepWeights =
        arrayOf(17 to .65, 0 to .37, 1 to .18, 11 to .42, 7 to .36, 6 to .3, 8 to .21)
    private val keyWeights = arrayOf(10 to .26, 12 to .42, 9 to .28, 2 to .10, 13 to .15)

    private fun light(v: Scene): Palette {
        val d = v.hour - v.rise
        val e = v.set - v.hour
        val m = min(d, e)
        val sun = if (d < e) sunrise else sunset
        val frost = ease((m + 1.1) / 1.5)
        val day = ease((m - .7) / 2.75)
        val grey = clamp(.25 * v.cloud + .27 * ease((v.cloud - .6) / .4) + v.rain * .66)
        val p = skyInks
        for (i in p.indices) p[i] =
            mix(
                mix(midnight[i], mix(sun[i], noon[i], day), frost),
                storm[i],
                grey * (.22 + .78 * frost),
            )
        for ((i, n) in deepWeights) p[i] = mix(p[i], v.tone.deep, n)
        for ((i, n) in keyWeights) p[i] =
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

    private fun twinkle(t: Double, i: Int) = sin(t * (.89 + i % 7 * .12) + i) > .57
    private fun beacon(t: Double, x: Int) = sin(t * (1.94 + x % 5 * .13) + x) > .72
    // A gust travels right to left, as does the slant of the rain. The two
    // periods leave intervals of calm; even dry air can turn a leaf.
    private fun groveWind(t: Double, rain: Double) =
        (.72 * sin(1.36 * t) + .28 * sin(2.13 * t + .6)) * (1 + .45 * rain) - .65 * rain

    private fun sway(v: Scene): Int {
        // Exact integer poses, not a time bucket. Two bits per displacement
        // (-2..1), for the exposed and trailing sprays of each bank.
        fun pose(t: Double) = floor(groveWind(t, v.rain) + 2.5).toInt().coerceIn(0, 3)
        fun bank(t: Double) = pose(t) or (pose(t - .26) shl 2)
        return bank(v.time) or (bank(v.time - 1.67) shl 4)
    }

    private fun background(v: Scene) {
        val t = v.time
        val old = previous
        val sameLight = old != null && v.hour == old.hour && v.rise == old.rise &&
            v.set == old.set && v.cloud == old.cloud && v.rain == old.rain && v.tone == old.tone
        val bits = switches(v)
        var same = sameLight && old?.season == v.season && sway(v) == lastSway && lights == bits
        val q = v.cloud
        // Wind goes with the rain. Never multiply elapsed time by a forecast
        // value: scrubbing after a long visit must not teleport a cloud.
        val parallax = 3 * sin(v.hour * PI / 12)
        val resized = old == null || old.cloud != q
        for (j in cloudX.indices) {
            if (resized) cloudScale[j] = cloudSize(j, q)
            val sc = cloudScale[j]
            if (sc < .04) continue
            val origin = when (j) {
                0 -> 15
                1 -> 211
                2 -> 83
                3 -> 163
                else -> (j * 127 + 30) % 420 - 90
            }
            val speed = when (j) {
                0, 1 -> .84
                2 -> .40
                3 -> .53
                else -> .28 + .19 * (j % 3)
            }
            // Both wrap positions are beyond even the widest detached wisp.
            val pos = origin + parallax * speed - t * speed + 1.8 * sin(t * .08 + j)
            val centre = r(pos - 400 * floor((pos + 80) / 400))
            val margin = r(51 * sc) + 12
            val offstage = centre + margin < 0 || centre - margin >= W
            val x = if (offstage) -80 else centre
            val lift = if (offstage || sc < .35) 0 else r(1.55 * sin(t * (.21 + j * .009) + j * 2.3))
            if (cloudX[j] != x || cloudLift[j] != lift) same = false
            cloudX[j] = x
            cloudLift[j] = lift
        }
        if (same) {
            skyline.copyInto(pixels)
            return
        }
        lights = bits
        previous = v
        if (!sameLight) hues = light(v)
        sun = sky(v, hues)
        clouds(v, hues, sun)
        city(v, hues, sun)
        grove(v, hues, false, daylight(v))
        foliage(v, hues)
        drape()
        resolveDisk(hues, sun)
        pixels.copyInto(skyline, endIndex = skyline.size)
    }

    // Astronomical day still belongs to the cast. Reflected light on surfaces
    // lasts past sunset, and comes from the sun's horizon, not the new moon.
    private fun daylight(v: Scene) = ease((min(v.hour - v.rise, v.set - v.hour) + .77) / 1.40)
    private fun solarX(v: Scene, s: Sun) = when {
        v.hour < v.rise -> 52
        v.hour > v.set -> 175
        else -> s.x
    }

    private fun starCount(v: Scene) =
        r(78 * (1 - v.cloud) * ease(max(v.rise - v.hour, v.hour - v.set) / 1.25))

    private fun switches(v: Scene): Int {
        val t = v.time
        var bits = 0
        for (j in 13 until starCount(v) step 13) {
            if (j == 52 || !twinkle(t, j)) continue // behind the forecast
            val i = j / 13
            bits = bits or (1 shl i)
            if (twinkle(t - .45, j) && twinkle(t + .45, j)) bits = bits or (64 shl i)
        }
        for (i in beacons.indices) if (beacon(t, beacons[i].first)) bits = bits or (4096 shl i)
        // A room lights up before its neighbour goes dark. Different routines
        // on either bank of the skyline; no frame-to-frame random windows.
        if (min(v.hour - v.rise, v.set - v.hour) < .6) {
            val west = t % 27
            val east = t % 39
            if (west < 4 || west >= 14) bits = bits or 0x8000
            if (west >= 2 && west < 16) bits = bits or 0x10000
            if (east >= 6 && east < 13 || east >= 25 && east < 32) bits = bits or 0x20000
            if (east >= 10 && east < 27) bits = bits or 0x40000
        }
        return bits
    }

    private val cloudLift = IntArray(10)
    private val cloudScale = DoubleArray(10)

    // Temporary stencil indices, never ARGB colours. Opaque clouds, roofs and
    // foliage overwrite them. Resolve before caching or sampling the lake so
    // even a narrow gap between towers contributes exactly its visible area.
    private val diskCream = 1
    private val diskGold = 2
    private var diskArea = 0

    private fun resolveDisk(p: Palette, s: Sun) {
        if (diskArea == 0) return
        val cream = mix(p.cream, p.haze, 1 - s.beam)
        val gold = mix(p.gold, p.haze, 1 - s.beam)
        var visible = 0
        for (y in s.y - s.r..min(153, s.y + s.r)) {
            val centre = y * W + s.x
            for (i in centre - s.r..centre + s.r) {
                when (pixels[i]) {
                    diskCream -> pixels[i] = cream
                    diskGold -> pixels[i] = gold
                    else -> continue
                }
                visible++
            }
        }
        val beam = s.beam * (visible.toDouble() / diskArea) * ease((144 - s.y) / 24.0)
        if (beam != s.beam) sun = s.copy(beam = beam)
    }

    private fun sky(v: Scene, p: Palette): Sun {
        val h = v.hour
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
        // Keep the original arch; meet its value and slope at .18 without
        // the vertical tangent at either horizon during a slow scrub.
        val arc = max(0.0, sin(PI * show))
        val u = arc / .18
        val height = if (u >= 1) arc.pow(.46) else .18.pow(.46) * u * (1.54 - .54 * u)
        val y = r(157 - 86 * height)
        val radius = if (night) 10 else 17
        val luminous = 1 - ease((v.cloud - .54) / .43)
        diskArea = 0
        if (night) {
            val stars = starCount(v)
            for (j in 0 until stars) {
                val a = f(W * dice(j, 22))
                val b = f(105 * dice(j, 65))
                if (b < 63 && (a < 100 || a > 152)) continue
                if ((a - x) * (a - x) + (b - y) * (b - y) <= (radius + 1) * (radius + 1)) continue
                val index = j / 13
                val bright = j % 13 == 0 && lights and (1 shl index) != 0
                if (bright && lights and (64 shl index) != 0) {
                    rect(a - 1, b, 3, 1, p.mid)
                    rect(a, b - 1, 1, 3, p.mid)
                }
                dot(a, b, if (bright) p.cream else if (j % 5 == 0) p.light else p.mid)
            }
        }
        if (luminous <= 0) return Sun(x, y, night, radius, 0.0)
        val halo = mix(p.haze, if (night) p.mid else p.rim, .60)
        val inner = if (night) mix(p.haze, p.light, .26) else mix(p.light, p.cream, .28)
        val glow = luminous * ease((151 - y) / 25.0) * (if (night) .58 else .79)
        val outer = radius + 17
        for (j in -outer..outer) {
            val row = y + j
            val strength = glow * ease((row - 51) / 13.0)
            for (i in -outer..outer) {
                val d = i * i + j * j
                if (d > radius * radius) {
                    if (strength > 0 && d < outer * outer && row < 144) {
                        val falloff = (outer - sqrt(d.toDouble())) / 17
                        if (cut(i, j, falloff * strength)) dot(x + i, row, if (falloff > .82) inner else halo)
                    }
                    continue
                }
                if (night && (i - 5) * (i - 5) + (j + 4) * (j + 4) < radius * radius * .84) continue
                diskArea++
                if (row >= 154) continue
                pixels[row * W + x + i] =
                    if (cut(i, j, (j.toDouble() / radius - .25) * .95)) diskGold else diskCream
            }
        }
        return Sun(x, y, night, radius, luminous)
    }

    private fun cloudSize(j: Int, q: Double): Double {
        var sc = (.73 + j % 3 * .19) * (.85 + q * .55)
        if (j < 4) sc *= ease((q + .025 - (if (j == 1 || j == 3) .035 else 0.0)) / .24)
        else sc *= .65 * ease((q - .22 - (j - 4) * .055) / .38)
        if (j == 3) sc *= .52 + .48 * ease((q - .45) / .42)
        if (j == 2) sc *= .54 * ease((q - .16) / .19)
        return sc
    }

    // Sample the old lobe envelopes at half-pixel spacing once. Read them
    // backwards from each output column, never stretching a Bayer cell or
    // overpainting its neighbour when coverage passes through unit scale.
    private val crowns = run {
        val lobes = arrayOf(
            intArrayOf(-34, 3, 7), intArrayOf(-26, 4, 7), intArrayOf(-18, 7, 7),
            intArrayOf(-11, 6, 8), intArrayOf(-4, 11, 8), intArrayOf(4, 16, 11),
            intArrayOf(14, 8, 7), intArrayOf(21, 5, 7), intArrayOf(29, 3, 8),
            intArrayOf(38, 1, 3),
        )
        Array(10) { j ->
            DoubleArray(169) { sample ->
                val a = sample * .5 - 42
                var height = 0.0
                for (lobe in lobes) {
                    val dx = (a - lobe[0]) / lobe[2]
                    if (abs(dx) > 1) continue
                    val l = lobe[1] * (.62 + dice(j, lobe[0]) * .7)
                    height = max(height, l * (.30 + .70 * sqrt(1 - dx * dx)))
                }
                height * (if (j == 1) 1.09 else 1.0)
            }
        }
    }

    // The distant cloud deck belongs to the horizon. Its edge must continue
    // on BOTH sides of the sun; a cut in the disc alone floats in clear air.
    private val stratusRim = IntArray(W) { x ->
        r(2.2 * sin(x * .104) + 1.5 * cos(x * .19) + .8 * sin(x * .41) +
            13 * ease((abs(x - 114) - 18) / 52.0))
    }

    private fun stratus(q: Double, p: Palette) {
        val level = 147 - r(96 * ease((q - .74) / .23))
        val shade = mix(p.sky, p.haze, .28)
        val lip = mix(p.sky, p.haze, .60)
        val lowLip = mix(p.haze, p.rim, .18)
        for (x in 0 until W) {
            val top = max(53, level + stratusRim[x])
            for (y in top until 143) {
                pixels[y * W + x] = when {
                    y == top -> if (y < 101) lip else lowLip
                    y >= 101 -> if (cut(x, y, (y - 101) / 42.0)) p.rim else p.haze
                    cut(x, y, (y - 57) / 44.0) -> p.haze
                    else -> shade
                }
            }
        }
    }

    private fun clouds(v: Scene, p: Palette, s: Sun) {
        val q = v.cloud
        if (q > .74) stratus(q, p)
        val day = daylight(v)
        val sunX = solarX(v, s)
        val low = day * (1 - ease(min(v.hour - v.rise, v.set - v.hour) / 2.5))
        val dark = mix(p.sky, p.shade, .28 + q * .38)
        val body = mix(p.sky, p.haze, day)
        val lit = mix(mix(p.sky, p.haze, .30), mix(p.cream, p.haze, q * .42), day)
        val bounce = low * (1 - .70 * q)
        val under = mix(body, p.rim, bounce)
        val underShade = mix(dark, p.rim, bounce)
        for (j in cloudX.indices) {
            val sc = cloudScale[j]
            if (sc < .04) continue
            val u = cloudX[j]
            val b = when (j) {
                0 -> 90
                1 -> 89
                2 -> 92
                3 -> 104
                else -> r(112 - (j * 37 % 32) + (1 - q) * 13)
            }
            val reach = f(41 * sc)
            val toward = ((sunX - u) / 70.0).coerceIn(-1.0, 1.0)
            for (dx in max(-reach, -u)..min(reach, W - 1 - u)) {
                val a = dx / sc
                val sample = 84 + a * 2
                val k = f(sample)
                val profile = crowns[j]
                val height = profile[k] + (profile[k + 1] - profile[k]) * (sample - k)
                // Only the billowing crown rises. Its base and the texture on
                // the flanks stay locked to this air mass as it travels.
                val lift = cloudLift[j] * clamp(1 - abs(a - 4) / 13) * min(sc, 1.0)
                val hh = min(b - 70, r(height * sc + lift))
                if (hh <= 0) continue
                val bot = b - f(dice(f(dx / 6.0), j) * 2)
                val scallop = r(1.3 * sin(dx * .21) + 1.6 * cos(dx * .32))
                val face = toward * (a - 4) / 38
                val light = .86 + day * (.32 + face * .32) - q * .53
                for (n in 0 until hh) {
                    val edge = hh - n
                    val ink = when {
                        edge == 1 || cut(dx, n, light - edge * .112) -> lit
                        cut(dx, n, .61 - (n - scallop) * .112) ->
                            if (n == 0 && face > -.4) underShade else dark
                        n == 0 && face > -.4 -> under
                        else -> body
                    }
                    pixels[(bot - n) * W + u + dx] = ink
                }
            }
            for (i in 0 until 2) {
                val width = r((2 + f(dice(j, i) * 11)) * ease((sc - .12) / .68))
                if (width == 0) continue
                val x = r(u + (dice(i, j + 63) - .5) * 102 * sc)
                val y = b + r(dice(i, j + 332) * 5 * min(sc, 1.0))
                rect(x, y, width, 1, if (i == 1) body else dark)
            }
        }
    }

    private val skylineBlocks = arrayOf(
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
    )
    private val streetLamps = intArrayOf(32, 66, 103, 121, 165, 187, 214)

    // Ibirapuera: retain the original roof lines. Dots describe light on a plane,
    // not a screen-space filter. A window is a solid interruption in that plane.
    private fun city(v: Scene, p: Palette, s: Sun) {
        val altitude = min(v.set - v.hour, v.hour - v.rise)
        val lights = ease((1.12 - altitude) / 1.72)
        val day = daylight(v)
        val sunX = solarX(v, s)
        val rim = mix(p.back, mix(p.light, p.cream, .58 * (1 - v.cloud * .65)), day)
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
            val facing = ease(.5 + (sunX - x - w * .5) * (if (right) .014 else -.014))
            val edge = mix(sunFace, rim, 1 - day * (1 - facing) * .75)
            val exposed = 2 + 4 * ease(altitude / 1.5) + day * (facing - 1) * 3
            rect(x + 2, y - 2, w - 5, 2, wall)
            rect(x + 3, y - 3, 2, 1, sunFace)
            for (j in 0 until 144 - y) for (i in 0 until w) {
                val k = if (right) w - 1 - i else i
                val c =
                    when {
                        k == 0 && n != 1 && j < 15 && !cut(i, j, (j - exposed) * .11) -> edge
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
                    val room = when {
                        a == 117 && i == 53 -> 0x8000
                        a == 117 && i == 56 -> 0x10000
                        a == 108 && i == 186 -> 0x20000
                        a == 108 && i == 189 -> 0x40000
                        else -> 0
                    }
                    val occupied = if (room != 0 && lights > .55) this.lights and room != 0
                        else z < .48 * lights + .009
                    if (occupied)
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
        for (z in skylineBlocks) block(z[0], z[1], z[2], z[3])
        val standby = mix(p.tower, p.red, .24)
        for (index in beacons.indices) {
            val (x, y) = beacons[index]
            line(x - 3, y + 29, x, y + 6, p.tower)
            line(x + 3, y + 29, x, y + 6, p.tower)
            rect(x, y, 1, 23, p.tower)
            for (i in 4 until 22 step 4) rect(x - f(i / 8.0), y + i, 2 * f(i / 8.0) + 1, 1, p.tower)
            rect(x - 1, y + 10, 3, 2, p.shade)
            dot(x, y, if (this.lights and (4096 shl index) != 0) p.red else standby)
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
                    else if (dice(x / 3, n) < .17 && lights > .38 + .50 * dice(n + 17, x / 3))
                        p.gold else side,
                )
            }
        }
        val westSun = day * ease((sunX - 126) / 49.0)
        val front = mix(mix(p.far, rim, day), p.far, westSun * .65)
        val facet = mix(p.tower, rim, westSun * .78)
        for (y in 98 until 142) {
            val w = f((y - 98) / 17.0) + 1
            rect(175 - w, y, w + 1, 1, front)
            rect(176, y, w, 1, facet)
            for (i in 0..w) if (cut(i, y - 98, (y - 109) * .032)) dot(175 - i, y, stone)
        }
        dot(175, 97, mix(p.light, p.cream, day))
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
        val stucco = mix(p.far, mix(p.cream, p.light, v.cloud * .38), day)
        val roof = mix(p.light, p.cream, day)
        for (x in 0 until 39) {
            val y = r(145 - x * .43)
            for (j in y..146) {
                val c =
                    when {
                        x >= 36 -> p.tower
                        j == y -> roof
                        cut(x, j - 128, (j - 137) * .085) -> p.back
                        else -> stucco
                    }
                dot(127 + x, j, c)
            }
            if (x % 3 == 0) dot(127 + x, 145, if (lights > .58 + .22 * dice(x, 97)) p.gold else p.mid)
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
        val pool = mix(p.back, p.gold, .28)
        for (x in streetLamps) {
            rect(x, 141, 1, 8, p.ink)
            rect(x - 1, 140, 3, 2, p.ink)
            if (lights > .21 + .34 * dice(x, 52)) {
                rect(x - 1, 141, 3, 1, p.gold)
                dot(x, 141, p.cream)
                rect(x - 2, 148, 5, 1, p.back)
                rect(x - 1, 148, 3, 1, pool)
            }
        }
    }

    // Geometry is independent of season and wind. Stamp the whole spray,
    // including its local dither, rather than sliding dots over a static tree.
    private inner class LeafSpray(private val w: Int, private val h: Int, j: Int) {
        private val width = 2 * w + 1
        private val height = 2 * h + 6
        private val tones = ByteArray(width * height)

        init {
            for (i in -w..w) {
                val dx = i.toDouble() / w
                val cap = sqrt(1 - dx * dx)
                val a = r(h * cap + 1.7 * dice(f(i / 2.0), j) + sin((i + j).toDouble()))
                val b = r(h * cap * .7 + 2 * dice(i, j))
                val z = r(a * .53 + sin(i * .54 + j) * 2 + dice(i, j) * 2)
                val rim = (h + 5 - a) * width + i + w
                val lit = .87 + sin(i * .8 + j) * .16
                for (k in 0 until max(1, a + b)) {
                    val glint = k < z + 3 && cut(i, k, lit - k * .14)
                    tones[rim + k * width] = when {
                        glint && k < z -> 3
                        glint || k < z || k == 0 -> 2
                        else -> 1
                    }
                }
                // Keep the fine tips connected to their parent leaf.
                val tip = dice(j, i)
                if (tip > .78) tones[rim - width] = 2
                if (tip > .90) tones[rim - 2 * width] = 3
            }
        }

        fun stamp(x: Int, y: Int, deep: Int, body: Int, light: Int) {
            val left = x - w
            val top = y - h - 5
            val start = max(0, -left)
            val end = min(width, W - left)
            for (row in max(0, -top) until min(height, 154 - top)) {
                val offset = (top + row) * W + left
                for (i in start until end) {
                    pixels[offset + i] = when (tones[row * width + i].toInt()) {
                        1 -> deep
                        2 -> body
                        3 -> light
                        else -> continue
                    }
                }
            }
        }
    }

    private val farSprays = Array(13) { LeafSpray(9, 7, it) }
    private val crownSprays = Array(19) {
        LeafSpray(r(8 + dice(it, 5) * 9), 6 + r(dice(it, 88) * 6), it + 42)
    }
    private val lowSprays = arrayOf(LeafSpray(12, 13, 31), LeafSpray(11, 10, 32), LeafSpray(8, 8, 33))
    private val hedgeSprays = Array(8) { LeafSpray(8, 9, it) }

    private fun grove(v: Scene, p: Palette, near: Boolean, day: Double) {
        val wind = sway(v)
        for (d in -1..1 step 2) {
            val bank = if (d == 1) wind else wind ushr 4
            val gust = (bank and 3) - 2
            val follow = ((bank ushr 2) and 3) - 2
            fun X(i: Int) = if (d == 1) 239 - i else i
            if (!near) {
                for (i in farSprays.indices) {
                    val x = r(i * 3.5)
                    val y = r(115 + x * .63 + sin(i * 2.0) * 4)
                    farSprays[i].stamp(X(x) + follow / 2, y, p.ink, p.leaf, p.mid)
                    rect(X(x), y + 5, 1, 146 - y, p.ink)
                }
                continue
            }
            val spring = v.season == 4
            val flower = d < 0 && (spring || v.season == 3)
            val leaf =
                if (flower)
                    mix(p.mid, rgb(if (spring) "b576be" else "ffb440"), .32 + .34 * day)
                else mix(p.leaf, p.mid, if (v.season == 2) .54 else .18)
            val highlight =
                if (flower)
                    mix(p.light, rgb(if (spring) "fda2cc" else "ffd464"), .16 + .57 * day)
                else if (v.season == 2) mix(p.mid, p.gold, .13 + .30 * day)
                else mix(p.mid, p.light, .32)
            val base = if (d == 1) 108 else 83
            line(X(2), min(149, base + 49), X(11), base + 24, p.ink, 5)
            for (i in 0 until 6) {
                val a = r(i * 3.7 + 3)
                val b = base + r(7 * sin(i * 3.7) + i * .6)
                line(X(12), base + 25, X(a), b, p.ink, 2)
                line(X(1), base + 41, X(a), b + 8, p.ink, 2)
            }
            for (i in crownSprays.indices) {
                val x = r(dice(i, d + 70) * (if (d == 1) 29 else 34))
                val y = base + r(dice(i, d + 93) * 27) + r(x * .23) - 9
                // Exposed tips take the full gust. The sheltered rim follows
                // by at most one pixel; the interior holds to the branches.
                val bend = when {
                    y <= base + 3 -> if ((x < 18) == (d == 1)) gust else follow
                    x >= 25 -> (if (y <= base + 11) gust else follow).coerceIn(-1, 1)
                    else -> 0
                }
                crownSprays[i].stamp(
                    X(x) + bend,
                    y,
                    p.ink,
                    if (i % 3 != 0) p.shade else leaf,
                    if (i % 3 != 0) leaf else highlight,
                )
            }
            // Lower boughs bridge the gap between canopy and scrub. Tall
            // hats emerge with their owners rather than drifting in isolation.
            if (d < 0) {
                lowSprays[0].stamp(X(8), 122, p.ink, p.shade, leaf)
                lowSprays[1].stamp(X(19) + follow / 2, 127, p.ink, p.leaf, leaf)
                lowSprays[2].stamp(X(28) + gust.coerceIn(-1, 1), 132, p.ink, p.shade, leaf)
            }
            for (j in hedgeSprays.indices) {
                val x = r(j * 4.6)
                val y = r(137 + x * .36 + 4 * sin(j.toDouble()))
                val bend = if (j == 4 || j == 6) follow.coerceIn(-1, 1) else 0
                hedgeSprays[j].stamp(X(x) + bend, y, p.ink, p.leaf, leaf)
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

    // Water strokes never spill onto the path or sample the unpainted rows below the reeds.
    private fun lakeStroke(x: Int, y: Int, width: Int, ink: Int) {
        if (y !in 154..228) return
        val end = min(x + width, W)
        val row = y * W
        for (i in max(x, 0) until end) pixels[row + i] = ink
    }

    private fun water(v: Scene, p: Palette, s: Sun) {
        val t = v.time
        val rain = clamp(v.rain)
        val base = mix(p.water, p.depth, .36)
        // The two disks change sides at the horizon. Their beams go dark behind
        // the skyline; the diffuse light must not jump across the lake either.
        val day = daylight(v)
        val diffuseX = 120 + (s.x - 120) * ease((144 - s.y) / 24.0)
        val surf = mix(p.far, mix(base, mix(p.haze, p.light, .55), .78), day)
        val silk = mix(mix(p.back, p.foam, .35), mix(p.light, p.cream, .32), day)
        val warm = mix(mix(p.light, p.cream, .40), mix(p.gold, p.cream, .62), day)
        val beam = s.beam * (1 - rain * .72)

        // Pin the waterline. A long swell travels towards us, short wind waves ride it.
        // The bed and its dither stay put. Displace the mirror, not the entire scanline.
        pixels.copyInto(pixels, 154 * W, 153 * W, 154 * W)
        for (j in 1..74) {
            val y = j + 154
            val roll = sin(j * .55 - t * 1.8)
            val chop = sin(j * 1.37 - t * 2.32)
            val reach = min(1.0, j / 9.0)
            val swell = reach * (roll * (.8 + j * .026) + chop * (.42 + rain * .62))
            val offset = swell.roundToInt()
            val bankWidth = 35 - j * .53 + 4 * sin(j * .8)
            val bankDepth = .2 + .18 * sin(j * .4)
            val shimmer = beam * (1 - j * .005) * min(1.0, j * .4)
            val ribbon = (2 + j * .18) * (.80 + day * .20)
            val axis = s.x + offset + (roll * ribbon * .23).roundToInt()
            val halo = ribbon * 1.8 + 4
            val patch = 7 + j / 14
            var left = -(j * 3 % patch)
            var cursor = y * W
            while (left < W) {
                // One facet, one sample phase: neighbouring reflections turn at different times.
                val wave = dice(left, j)
                val mirror = j < 2 || j < 38 && wave < .79 - j * .02
                val tilt = (wave - .5) * reach
                val dx = if (mirror) (swell + tilt * (1 + chop * (.65 + rain))).roundToInt() else 0
                val row = if (mirror)
                    153 - (j * .89 + reach * roll * .55 + tilt * (1.6 + .8 * chop)).roundToInt()
                else 0
                val end = min(left + patch, W)
                for (x in max(0, left) until end) {
                    val edge = shiftA[x + 16 + j * 6] + shiftB[x + 270 - j * 3] + wave * 4
                    val centre = 1 - abs(x - diffuseX) / 140.0
                    val ink = when {
                        mirror && !cut(x, y, (j - 8) * .023) ->
                            pixels[row * W + (x - dx).coerceIn(0, W - 1)]
                        min(x, W - 1 - x) < bankWidth -> if (cut(x, y, bankDepth)) p.depth else p.shade
                        j < 26 -> if (cut(x, y, (j + edge - 8) * .033 + centre * .28)) surf else base
                        j > 45 + edge -> if (cut(x, y, (j - edge - 45) * .048 + wave * .28)) p.depth else base
                        cut(x, y, (j - edge - 20) * .046 + wave * .23 - centre * .19) -> base
                        else -> surf
                    }
                    val dist = abs(x - axis)
                    pixels[cursor++] = if (dist < halo &&
                        cut(x - axis, y, (1 - dist / halo) * .46 * shimmer)) silk else ink
                }
                left += patch
            }
            if (j < 3) continue
            for (i in 0..10) {
                if (dice(j, i) >= .52) continue
                val x = (dice(i + 19, j) * 268).toInt() - 14 + offset
                val width = (2 + dice(i, j + 76) * (2 + j * .14) + roll).toInt()
                val ink = when {
                    x < 22 || x > 215 -> p.shade
                    i % 4 == 0 -> silk
                    i % 3 == 0 -> p.depth
                    else -> base
                }
                lakeStroke(x, y, width, ink)
            }
            if (shimmer <= .03) continue
            // Broken path of light: warm facets and smaller sharp glints pinch to a pixel.
            val span = ribbon * (.8 + dice(j, 54) * .93)
            for (i in 0..1) {
                val crest = .5 + .5 * sin(j * 1.27 - t * (2.1 + i * .42) + i * 4 + dice(j, 31))
                val width = (span * crest * shimmer * (if (i == 0) 1.12 else .59)).roundToInt()
                if (width == 0) continue
                val x = axis + ((dice(j, i) - .5) * span * 1.65).roundToInt()
                lakeStroke(x - width / 2, y, width, if (i == 0) warm else p.cream)
            }
        }
    }

    private fun lakeRain(v: Scene, p: Palette) {
        if (v.rain <= 0.0) return
        val tail = mix(p.foam, p.far, .36)
        val count = ceil(clamp(v.rain) * 103).toInt()
        for (i in 0 until count) {
            // Terminal speed, three perspective planes. The whole cycle is indexed by
            // scene seconds, so even a skipped contact frame leaves the right ring.
            val plane = (i + 1) % 3
            val top = 158 + 19 * plane
            val speed = 102.0 + 25 * plane
            val flight = (top + 18 - 54) / speed
            val life = .28 + plane * .055
            val period = flight + life
            val clock = v.time + dice(i, 91) * period
            val cycle = floor(clock / period).toInt()
            val age = clock - cycle * period - flight
            val x = (dice(i + 47, cycle + 278) * 270).toInt() - 30
            val y = top + (dice(i, cycle + 20) * 19).toInt()
            if (age < 0) {
                // Sample backwards from the impact; the streak follows the very same slope.
                val distance = -age * speed
                val head = y - ceil(distance).toInt()
                for (k in 0..2 + plane) {
                    val yy = head - k
                    if (yy < 54) break
                    val xx = x + ((distance + k) * .2).roundToInt()
                    if (xx !in 0 until W) continue
                    val at = yy * W + xx
                    if (yy < 154 && leaves[at] != 0) continue
                    pixels[at] = when {
                        k >= 2 -> tail
                        plane == 0 || k == 1 -> p.foam
                        else -> p.light
                    }
                }
            } else if (x in 0 until W) {
                val u = age / life
                if (u < .16) {
                    lakeStroke(x - 1, y, 3, p.depth)
                    lakeStroke(x, y, 1, p.light)
                    continue
                }
                val radius = max(1, (u * (3 + plane)).roundToInt())
                val ink = if (plane > 0 && u < .58) p.light else p.foam
                lakeStroke(x - radius, y, 1, ink)
                lakeStroke(x + radius, y, 1, ink)
                if (radius > 1 && u < .77) {
                    lakeStroke(x - radius + 1, y - 1, 2 * radius - 1, p.depth)
                    lakeStroke(x - radius + 1, y + 1, 2 * radius - 1, p.foam)
                }
            }
        }
    }

    private fun lakeTouches(t: Double, p: Palette, day: Double) {
        for (i in ripples.indices) {
            val hit = ripples[i]
            val age = t - hit.t
            if (age !in 0.0..1.85) continue
            val x = hit.x.roundToInt().coerceAtMost(W - 1)
            val y = hit.y.roundToInt().coerceAtMost(221)
            val depth = (y - 154) / 67.0
            val scale = .78 + depth * .48
            // The two weaker echoes trail the first wave. Open the back and front
            // arcs as they lose energy; sample each column only once per side.
            for (j in 0..2) {
                val a = age - j * .22
                if (a !in 0.0..1.4) continue
                val u = a / 1.4
                val radius = 1 + ((20.5 - 2.2 * a) * a * scale).roundToInt()
                val gap = (radius * (u * u + j * .12)).roundToInt()
                val crest = if (j == 0) p.light else if (j == 1) p.foam else p.water
                val trough = if (j > 0) p.water else mix(p.water, p.depth, day)
                for (dx in gap..radius) {
                    val dy = (sqrt((radius * radius - dx * dx).toDouble()) * (.18 + .12 * depth)).roundToInt()
                    for (side in -1..1 step 2) {
                        if (dx == 0 && side < 0) continue
                        val col = x + side * dx
                        if (col !in 0 until W) continue
                        if (dy > 0 && y - dy >= 154) pixels[(y - dy) * W + col] = trough
                        if (y + dy > 228) continue
                        val at = (y + dy) * W + col
                        // Carry a sliver of the actual reflection outwards with the front lip.
                        if (j == 0 && dy > 0 && y + dy < 228) pixels[at + W] = pixels[at]
                        pixels[at] = crest
                    }
                }
            }
            // Rebound: a single bead rises above the pit and falls back in 0.30 s.
            if (age < .30) {
                val rise = ((60 + 30 * depth) * age * (.30 - age)).roundToInt()
                lakeStroke(x - 1, y, 3, p.depth)
                lakeStroke(x, y - rise, 1, p.light)
            }
        }
    }

    private val reedRoot = IntArray(W) { x ->
        r(223 - 21 * exp(-min(x, 239 - x) / 25.0) + sin(x * .08) * 2 + dice(x, 912) * 2)
    }
    private val reedLength = IntArray(W) { x ->
        val a = min(x, 239 - x)
        if (a > 63 && dice(x) < .76) 0 else r((.2 + dice(x, 33)) * (2 + 19 * exp(-a / 36.0)))
    }
    private val reedRest = DoubleArray(W) { (dice(it, 81) - .5) * .70 }

    private fun reedPixel(x: Int, y: Int, color: Int) {
        if (x !in 0 until W) return
        val i = y * W + x
        leaves[i] = color
        pixels[i] = color
    }

    private fun reedBlade(x: Int, y: Int, h: Int, rest: Double, pull: Double, ink: Int, ear: Int) {
        // Integrate unit segments. The root stays planted, the free end
        // yields most, and the seed head continues along the last tangent.
        var u = x + .5
        var v = y + .5
        val n = if (ear == 0) h else h + 4
        for (i in 1..n) {
            val dx = (rest + pull * min(i, h) / h).coerceIn(-.94, .94)
            u += dx
            v -= sqrt(1 - dx * dx)
            val xx = floor(u).toInt()
            val yy = v.toInt()
            reedPixel(xx, yy, ink)
            if (ear != 0 && i >= h) reedPixel(xx - 1, yy, if (i == n) ear else ink)
        }
    }

    private fun reeds(v: Scene, p: Palette) {
        // The lower mask is refreshed even on a skyline hit. One write path
        // for art and coverage, so crossed stems and gaps match exactly.
        leaves.fill(0, W * 154)
        for (x in 0 until W) {
            val y = reedRoot[x]
            for (j in y until H) reedPixel(x, j, p.ink)
        }
        for (x in 0 until W) {
            val h = reedLength[x]
            if (h == 0) continue
            val a = min(x, 239 - x)
            val y = reedRoot[x]
            val t = v.time - (239 - x) * .00835
            val pull = .26 * groveWind(t, v.rain) + .04 * sin(t * 3.7 + x * .21)
            val ear = if (a < 41 && x % 5 == 1) p.mid else 0
            reedBlade(x, y, h, reedRest[x], pull, p.ink, ear)
            if (a < 56 && x % 3 == 0)
                reedBlade(x, y, (h * 3 + 2) / 5, -reedRest[x], pull * .8, p.shade, 0)
        }
    }

    fun paint(pixels: IntArray, v: Scene, cast: Actors?): Palette {
        require(pixels.size >= W * H)
        this.pixels = pixels
        background(v)
        val p = hues
        val s = sun
        water(v, p, s)
        lakeRain(v, p)
        if (ripples.isNotEmpty()) lakeTouches(v.time, p, daylight(v))
        if (cast != null) {
            if (cast is Cast) cast.program?.scenery = this
            cast.draw(pixels, v, p, s.night)
            drape()
        }
        // Surface effects stay behind the actors; reeds mask their near edge.
        reeds(v, p)
        return p
    }

    fun touch(x: Double, y: Double, t: Double) {
        if (x >= 0 && x < W && y >= 154 && y < 222 && t.isFinite()) {
            // Retain at most seven inputs. Paint never mutates history on a late frame.
            if (ripples.size >= 7) ripples.removeAt(0)
            ripples.add(Ripple(x, y, t))
        }
    }
}