package com.tchellosimis.entretempo

import kotlin.math.*

/** One visible cause, two autonomous paths and an intervention for each path. */
data class Tale(
    val title: String,
    val lead: String,
    val plot: String,
    val branches: List<String>,
    val habitat: String = "any",
    val secret: Boolean = false,
    val seconds: Double = 13.0,
)

interface Book {
    val tales: List<Tale>

    fun play(f: Stage, index: Int)
}

/** Reusable, integer raster. No Android canvas, frame bitmap, or time source in a story. */
class Stage {
    var t = 0.0
        private set

    var sec = 0.0
        private set

    var variant = 0
        private set

    val invited
        get() = variant >= 2 && t >= .45

    var night = false
        private set

    lateinit var v: Scene
        private set

    lateinit var p: Palette
        private set

    var duckX = 0.0
        private set

    var duckY = 0.0
        private set

    var targetX = Double.NaN
        private set

    var targetY = Double.NaN
        private set

    private var flip = false
    private lateinit var image: IntArray
    // Only the interactive stage needs a coverage mask. Keep the mask of the
    // actually presented guest, not the ambient pixels or a companion's bounds.
    internal var coverage: java.util.BitSet? = null
    internal fun coveredAtFocus(lake: Lake?): Boolean {
        val mask = coverage ?: return false
        if (!targetX.isFinite() || !targetY.isFinite()) return false
        val x = r(targetX)
        val y = r(targetY)
        var n = 0
        for (j in max(70,y-7)..min(221,y+7)) for (i in max(0,x-7)..min(239,x+7))
            if (mask[j*240+i] && lake?.behindLeaves(i.toDouble(),j.toDouble()) != true && ++n>=4) return true
        return false
    }
    private val colors = IntArray(128)
    private val cache = HashMap<String, Sprite>()

    private class Sprite(rows: String) {
        val lines = rows.split('/')
        val center = lines.maxOf { it.length } / 2
    }

    companion object {
        const val KEYS = "iscwlbntgmyorafhjkvp"
        private val dyes =
            intArrayOf(
                0x142338,
                0x4d657c,
                0x99b9c7,
                0xfff6df,
                0x98e1ef,
                0x4e92ca,
                0x243f65,
                0x35afa5,
                0x95c85b,
                0x386557,
                0xffcc55,
                0xf58d41,
                0xe85543,
                0x953c42,
                0xffe5a0,
                0xd99d69,
                0xa36344,
                0x583e38,
                0xc6adf0,
                0x83569b,
            )

        private fun mix(a: Int, b: Int, w: Int): Int {
            val q = 256 - w
            return -0x1000000 or
                ((((a and 0xff00ff) * q + (b and 0xff00ff) * w) ushr 8) and 0xff00ff) or
                ((((a and 0xff00) * q + (b and 0xff00) * w) ushr 8) and 0xff00)
        }
    }

    fun begin(
        pixels: IntArray,
        scene: Scene,
        palette: Palette,
        dark: Boolean,
        elapsed: Double,
        duration: Double,
        path: Int,
        mirrored: Boolean = false,
        dx: Double = 120.0,
        dy: Double = 187.0,
    ): Stage {
        image = pixels
        coverage?.clear()
        v = scene
        p = palette
        night = dark
        variant = path
        flip = mirrored
        sec = elapsed
        t = (elapsed / duration).coerceIn(0.0, 1.0)
        duckX = if (flip) 239.0 - dx else dx
        duckY = dy
        targetX = Double.NaN
        targetY = Double.NaN
        val ambient = if (dark) p.shade else p.haze
        val weight = if (dark) 66 else 16 + (scene.rain * 22).toInt()
        for (i in KEYS.indices) colors[KEYS[i].code] = mix(dyes[i], ambient, weight)
        colors['i'.code] = mix(0x101c30, p.ink, 70)
        colors['w'.code] = mix(colors['w'.code], p.cream, 56)
        colors['y'.code] = mix(colors['y'.code], p.gold, 64)
        colors['r'.code] = mix(colors['r'.code], p.red, 40)
        return this
    }

    fun phase(a: Double, b: Double): Double {
        val u = linear(a, b)
        return u * u * (3 - 2 * u)
    }

