package com.tchellosimis.entretempo

import kotlin.math.*

/** A travelling garden. The last image of one visit is the first of the next. */
object Garden : Book {
    override val tales =
        listOf(
            Tale(
                "Uma carona para o jardim",
                "Caracol Bento",
                "Um grão pousa na espiral de Bento. Ele carrega o broto para fora da margem.",
                listOf(
                    "Uma gota de chuva acorda o grão.",
                    "O grão vem no bico de um passarinho.",
                    "Um respingo do lago rega a semente antes da gota.",
                    "A ave volta para fincar o grão com o bico.",
                ),
                "chapter",
                seconds = 16.0,
            ),
            Tale(
                "O teto de Bento",
                "Caracol Bento",
                "O broto agora é uma flor. Com o caule curvado, outra criatura encontra abrigo.",
                listOf(
                    "O besouro divide a sombra.",
                    "Uma lagarta chega pendurada num fio.",
                    "O besouro ajuda a levantar a flor.",
                    "A lagarta enrola o fio e vira uma pupa.",
                ),
                "chapter",
                seconds = 17.0,
            ),
            Tale(
                "Um jardim que anda",
                "Caracol Bento",
                "Do encontro com outro caracol nasce um novo jardim.",
                listOf(
                    "Uma semente rola de uma casa à outra.",
                    "A semente faz escala numa folha que balança.",
                    "Uma joaninha leva a semente de presente.",
                    "O broto da folha é transplantado nas costas do pequeno.",
                ),
                "chapter",
                seconds = 18.0,
            ),
            Tale(
                "O quintal de São Paulo",
                "Célia da maquete",
                "Um carrinho de aniversário desdobra uma miniatura da cidade.",
                listOf(
                    "Um trem percorre o viaduto.",
                    "O dirigível sobrevoa o centro.",
                    "O viaduto se ergue e o trem passa por baixo.",
                    "O dirigível atraca na torre.",
                ),
                "01-25",
                seconds = 16.0,
            ),
            Tale(
                "Bandeiras no vento",
                "Nina da quadrilha",
                "No arraial, uma sanfona de papel se abre em bandeirinhas.",
                listOf(
                    "Nina roda sob a fileira de festa.",
                    "O parceiro puxa a fileira para um túnel.",
                    "Os dois saltam a corda com as bandeiras.",
                    "Os dois se encontram no meio para dançar.",
                ),
                "06-24",
                seconds = 15.0,
            ),
            Tale(
                "A primeira luz",
                "Vigia das lanternas",
                "Na virada do ano o vigia solta pequenas luzes flutuantes na água.",
                listOf(
                    "As luzes formam uma coroa.",
                    "Uma espiral abre como uma flor.",
                    "As luzes desenham uma estrela.",
                    "As luzes seguem a onda em fila.",
                ),
                "01-01",
                seconds = 16.0,
            ),
        )
    private const val shell =
        "....iiiii..../..iihhfhhii../.ihfoooojjji./.ifojiiijohi./ihojihhhijoji/ihjifjijijohi/iojijhijijoji/iojiijjjijjji/.ijjjiiijjki./..iikkkkkii.."
    private const val foot =
        "...............iiiii./..............igggggi/..............igffggi/..............itgggti/....iiiiiiiiiiitggti./.iiimttgtgtgtgttgti../imttggggggggggggti.../.iiiiiiiiiiiiiiii...."
    private const val child =
        "...iiii....../..iyfoji...ii/.iyojjoji.igi/.ijoyijoi.igi/..ijojjiiiti./iitittttgti../.iiiiiiiii..."
    private val petals = "...rr.../.rrffrr./rryyyyrr/rfyoyyfr/.rryyrr./..r..r..".split('/')
    private const val pip = ".ii./iyoi/.ji."

