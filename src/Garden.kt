package com.tchellosimis.entretempo

import kotlin.math.*

/** Only the plant crosses chapters: grain, two leaves, then the open flower. */
object Garden : Book {
    override val tales = listOf(
        Tale(
            "Uma carona para o jardim", "Caracol Bento",
            "Bento estica a antena para receber um grão. Como levar o presente até a concha?",
            listOf(
                "A asa do grão se fecha. Bento verga a antena e lança a semente na espiral.",
                "A andorinha planta o grão com a ponta do bico. Bento se encolhe e espia o broto.",
                "O grão brota na antena. Bento passa a muda de uma antena à outra até a concha.",
                "A andorinha solta o grão. A antena de Bento apara a queda e o rebate para trás.",
            ), "chapter", seconds = 16.0,
        ),
        Tale(
            "O teto de Bento", "Caracol Bento",
            "As duas folhas da última visita agora têm uma flor por teto. Cabe mais alguém ali?",
            listOf(
                "A folha cede sob a joaninha. Bento a escora com a antena e a passageira se ajeita.",
                "Uma lagarta sobe pela espiral, contorna a pétala e se aninha no alto da flor.",
                "Bento ergue a folha. A joaninha empurra o teto com as costas e voa para cima dele.",
                "A lagarta se pendura na pétala, desce por um fio e tece um casulo.",
            ), "chapter", seconds = 17.0,
        ),
        Tale(
            "Um jardim que anda", "Caracol Bento",
            "Um caracol pequeno estica a antena. Desta vez, é Bento quem tem um grão para dar.",
            listOf(
                "A joaninha solta a flor e o caule lança o grão até a conchinha.",
                "Bento escora a folha de novo. Ela apara o grão e o rebate para a conchinha.",
                "A joaninha leva o grão entre as patas e o acomoda na concha do pequeno.",
                "O grão brota na folha. O pequeno imita Bento e leva a muda na ponta da antena.",
            ), "chapter", seconds = 18.0,
        ),
        Tale(
            "O quintal de São Paulo", "Célia da maquete",
            "No aniversário da cidade, Célia gira a manivela e levanta São Paulo num carrinho.",
            listOf(
                "Célia dá corda e o trem vermelho atravessa o viaduto por cima.",
                "O gancho do dirigível passa por um triz acima da antena. Célia acena.",
                "Célia ergue o viaduto. O trem sai do túnel de baixo.",
                "Célia estica a antena. O gancho engata e o carrinho leva o dirigível a reboque.",
            ), "01-25", seconds = 16.0,
        ),
        Tale(
            "Bandeiras no vento", "Nina da quadrilha",
            "Nina e o par fincam dois mastros. As bandeirinhas se abrem para a quadrilha.",
            listOf(
                "Nina tira o chapéu e faz uma reverência. O par retribui.",
                "De mãos dadas, os dois batem os pés, um de cada vez.",
                "Os chapéus se cruzam no ar. Cada um apara o do outro e sai com ele na cabeça.",
                "Os dois se soltam, passam de costas um pelo outro e trocam de mastro.",
            ), "06-24", seconds = 15.0,
        ),
        Tale(
            "A primeira luz", "Vigia das lanternas",
            "Na virada, o vigia leva no barco uma fieira de lanternas de papel.",
            listOf(
                "As lanternas se desdobram na rampa e flutuam em fila atrás do barco.",
                "O vigia baixa o varal de um lado, depois do outro. As luzes deslizam pela água.",
                "O vigia gira o carretel. A fila sobe pela corda até o alto do mastro.",
                "As lanternas se soltam uma a uma. O varal sobe vazio e as luzes viram flores.",
            ), "01-01", seconds = 16.0,
        ),
    )

    private data class P(val x: Double, val y: Double) {
        fun shift(dx: Double, dy: Double) = P(x + dx, y + dy)
        fun to(b: P, u: Double) = shift((b.x - x) * u, (b.y - y) * u)
        fun toss(b: P, u: Double, h: Double) = to(b, u).shift(0.0, -4 * h * u * (1 - u))
    }

    private fun Stage.stroke(a: P, b: P, c: Char) = line(a.x, a.y, b.x, b.y, c)

    // Constant speed through the wings; only brake on arrival, only push off on departure.
    private fun push(u: Double): Double =
        (if (u < .25) 2 * u * u else u - .125) / .875

    private fun Stage.cross(start: Double, mark: Double, end: Double, stop: Double, go: Double) =
        mark + (start - mark) * push(1 - linear(0.0, stop)) + (end - mark) * push(linear(go, 1.0))

    private const val spiral =
        "......iiiii....../....iifyyyyii..../..iifyoooooooii../.ifyoojjjjjjjoi../.iyojjiiiihhjoii./iyojjihoooijjjjji/ifojihyjjyoijyoji/iyojiyojijoijyoji/ihjjihoijjiijjoji/iojjjihoooijjooji/.ijjjiiiiiijjoji./..ijjjjjjjjjjii../....iikkkkkii...."
    private const val sole =
        "...................iiiii../..................igffggi./..................iggggggi/..................igtgggti/......iiiiiiiiiiiiiigggti./...iimttgtgtgtgtgtgtggti../.imttggggggggggggggggti.../itgggggggggggggggggtti..../imttttttttttttttttmmi...../.iiiiiiiiiiiiiiiiiii......"
    private const val smallShell =
        "...iiiii.../.iifyyyyii./.iyojjjjoi./iyojiiijjoi/ihjiyoyijoi/iojijjijjji/.ijjiiijji./..ijjjjji../...iiiii..."
    private const val pip = ".iii./ifyoi/iyohi/.iki."
    private const val bud = ".iii./irori/iyryi/.imi."
    private const val cup = "..ii.ii../.irrirri./irooyoori/.irryrri./..imimi.."
    private const val bloom =
        ".....iii...../..iiirrriii../.irrfryrfrri./irooorrrorori/.irrifyyirri./irroiyooiorri/.irrriirrrri./..iiaaraaii../.....imi....."

    // The two sockets on the shell and its miniature stay one pixel above the rim.
    private fun Stage.stalk(bx: Double, by: Double, x: Double, y: Double, shut: Boolean, left: Boolean) {
        line(bx, by, x, y, 'i')
        line(bx + 1, by, x + 1, y, 'g')
        rect(x - 1, y - 1, 4, 4, 'i')
        rect(x, y, 2, if (shut) 1 else 2, 'w')
        if (!shut) dot(if (left) x else x + 1, y, 'i')
    }

    private fun Stage.bento(
        x: Double, nearX: Double, nearY: Double, farX: Double, farY: Double,
        left: Boolean, close: Boolean, smile: Boolean,
    ) {
        val blink = close || sec % 3.85 < .13
        // The sole stays on the near bank. A fold travels through it by distance, not time.
        rect(x - 12, 223, 21, 4, 'i')
        shadow(x - 2, 223, 24)
        stalk(x + 7, 216.0, farX, farY, blink, left)
        stalk(x + 10, 216.0, nearX, nearY, blink, left)
        sprite(x, 223, sole)
        val wave = x * .39
        line(x - 10, 221, x - 14 - 1.4 * sin(wave), 222, 'm')
        for (i in -3..2) {
            val foot = sin(wave - i * 1.45)
            val dx = x + i * 3 - cos(wave - i * 1.45)
            rect(dx, 220 + .65 * foot, 2, 1, if (foot > 0) 'f' else 't')
        }
        dot(x + 8, 217, 'o')
        if (smile) {
            dot(x + 9, 217, 'i')
            rect(x + 10, 218, 2, 1, 'i')
        }
        sprite(x - 3, 218, spiral)
    }

