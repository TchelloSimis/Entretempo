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

val snow = 0xfff7faf9.toInt()

fun rgb(n: Int) = n or -16777216

fun blend(x: Int, y: Int, t: Double): Int {
    fun c(s: Int) = (((x ushr s) and 255) * (1 - t) + ((y ushr s) and 255) * t).roundToInt()
    return Color.rgb(c(16), c(8), c(0))
}

class Paints(val ctx: Context, val dark: Boolean, hue: Int) {
    private val primary = ctx.getColor(android.R.color.system_accent1_200)
    val options =
        listOf(
            intArrayOf(
                primary,
                ctx.getColor(android.R.color.system_accent1_600),
                ctx.getColor(android.R.color.system_accent2_200),
                ctx.getColor(android.R.color.system_neutral1_900),
                ctx.getColor(android.R.color.system_neutral2_100),
            ),
            intArrayOf(0xffdb94, 0x825309, 0xe4c697, 0x392b23, 0xf5e6c9),
            intArrayOf(0xfdb1ce, 0x933955, 0xd3b9dd, 0x382539, 0xf4dce7),
            intArrayOf(0xafccff, 0x305a92, 0xaacdde, 0x202e4c, 0xdae6fa),
            intArrayOf(0xdddfe3, 0x4d5663, 0xc5cad5, 0x252c35, 0xe3e7ed),
        )
    private val q = options[hue].map(::rgb)
    val key = blend(q[0], Color.WHITE, .11)
    val tone = Tone(key, q[1], q[2], blend(q[3], q[1], .27), q[4])
    val paper = if (dark) blend(0x0a1119, tone.deep, .43) else blend(Color.WHITE, q[4], .34)
    val wash = if (dark) blend(tone.deep, q[2], .1) else blend(Color.WHITE, q[4], .8)
    val text = if (dark) blend(Color.WHITE, q[4], .21) else blend(0x08111a, q[3], .44)
    val secondary = if (dark) blend(0xf0f3f4, q[2], .52) else blend(0x384150, q[3], .28)
    val accent = if (dark) key else blend(q[1], 0x081320, .16)
    val hot = rgb(if (dark) 0xffc17c else 0x984118)
    val hint = blend(0xeff4fa, q[2], .58)
}

class Symbol(val host: Lago, val kind: String, val tint: Int) : View(host) {
    val pen =
        Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = tint
            style = Paint.Style.STROKE
            strokeWidth = 1.9f
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
        }

    override fun onDraw(c: Canvas) {
        val u = min(width, height) / 48f
        c.save()
        c.translate(width / 2f, height / 2f)
        c.scale(u, u)
        c.translate(-12f, -12f)
        fun line(x: Int, y: Int, z: Int, w: Int) =
            c.drawLine(x.toFloat(), y.toFloat(), z.toFloat(), w.toFloat(), pen)
        when (kind) {
            "Ajustes" -> {
                line(3, 7, 6, 7)
                line(11, 7, 21, 7)
                line(3, 17, 13, 17)
                line(18, 17, 21, 17)
                c.drawCircle(8.5f, 7f, 2.5f, pen)
                c.drawCircle(15.5f, 17f, 2.5f, pen)
            }
            "Atualizar previsão" -> {
                c.drawArc(4f, 4f, 20f, 20f, 0f, 329f, false, pen)
                line(20, 4, 20, 9)
                line(20, 9, 15, 9)
            }
            "Fechar" -> {
                line(6, 6, 18, 18)
                line(6, 18, 18, 6)
            }
            "v" -> {
                line(6, 9, 12, 15)
                line(12, 15, 18, 9)
            }
            else -> {
                line(9, 6, 15, 12)
                line(15, 12, 9, 18)
            }
        }
        c.restore()
    }
}