    private fun Stage.snail(x: Double, y: Double, pace: Double, look: Double) {
        val bob = sin(pace) * .6
        shadow(x, y + 1, 20)
        val head = x + 7 + sin(pace) * .7
        for (i in 0..1) {
            val a = head - 2 + 4 * i
            val xx = a - 1 + 3 * i + look
            line(a, y - 6, xx, y - 11 + bob + abs(look), 'm')
            rect(xx - 1, y - 12 + bob + abs(look), 3, 3, 'i')
            if ((sec % 3.7) > .17) dot(xx, y - 12 + bob + abs(look), 'w')
        }
        sprite(x, y, foot)
        sprite(x - 2, y - 3 + bob, shell)
        for (j in -2..1) dot(x + j * 3 + sin(pace + j), y - 1, 'f')
    }

    private fun Stage.flower(x: Double, y: Double, h: Double, bend: Double, size: Double) {
        if (h <= .1) return
        val top = y - h
        val tip = x + bend
        line(x, y, x + bend * .25, y - h * .55, 'm')
        line(x + bend * .25, y - h * .55, tip, top, 'm')
        line(x + 1, y, x + 1 + bend * .25, y - h * .55, 'g')
        line(x + 1 + bend * .25, y - h * .55, tip + 1, top, 'g')
        val u = min(1.0, h / 6)
        line(x, y - 2, x - 4 * u, y - 2 - 3 * u, 'g')
        line(x - 1, y - 2, x - 4 * u, y - 1 - 3 * u, 'm')
        line(x + 1, y - 3, x + 4 * u, y - 3 - 2 * u, 'g')
        if (size > .05) {
            val rows = petals
            for (j in rows.indices) for (i in rows[j].indices) {
                val k = rows[j][i]
                if (k != '.') dot(tip + (i - 3.5) * size, top + (j - 3) * size, k)
            }
        }
    }

    private fun Stage.beetle(x: Double, y: Double, d: Int, fly: Boolean) {
        if (fly) {
            val h = sin(sec * 29) * 2
            line(x, y - 3, x - 4, y - 6 + h, 'w')
            line(x, y - 3, x + 3, y - 6 - h, 'l')
        }
        sprite(x, y, ".iiii../irrrrii/iririii/.ii.ii.", d)
    }

    private fun Stage.swallow(x: Double, y: Double, d: Int) {
        val h = sin(sec * 16) * 5
        line(x, y - 3, x - 5 * d, y - 5 + h, 'n')
        line(x, y - 3, x - 5 * d, y - 4 + h, 's')
        sprite(x, y, "......iii../.ii..ibwii./..ibbibibyy/iiibbbwii../...iwwi..../....ii.....", d)
        line(x, y - 2, x - 3 * d, y - 3 - h, 'i')
        line(x, y - 3, x - 4 * d, y - 3 - h, 'b')
    }