    // The tip is the contact surface, not the midrib. Draw all the way to the tip,
    // even when the passenger lifts the leaf more steeply than one raster row per column.
    private fun Stage.blade(ax: Double, ay: Double, bx: Double, by: Double, width: Double) {
        val n = max(1, max(abs(bx - ax), abs(by - ay)).roundToInt())
        for (i in 0..n) {
            val u = i.toDouble() / n
            val h = (4 * u * (1 - u) * width).roundToInt()
            val x = ax + (bx - ax) * u
            val y = ay + (by - ay) * u
            rect(x, y, 1, h + 2, 'i')
            rect(x, y, 1, h + 1, 'g')
            if (h >= 2 && u < .75) dot(x, y, 'f')
            if (h > 0) dot(x, y + h, 'm')
        }
    }

    private fun Stage.stem(ax: Double, ay: Double, bx: Double, by: Double) {
        line(ax - 1, ay, bx - 1, by, 'i')
        line(ax + 1, ay, bx + 1, by, 'm')
        line(ax, ay, bx, by, 'g')
    }

    // Same grain, fork and pair of leaves in all three visits, including on the little shell.
    private fun Stage.shoot(x: Double, y: Double, size: Double, extension: Double = 0.0,
                            padX: Double = x + 6, padY: Double = y - 8) {
        if (size > 0) {
            val fork = y - 4 * size
            stem(x, y - 1, x, y - 7 * size)
            blade(x, fork, x - 6 * size - 2 * extension, fork - 3 * size, 2 * size)
            blade(x, fork, x + (padX - x) * size, y + (padY - y) * size, 2 * size + extension)
        }
        sprite(x, y, pip)
    }

    private fun Stage.roof(x: Double, tx: Double, ty: Double, padX: Double, padY: Double,
                           extension: Double = 1.0, open: Double = 1.0) {
        val knee = x + .28 * (tx - x)
        val mid = (198 + ty) * .5
        stem(x, 198.0, knee, mid)
        stem(knee, mid, tx, ty)
        shoot(x, 205.0, 1.0, extension, padX, padY)
        when {
            open > .82 -> sprite(tx, ty + 4, bloom)
            open > .57 -> sprite(tx, ty + 3, "....iii..../.iiirrriii./irroooorrri/irrfyyyyrri/.irrororri./..iiaraai../....imi....")
            open > .32 -> sprite(tx, ty + 2, cup)
            open > .10 -> sprite(tx, ty + 1, bud)
            open > .0 -> rect(tx - 1, ty - 1, 3, 2, 'r')
        }
    }

    // Effective gravity of the folded grain in the foreground, in raster pixels/s².
    private const val grainG = 160.0
    private fun launchY(dy: Double, flight: Double) = dy / flight - .5 * grainG * flight

    // A loaded stalk, stem or blade drives the grain for .20 s. Unit slope at
    // separation matches BOTH components of launch velocity, then the support coasts.
    private fun thrust(age: Double): Double {
        if (age < 0) {
            val s = max(0.0, age + .2)
            return s * s / .4 - .1
        }
        val s = min(.08, age)
        return s * (1 - s / .16)
    }

    // Soft planting pocket: sink, then settle. The seed never eases to a stop in air.
    private fun seat(age: Double): Double {
        val u = (age / .16).coerceIn(0.0, 1.0)
        return 9 * u * (1 - u) * (1 - u)
    }

    // First yellow beak pixel = (grain.x + 2, grain.y - 1). The tail stays forked in a glide.
    private fun Stage.swallow(gx: Double, gy: Double, beat: Double) {
        val x = gx + 10
        val flap = sin(15 * sec) * beat
        val wing = gy - 7 - 5.25 * flap
        line(x, gy - 1, x - 4, gy - 6 - 5 * flap, 'n')
        line(x + 1, gy - 1, x - 3, gy - 6 - 5 * flap, 'b')
        sprite(x, gy + 3, "....iiii......ii./...ibwwii...iii../..ibiibbbiiiib.../yyibbbwbnbbii..../...iwwwwbiiiib.../....iwwwii..iii../.....iiii.....ii./.................")
        for (j in 0..3) line(x + j, gy - 1, x + 7 - j, wing + j, if (j == 1) 'b' else 'i')
        line(x + 2, gy - 1, x + 5, wing + 2, 'n')
    }

    private fun Stage.first(x: Double) {
        val bird = variant % 2 != 0
        val carry = !bird && invited
        val flick = if (bird) invited else !invited
        val release = if (bird) .4945 else .488
        val place = when {
            flick -> release + .053
            bird -> .558
            else -> .628
        }
        val lift = phase(.22, .365) - phase(.586, .67)
        val follow = phase(.395, .48) - phase(.59, .68)
        var nx = x + 13 + 2 * lift
        var ny = 209 - 8 * lift
        var fx = x + 7 - follow
        var fy = 208 - 5 * follow
        val root = x - 3
        var gx = root
        var gy = 205.0
        val caught = if (bird) .45 + sqrt(16 / grainG) / 16 else .40
        if (bird) {
            val u = 1 - push(1 - linear(.115, .43))
            val give = if (invited) .45 else place
            val swoop = if (invited) 0.0 else phase(.45, give)
            val away = linear(give, give + .265)
            val bx = 123 + 135 * (1 - u) - 18 * swoop - 151 * push(away)
            val by = 191 - 46 * (1 - u) - 10 * sin(PI * u) - 6 * sin(PI * swoop) + 14 * swoop -
                62 * away - 18 * sin(PI * away)
            if (away < 1) swallow(bx, by, .45 + .55 * phase(.28, .41))
            if (t < give) {
                gx = bx
                gy = by
            } else if (t < caught) {
                val fall = sec - 16 * give
                gx = 123.0
                gy = 191 + .5 * grainG * fall * fall
            }
            if (!invited) {
                // Duck under the passing bill, then peer back at the new leaves.
                val duck = phase(.45, .506) - phase(.558, .596)
                ny += 9 * duck
                fy += 7 * duck
            }
        } else {
            val u = linear(.055, caught)
            if (u < 1) {
                // The samara turns broadside: the last sweep loses horizontal speed only.
                gx = 123 - 139 * push(1 - u) + 8 * (1 - u) * sin(6 * PI * u)
                gy = 107 + 92 * u + 3 * sin(4 * PI * u)
            }
        }

        if (!bird && t >= caught && t < .45) {
            val u = linear(caught, .45)
            ny += 18 * u * (1 - u) * (1 - u)
            gx = nx
            gy = ny - 2
        }
        if (carry) {
            // Both eyes touch the sprout at the relay. The second retracts behind the shell.
            val meet = phase(.507, .562)
            val nest = phase(.572, place)
            val hand = phase(.562, .638)
            if (t < place) {
                gx = 123 - 7 * meet - 11 * nest
                gy = 199 - 3 * meet + 9 * nest
            }
            nx = 123 - 5 * meet + 5 * hand
            ny = 201 - 3 * meet + 10 * hand
            fx = x + 6 - 9 * nest * (1 - phase(place, .678))
            fy = 203 - 5 * meet + 9 * nest
            val rest = phase(.642, .682)
            nx += (x + 13 - nx) * rest
            ny += (209 - ny) * rest
            fx += (x + 7 - fx) * rest
            fy += (208 - fy) * rest
        } else if (flick && t >= max(.45, caught)) {
            val flight = 16 * (place - release)
            val vx = -16 / flight
            val vy = launchY(7.0, flight)
            val age = sec - 16 * release
            val k = thrust(age)
            val load = linear(max(.45, caught), release - .2 / 16)
            val weight = if (bird) load * (2 - load) else load * load * (3 - 2 * load)
            val relax = phase(release + .005, .576)
            nx += (121 + vx * k - nx) * weight * (1 - relax)
            ny += (200 + vy * k - ny) * weight * (1 - relax)
            if (age < 0) {
                gx = nx
                gy = ny - 2
            } else if (t < place) {
                gx = 121 + vx * age
                gy = 198 + age * (vy + .5 * grainG * age)
            }
        }
        if (!bird && t < .465) {
            val u = linear(.055, caught)
            val fold = 1 - phase(.40, .465)
            if (fold > 0) {
                val vx = gx + 10 * cos(10 * PI * u) * fold
                val vy = gy - 9 * fold
                line(gx, gy - 1, vx, vy, 'i')
                line(gx, gy - 2, vx, vy - fold, 'o')
                line(gx, gy - 3, vx, vy - 2 * fold, 'f')
                line(gx, gy - 4, vx, vy - 3 * fold, 'j')
            }
        }
        if (t >= place && flick) gy += seat(sec - 16 * place)
        val tend = phase(place, place + .048) - phase(.646, .708)
        bento(x, nx, ny, fx + tend, fy - 4 * tend, t in .45.. .68 || (!bird && t < .34),
            t in place..(place + .012) || (flick && t in (release - .012)..release), t > place)
        val grow = if (carry) phase(.45, .515) else phase(place + .009, place + .093)
        shoot(gx, gy, grow)
    }

