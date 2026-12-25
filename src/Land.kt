package com.tchellosimis.entretempo

import android.animation.*
import android.app.*
import android.content.*
import android.content.res.*
import android.graphics.*
import android.graphics.drawable.*
import android.os.*
import android.view.*
import android.widget.*
import java.time.*
import kotlin.math.*

private val faces =
    listOf(
            "3e 7f 63 63 63 63 63 63 63 7f 3e",
            "0c 1c 3c 6c 0c 0c 0c 0c 0c 3f 3f",
            "3e 7f 63 03 07 0e 1c 38 70 7f 7f",
            "3e 7f 63 03 0e 0e 03 03 63 7f 3e",
            "06 0e 1e 36 66 66 7f 7f 06 06 06",
            "7f 7f 60 60 7e 7f 03 03 03 7f 7e",
            "1e 3e 70 60 7e 7f 63 63 63 7f 3e",
            "7f 7f 03 06 0c 0c 18 18 30 30 30",
            "3e 7f 63 63 3e 7f 63 63 63 7f 3e",
            "3e 7f 63 63 63 7f 3f 03 07 3e 3c",
            "3e 7f 63 63 63 7f 3e",
            "00 00 00 00 00 3e 3e 00 00 00 00",
        )
        .map { s ->
            val grid = s.split(' ').map { it.toInt(16) }
            val h = grid.size * 3
            val bits =
                IntArray(21 * h) { i ->
                    val y = i / 21
                    val x = i % 21
                    when {
                        (grid[y / 3] and (64 shr (x / 3))) == 0 -> 0
                        y > h * .58 && (x + y) % 2 == 0 && (y > h * .8 || x % 2 == 1) ->
                            rgb(0xb3c6d2)
                        else -> snow
                    }
                }
            Bitmap.createBitmap(bits, 21, h, Bitmap.Config.ARGB_8888)
        }

class Wheels(val a: Lago) : View(a) {
    var rolling = 0.0
    var goal = Int.MIN_VALUE
    var anim: ValueAnimator? = null
    val pen = Paint().apply { isFilterBitmap = false }
    val dest = RectF()

    fun roll(n: Int, instant: Boolean) {
        if (!instant && goal == n) return
        anim?.cancel()
        goal = n
        if (instant || a.still() || !a.active || !isAttachedToWindow) {
            rolling = n.toDouble()
            invalidate()
            return
        }
        val base = rolling
        anim =
            ValueAnimator.ofFloat(0f, 1f).apply {
                duration = if (a.dragging) 110L else min(620L, 240L + (28 * abs(n - base)).toLong())
                interpolator = android.view.animation.DecelerateInterpolator(1.2f)
                addUpdateListener {
                    rolling = base + (n - base) * it.animatedFraction
                    invalidate()
                }
                start()
            }
    }

    override fun onDetachedFromWindow() {
        anim?.cancel()
        super.onDetachedFromWindow()
    }

    override fun onDraw(c: Canvas) {
        val v = abs(rolling)
        val top = v.toInt()
        val f = v - top
        val count = ceil(v).toInt().toString().length
        val u = min(height / 33f, width / (24f * (count + if (rolling < 0) 1 else 0) + 12))
        val y0 = (height - u * 33f) / 2
        var x = width - u * 11
        fun face(i: Int, y: Float, scale: Float = u) {
            val m = faces[i]
            dest.set(x, y, x + m.width * scale, y + m.height * scale)
            c.drawBitmap(m, null, dest, pen)
        }
        face(10, y0, u * .5f)
        x -= u * 24
        c.save()
        c.clipRect(0f, y0, width.toFloat(), y0 + 33 * u)
        var power = 1
        repeat(count) {
            val digit = top / power % 10
            val q = if (top % power == power - 1) f.toFloat() else 0f
            if (power == 1 || top >= power) face(digit, y0 - q * 36.3f * u)
            if (q > 0) face((digit + 1) % 10, y0 + (1 - q) * 36.3f * u)
            power *= 10
            x -= u * 24
        }
        if (rolling < 0) face(11, y0)
        c.restore()
    }
}

/** The photo-free scene and chart own horizontal drags only. */
abstract class Scrub(val a: Lago) : View(a) {
    private var pointer = -1
    private var sx = 0f
    private var sy = 0f
    private var old = 0
    private var wasNow = false
    private val slop = ViewConfiguration.get(a).scaledTouchSlop

    open fun encounter(x: Double, y: Double) = false