    private fun Stage.garden(index: Int) {
        val alt = variant % 2 != 0
        val x = move(-26.0, 111.0, -.035, .38) + 166 * phase(.68, 1.04)
        val y = 221.0
        val pace = x * .39 + sec * .5
        val base = y - 12 + .6 * sin(pace)
        val sx = x - 2
        val sway = sin(sec * 3) * .9
        focus(x, y - 8)
        snail(x, y, pace, arc(.4, .61) * 2)
        when (index) {
            0 -> {
                val seedX = if (alt) move(262.0, sx, .06, .4) else move(-10.0, sx, .06, .43)
                val seedY =
                    if (alt) move(132.0, base, .1, .40) - arc(.1, .4) * 23
                    else move(147.0, base, .06, .43) - arc(.06, .43) * 35
                if (alt) {
                    val back = if (invited) arc(.46, .59) else 0.0
                    val bx =
                        min(seedX, if (t > .4) 109.0 else 270.0) +
                            5 +
                            move(0.0, -160.0, if (invited) .59 else .46, .88)
                    val by = seedY + 2 - 12 * phase(.405, .46) + 12 * back - 110 * phase(.6, .9)
                    swallow(bx, by, -1)
                }
                if (t < .65) sprite(seedX, seedY + 1, pip)
                if (!alt && t < .64) {
                    val dx = seedX + 90 * phase(.425, .64)
                    val dy = seedY - 4 - 160 * phase(.425, .64)
                    if (t < .43) line(dx, dy, seedX, seedY, 'h')
                    for (i in -2..2) line(dx, dy, dx + i * 2, dy - 4 + i * i * .45, 'f')
                }
                if (!alt) {
                    val q = linear(.33, .58)
                    val px = sx + if (invited) -33 * phase(.45, .58) else 0.0
                    if (q > 0 && q < 1) {
                        val yy = 209 - 156 * (1 - q * q)
                        sprite(px, yy, ".b./blb/.w.")
                    }
                    if (invited) {
                        val u = linear(.45, .555)
                        if (u > 0 && u < 1)
                            sprite(sx + 35 * (1 - u), base - 24 * sin(PI * u), ".l./bwl/.b.")
                        ripple(sx + 35, 205.0, (t - .45) * 9)
                    }
                    splash(px, 209, (t - .58) * 10)
                }
                flower(sx, base, 6 * phase(.585, .72), sway, 0.0)
            }
            1 -> {
                val h = 6 + 11 * phase(.21, .46)
                val spread = phase(.32, .5)
                val lean = 7 * arc(.39, .71) - (if (invited) arc(.48, .65) * 6 else 0.0)
                flower(sx, base, h - lean * .75, sway + lean, spread)
                if (alt) {
                    val by =
                        move(54.0, base - 1, .28, .535) - if (invited) 8 * phase(.54, .62) else 0.0
                    val bx = sx + 5 + 4 * sin(4 * sec) * (1 - phase(.2, .51))
                    if (t in 0.28..0.55 && by > 70)
                        line(bx, 70 + phase(.46, .55) * (by - 70), bx, by, 'c')
                    if (invited && t > .54)
                        line(bx, by, sx + sway + lean, base - h + lean * .75, 'c')
                    if (invited && t > .61) sprite(bx, by + 2, ".ii./iggi/imgi/itmi/.ii.")
                    else
                        for (j in 0..3) rect(
                            bx - j * 2,
                            by - abs(sin(sec * 5 + j)) * 1.3,
                            2,
                            2,
                            if (j == 0) 'y' else 'g',
                        )
                } else {
                    val bx = move(254.0, sx + 6, .16, .5) - (if (invited) 5 * arc(.5, .66) else 0.0)
                    val by =
                        move(168.0, base, .16, .5) -
                            14 * arc(.16, .5) -
                            (if (invited) 14 * arc(.5, .66) else 0.0)
                    beetle(bx, by, -1, t < .5 || invited && t < .66)
                }
            }
            2 -> {
                val drop = phase(.47, .66)
                val lean = 8 * arc(.37, .68)
                val bx = move(265.0, 143.0, .09, .44) + 130 * phase(.735, 1.02)
                sprite(bx, y, child, -1)
                line(bx - 4, y - 4, bx - 7, y - 9, 'i')
                dot(bx - 7, y - 9, 'f')
                flower(sx, base, 17 * (1 - drop), sway + lean, 1 - drop)
                val ex = bx + 2
                val tx = sx + sway + lean
                val seed = tx + (ex - tx) * drop
                val route = arc(.47, .66)
                val sy =
                    base - 17 + (y - 6 - base + 17) * drop -
                        route * (if (alt) -4 else if (invited) 24 else 6)
                if (alt && t > .21 && t < .83) {
                    val leafX = move(255.0, 126.0, .21, .54) - 150 * phase(.6, .83)
                    val ly = 206 + 9 * arc(.50, .61)
                    line(leafX - 6, ly, leafX + 5, ly + 1, 'm')
                    line(leafX - 4, ly - 1, leafX + 4, ly, 'g')
                }
                if (t >= .47 && t < .71) sprite(seed, sy, pip)
                if (invited && !alt) {
                    val carry = phase(.45, .505) - phase(.66, .89)
                    val xx =
                        if (t < .505) move(62.0, seed, .45, .505) else move(seed, 258.0, .66, .89)
                    if (t > .45)
                        beetle(xx, sy - 2 - 13 * (1 - carry) + 47 * (1 - phase(.45, .49)), 1, true)
                }
                if (invited && alt && t > .55) flower(seed, sy, 5 * phase(.55, .65), sway, 0.0)
                else flower(ex, y - 6, 6 * phase(.665, .755), sway, 0.0)
            }
        }
    }