    private fun Stage.beetle(x: Double, y: Double, d: Int, lift: Double, asleep: Boolean = false) {
        if (lift > 0) {
            val beat = sin(27 * sec)
            for (wing in -1..1 step 2) {
                val end = x + wing * (5 - beat) * lift
                val tip = y - 3 - (4 + 3 * beat) * lift
                line(x, y - 2, end, tip, 'i')
                line(x + wing, y - 2, end + wing, tip, 'l')
                line(x + wing, y - 2, end + wing, tip + 1, 'w')
            }
        }
        sprite(x, y, "..iii..../.irfrii../irirrrri./irririiri/.iaaaiwii/..ii.ii..", d)
        if (asleep) dot(x + d * 2, y - 1, 'i')
    }

    private fun Stage.inchworm(x: Double, topX: Double, topY: Double) {
        // One coordinate measured along the shell, stem and petal. Only the last
        // stretch forks. The tail has to reach the lip before paying out silk.
        val climb = 8 + 32 * linear(.082, .442)
        val rim = if (invited) 7.2 * phase(.45, .546) else 11.5 * phase(.45, .588)
        val pay = if (invited) phase(.546, .616) else 0.0
        val wrap = if (invited) phase(.607, .691) else 0.0
        val lip = topX - 6
        val age = max(0.0, sec - 17 * .546)
        val swing = -pay * (2.4 * sin(4 * age) * exp(-age * .48) + 2 * arc(.682, .78))
        val drop = 5.5 * pay
        if (pay > 0) {
            line(lip, topY + 1, lip + swing * .5, topY + 1 + drop + 4 * wrap, 'm')
            line(lip - 1, topY + 1, lip - 1 + swing * .5, topY + 1 + drop + 4 * wrap, 'f')
        }
        for (i in 4 downTo 0) {
            val creep = (1 - phase(.398, .44)) * sin(climb * .93 - i * 1.1)
            val s = climb + rim - i * 1.8 + .37 * creep
            val a = ((s - 8) / 10).coerceIn(0.0, 1.0) * PI * .5
            var px = x - 2 - 7 * cos(a) - max(0.0, 8 - s) * .35
            var py = 212 - 7 * sin(a) + max(0.0, 8 - s)
            if (s > 18) {
                val u = ((s - 18) / 18).coerceAtMost(1.0)
                val edge = ((s - 36) / 4).coerceIn(0.0, 1.0)
                px = x - 2 + (topX - x) * u * u - 4 * edge
                py = 205 + (topY + 5 - 205) * u - 4 * edge
            }
            if (s >= 40) {
                if (invited) {
                    px = lip + swing * (1 - i * .1)
                    py += s - 40 + drop + i * .82 * wrap
                } else {
                    px = lip + max(0.0, s - 45)
                    py -= min(5.0, s - 40)
                }
            }
            py -= abs(creep)
            rect(px - 1, py - 2, 3, 3, 'i')
            rect(px - 1, py - 2, 2, 2, if (i == 0) 'y' else if (i % 2 == 0) 'g' else 't')
            if (i == 0) {
                dot(px, py - 2, 'i')
                dot(px - 1, py - 3, 'i')
            }
        }
        if (wrap > 0) {
            val bottom = topY + 8.2 + drop
            for (j in 0 until (8 * wrap).roundToInt()) {
                val w = if (j == 0 || j == 7) 1 else if (j in 2..5) 3 else 2
                val left = lip + swing * (1 - j * .05) - w
                rect(left, bottom - j, 2 * w + 1, 1, 'i')
                rect(left + 1, bottom - j, 2 * w - 1, 1, if (j % 2 == 0) 'f' else 'h')
                if (w > 1) dot(left + 2, bottom - j, 'w')
            }
        }
    }

    private fun Stage.shelter(x: Double) {
        val silk = variant % 2 != 0
        val lift = if (!silk && invited) phase(.487, .536) else 0.0
        val up = if (!silk && invited) phase(.536, .594) else 0.0
        val round = if (!silk && invited) phase(.594, .684) else 0.0
        val grow = phase(.112, .344)
        val root = x - 3
        val lean = if (silk) -9 * (phase(.405, .507) - phase(.60, .724)) else
            10 * phase(.409, .487) - if (invited) 5 * (up + round) else 10 * phase(.60, .736)
        val tx = root + lean
        val ty = 198 - 16 * grow + .4 * abs(lean) - 2 * (up - round)
        val steep = phase(.409, .451) - phase(.451, .52) * .5 - phase(.615, .697) * .5
        val prop = if (silk) 0.0 else phase(.35, .464) - phase(.592, .697)
        val px = root + 6 + 6 * grow - 5 * (up - round)
        val rest = 197 - 3 * grow + if (silk) 0.0 else 4 * steep
        val py = rest + (ty + 9 - rest) * lift * (1 - round)
        val watch = phase(.22, .394) - phase(.595, .706)
        bento(x, x + 13 + (px - x - 13) * prop, 209 + prop * (py + 3 - 209),
            x + 7 - 2 * watch, 208 - 5 * watch, watch > .4,
            t in .452.. .463 || (up > .0 && up < .27), t > .51)
        roof(root, tx, ty, px, py, grow, phase(.266, .397))
        if (silk) {
            inchworm(root, tx, ty)
        } else {
            // Feet arrive on the outboard end; the near eye braces it from below.
            // On invitation the leaf acts as a jack. Sail around, not through, the rim.
            val u = 1 - push(1 - linear(.124, .409))
            val around = sin(PI * round)
            val settle = if (invited) 0.0 else phase(.50, .588)
            val bx = 255 - 138 * u - 3 * settle + (px - 117) * u + (tx - px) * round + 12 * around
            val slope = (201 - py) / (px - root)
            val by = 168 + (py - 168) * u - 28 * sin(PI * u) + (ty - 4 - py) * round + 3 * slope * settle
            val wings = 1 - phase(.395, .433) + if (invited) phase(.599, .62) - phase(.662, .696) else 0.0
            beetle(bx, by, -1, wings, t > .59 && (!invited || t > .715))
        }
    }

