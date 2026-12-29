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
    private var durationSec = 0.0
    // The interactive stage tracks solid ink, not shadows or displaced water.
    // At rehearsal the same mask is populated without keeping an RGB frame.
    internal var coverage: java.util.BitSet? = null
    private val focusInk = IntArray(15*15)

    // Cast may still paint the duck, and Lake paints rain and moving reeds.
    // Retain just the local sample BEFORE those passes. On a tap compare it
    // to the finished raster, never to a prediction from the simulation.
    internal fun captureFocus() {
        if (targetX !in 0.0..239.0 || targetY !in 70.0..221.0 || image.isEmpty()) return
        val x = r(targetX)
        val y = r(targetY)
        val left = max(0,x-7)
        val end = min(240,x+8)
        for (j in max(70,y-7)..min(221,y+7))
            image.copyInto(focusInk,(j-y+7)*15+left-x+7,j*240+left,j*240+end)
    }

    internal fun coveredAtFocus(lake: Lake?): Boolean {
        val mask = coverage ?: return false
        if (targetX !in 0.0..239.0 || targetY !in 70.0..221.0) return false
        val x = r(targetX)
        val y = r(targetY)
        var n = 0
        var central = false
        for (j in max(70,y-7)..min(221,y+7)) for (i in max(0,x-7)..min(239,x+7)) {
            val slot = j*240+i
            if (!mask[slot]) continue
            if (image.isNotEmpty() && image[slot] != focusInk[(j-y+7)*15+i-x+7]) continue
            if (lake?.behindLeaves(i.toDouble(),j.toDouble()) == true) continue
            if (abs(i-x)<=5 && abs(j-y)<=5) central = true
            if (++n>=4 && central) return true
        }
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
        durationSec = duration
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

    private fun put(x: Int, y: Int, color: Int) = paint(x,y,color,true)
    private fun effect(x: Int, y: Int, color: Int) = paint(x,y,color,false)

    private fun paint(x: Int, y: Int, color: Int, solid: Boolean) {
        if (x in 0..239 && y in 70..233 && color != 0) {
            val slot = y * 240 + if (flip) 239 - x else x
            if (image.isNotEmpty()) image[slot] = color
            coverage?.set(slot,solid)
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
        for (i in 0 until w) if (w<6 || min(i,w-1-i)!=1) effect(a+i,b,p.shade)
    }

    fun reflect(x: Number, y: Number, w: Int) {
        if (w<=0) return
        val a = r(x)
        val b = r(y)
        val pulse = sec*3.4+x.toDouble()*.06
        // The contact stroke stays on the hull. Short reflections break up
        // from the lower end instead of leaving a full-height dotted column.
        for (j in 0..3) {
            val yy = b+1+2*j
            if (yy<154 || w<=j*3) continue
            val half = (w*(.40-j*.065)).toInt()
            val xx = a+(sin(pulse+j*1.7)*j*.72).roundToInt()
            for (i in -half..half) if (j==0 || i==0 || (i+j) and 3 != 1)
                effect(xx+i,yy,if (j==1) p.foam else p.depth)
        }
    }

    fun ripple(x: Number, y: Number, q: Double) {
        if (q !in 0.0..<1.0) return
        val cx = r(x)
        val cy = r(y)
        val radius = 2+(15*q).roundToInt()
        val height = 1+(2.5*q).roundToInt()
        val length = min(radius,1+(5*(1-q)).roundToInt())
        // Two foreshortened crescents. The far lip clips at the stone edge.
        for (side in -1..1 step 2) {
            val tip = cx+side*radius
            for (i in 0 until length) {
                val xx = tip-side*i
                val dy = if (i==0 && length>1) height-1 else height
                if (cy-dy>=154 && q<.88) effect(xx,cy-dy,p.foam)
                if (cy+dy>=154) effect(xx,cy+dy,p.light)
            }
        }
    }

    fun splash(x: Number, y: Number, q: Double) {
        if (q !in 0.0..<1.0) return
        ripple(x, y, q)
        // q is an authored phase, not seconds. Calibrate to the common .15
        // story window; a shorter accent also throws a faster fan. Do not
        // infer a clock from the previous frame (seeks and rehearsal).
        val age = q*durationSec*.15
        if (age>=.92) return
        val cx = r(x)
        val cy = r(y)
        for (i in -2..2) {
            val u = age-.018*abs(i)
            val speed = 44-8*abs(i)
            val flight = 2*speed/115.0
            if (u<0 || u>=flight+.11) continue
            val a = cx+(i*(1+11*min(u,flight))).roundToInt()
            if (u<flight) {
                val b = cy-(u*(speed-57.5*u)).roundToInt()
                effect(a,b,p.cream)
                if (b<cy && abs(speed-115*u)>12) effect(a,b+1,p.foam)
            } else if (cy>=154) {
                effect(a,cy,p.light)
                if (i!=0) effect(a+i.sign,cy,p.foam)
            }
        }
    }
}