    private val hats =
        arrayOf(
            "...rrrrr../..rrryrrr./.rrrrrryrr",
            "...yyyy.../..yooooy../yyyyyyyyyy",
            "...bbbb.../..bbblbb../.bbblbbbbb",
        )
    private val coats =
        arrayOf(
            ".rrrrr./.rryrr./.rryrr./.rrrrr.",
            "..vvv../.ppvpp./.vpvpv./ppvpvpp",
            ".bbbbb./.blblb./.blblb./.bbbbb.",
        )

    private fun Stage.person(x: Double, y: Double, d: Int, who: Int, handX: Double, handY: Double) {
        val stride = sin(x * .44) * 2.3
        for (i in -1..1 step 2) {
            val a = x + i * (1 + stride)
            line(x + i, y - 5, a, y - 1, 'n')
            rect(a - 1, y - 1, 3, 2, 'i')
        }
        line(x - 2 * d, y - 9, x - 4 * d + stride, y - 5, 'i')
        sprite(x, y - 5, coats[who], d)
        sprite(x, y - 9, ".iiii../ikkkki./ikihihi/.ikhhhi/..ihhi.", d)
        sprite(x, y - 13, hats[who], d)
        line(x + 2 * d, y - 8, handX, handY, 'j')
        rect(handX - 1, handY - 1, 2, 2, 'f')
    }

    private fun Stage.anniversary() {
        val x = move(-36.0, 118.0, -.02, .32) + 170 * phase(.73, 1.03)
        val side = variant % 2 != 0
        val open = phase(.24, .39) - phase(.68, .77)
        focus(x, 136)
        person(x - 24, 150.0, 1, 0, x - 18, 143.0)
        line(x - 18, 143, x - 12, 146, 'j')
        rect(x - 14, 144, 29, 3, 'r')
        rect(x - 13, 144, 26, 1, 'o')
        for (i in -1..1 step 2) {
            rect(x + 10 * i - 2, 147, 5, 3, 'i')
            dot(x + 10 * i, 148, 'w')
        }
        for (i in 0..4) {
            val h = (arrayOf(9, 14, 11, 20, 8)[i] * open).roundToInt()
            val xx = x - 12 + i * 5
            rect(xx, 144 - h, 5, h, 'n')
            rect(xx, 144 - h, 3, h, 's')
            for (y in 1 until h step 4) rect(xx + 1, 144 - y, 2, 1, 'y')
        }
        if (side) {
            val q = linear(.28, .76)
            val dx = if (invited) phase(.45, .54) - phase(.59, .7) else 0.0
            val bx = move(-14.0, 258.0, .28, .76)
            val xx = bx + (x + 6 - bx) * dx
            val yy = 114 + 11 * dx + sin(sec * 4)
            sprite(
                xx,
                yy,
                "oo.iiiiiiii../iriyyyyyyyyi./.irrrrrrrrrri/iriyyyyyyyyi./oo.iiiiiiii../.....innni...",
            )
            if (q > .01 && q < .97) line(xx - 5, yy - 2, xx - 11, yy + sin(sec * 7) * 2, 'r')
        } else {
            val h = if (invited) 6 * arc(.45, .68) else 0.0
            for (i in -14..14) rect(x + i, 143 - 4 * open - h * (1 - abs(i) / 15.0), 1, 2, 'c')
            val a = x - 18 + 36 * linear(.42, .67)
            val bottom = 139 - 4 * (if (invited) 1 - phase(.45, .54) else 1.0)
            val clip = phase(.4, .47) - phase(.62, .69)
            for (i in 0..10) {
                val xx = a - i
                if (xx in x - 14..x + 14 && clip > 0) {
                    rect(xx, bottom, 1, 4, 'r')
                    if (i % 3 != 0) dot(xx, bottom + 1, 'f')
                    dot(xx, bottom + 3, 'i')
                }
            }
        }
    }