    private fun Stage.little(sx: Double, greet: Double, dip: Double, reach: Double, carry: Double) {
        // Draw back into the shell before looking out the other side. The sole
        // never gets narrower than the shell and the two eyes disappear behind it.
        val turn = phase(.657, .715)
        val side = 2 * turn - 1
        val out = abs(side)
        val head = sx + 9 * side
        val tail = sx - 8 * side
        val left = min(sx - 5, min(head, tail) - 2)
        val right = max(sx + 5, max(head, tail) + 2)
        val width = (right - left).roundToInt() + 1
        rect(left + 2, 223, width - 4, 4, 'i')
        shadow(sx, 223, width)
        for (i in 0..1) {
            val hand = if (i == 0) 0.0 else reach
            val eyeX = head + side * (if (i == 0) 2 - greet + 2 * reach else -3.0)
            val eyeY = 219 - (5 + 4 * greet - 2 * dip) * out
            val ex = eyeX + hand * (sx - 10 + 10 * carry - eyeX)
            val ey = eyeY + hand * (202 + 11 * carry - eyeY)
            line(head, 219, ex, ey, 'i')
            rect(ex - 1, ey - 1, 3, 3, 'i')
            if (sec % 3.1 > .14 && dip < .6 && t !in .638.. .65) dot(ex, ey, 'w')
        }
        rect(left, 219, width, 4, 'i')
        rect(left + 1, 220, width - 2, 2, 'g')
        rect(head - 2, 217 + dip, 5, 5, 'i')
        rect(head - 1, 218 + dip, 3, 3, 'g')
        dot(head, 219 + dip, 'o')
        for (i in -1..1) dot(sx + i * 3 - cos(sx * .51 - i), 221, 'f')
        sprite(sx, 220 + dip, smallShell)
    }

    private fun Stage.airGift(root: Double, dest: Double, dip: Double) {
        giving(root + 3, 0.0, 0.0, 0.0)
        // Here the passenger, not Bento, winds the spring back towards the tail.
        val flight = 18 * (.562 - .5)
        val vx = 34 / flight
        val vy = launchY(30.0, flight)
        val age = sec - 9
        val k = if (invited) -.1 else thrust(age)
        val load = phase(.342, .45)
        val reset = if (invited) phase(.483, .565) else phase(.505, .559)
        val recoil = if (invited) 0.0 else 6 * arc(.505, .559) - 2 * arc(.559, .61)
        val tx = root + (-6 + vx * k) * load * (1 - reset) + recoil
        val ty = 182 + (3 + vy * k) * load * (1 - reset) + .38 * abs(recoil)
        roof(root, tx, ty, root + 12, 194.0)
        var gx = tx + 4
        var gy = ty - 4
        val land = if (invited) .607 else .562
        if (t >= land) {
            gx = dest
            gy = 211 + dip
        } else if (invited && t >= .457) {
            // Lift clear of the petals first, level off, then lower the grain between the feet.
            val u = phase(.478, .586)
            gx = 103 - vx * .1 + (34 + vx * .1) * u
            gy = 181 - vy * .1 - 17 * phase(.457, .505) + (47 + vy * .1) * phase(.517, land)
        } else if (!invited && age >= 0) {
            gx = 103 + vx * age
            gy = 181 + age * (vy + .5 * grainG * age)
        }
        val u = 1 - push(1 - linear(.092, .342))
        val leave = if (invited) .615 else .456
        val away = linear(leave, leave + .23)
        if (away < 1) {
            var bx = -14 + (gx + 14) * u
            var by = 165 + (gy - 3 - 165) * u - 20 * sin(PI * u)
            if (t >= leave) {
                bx = if (invited) 137 + 128 * push(away) else 103 - vx * .1 - 123 * push(away)
                by = (if (invited) 208.0 else 178 - vy * .1) - 62 * away - 14 * sin(PI * away)
            }
            val wings = 1 - phase(.328, .368) + phase(.45, .47)
            beetle(bx, by, if (invited || t < leave) 1 else -1, wings)
        }
        shoot(gx, gy, phase(land + .01, land + .089))
    }

    private fun Stage.leafGift(root: Double, dest: Double, dip: Double, carry: Double) {
        // Roll over the rim. Once detached the grain and blade have independent
        // clocks until the exact impact; then they share one surface again.
        val roll = phase(.391, .45)
        val bow = phase(.285, .391) - phase(.459, .571)
        val topX = root + 11 * bow
        val topY = 182 + 3 * bow
        val caught = .45 + sqrt(24 / grainG) / 18
        val flight = 18 * (.546 - .505)
        val vx = 11 / flight
        val vy = launchY(15.0, flight)
        val age = sec - 18 * .505
        val k = if (invited) -.1 else thrust(age)
        val open = phase(.29, .446)
        val load = linear(caught, caught + .125 / 18)
        val bend = load * (2 - load)
        val hand = if (invited) phase(.501, .551) else 0.0
        val back = if (invited) phase(.557, .624) else phase(.51, .614)
        val padX = root + 12 + (7 * open + (2 + vx * k) * bend * (1 - hand) + 3 * hand) * (1 - back)
        val padY = 194 + (2 * open + (4 * hand + vy * k * (1 - hand)) * bend) * (1 - back)
        val brace = phase(.405, caught) - phase(.51, .557)
        giving(root + 3, padX, padY, brace)
        roof(root, topX, topY, padX, padY)
        var gx = padX
        var gy = padY
        when {
            t < .45 -> {
                gx = topX + 4 + 4 * roll
                gy = topY - 4 + 3 * roll * roll
            }
            t < caught -> {
                val fall = sec - 18 * .45
                gx = 124.0
                gy = 184 + .5 * grainG * fall * fall
            }
            invited && t >= .551 -> {
                gx = dest - 10 * (1 - carry)
                gy = 200 + 11 * carry
            }
            !invited && t >= .546 -> {
                gx = dest
                gy = 211 + dip
            }
            !invited && age >= 0 -> {
                gx = 126 + vx * age
                gy = 196 + age * (vy + .5 * grainG * age)
            }
        }
        shoot(gx, gy, if (invited) phase(.485, .545) else phase(.556, .646))
    }

    private fun Stage.giving(x: Double, px: Double, py: Double, brace: Double) {
        val answer = phase(.29, .374) - phase(.408, .456) + phase(.608, .637) - phase(.653, .688)
        val look = phase(.414, .491) - phase(.565, .626)
        val nx = x + 13 + 2 * answer
        val ny = 209 + answer - 4 * look
        bento(x, nx + (px - nx) * brace, ny + (py + 3 - ny) * brace, x + 7 - look, 208 - 5 * look,
            look > .4 && variant % 2 == 0, t in .387.. .399 || t in .638.. .65, t > .37)
    }

    private fun Stage.gift(x: Double) {
        val branch = variant % 2 != 0
        // The little one asks first. After the handoff, it repeats the gesture and Bento answers.
        val nod = phase(.268, .35) - phase(.408, .456) + phase(.582, .625) - phase(.651, .67)
        val land = if (branch) .546 else .562
        val dip = if (invited) 0.0 else seat(sec - land * 18)
        val reach = if (branch && invited) phase(.495, .551) - phase(.613, .651) else 0.0
        val carry = if (branch && invited) phase(.557, .613) else 0.0
        val small = cross(261.0, 137.0, 292.0, .362, .718)
        little(small, nod, dip, reach, carry)
        if (branch) leafGift(x - 3, small, dip, carry) else airGift(x - 3, small, dip)
    }