    override fun onTouchEvent(e: MotionEvent): Boolean {
        fun rollback() {
            if (a.dragging) {
                a.dragging = false
                a.pick(old.toDouble(), true, wasNow)
            }
            pointer = -1
            parent.requestDisallowInterceptTouchEvent(false)
        }
        when (e.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                pointer = e.getPointerId(0)
                old = a.hour
                wasNow = a.here
                sx = e.x
                sy = e.y
                parent.requestDisallowInterceptTouchEvent(true)
                return true
            }
            MotionEvent.ACTION_POINTER_DOWN,
            MotionEvent.ACTION_CANCEL -> {
                rollback()
                return true
            }
        }
        val index = e.findPointerIndex(pointer)
        if (pointer < 0 || index < 0) return false
        val x = e.getX(index)
        val y = e.getY(index)
        val dx = abs(x - sx)
        val dy = abs(y - sy)
        val h = (x * 24.0 / width - .5).coerceIn(0.0, 23.0)
        when (e.actionMasked) {
            MotionEvent.ACTION_MOVE -> {
                if (!a.dragging && max(dx, dy) > slop) {
                    if (dy > dx) {
                        rollback()
                        return true
                    }
                    a.dragging = true
                }
                if (a.dragging) a.pick(h, true)
            }
            MotionEvent.ACTION_UP -> {
                val moved = a.dragging
                a.dragging = false
                pointer = -1
                parent.requestDisallowInterceptTouchEvent(false)
                if (
                    !moved &&
                        (dy > slop && dy > dx || encounter(x * 240.0 / width, y * 234.0 / height))
                )
                    return true
                a.pick(h.roundToInt().toDouble(), false)
                performClick()
            }
        }
        return true
    }

    override fun performClick(): Boolean {
        super.performClick()
        return true
    }
}

class LakeView(a: Lago) : Scrub(a) {
    val pixels = IntArray(240 * 234)
    private val bitmap = Bitmap.createBitmap(240, 234, Bitmap.Config.ARGB_8888)
    private val pen = Paint().apply { isFilterBitmap = false }
    private val bounds = Rect()
    private var dirty = true
    private var last = 0L
    private var sky = 0
    private var ink = 0

    fun update() {
        dirty = true
        invalidate()
    }

    // A covered lake can stop receiving draw calls before it sees the pause.
    // Reset at the visibility boundary, not on the first frame after returning.
    fun suspendClock() { last = 0L }

    override fun onDetachedFromWindow() {
        suspendClock()
        super.onDetachedFromWindow()
    }

    override fun onMeasure(w: Int, h: Int) {
        val n = MeasureSpec.getSize(w)
        setMeasuredDimension(n, (n * .975).roundToInt())
    }

    override fun encounter(x: Double, y: Double): Boolean {
        var hit = false
        if (!a.still()) {
            hit = a.cast.tap(x, y) || a.cast.explore(x, y)
            if (y >= 154 && y < 222) a.lake.touch(x, y, a.elapsed)
            update()
        }
        return hit || y >= 154 && y < 222 || (x < 38 || x > 202) && y >= 102 && y < 155
    }

    override fun onDraw(c: Canvas) {
        val now = SystemClock.uptimeMillis()
        val move = a.active && !a.still() && a.sheet == null && a.scroll.scrollY < bottom &&
            isShown && windowVisibility == VISIBLE
        if (move && last > 0) a.elapsed += min(85L, now - last) * .001
        last = if (move) now else 0L
        if (dirty || move) {
            val day = a.day
            val pos = a.position
            val h = pos.toInt()
            val f = pos - h
            val m = day.hours[h]
            val n = day.hours[min(h + 1, 23)]
            val season = a.pref(4).takeIf { it > 0 } ?: 1 + day.date.monthValue % 12 / 3
            val scene =
                Scene(
                    a.elapsed,
                    pos,
                    day.dateText,
                    season,
                    m.rain * (1 - f) + n.rain * f,
                    a.still(),
                    day.rise,
                    day.set,
                    ((m.cloud ?: 40.0) * (1 - f) + (n.cloud ?: 40.0) * f) / 100,
                    a.colors.tone,
                )
            val p = a.lake.paint(pixels, scene, a.cast)
            if (p.ink != ink || p.top != sky) {
                ink = p.ink
                sky = p.top
                a.shade(ink, sky)
            }
            bitmap.setPixels(pixels, 0, 240, 0, 0, 240, 234)
            dirty = false
        }
        bounds.set(0, 0, width, height)
        c.drawBitmap(bitmap, null, bounds, pen)
        // No 32 ms timer after drawing: it used to miss the next vsync and
        // often spent three refreshes on one pose. Skip work when hidden.
        if (move) postInvalidateOnAnimation()
    }
}