    private fun Stage.fair() {
        val alt = variant % 2 == 1
        val open = phase(.14, .38) - phase(.69, .87)
        val x = move(-42.0, 120.0, -.05, .35) + 170 * phase(.68, 1.05)
        val d = 10 + 17 * open - (if (invited && alt) 19 * arc(.45, .7) else 0.0)
        val spin = if (invited && !alt) linear(.45, .68) else 0.0
        val jump = if (invited && !alt) 9 * arc(.5, .635) else if (!alt) 3 * arc(.46, .51) else 0.0
        val sway = if (!alt && !invited) 7 * arc(.46, .68) else 0.0
        val a = x - d + sway
        val b = x + d
        val y = 149.0 - jump
        focus(a, y - 9)
        val high = 141 - 6 * open
        person(a, y, if (sway > 4) -1 else 1, 1, a + 4, high)
        person(b, y, -1, 0, b - 4, high)
        val sag = 4 + if (spin > 0) 11 * sin(PI * spin) else if (alt) -10 * arc(.42, .68) else 0.0
        var last = high
        for (i in 0..(b - a - 8).toInt()) {
            val q = i / (b - a - 8)
            val yy = high + 4 * q * (1 - q) * sag
            line(a + 3 + i, last, a + 4 + i, yy, 'k')
            last = yy
            if (i % 6 == 2) {
                val k = "rytv"[(i / 6) % 4]
                rect(a + 3 + i, yy + 1, 3, 2, k)
                dot(a + 4 + i, yy + 3, k)
            }
        }
    }

    private fun Stage.lights() {
        val x = move(-22.0, 112.0, -.03, .34) + 154 * phase(.6, 1.01)
        val y = 168.0 + sin(sec * 2)
        focus(x, y - 9)
        val sweep = sin(x * .3) * 5
        line(x + 1, y - 8, x + sweep + 6, y + 3, 'j')
        line(x + sweep + 5, y, x + sweep + 6, y + 3, 'h')
        person(x - 2, y - 3, 1, 2, x + 1, y - 8)
        reflect(x, y, 25)
        for (j in 0..4) {
            rect(x - 14 + j, y - 5 + j, 29 - j * 2, 1, if (j < 1) 'h' else if (j == 3) 'r' else 'k')
        }
        for (i in 0..7) {
            val q = phase(.28 + .018 * i, .53 + .018 * i)
            val a = PI * i / 4 + sec * .25
            val z = phase(.45, .61)
            val r = if (variant % 2 == 0) 26.0 else (i + 2) * 4.1
            val radius = r * (1 - (if (invited && variant == 2 && i % 2 == 0) .58 * z else 0.0))
            val xx = 120 + cos(a) * radius
            val yy = 171 + sin(a) * radius * .32
            val row = if (invited && variant == 3) z else 0.0
            val bx = x - 11 + (xx - x + 11 + (i * 11 + 81 - xx) * row) * q - 192 * phase(.69, 1.0)
            val by =
                y - 4 + (yy - y + 4 + (169 + sin(i + sec * 3) * 5 - yy) * row) * q -
                    arc(.28 + i * .018, .47 + i * .018) * 7
            if (q > 0) {
                rect(bx - 2, by - 2, 5, 3, 'o')
                rect(bx - 1, by - 3, 3, 3, 'y')
                dot(bx, by - 3, 'w')
                line(bx - 1, by + 2, bx + 1, by + 2, 'y')
            }
        }
    }

    override fun play(f: Stage, index: Int) {
        with(f) {
            when (index) {
                0,
                1,
                2 -> garden(index)
                3 -> anniversary()
                4 -> fair()
                5 -> lights()
            }
        }
    }
}