    private fun Stage.garden(index: Int) {
        val x = cross(-23.0, 108.0, 258.0, .336, if (index == 2) .726 else .68)
        focus(x, 213)
        when (index) {
            0 -> first(x)
            1 -> shelter(x)
            2 -> gift(x)
        }
    }

    private val hats = arrayOf(
        "....iiii...../...irorri..../..irrrrrri.../..iaaayaai.../irrrrrrrrrrri",
        "....iiii...../...iyfyyi..../..iyyyoyyi.../..iaaaraai.../iyyyyyyyyyyyi",
        "...iiiiii../..ibbbbli../..inonnni../.ibbbbbbbbi",
    )
    private val coats = arrayOf(
        ".irfyri./.irrori./.ioryri./.iryrri./.iaaaai.",
        "..ivvi../.iprvpi./.ivvvvi./ipvpvpvi/ivvvvvvi",
        ".ibblbi./.iblbbi./.ibblbi./.iblbbi./.innnni.",
    )

    private fun Stage.arm(shoulder: P, hand: P, sleeve: Char) {
        val x = (shoulder.x + hand.x) * .5
        val y = (shoulder.y + hand.y) * .5 + 1
        line(shoulder.x, shoulder.y + 1, x, y + 1, 'i')
        line(shoulder.x, shoulder.y, x, y, sleeve)
        line(x, y, hand.x, hand.y, 'h')
        rect(hand.x - 1, hand.y - 1, 2, 2, 'f')
    }

    private fun Stage.coat(body: P, d: Int, who: Int) {
        sprite(body.x, body.y - 5, coats[who], d)
        sprite(body.x, body.y - 10, ".iiii../ikkkki./ikhhihi/.ihhhhi/..ihhi.", d)
        if (who == 1) {
            rect(body.x - 3 * d, body.y - 11, 2, 4, 'k')
            dot(body.x - 3 * d, body.y - 8, 'r')
        }
    }

    // Each planted shoe keeps a world coordinate for six pixels, including on the way back.
    private fun Stage.walk(x: Double, floorY: Double, lift: Double = 0.0, side: Int = 1): P {
        val step = abs(sin(PI * x / 6))
        val hipY = floorY - 5 - .64 * step - .75 * lift
        shadow(x, floorY, 10)
        for (d in -1..1 step 2) {
            val start = 3.0 * d
            val heel = start + 12 * floor((x - start + 3) / 12)
            val u = ((x - heel - 3) / 6).coerceIn(0.0, 1.0)
            val kick = if (side == d) lift else 0.0
            val shoe = heel + 12 * u * u * (3 - 2 * u) - 2.5 * d * kick
            val y = floorY - 2.2 * sin(PI * u) - 3.8 * kick
            line(x + d, hipY, shoe, y - 1, 'n')
            rect(shoe - 1, y - 1, 3, 2, 'i')
            rect(shoe - 1, y - 1, 2, 1, 'j')
        }
        return P(x, hipY + 5)
    }

    private fun Stage.wheel(x: Double, y: Double, theta: Double) {
        sprite(x, y + 2, ".iii./innni/inyni/innni/.iii.")
        dot(x + 1.7 * cos(theta), y + 1.7 * sin(theta), 'f')
    }

    // The long, bent sunshades on the left and the setbacks under the aerial on
    // the right slide through the same slot. Reserve the dark lower storeys for the train.
    private fun Stage.city(x: Double, wind: Double) {
        for (i in 0..5) {
            val left = x - 22 + 7 * i
            val full = when (i) { 0 -> 21; 1 -> 23; 2 -> 15; 3 -> 18; 4 -> 27; else -> 14 }
            val height = (full * ((wind - i * .046) / .77).coerceIn(0.0, 1.0)).roundToInt()
            if (height == 0) continue
            val top = 144 - height
            rect(left, top, 8, height, 'i')
            rect(left + 1, top + 1, 6, height - 1, if (i % 2 == 0) 'n' else 's')
            if (i == 4) {
                rect(left - 1, top + 4, 10, max(0, height - 4), 'i')
                rect(left, top + 5, 8, max(0, height - 5), 'n')
            }
            for (j in 1 until height step 3) {
                if (i < 2) {
                    line(left, top + j, left + 7, top + j - i, if (j == 4) 'f' else 'c')
                } else {
                    for (k in 0..1) rect(left + 1 + 3 * k, top + j, 2, 1, if ((j + k + i) % 3 == 0) 'y' else 'b')
                }
            }
        }
    }

    private fun Stage.bridgeLift() = if (invited) phase(.45, .516) - phase(.707, .77) else 0.0

    private fun Stage.viaduct(x: Double, wind: Double) {
        val raise = bridgeLift()
        val level = ((7 + 9 * raise) * wind).roundToInt()
        if (level == 0) return
        val rail = 144 - level
        val screen = min(14, (wind * 16).roundToInt())
        rect(x - 17, 144 - screen, 35, screen, 'n')
        rect(x - 17, 143, 35, 1, 'c')
        for (d in -1..1 step 2) {
            val end = x + d * 16
            rect(end - 1, rail, 3, level, 'a')
            rect(end, rail, 1, level, 'o')
            line(end, rail, end - d * 4, min(143, rail + 4), 'r')
        }
        rect(x - 17, rail, 35, min(3, level), 'a')
        rect(x - 17, rail, 35, 1, 'f')
        if (level > 1) rect(x - 17, rail + 1, 35, 1, 'r')

        // The portals mask both tracks. Only the cab, not the whole car, enters on green.
        val front = -18 + (50 * linear(.516, .707)).roundToInt()
        val y = if (invited) 142 else rail - 1
        for (i in 0..16) {
            val z = front - i
            if (z !in -15..15) continue
            val cab = if (i > 8) 16 - i else i
            val xx = x + z
            if (cab == 8) {
                rect(xx, y - 2, 1, 2, 'k')
            } else {
                rect(xx, y - 5, 1, 5, 'r')
                if (cab > 0) dot(xx, y - 6, 'w')
                if (cab in 1..2 || cab in 4..6) rect(xx, y - 5, 1, 2, 'l')
                if (cab == 2 || cab == 6) rect(xx - 1, y, 2, 1, 'i')
                if (i == 0) dot(xx, y - 2, 'y')
            }
        }
        val station = (wind * 17).roundToInt()
        for (d in -1..1 step 2) {
            val left = x + 19 * d - 3
            rect(left, 144 - station, 7, station, 'i')
            rect(left, 144 - station, 7, min(2, station), 'h')
            rect(left + 3 - 2 * d, 144 - station, 1, station, 'j')
            if (station > 6) {
                val go = if (d < 0) t in .49.. .65 else t in .60.. .713
                rect(left + 2, 147 - station, 3, 2, if (go) 'g' else 'r')
            }
        }
    }

    private const val towStart = .711

