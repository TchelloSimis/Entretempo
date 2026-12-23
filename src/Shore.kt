package com.tchellosimis.entretempo

import android.graphics.*
import android.view.View
import kotlin.math.*

/** Parallax through two opaque banks. Redraw the pixel masks only for a new sky tone. */
class Shore(private val host: Lago) : View(host) {
    private val banks = Array(2) { Bitmap.createBitmap(288, 24, Bitmap.Config.ARGB_8888) }
    private val brush = Paint().apply { isFilterBitmap = false }
    private val src = Rect()
    private val dst = Rect()
    private var offset = 0
    private var last = 0

    init {
        importantForAccessibility = IMPORTANT_FOR_ACCESSIBILITY_NO
    }

    fun move(t: Float) {
        val n = if (host.still()) 0 else (t * 18).roundToInt()
        if (n != offset) {
            offset = n
            invalidate()
        }
    }

    fun tint(ink: Int) {
        if (ink == last) return
        last = ink
        val col = host.colors
        setBackgroundColor(ink)
        val ridge = blend(ink, col.accent, if (col.dark) .22 else .40)
        val slope = blend(ink, col.paper, if (col.dark) .53 else .37)
        val lip = blend(col.paper, col.accent, if (col.dark) .26 else .28)
        val grid = intArrayOf(0, 8, 2, 10, 12, 4, 14, 6, 3, 11, 1, 9, 15, 7, 13, 5)
        for ((layer, bitmap) in banks.withIndex()) {
            bitmap.eraseColor(0)
            for (x in 0..287) {
                val u = x - 24
                val y =
                    if (layer == 0)
                        (11 + 3 * sin(u * .051) + 2 * cos(.084 * u) + sin(u * .32)).roundToInt()
                    else
                        (16 + 2 * cos(u * .057) + 2 * sin(u * .034) -
                                5 * exp(-abs(u - 19) / 19.0) -
                                4 * exp(-abs(u - 226) / 15.0))
                            .roundToInt()
                for (j in y..23) {
                    val d = grid[(x and 3) + 4 * (j and 3)]
                    val color =
                        if (layer == 0) {
                            if (d < (j - y) * 2) ridge else slope
                        } else if (d < (4 - j + y) * 3) lip else col.paper
                    bitmap.setPixel(x, j, color)
                }
                if (layer == 1 && (u in 4..32 || u in 196..236) && (x * 71) % 11 < 4) {
                    val h = 1 + ((x * 19) % 7)
                    val dir = if (u < 120) 1 else -1
                    for (i in 1..h) bitmap.setPixel(x + dir * i / 4, y - i, col.paper)
                }
            }
        }
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        dst.set(0, 0, width, height)
        for (i in banks.indices) {
            val x = if (i == 0) 24 + offset else 24 - offset / 4
            src.set(x, 0, x + 240, 24)
            canvas.drawBitmap(banks[i], src, dst, brush)
        }
    }
}