    fun linear(a: Double, b: Double) = ((t - a) / (b - a)).coerceIn(0.0, 1.0)

    fun move(x: Double, y: Double, a: Double, b: Double) = x + (y - x) * phase(a, b)

    fun arc(a: Double, b: Double) = if (t <= a || t >= b) 0.0 else sin(PI * linear(a, b))

    private fun r(x: Number) = floor(x.toDouble() + .5).toInt()

    private fun put(x: Int, y: Int, color: Int) {
        if (image.isNotEmpty() && x in 0..239 && y in 70..233 && color != 0) {
            val slot = y * 240 + if (flip) 239 - x else x
            image[slot] = color
            coverage?.set(slot)
        }
    }

    fun dot(x: Number, y: Number, c: Char) = put(r(x), r(y), colors[c.code])

    fun rect(x: Number, y: Number, w: Int, h: Int, c: Char) {
        val left = r(x)
        val top = r(y)
        val k = colors[c.code]
        for (j in max(70, top) until min(234, top + h)) for (i in
            max(0, left) until min(240, left + w)) put(i, j, k)
    }

    fun line(x: Number, y: Number, xx: Number, yy: Number, c: Char) {
        var a = r(x)
        var b = r(y)
        val u = r(xx)
        val v = r(yy)
        val k = colors[c.code]
        val dx = abs(u - a)
        val dy = -abs(v - b)
        val sx = if (a < u) 1 else -1
        val sy = if (b < v) 1 else -1
        var error = dx + dy
        while (true) {
            put(a, b, k)
            if (a == u && b == v) break
            val twice = 2 * error
            if (twice >= dy) {
                error += dy
                a += sx
            }
            if (twice <= dx) {
                error += dx
                b += sy
            }
        }
    }

    fun sprite(x: Number, y: Number, rows: String, dir: Int = 1, clip: Int = 233) {
        val s = cache.getOrPut(rows) { Sprite(rows) }
        val cx = r(x)
        val top = r(y) - s.lines.size + 1
        for (j in s.lines.indices) {
            val yy = top + j
            if (yy > clip) break
            if (yy < 70) continue
            val l = s.lines[j]
            for (i in l.indices) {
                val c = l[i]
                if (c != '.') put(cx + (i - s.center) * dir, yy, colors[c.code])
            }
        }
    }

    fun focus(x: Number, y: Number) {
        targetX = if (flip) 239.0 - x.toDouble() else x.toDouble()
        targetY = y.toDouble()
    }

    fun shadow(x: Number, y: Number, w: Int) {
        val a = r(x) - w / 2
        val b = r(y)
        for (i in 0 until w) if (i in 2 until w - 2 || i % 2 == 0) put(a + i, b, p.shade)
    }

    fun reflect(x: Number, y: Number, w: Int) {
        val a = r(x)
        val b = r(y)
        val pulse = sec * 4 + a * .08
        for (j in 0..3) {
            val d = (w * (.39 - j * .065)).roundToInt()
            val xx = a + r(sin(pulse + j * 1.8) * 2)
            for (i in -d..d) if ((i + j) and 3 != 1)
                put(xx + i, b + 1 + 2 * j, if (j == 1) p.foam else p.depth)
        }
    }

    fun ripple(x: Number, y: Number, q: Double) {
        if (q < 0 || q >= 1) return
        val l = max(1, r(6 * (1 - q)))
        val width = 3 + q * 14
        for (j in 0..3) {
            val side = if (j < 2) -1 else 1
            val a = r(x.toDouble() + side * width)
            val b = r(y.toDouble() + (if (j % 2 == 0) -1 else 1) * q * 3)
            for (i in 0 until l) put(a - side * i, b, if (j % 2 == 0) p.foam else p.light)
        }
    }

    fun splash(x: Number, y: Number, q: Double) {
        if (q < 0 || q >= 1) return
        ripple(x, y, q)
        if (q >= .61) return
        val u = q / .61
        for (i in -3..3) {
            val a = r(x.toDouble() + i * (1 + 4 * u))
            val b = r(y.toDouble() - (6 + abs(i) * 2) * sin(PI * u))
            put(a, b, p.cream)
            put(a, b + 1, p.foam)
        }
    }
}