    private fun Stage.airship(x: Double, wind: Double) {
        // Crank the last five pixels into the path of the hook. After contact the
        // spring mast and the pendulum share the 25 px/s of forward momentum.
        val latch = .59
        val hit = invited && t >= latch
        val dt = max(0.0, (t - latch) * 16)
        val flex = if (hit) 1.6 * sin(6 * dt) * exp(-1.8 * dt) else 0.0
        val extend = if (invited) 5 * phase(.45, latch) else 0.0
        val mast = P(x + 8 + flex, 144 - 31 * wind - extend + abs(flex) * .4)
        if (mast.y < 144) {
            line(x + 8, 144, mast.x, mast.y, 'i')
            line(x + 9, 144, mast.x + 1, mast.y, 'h')
            rect(mast.x - 2, mast.y, 5, 2, 'a')
            rect(mast.x - 1, mast.y, 3, 1, 'y')
        }
        val hook = if (hit) mast else P(128 + 400 * (t - latch), 104 + 4 * exp(-95 * (t - latch).pow(2)))
        if (hook.x !in -18.0..266.0) return
        val tow = if (hit) phase(towStart, towStart + .08) else 0.0
        val lead = if (hit) 2 + 4 * sin(3.85 * dt) * exp(-.90 * dt) - 9 * tow else 2.0
        val gondola = hook.shift(lead, -sqrt(81 - lead * lead))
        stroke(gondola, hook, 'i')
        line(hook.x - 2, hook.y - 1, hook.x - 2, hook.y + 1, 'k')
        rect(hook.x - 2, hook.y + 1, 3, 1, 'o')
        dot(hook.x, hook.y, 'f')
        sprite(gondola.x, gondola.y,
            ".......iiiiiiiiiii...../rr...iifyyyyyyyyyyii.../.rriiffffffffffffffii../..irryyyyyyyyyyyyyyyii./iairrrrrrrrrrrrrrrrrrri/..irroooooooooooooooii./.rr..iiyyyyyyyyyyyii.../rr.....iiiiiiiiiii...../.........k.....k......./.........innnnni......./..........iyiyi........")
        val motor = if (hit) 16 * latch + (1 - exp(-3 * dt)) / 3 else sec
        val rotor = (2 * sin(motor * 14)).roundToInt()
        line(gondola.x - 12, gondola.y - 6 - rotor, gondola.x - 12, gondola.y - 6 + rotor, 'f')
    }

    private fun Stage.anniversary() {
        val train = variant % 2 == 0
        val towing = !train && invited
        val x = cross(-31.0, 120.0, 286.0, .276, if (towing) towStart else .759)
        val fold = when {
            towing -> 0.0  // Keep the tower braced all the way off stage.
            train && !invited -> phase(.716, .848)
            else -> phase(.766, .873)
        }
        val wind = phase(.277, .425) - fold
        val gear = when {
            train -> .75 * bridgeLift() + phase(.432, .516) + 2 * linear(.516, .707)
            towing -> phase(.45, .59) + .25 * phase(.655, towStart)
            else -> 0.0
        }
        val angle = 2 * PI * (2 * wind + gear)
        val look = if (train) arc(.455, .736) else phase(.344, .46) - phase(.684, .745)
        val wave = if (!train && !invited) phase(.535, .603) - phase(.68, .737) else 0.0
        val brace = if (!train && invited) arc(.59, .65) else 0.0
        val handle = P(x - 29, 141.0)
        val body = walk(x - 36, 150.0).shift(.8 * cos(angle) - look - brace, -.9 * look + 1.5 * brace)
        val palm = handle.shift(-2.6 * sin(angle), -2.6 * cos(angle))
        val hand = palm.to(body.shift(6 + sin(12 * sec) * .9, -16.0), wave)
        focus(body.x, body.y - 9)
        shadow(x, 150, 47)
        line(handle.x - 1, handle.y + 2, x - 21, 146, 'k')
        wheel(handle.x, handle.y, -angle - PI / 2)
        stroke(handle, palm, 'y')
        arm(body.shift(-2.0, -8.0), handle.shift(-1.0, 2.0), 'a')
        coat(body, 1, 0)
        sprite(body.x, body.y - 14, "..iiiiii../.irrrrori./.iaaayaaai/irrrrrrrri")
        arm(body.shift(2.0, -8.0), hand, 'r')
        city(x, wind)
        if (train) viaduct(x, wind) else airship(x, wind)
        rect(x - 24, 144, 49, 3, 'a')
        rect(x - 24, 144, 49, 1, 'y')
        for (i in -1..1 step 2) wheel(x + i * 17, 148.0, x / 2.5)
        line(x, 146, x + 3 * cos(angle), 146 + sin(angle), 'h')
    }

    private fun Stage.pennants(a: P, b: P, spread: Double) {
        // Folded tails unfurl at their own knots. The gust reaches them from the left.
        var prevX = a.x
        var prevY = a.y
        for (j in 1..20) {
            val u = j / 20.0
            val gust = sin(sec * 3 - 7 * u)
            val x = a.x + (b.x - a.x) * u
            val y = a.y + (b.y - a.y) * u + 4 * u * (1 - u) * (6 + gust - 2.5 * spread)
            line(prevX, prevY, x, y, 'h')
            prevX = x
            prevY = y
            if (j % 2 != 0 || j == 20) continue
            val w = (1 + ((spread - .03 * j) * 2.5).coerceIn(0.0, 1.0)).roundToInt()
            val ink = "rytv"[j / 2 % 4]
            val hem = x + 1.25 * gust
            rect(x - w, y + 1, 2 * w + 1, 3, 'i')
            rect(x - w, y + 1, 2 * w, 2, ink)
            rect(hem - w, y + 3, 2 * w + 1, 1, ink)
            dot(hem - w, y + 4, ink)
            dot(hem + w, y + 4, ink)
            dot(x - w, y + 1, 'f')
        }
    }

    private fun fairLaunch(i: Int) = if (i == 0) .494 else .518
    private fun fairLand(i: Int) = if (i == 0) .590 else .586

    private fun Stage.fairThrow(home: P, town: Double, d: Int, i: Int, sleeve: Char) {
        val launch = fairLaunch(i)
        val receive = fairLand(1 - i)
        val mark = P(town + 26 * d, 132.0)
        val span = (fairLand(i) - launch) * 15
        val other = (receive - fairLaunch(1 - i)) * 15
        // The palm accelerates for .12 s, then yields for the same interval on
        // reception. Its endpoint velocities are those of the incoming/outgoing hat.
        val windup = launch - .008
        val take = receive + .008
        val out = linear(windup, launch)
        val into = 1 - linear(receive, take)
        val toss = mark.shift(d * 52 / span * .06, 52 * span * .06)
        val held = mark.shift(-d * 52 / other * .06, 52 * other * .06)
        val brim = when {
            t < windup -> home.to(toss, phase(.45, windup))
            t < launch -> toss.to(mark, out * out)
            t < receive -> mark.shift(-d * arc(launch, receive), 4 * arc(launch, receive))
            t < take -> held.to(mark, into * into)
            else -> held.to(home, phase(take, .651))
        }
        val reach = phase(.383, .444) - phase(.657, .703)
        val onHead = 1 - phase(.45, windup) + phase(take, .651)
        val palm = home.shift(-4.0 * d, 8.0).to(brim.shift(-4 * d * onHead, 0.0), reach)
        arm(home.shift(-2.0 * d, 6.0), palm, sleeve)
        when {
            t < launch -> sprite(brim.x, brim.y, hats[1 - i])
            t >= receive -> sprite(brim.x, brim.y, hats[i])
        }
    }

    private fun Stage.fairBows(home: P, d: Int, who: Int, start: Double, bend: Double, sleeve: Char) {
        // Lift clear of the forehead before sweeping the brim down and out.
        val lift = phase(start, start + .023) - phase(start + .103, start + .125)
        val reach = phase(start + .019, start + .046) - phase(start + .079, start + .106)
        val hat = home.shift(-d * 9 * reach, -3 * lift + 10 * bend)
        val grip = phase(.383, .444) - phase(.687, .717)
        val palm = home.shift(-4.0 * d, 8.0).to(hat.shift(-d * (4 - 6 * reach), 0.0), grip)
        arm(home.shift(-2.0 * d, 6.0), palm, sleeve)
        sprite(hat.x, hat.y, hats[who])
    }

    private fun Stage.fair() {
        val dance = variant % 2 != 0
        val swap = invited && dance
        val town = cross(-39.0, 120.0, 268.0, .334, .727)
        val spread = phase(.166, .334) - phase(.727, .985)
        val dist = 12 + 18 * spread
        val stand = phase(.33, .368) - phase(.702, .727)
        val left = town - dist - 6
        val right = town + dist + 6
        val y = 147 + 3 * stand
        val sway = sin(sec * 4) * (1 - stand) * 1.6
        val a = P(left + sway, y - 31)
        val b = P(right - sway, y - 31)
        for (d in -1..1 step 2) {
            val post = P(if (d < 0) left else right, y)
            val top = if (d < 0) a else b
            line(post.x - 1, post.y, top.x - 1, top.y, 'k')
            stroke(post, top, 'h')
            rect(top.x - 1, top.y - 1, 3, 2, 'y')
            rect(post.x - 1, post.y - 1, 3, 2, 'j')
        }
        pennants(a, b, spread)
        val meet = if (dance) phase(.365, .443) - phase(.623, .702) else 0.0
        val toss = !dance && invited
        val release = if (dance) phase(.339, .368) - phase(.695, .722) else 0.0
        val hands = if (!dance) 0.0 else if (swap) 1 - phase(.45, .479) else
            phase(.416, .443) - phase(.623, .65)
        val turn = if (swap) phase(.457, .516) - phase(.516, .607) else 0.0
        for (i in 0..1) {
            val d = if (i == 0) -1 else 1
            val who = 1 - i
            val side = if (swap && t >= .516) -d else d
            val x = if (swap) town + d * (6 - (6 + dist) * phase(.47, .644))
                    else town + d * (dist - 24 * meet)
            val face = when {
                t < .335 || t > .72 -> 1
                swap && t >= .472 -> d
                else -> -d
            }
            val floor = 150 + (if (who == 1) -4.5 else 1.5) * turn
            // The raised shoe falls onto the beat; only then does the knee give.
            var stamp = 0.0
            var knee = 0.0
            if (dance && !swap) {
                for (j in 0..1) {
                    val beat = .457 + .041 * i + .082 * j
                    val fall = linear(beat + .020, beat + .036)
                    stamp += phase(beat, beat + .020) - fall * fall
                    knee += arc(beat + .036, beat + .052)
                }
            } else if (toss) {
                val launch = fairLaunch(i)
                val receive = fairLand(1 - i)
                knee = arc(.45, launch) - 1.1 * arc(launch - .008, launch + .019) +
                    1.6 * arc(receive, receive + .031)
            }
            val start = .45 + .109 * i
            val bend = if (dance || toss) 0.0 else
                phase(start + .040, start + .060) - phase(start + .066, start + .085)
            val body = walk(x, floor, stamp, side).shift(d * (hands + stamp - 2 * bend), 2 * bend + knee)
            if (who == 1) focus(body.x, body.y - 9)
            val bar = P(if (side < 0) left + sway * .2 else right - sway * .2, y - 8.0)
            val elbow = if (swap) d * (1 - 2 * phase(.481, .55)) else d.toDouble()
            val grip = bar.to(body.shift(4.0 * elbow, -5.0 - 4 * stamp), release)
            arm(body.shift(2.0 * elbow, -8.0), grip, if (who == 1) 'p' else 'a')
            coat(body, face, who)
            val home = body.shift(0.0, -14.0)
            val sleeve = if (who == 1) 'v' else 'r'
            when {
                dance -> {
                    val near = body.shift(-4 * elbow, -6 - 3 * meet - 3 * turn)
                    val hand = near.to(P(town, 140.0), hands)
                    arm(body.shift(-2 * elbow, -8.0), hand, sleeve)
                    sprite(home.x, home.y, hats[who])
                }
                toss -> fairThrow(home, town, d, i, sleeve)
                else -> fairBows(home, d, who, start, bend, sleeve)
            }
        }
        // Two throws at the same scale (104 px/s²). Flight is linear in time,
        // not eased. Both hats pass in front of the garland, on different arcs.
        if (toss) for (i in 0..1) {
            val launch = fairLaunch(i)
            val land = fairLand(i)
            if (t < launch || t >= land) continue
            val span = (land - launch) * 15
            val u = linear(launch, land)
            val x = town + (if (i == 0) -26 else 26) * (1 - 2 * u)
            sprite(x, 132 - 52 * span * span * u * (1 - u), hats[1 - i])
        }
    }

    private fun Stage.lamp(z: P, wet: Double, open: Double) {
        if (wet > 0) {
            val drift = sin(sec * 4 + .11 * z.x)
            line(z.x - 4, z.y, z.x + 3, z.y, 'c')
            line(z.x - 4 - 4 * wet, z.y + 1, z.x - 4, z.y + 1, 'l')
            rect(z.x - 2 + drift, z.y + 2, 5, 1, if (open > .5) 'r' else 'o')
            if (wet > .35) rect(z.x - 1 - drift, z.y + 3, 3, 1, 'y')
            if (wet > .7) dot(z.x + drift, z.y + 5 - open, 'f')
        }
        if (open < .12) {
            sprite(z.x, z.y, "..kkk../.irori./.oywyo./.oyfyo./.rooor./iiaaaii/.ikkki.")
            return
        }
        // The folded paper opens in three silhouettes around the same bright wick.
        val cup = when {
            open < .35 -> "..iii../.iryri./ivfwfvi/iroyori/.rooor./iiaaaii/.ikkki."
            open < .68 -> "..i...i../.iviwivi./.irfyfri./iivryrvii/.iaoroai./.iaaaaai./..ikkki.."
            else -> "...i...i.../..ivi.ivi../i.ivfwfvi.i/ivrrfyfrrvi/.iavryrvai./..iaaaaai../...ikkki..."
        }
        sprite(z.x, z.y, cup)
    }

    // One slot per 11 px of travel. A pawl feeds the folded stack; the last part
    // of the slide cancels the boat's speed, leaving the cup almost still on the lake.
    private fun Stage.tow(boat: P, peak: P, reel: Double) {
        val slip = boat.shift(-24.0, 0.0)
        val rack = slip.shift(11 / 1.2, -7.0)
        stroke(rack, slip, 'h')
        line(rack.x, rack.y + 1, slip.x, slip.y + 1, 'j')
        line(rack.x + 3, rack.y - 6, rack.x + 3, rack.y + 1, 'k')
        var prev = peak
        var prevTop = peak.y
        var wet = -1.0
        for (i in 0..5) {
            val entry = .205 + 11 * (6 - i) / 324.0
            val age = (t - entry) * 16
            val feed = age * 20.25 / 11 + 1
            val z: P
            val contact: Double
            val fold: Int
            if (age < 0) {
                val u = max(0.0, feed)
                val down = u * (.8 + .2 * u)
                z = P(rack.x - down * (rack.x - slip.x), rack.y + min(0.0, feed) + 7 * down)
                contact = -1.0
                fold = (5 * u).roundToInt()
            } else {
                // Each cup first drifts, then the last ten pixels of slack are taken up.
                val travel = boat.x - hullX(entry)
                val limit = 6.0 + 11 * i
                val slack = (limit + 5 - travel).coerceIn(0.0, 10.0)
                val chain = min(travel, limit - slack * slack / 20) - reel * 49
                if (chain >= 0) {
                    val bob = .5 * (sin(chain * .26 + sec * 3) - sin(sec * 3)) * min(1.0, age * 3)
                    val settle = .95 * sin(16 * age) * exp(-5 * age)
                    z = slip.shift(-chain, bob + settle)
                    contact = min(1.0, .08 + 7 * age)
                } else {
                    // The leader hoists 43 px along the diagonal; the two aft cups still float.
                    // Buoyancy keeps the tangent level for the first pull off the water.
                    val bend = 2.6 * (1 - exp(chain / 2.6)) * (1 + chain / 43)
                    val up = (-chain - bend) / 43
                    z = P(slip.x + bend + up * (peak.x - slip.x), slip.y + up * (peak.y + 6 - slip.y))
                    if (chain > -5) line(slip.x + chain, slip.y + 1, slip.x + 1, slip.y + 1, 'l')
                    contact = max(0.0, 1 + chain * .5)
                }
                fold = 5
            }
            val top = z.y - fold - 1
            line(prev.x, prevTop, z.x, top, if (z.y < slip.y - 2) 'h' else 'k')
            if (wet >= 0) lamp(prev, wet, 0.0)
            if (contact < 0) {
                rect(z.x - 3, z.y - fold, 7, 2 + fold, 'a')
                rect(z.x - 2, z.y - fold, 5, 1 + fold, if (fold > 2) 'y' else 'o')
                rect(z.x - 1, top, 3, 1, 'k')
                if (fold >= 3) rect(z.x, top + 2, 1, 2, 'w')
            }
            prev = z
            prevTop = top
            wet = contact
        }
        if (wet >= 0) lamp(prev, wet, 0.0)
    }

    private fun Stage.garland(boat: P, peak: P, lower: Double) {
        val recover = if (invited) phase(.65, .757) else 0.0
        val stern = boat.shift(-81.0, -27 + 20 * (lower - recover))
        val near = boat.shift(-21.0, -27 + 20 * (phase(.413, .617) - recover))
        // Pay out the two halyards in sequence. The spar tips, putting the far
        // lamp down first, then continues down a little until the loops hang slack.
        line(near.x, boat.y - 31, near.x, boat.y - 7, 'j')
        line(near.x, boat.y - 31, boat.x - 7, boat.y - 6, 'k')
        line(near.x, boat.y - 7, boat.x - 12, boat.y - 5, 'k')
        stroke(peak, stern, 'h')
        stroke(peak, near, 'h')
        stroke(stern, near, 'k')
        line(stern.x, stern.y + 1, near.x, near.y + 1, 'h')
        for (i in 0..5) {
            val u = (2 + 11 * i) / 60.0
            val x = stern.x + 60 * u
            val y = stern.y + 1 + (near.y - stern.y) * u
            val release = .563 + i * .016
            val free = invited && t >= release
            val open = if (free) phase(release, release + .079) else 0.0
            val reach = y + 8 - boat.y
            val sway = (-reach / 18).coerceIn(0.0, 1.0) * 1.5 * sin(sec * 3.6 + i * .37)
            val loop = if (free) phase(release, release + .027) else 0.0
            line(x, y, x + sway, y + 2 - 2 * loop, 'h')
            val z: P
            val wet: Double
            if (free) {
                // Cruise is linear here. Water drag starts with zero velocity loss,
                // then separates the flowers in both depth and downstream speed.
                val dt = (t - release) * 16
                val lag = (3.2 - .4 * i) * (dt - (1 - exp(-1.35 * dt)) / 1.35)
                val bob = .45 * sin((x - lag) * .315 - 2.8 * sec)
                val drift = (if (i % 2 == 0) 8.5 else 4.0) - i * .6
                z = P(x - lag, boat.y + bob + (168 - boat.y + drift) * open)
                wet = 1.0
            } else {
                val depth = max(0.0, reach)
                val bob = .45 * sin((x + sway) * .315 - 2.8 * sec)
                z = P(x + sway, boat.y + bob + min(0.0, reach) + depth * exp(-3 * depth))
                val slack = min(1.0, depth)
                line(x + sway, y + 2, x + sway - slack, z.y - 6, 'j')
                wet = if (reach < 0) 0.0 else min(1.0, .1 + depth * 2)
            }
            lamp(z, wet, open)
        }
    }

    private fun hullX(u: Double) = -36 + 324 * u + 60 * push(((u - .375) / .625).coerceIn(0.0, 1.0))

    private fun hull(u: Double) = P(hullX(u), 168 + .65 * sin(u * 16 * 2.8))

    private fun Stage.lights() {
        val crane = variant % 2 != 0
        val reel = if (!crane && invited) phase(.46, .693) else 0.0
        val lower = if (crane) phase(.375, .563) else 0.0
        val oar = sec * 3.6
        val boat = hull(t)
        val x = boat.x
        val y = boat.y
        val peak = boat.shift(-4.0, -44.0)
        reflect(x, y, 34)
        line(x - 26, y + 1, x - 9, y + 1, 'c')
        line(x - 22, y + 3, x - 15, y + 3, 'b')
        line(peak.x, y - 6, peak.x, peak.y, 'k')
        line(peak.x + 1, y - 6, peak.x + 1, peak.y, 'h')
        line(peak.x, peak.y + 6, x + 13, y - 6, 'j')
        if (crane) garland(boat, peak, lower) else tow(boat, peak, reel)
        val payout = if (crane) lower + phase(.413, .617) - 2 * (if (invited) phase(.65, .757) else 0.0)
                     else 3 * linear(.205, .205 + 66.0 / 324) - 2 * reel
        val crank = 2 * PI * payout
        wheel(peak.x, peak.y, crank)
        line(peak.x + 1, peak.y, x - 2, y - 11, 'f')
        val hand = boat.shift(-2 + 2 * cos(crank), -11 + 2 * sin(crank))
        val lean = if (crane) arc(.375, .617) else arc(.205, .409) + if (invited) arc(.46, .693) else 0.0
        val body = boat.shift(4 + .9 * sin(oar) - lean, -2 - .9 * lean)
        focus(body.x, body.y - 9)
        wheel(x - 2, y - 11, crank)
        coat(body, -1, 2)
        sprite(body.x, body.y - 14, hats[2], -1)
        arm(body.shift(-2.0, -9.0), hand, 'n')
        for (j in 0..5) {
            val hue = when (j) { 0 -> 'h'; 1, 2 -> 'a'; 3 -> 'r'; else -> 'k' }
            rect(x - 17 + j, y - 5 + j, 36 - j * 2, 1, hue)
        }
        line(x - 15, y, x + 14, y, 'c')
        line(x + 16, y - 4, x + 21, y - 8, 'h')
        for (i in -2..2) dot(x + i * 6, y - 3, 'y')
        // The blade sweeps aft underwater; the grip and blade share one oarlock.
        val pivot = boat.shift(7.0, -5.0)
        val blade = pivot.shift(8 * cos(oar), 5 + 3 * sin(oar))
        val grip = pivot.to(blade, -.55)
        val neck = pivot.to(blade, .64)
        stroke(grip, blade, 'j')
        stroke(neck, blade, 'h')
        line(neck.x + 1, neck.y, blade.x + 1, blade.y, 'h')
        arm(body.shift(2.0, -8.0), grip, 'b')
        if (blade.y >= y) {
            line(blade.x - 3, blade.y, blade.x + 1, blade.y, 'l')
            if (blade.y > y + 1) line(blade.x - 5, blade.y + 1, blade.x - 3, blade.y + 1, 'c')
        }
    }

    override fun play(f: Stage, index: Int) {
        with(f) {
            when (index) {
                0, 1, 2 -> garden(index)
                3 -> anniversary()
                4 -> fair()
                5 -> lights()
            }
        }
    }
}
