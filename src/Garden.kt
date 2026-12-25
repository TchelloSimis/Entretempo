package com.tchellosimis.entretempo

import kotlin.math.*

/** Only the plant crosses chapters: grain, two leaves, then the open flower. */
object Garden : Book {
    override val tales = listOf(
        Tale(
            "Uma carona para o jardim", "Caracol Bento",
            "Bento estica a antena para receber um grão. Como levar o presente até a concha?",
            listOf(
                "A antena verga e lança a semente alada na espiral.",
                "A andorinha enfia o grão na concha com o bico.",
                "O grão brota na ponta da antena. Bento acomoda a muda nas costas.",
                "A andorinha larga o grão e Bento o rebate com a antena.",
            ), "chapter", seconds = 16.0,
        ),
        Tale(
            "O teto de Bento", "Caracol Bento",
            "O broto de duas folhas dá uma flor. Debaixo dela cabe mais um passageiro.",
            listOf(
                "A joaninha se enfia na sombra e segue viagem na folha.",
                "Uma lagarta sobe pela espiral e se aninha na flor.",
                "A joaninha levanta a corola e toma o lugar mais alto.",
                "A lagarta desce por um fio da pétala e tece um casulo.",
            ), "chapter", seconds = 17.0,
        ),
        Tale(
            "Um jardim que anda", "Caracol Bento",
            "Um caracol pequeno estica a antena. Desta vez, é Bento quem tem um grão para dar.",
            listOf(
                "A joaninha solta a flor e o caule lança o grão até a conchinha.",
                "Uma folha amortece a queda e rebate o grão para o pequeno.",
                "A joaninha atravessa o vão com o grão entre as patas.",
                "O grão brota na folha. Bento abaixa o ramo para entregar a muda.",
            ), "chapter", seconds = 18.0,
        ),
        Tale(
            "O quintal de São Paulo", "Célia da maquete",
            "No aniversário da cidade, Célia gira a manivela e levanta São Paulo num carrinho.",
            listOf(
                "O trem vermelho atravessa o vão por cima do viaduto.",
                "Um dirigível passa rente à antena do prédio mais alto.",
                "Célia eleva o viaduto a tempo de o trem passar por baixo.",
                "O dirigível engata no mastro e sai a reboque da maquete.",
            ), "01-25", seconds = 16.0,
        ),
        Tale(
            "Bandeiras no vento", "Nina da quadrilha",
            "Nina e o par fincam dois mastros. As bandeirinhas se abrem para a quadrilha.",
            listOf(
                "Nina tira o chapéu e o par responde à reverência.",
                "Os dois se encontram sob as bandeiras para bater os pés.",
                "Os chapéus cruzam o ar e cada um sai com o chapéu do outro.",
                "Os dois passam de costas um pelo outro e trocam de mastro.",
            ), "06-24", seconds = 15.0,
        ),
        Tale(
            "A primeira luz", "Vigia das lanternas",
            "Na virada, o vigia leva no barco uma fieira de lanternas de papel.",
            listOf(
                "Uma por uma, elas descem a rampa e seguem no rastro do barco.",
                "O vigia baixa o varal aceso até as lanternas beijarem a água.",
                "O vigia puxa a ponta e as lanternas sobem da água até o mastro.",
                "A ponta do varal se solta e as lanternas se abrem em flores na água.",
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
    private const val pip = ".iii./iyfoi/.iji."
    private const val bud = ".iii./irori/iyryi/.imi."
    private const val cup = "..ii.ii../.irrirri./irooyoori/.irryrri./..imimi.."
    private const val bloom =
        ".....iii...../..iiirrriii../.irrfryrfrri./irooorrrorori/.irrifyyirri./irroiyooiorri/.irrririrrri./..iiirrriii../.....imi....."

    private fun Stage.eye(base: P, tip: P, blink: Boolean, look: Int) {
        stroke(base, tip, 'i')
        stroke(base.shift(1.0, 0.0), tip.shift(1.0, 0.0), 'g')
        rect(tip.x - 1, tip.y - 1, 4, 4, 'i')
        rect(tip.x, tip.y, 2, if (blink) 1 else 2, 'w')
        if (!blink) dot(tip.x + look, tip.y + 1, 'i')
    }

    // The crown is a socket on the spiral, never a second, independently bobbing sprite.
    private fun Stage.bento(x: Double, tip: P, curious: Double): P {
        val pulse = x * .36
        val head = P(x + 9, 216.0)
        val far = P(x + 6 - curious * 3, 209 - 3 * curious + sin(sec * 2.5) * .65)
        val blink = sec % 3.65 < .16
        // The lake's foreground reeds occlude this lip, including on the mirrored bank.
        rect(x - 12, 223, 21, 4, 'i')
        shadow(x - 2, 223, 24)
        eye(head.shift(-2.0, 0.0), far, blink, 0)
        eye(head.shift(1.0, 0.0), tip, blink, 1)
        sprite(x, 223, sole)
        line(x - 10, 221, x - 14 - 1.4 * sin(pulse), 222, 'm')
        for (i in -3..2) {
            val dx = x + i * 3 + sin(pulse + i * 1.3)
            rect(dx, 220, 2, 1, 'f')
        }
        val root = P(x - 3, 205.0)
        sprite(root.x, root.y + 13, spiral)
        return root
    }

    private fun Stage.seed(a: P) = sprite(a.x, a.y, pip)

    private fun Stage.leaf(a: P, b: P, width: Double) {
        // Draw in the local frame of the midrib. The top surface goes through b.
        val n = max(1, abs(b.x - a.x).roundToInt())
        for (i in 0..n) {
            val u = i.toDouble() / n
            val h = (4 * u * (1 - u) * width).roundToInt()
            val z = a.to(b, u)
            rect(z.x, z.y, 1, h + 1, 'm')
            if (h > 0) rect(z.x, z.y, 1, h, 'g')
            if (h >= 2 && u < .71) dot(z.x, z.y, 'f')
        }
        stroke(a.shift(0.0, 1.0), b.shift(0.0, 1.0), 'g')
    }

    private fun Stage.plant(a: P, h: Double, bend: Double, open: Double): P {
        val tip = a.shift(bend, -h)
        if (h > 0) {
            val joint = a.shift(bend * .21, -h * .57)
            val scale = min(h / 7, 1.0)
            stroke(a, joint, 'm')
            stroke(joint, tip, 'm')
            stroke(a.shift(1.0, 0.0), joint.shift(1.0, 0.0), 'g')
            stroke(joint.shift(1.0, 0.0), tip.shift(1.0, 0.0), 'g')
            val fork = a.to(joint, min(1.0, 4.0 / h))
            for (d in -1..1 step 2) {
                leaf(fork, fork.shift(d * 6 * scale, -(3 + d) * scale), 2 * scale)
            }
        }
        seed(a)
        if (open > .03) {
            val rows = if (open < .38) bud else if (open < .76) cup else bloom
            sprite(tip.x, tip.y + if (open < .76) 2 else 4, rows)
        }
        return tip
    }

    // The beak is at (grain.x + 2, grain.y - 1), including on the way back up.
    private fun Stage.swallow(grain: P) {
        val x = grain.x + 9
        val y = grain.y + 2
        val flap = sin(14 * sec)
        line(x + 1, y - 3, x - 3, y - 6 - 4 * flap, 'b')
        sprite(x, y, "....iiii......./...ibwwii...ii./..ibiibbbiii.../yyibbbwbnbbiiii/...iwwwbiii..../....iwwi......./.....ii........")
        for (j in 0..2) line(x + 1 + j, y - 3, x + 6 - j, y - 6 - 6 * flap + j, if (j == 1) 'l' else 'n')
    }

    private fun Stage.first(x: Double) {
        val bird = variant % 2 != 0
        val rest = P(x + 14, 204.0)
        val offered = P(122.0, 202.0)
        val lift = phase(.23, .38)
        val flick = if (bird) invited else !invited
        val bend = if (flick) arc(.45, .49) else 0.0
        val carry = if (!bird && invited) phase(.49, .605) - phase(.615, .695) else 0.0
        val tip = P(x + 13, 209.0).to(rest, lift - phase(.60, .71))
            .shift(-15 * carry, 3 * bend - 4 * sin(PI * carry))
        val root = bento(x, tip, lift - phase(.63, .73))
        val arrival = if (bird) .45 else .405
        val place = when {
            flick -> .59
            bird -> .556
            else -> .605
        }
        val grain: P
        if (bird) {
            // Gliding entry, flare at the eye, then a second stroke to plant or release.
            val u = linear(.13, arrival)
            val flight = P(261.0, 150.0).to(offered, 1 - (1 - u).pow(1.38))
                .shift(0.0, -14 * sin(PI * u) + 2 * sin(5 * PI * u))
            val give = if (invited) .45 else place
            val away = linear(give, .795)
            val beak = if (t < arrival) flight else {
                val perch = if (invited) offered else
                    offered.toss(P(105.0, 205.0), phase(.45, give), 10.0)
                perch.shift(-167 * push(away), -77 * away - 11 * sin(PI * away))
            }
            if (away < 1) swallow(beak)
            grain = if (t < give) beak else if (!invited) root else
                tip.shift(0.0, -2.0).toss(root, linear(.49, place), 12.0)
        } else {
            val u = linear(.055, arrival)
            val flight = P(-16.0, 107.0).to(offered, u)
                .shift(5 * sin(6 * PI * u), 4 * sin(4 * PI * u))
            grain = when {
                t < arrival -> flight
                invited -> tip.shift(0.0, -2.0).to(root, phase(.565, place))
                else -> tip.shift(0.0, -2.0).toss(root, linear(.49, place), 13.0)
            }
            val fold = 1 - phase(.40, .474)
            if (fold > 0) {
                val vane = grain.shift(9 * cos(10 * PI * u) * fold, -7 * fold)
                stroke(grain, vane, 'j')
                stroke(grain.shift(0.0, -1.0), vane.shift(0.0, -2 * fold), 'y')
                stroke(grain.shift(0.0, -2.0), vane.shift(0.0, -3 * fold), 'f')
            }
        }
        val grow = if (!bird && invited) phase(.45, .53) else phase(place, place + .095)
        plant(grain, 7 * grow, grow * sin(sec * 2.5), 0.0)
    }

    private fun Stage.lady(z: P, d: Int, lift: Double) {
        if (lift > .01) {
            val flap = (4 + 2.5 * sin(27 * sec)) * lift
            for (wing in -1..1 step 2) {
                val end = z.shift(wing * 4 * lift, -3 - flap)
                stroke(z.shift(0.0, -2.0), end, 'l')
                stroke(z.shift(wing.toDouble(), -2.0), end.shift(wing.toDouble(), 1.0), 'w')
            }
        }
        sprite(z.x, z.y, "..iii.../irrrii../irirriii/iaariawi/.ii..ii.", d)
    }

    private fun Stage.shelter(x: Double) {
        val silk = variant % 2 != 0
        val side = if (silk) -1 else 1
        val load = phase(.414, .492)
        val raise = if (!silk && invited) phase(.53, .606) else 0.0
        val release = phase(.645, .77)
        val tilt = (load - raise - (1 - raise) * release) * side
        val glance = phase(.29, .42) - phase(.61, .72)
        val root = bento(x, P(x + 13 - 2 * glance, 209 - 4 * glance), glance)
        val stretch = phase(.13, .354)
        val canopy = phase(.306, .426)
        val bend = sin(sec * 2.5) + 11 * tilt
        val h = 7 + 16 * stretch - 6 * abs(tilt)
        val top = plant(root, h, bend, canopy)
        val branch = root.shift(.09 * bend, -7.0)
        val hold = branch.shift(10.0 * side * stretch, (-4 + 3 * load) * stretch)
        if (!silk && stretch > 0) leaf(branch, hold, 3 * stretch)
        if (!silk) {
            val pad = hold.shift(-2.0, 0.0)
            val down = linear(.143, .414)
            val inFlight = P(255.0, 168.0).toss(pad, 1 - push(1 - down), 24.0)
                .shift(0.0, 4 * (1 - down) * sin(down * 4 * PI))
            val path = if (invited) phase(.462, .525) else 0.0
            val climb = if (invited) phase(.61, .698) else 0.0
            // First push on the underside; fly round the rim, not through the flower.
            val under = top.shift(1.0, 8.0)
            val beetle = inFlight.to(under, path).to(top.shift(0.0, -4.0), climb)
                .shift(11 * sin(PI * climb), 0.0)
            val wing = 1 - phase(.398, .431) + if (invited) phase(.45, .473) - phase(.68, .715) else 0.0
            lady(beetle, -1, wing)
        } else {
            // Each segment follows the same route a little later. The rear feet hold on
            // while the head takes the next step, then the body bunches up behind it.
            val edge = top.shift(-4.0, 0.0)
            val hang = if (invited) phase(.525, .612) else 0.0
            val wrap = if (invited) phase(.602, .683) else 0.0
            val strand = edge.shift((-2 + sin(sec * 4)) * hang, 10 * hang)
            if (hang > 0) stroke(edge, strand, 'f')
            for (i in 4 downTo 0) {
                val q = t - i * .014
                fun run(a: Double, b: Double) = ((q - a) / (b - a)).coerceIn(0.0, 1.0)
                val angle = run(.156, .27) * PI / 2
                val knee = root.shift(.21 * bend, -.57 * h)
                val back = root.shift(-8 * cos(angle), 7 - 7 * sin(angle))
                val walk = root.shift(-8 - i * .65, 13.0).to(back, run(.065, .156))
                    .to(knee, run(.27, .368)).to(top, run(.368, .45))
                val rim = if (invited) edge.shift(-i * .8, i * .65) else
                    top.shift(3.0 - i * 1.65, -4.0)
                val z = walk.to(rim, phase(.45, .53))
                    .to(strand.shift(0.0, -i * (1.65 - wrap)), hang)
                val y = z.y - abs(sin(5 * sec + i)) * (1 - wrap)
                rect(z.x - 1, y - 2, 3, 3, 'i')
                rect(z.x - 1, y - 2, 2, 2, if (i == 0) 'y' else if (i % 2 == 0) 'g' else 't')
                if (i == 0) dot(z.x, y - 2, 'i')
            }
            if (wrap > 0) {
                val n = (6 * wrap).roundToInt()
                for (i in 0 until n) {
                    val w = if (i == 0 || i == 5) 1 else 2
                    rect(strand.x - w, strand.y - 5 + i, 2 * w + 1, 1, 'm')
                    rect(strand.x - w, strand.y - 5 + i, 2 * w, 1, if (i % 2 == 0) 'f' else 'g')
                }
            }
        }
    }

    private fun Stage.little(x: Double, hello: Double): P {
        val shell = P(x + 2, 211.0)
        rect(x - 7, 223, 15, 4, 'i')
        shadow(x, 223, 16)
        val turn = phase(.661, .727)
        val d = if (turn < .5) -1 else 1
        val out = abs(turn * 2 - 1)
        val neck = shell.shift(d * 9 * out, 8.0)
        val close = sin(PI * turn)
        for (i in 0..1) {
            val dx = d * (i * 4 - 2 + .35 * hello)
            val a = neck.shift(dx * out, -(5 + hello * 3) * out)
            stroke(neck, a, 'm')
            rect(a.x - 1, a.y - 1, 3, 3, 'i')
            if (sec % 2.8 > .18) dot(a.x, a.y, 'w')
        }
        val tail = shell.x - d * 8 * out
        val left = min(neck.x, tail)
        val w = (abs(neck.x - tail) + 4).roundToInt()
        rect(left - 2, 219 + close, w, 4, 'i')
        rect(left - 1, 220 + close, w - 2, 2, 'g')
        rect(neck.x - 2, neck.y - 2, 5, 4, 't')
        rect(neck.x - 1, neck.y - 2, 3, 3, 'g')
        sprite(shell.x, shell.y + 9, smallShell)
        return shell
    }

    private fun Stage.gift(x: Double) {
        val branch = variant % 2 != 0
        val touch = phase(.285, .39) - phase(.419, .493)
        val thanks = phase(.606, .63) - phase(.64, .666)
        val greet = touch + thanks
        val root = bento(x, P(x + 12 + 2 * greet, 209 + 2 * greet), greet)
        val bx = cross(263.0, 135.0, 306.0, .376, .724)
        val dest = little(bx, greet)
        val slide = if (branch && invited) phase(.546, .624) - phase(.647, .737) else 0.0
        val bow = phase(.295, .462) - if (!branch && !invited) phase(.481, .529) else phase(.604, .736)
        val recoil = if (!branch && !invited) -4 * arc(.529, .599) + 2 * arc(.599, .658) else 0.0
        val lean = 13 * bow + recoil + sin(sec * 2.5)
        val top = plant(root, 23 - 6 * bow - 2 * slide, lean, 1.0)
        val source = top.shift(4.0, -1.0)
        val grain: P
        val grow: Double
        if (branch) {
            // The catching leaf is rooted. Its tip is also the launch/planting socket.
            val lower = root.shift(lean * .18, -8 + 4 * slide)
            val catchUp = phase(.22, .436)
            val recoilLeaf = if (!invited) phase(.526, .555) else 0.0
            val load = phase(.507, .526) - recoilLeaf
            val pad = lower.shift(7 + 9 * catchUp, -4 + 7 * load - 2 * recoilLeaf)
                .to(dest, slide)
            leaf(lower, pad.shift(2.0, 0.0), 3.0)
            grain = if (t < .507) source.toss(pad, linear(.454, .507), 2.5)
                else if (invited && t >= .624) dest
                else if (invited) pad
                else pad.toss(dest, linear(.555, .629), 10.0)
            grow = if (invited) phase(.515, .596) else phase(.63, .723)
        } else {
            val release = if (invited) .467 else .503
            val land = if (invited) .625 else .607
            val across = linear(release, land)
            // Freeze the launch socket at the instant the seed loses contact.
            val spring = ((release - .481) / .048).coerceIn(0.0, 1.0)
            val load = 1 - spring * spring * (3 - 2 * spring)
            val launch = P(109 + load * 13 + sin(18 * release * 2.5), 181 + 6 * load)
            grain = if (t < release) source else launch.toss(dest, across, if (invited) 22.0 else 10.0)
            val lift = if (invited) .632 else .481
            val u = linear(.105, .40)
            val approach = P(-14.0, 178.0).toss(source.shift(0.0, -3.0), 1 - push(1 - u), 22.0)
            val foot = if (invited) grain.shift(0.0, -3.0) else approach
            val away = linear(lift, lift + .23)
            if (away < 1) {
                val start = if (invited) P(137.0, 208.0) else P(122 + sin(18 * lift * 2.5), 184.0)
                val z = if (t < lift) foot else start.shift(145 * push(away), -66 * away - 18 * sin(PI * away))
                val wings = 1 - phase(.39, .414) + phase(.45, .469)
                lady(z, 1, wings)
            }
            grow = phase(land, land + .09)
        }
        plant(grain, 7 * grow, grow * sin(sec * 2.5), 0.0)
    }

    private fun Stage.garden(index: Int) {
        val x = cross(-23.0, 108.0, 266.0, .336, if (index == 2) .762 else .687)
        focus(x, 213)
        when (index) {
            0 -> first(x)
            1 -> shelter(x)
            2 -> gift(x)
        }
    }

    private val hats = arrayOf(
        "....rrr...../...rrorrr.../..irrryrrri./.iaaaaaaaai./rrrrrrrrrrrr",
        "....yyy...../...yyyoyy.../..iyhyyyhi../..iaaaaari../yyyyyyyyyyyy",
        "...iiiiii.../..ibbbbbli../..inonnnni../.ibbbbbbbbi.",
    )
    private val coats = arrayOf(
        ".iryrri./.irrori./.ioryri./.iryrri./.iaaaai.",
        "..ivvi../.iprvpi./.ivvvvi./ipvpvpvi/vvvvvvvv",
        ".ibblbi./.iblbbi./.ibblbi./.iblbbi./.innnni.",
    )

    private fun Stage.arm(shoulder: P, hand: P, sleeve: Char) {
        val elbow = shoulder.to(hand, .5).shift(0.0, 1.0)
        stroke(shoulder, elbow, sleeve)
        stroke(shoulder.shift(0.0, 1.0), elbow.shift(0.0, 1.0), 'i')
        stroke(elbow, hand, 'h')
        rect(hand.x - 1, hand.y - 1, 2, 2, 'f')
    }

    private fun Stage.coat(body: P, d: Int, who: Int) {
        sprite(body.x, body.y - 5, coats[who], d)
        sprite(body.x, body.y - 10, ".iiii../ikkkki./ikihihi/.ikhhhi/..ihhi.", d)
        if (who == 1) {
            rect(body.x - 4 * d, body.y - 11, 2, 4, 'k')
            dot(body.x - 3 * d, body.y - 8, 'r')
        }
    }

    // A shoe stays on its world mark for half a cycle. Its mate clears that mark
    // and lands on the next, even when the choreography runs backwards.
    private fun Stage.walk(x: Double, floorY: Double, lift: Double = 0.0, side: Int = 1): P {
        val step = abs(sin(PI * x / 6))
        val hipY = floorY - 5 - .64 * step + .65 * lift
        shadow(x, floorY, 10)
        for (d in -1..1 step 2) {
            val start = 3.0 * d
            val heel = start + 12 * floor((x - start + 3) / 12)
            val u = ((x - heel - 3) / 6).coerceIn(0.0, 1.0)
            val kick = if (side == d) lift else 0.0
            val shoe = heel + 12 * u * u * (3 - 2 * u) + 2 * d * kick
            val y = floorY - 2.2 * sin(PI * u) - 3 * kick
            line(x + d, hipY, shoe, y - 1, 'n')
            rect(shoe - 1, y - 1, 3, 2, 'i')
        }
        return P(x, hipY + 5)
    }

    private fun Stage.wheel(x: Double, y: Double, theta: Double) {
        sprite(x, y + 2, ".iii./innni/inyni/innni/.iii.")
        dot(x + 1.7 * cos(theta), y + 1.7 * sin(theta), 'f')
    }

    private fun Stage.city(x: Double, wind: Double) {
        // A rack carries each facade through the slot. Its windows and trim belong
        // to the sliding panel, not to the frame in front of it.
        for (i in 0..5) {
            val left = x - 22 + 7 * i
            val full = when (i) { 0 -> 18; 1 -> 21; 2 -> 14; 3 -> 18; 4 -> 25; else -> 13 }
            val height = (full * ((wind - i * .046) / .77).coerceIn(0.0, 1.0)).roundToInt()
            val top = 144 - height
            if (height == 0) continue
            rect(left, top, 8, height, 'i')
            rect(left + 1, top, 6, height, if (i % 2 == 0) 'n' else 's')
            rect(left + 1, top, 5, 1, 'c')
            for (j in 2 until height step 3) {
                if (i == 0 || i == 1) {
                    val dy = if (i == 1) -1 else 0
                    line(left, top + j, left + 7, top + j + dy, if (j == 5) 'f' else 'c')
                } else {
                    for (k in 0..1) rect(left + 1 + 3 * k, top + j, 2, 1, if ((j + k + i) % 2 == 0) 'y' else 'b')
                }
            }
        }
    }

    private fun Stage.viaduct(x: Double, wind: Double) {
        val raise = if (invited) phase(.45, .523) - phase(.70, .758) else 0.0
        val level = ((6 + 7 * raise) * wind).roundToInt()
        val rail = 144 - level
        if (level == 0) return
        for (d in -1..1 step 2) {
            val end = x + d * 17
            rect(end - 1, rail, 3, level, 'a')
            rect(end, rail, 1, level, 'o')
            line(end, rail - 1, end - d * 4, rail + 2, 'j')
        }
        rect(x - 17, rail, 35, 2, 'r')
        rect(x - 17, rail, 35, 1, 'f')
        if (raise > 0) rect(x - 16, 143, 33, 1, 'c')
        val front = (x - 16 + 47 * linear(.522, .70)).roundToInt()
        val y = if (invited) 142 else rail - 1
        for (i in 0..14) {
            val z = front - i
            if (z < x.roundToInt() - 15 || z > x.roundToInt() + 15) continue
            rect(z, y - 5, 1, 5, if (i == 7) 'k' else 'r')
            if (i != 7) dot(z, y - 5, 'w')
            if (i % 3 != 0 && i != 7) rect(z, y - 4, 1, 2, 'l')
            if (i % 7 in 1..2 || i % 7 in 4..5) dot(z, y, 'i')
            if (i == 0) dot(z, y - 2, 'y')
        }
        // Portal mouths cover both ends of the train; the car never hangs past a rail.
        val station = min(14, (wind * 18).roundToInt())
        for (d in -1..1 step 2) {
            val left = x + 19 * d - 3
            rect(left, 144 - station, 7, station, 'i')
            rect(left, 144 - station, 7, 2, 'h')
            rect(left + 3 - 2 * d, 144 - station, 1, station, 'j')
            if (station > 4) {
                val signal = if ((front - x) * d > -4) 'g' else 'r'
                rect(left + 2, 147 - station, 3, 1, signal)
            }
        }
    }

    private fun Stage.airship(x: Double, wind: Double) {
        val moored = invited && t >= .65
        val high = if (moored) 1.0 else wind
        val mast = P(x + 8, 144 - 31 * high + if (moored) 1.5 * arc(.65, .695) else 0.0)
        if (high > 0) {
            stroke(P(mast.x, 144.0), mast, 'i')
            stroke(P(mast.x + 1, 144.0), mast.shift(1.0, 0.0), 'h')
            rect(mast.x - 2, mast.y, 5, 2, 'a')
            dot(mast.x, mast.y, 'y')
        }
        val approach = 72 + 448 * (t - .45)
        val u = linear(.45, .65)
        val hook = when {
            moored -> mast
            invited -> P(128 - 56 * (1 - u).pow(1.6), 104 + 9 * phase(.45, .65))
            else -> P(approach, 104.0 + 4 * sin((t - .45) * 7))
        }
        val drift = if (moored) -4 * phase(.73, .82) else 0.0
        val gondola = hook.shift(drift + 1.6 * sin(sec * 3), -7.0 + abs(drift) * .25)
        if (gondola.x !in -20.0..260.0) return
        stroke(gondola, hook, 'k')
        dot(hook.x - 1, hook.y, 'h')
        sprite(gondola.x, gondola.y,
            ".......iiiiiiiiiii...../rr...iifyyyyyyyyyyii.../.rriiffffffffffffffii../..irryyyyyyyyyyyyyyyii./iairrrrrrrrrrrrrrrrrrri/..irroooooooooooooooii./.rr..iiyyyyyyyyyyyii.../rr.....iiiiiiiiiii...../.........k.....k......./.........innnnni......./..........iyiyi........")
        val rotor = (2 * sin(sec * 14)).roundToInt()
        line(gondola.x - 12, gondola.y - 6 - rotor, gondola.x - 12, gondola.y - 6 + rotor, 'f')
    }

    private fun Stage.anniversary() {
        val x = cross(-31.0, 120.0, 286.0, .276, .759)
        val wind = phase(.277, .425) - phase(.727, .825)
        val train = variant % 2 == 0
        val boost = if (invited && train) phase(.45, .523) - phase(.70, .758) else 0.0
        val drive = if (train) phase(.432, .51) + 2 * linear(.522, .70) else 0.0
        val angle = 2 * PI * (2 * wind + boost + drive)
        val handle = P(x - 30, 141.0)
        val hand = handle.shift(-2.3 * sin(angle), -2.3 * cos(angle))
        val body = walk(x - 36, 150.0).shift(.9 * cos(angle), 0.0)
        focus(x - 21, 141)
        shadow(x, 150, 47)
        stroke(handle, P(x - 21, 146.0), 'k')
        stroke(handle, hand, 'y')
        arm(body.shift(-2.0, -8.0), handle.shift(-1.0, 2.0), 'a')
        coat(body, 1, 0)
        arm(body.shift(2.0, -8.0), hand, 'r')
        sprite(body.x, body.y - 14, hats[0])
        city(x, wind)
        if (train) viaduct(x, wind) else airship(x, wind)
        rect(x - 24, 144, 49, 3, 'a')
        rect(x - 24, 144, 49, 1, 'y')
        for (i in -1..1 step 2) wheel(x + i * 17, 148.0, x / 2.5)
        val crank = P(x, 146.0)
        stroke(crank, crank.shift(3 * cos(angle), sin(angle)), 'h')
    }

    private fun Stage.pennants(a: P, b: P, spread: Double) {
        fun knot(u: Double): P {
            val gust = sin(sec * 3 - 7 * u)
            return a.to(b, u).shift(0.0, 4 * u * (1 - u) * (5 + gust - 1.5 * spread))
        }
        var prev = a
        for (j in 1..20) {
            val next = knot(j / 20.0)
            stroke(prev, next, 'h')
            prev = next
        }
        // All nine pieces are present in the bundle. Their knots never slide along the line.
        for (j in 1..9) {
            val z = knot(j / 10.0)
            val w = (1 + spread).roundToInt()
            val gust = sin(sec * 3 - j * .7)
            val ink = "rytv"[j % 4]
            rect(z.x - w, z.y + 1, 2 * w + 1, 2, ink)
            rect(z.x - w + gust, z.y + 3, 2 * w + 1, 1, ink)
            for (d in -1..1 step 2) {
                line(z.x + d * (w - 1) + gust, z.y + 4, z.x + d * w + gust, z.y + 4, ink)
            }
            dot(z.x - w, z.y + 1, 'f')
        }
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
        val a = P(left + sway, y - 28)
        val b = P(right - sway, y - 28)
        for (d in -1..1 step 2) {
            val post = P(if (d < 0) left else right, y)
            val top = if (d < 0) a else b
            stroke(post.shift(-1.0, 0.0), top.shift(-1.0, 0.0), 'k')
            stroke(post, top, 'h')
            rect(top.x - 1, top.y - 1, 3, 2, 'y')
            rect(post.x - 1, post.y - 1, 3, 2, 'j')
        }
        pennants(a, b, spread)
        val meet = if (dance) phase(.353, .46) - phase(.627, .702) else 0.0
        val exchange = if (swap) phase(.475, .62) else 0.0
        val toss = !dance && invited
        var straw: P? = null
        for (i in 0..1) {
            val d = if (i == 0) -1 else 1
            val who = 1 - i
            val side = if (exchange > .5) -d else d
            val reachSide = d * (1 - 2 * exchange)
            val x = town + d * (dist - 24 * meet) * (1 - 2 * exchange)
            val turn = if (swap) arc(.475, .62) else 0.0
            val face = if (turn > .54) side else -side
            val stamp = if (dance && !swap) {
                val beat = .465 + .031 * i
                arc(beat, beat + .048) + arc(beat + .072, beat + .12)
            } else 0.0
            val feet = walk(x, 150 - (1 - i) * 3 * turn, stamp, side)
            val bowStart = .458 + .079 * i
            val bow = if (!dance && !toss) arc(bowStart, bowStart + .104) else 0.0
            val body = feet.shift(-2 * side * bow, 2 * bow)
            if (who == 1) focus(body.x, body.y - 9)
            val reach = if (dance) phase(.338, .376) - phase(.689, .717) else 0.0
            val grip = P(if (side < 0) left else right, 142.0)
                .to(body.shift(4.0 * reachSide, -5.0 - 4 * stamp), reach)
            arm(body.shift(2.0 * reachSide, -8.0), grip, if (who == 1) 'p' else 'a')
            coat(body, face, who)
            val home = body.shift(0.0, -14.0)
            if (dance) {
                val hand = body.shift(-reachSide * (4 + 2 * meet), -6 - 3 * meet + stamp)
                arm(body.shift(-reachSide * 2.0, -8.0), hand, if (who == 1) 'v' else 'r')
                sprite(home.x, home.y, hats[who], face)
            } else {
                val launch = .482 + i * .036
                val land = launch + .125
                val expect = .607 + (1 - i) * .036
                val stretch = phase(.395, .452) - phase(.662, .713)
                val up = if (toss) phase(.45, launch) - phase(expect, .678) else 0.0
                val palm = home.shift(-side * (4 + 3 * bow), -up * 2 + bow * 6)
                val hand = body.shift(-4.0 * side, -6.0).to(palm, stretch)
                arm(body.shift(-reachSide * 2.0, -8.0), hand, if (who == 1) 'v' else 'r')
                val hat = if (!toss) home.shift(-side * 7 * bow, 5 * bow) else {
                    val u = linear(launch, land)
                    val start = P(town + 27 * d, 134.0)
                    val end = P(town - 27 * d, 134.0)
                    when {
                        t < launch -> home.shift(-3 * d * up, -2 * up)
                        t >= land -> {
                            val other = town - d * dist
                            val receive = 1 - phase(land, .678)
                            val bob = .64 * abs(sin(PI * other / 6))
                            P(other + 3 * d * receive, 136 - bob - 2 * receive)
                        }
                        else -> start.toss(end, u, if (i == 0) 27.0 else 15.0)
                    }
                }
                if (toss && who == 1) straw = hat else sprite(hat.x, hat.y, hats[who], face)
            }
        }
        // The straw hat must land over the other dancer's hair, even though Nina draws first.
        straw?.let { sprite(it.x, it.y, hats[1]) }
    }

    private fun Stage.lamp(z: P, wet: Double, open: Double) {
        if (wet > 0) {
            val drift = sin(sec * 4 + .11 * z.x)
            line(z.x - 4, z.y, z.x + 3, z.y, 'c')
            line(z.x - 2, z.y + 2, z.x + 2, z.y + 2, 'o')
            rect(z.x - 1 + drift, z.y + 3, 3, 1, 'y')
            dot(z.x - drift, z.y + 3 + 2 * wet, 'f')
            line(z.x - 7, z.y + 1, z.x - 4, z.y + 1, 'l')
        }
        sprite(z.x, z.y, "..kkk../.rofor./.oywyo./.oyfyo./.rooor./iiaaaii/.ikkki.")
        if (open > 0) {
            for (d in -1..1 step 2) {
                val petal = z.shift(d * (2 + 3 * open), -5 + 3 * open)
                stroke(z, petal, 'r')
                stroke(z.shift(0.0, -1.0), petal.shift(0.0, -1.0), 'v')
                stroke(z.shift(0.0, -2.0), petal.shift(0.0, -2.0), 'w')
            }
        }
        if ((sec + z.x * .003) % .92 < .53) dot(z.x, z.y - 2, 'w')
    }

    // Six folded lanterns in a rack. They leave the slipway about as fast as the boat
    // passes over the water. Drag takes up the slack, then the towline pulls them along.
    private fun Stage.tow(boat: P, peak: P, reel: Double) {
        val slip = boat.shift(-21.0, 0.0)
        val rack = boat.shift(-11.0, -7.0)
        stroke(rack, slip, 'h')
        stroke(rack.shift(0.0, 1.0), slip.shift(0.0, 1.0), 'j')
        // Ink both spans of rope before their lantern; the line must run behind the wick.
        var prev = peak.shift(0.0, 5.0)
        var wet = -1.0
        for (i in 0..5) {
            val run = 325 * (t - .145) - 11 * (5 - i)
            val slide = (run / 11).coerceIn(0.0, 1.0)
            val free = max(0.0, run - 11)
            val limit = 6.0 + 11 * i
            val slack = (limit + 5 - free).coerceIn(0.0, 10.0)
            val chain = min(free, limit - slack * slack / 20) - reel * 49
            val bob = sin(chain * .3 + 4 * sec) - sin(4 * sec)
            val water = slip.shift(-chain, bob * .52)
            val z = when {
                slide < 1 -> rack.shift(0.0, -min(5.0, -run / 11).coerceAtLeast(0.0)).to(slip, slide)
                chain < 0 -> slip.to(peak.shift(0.0, 6.0), -chain / 43)
                else -> water
            }
            stroke(prev.shift(0.0, -5.0), z.shift(0.0, -5.0), if (chain <= 0) 'h' else 'k')
            if (wet >= 0) lamp(prev, wet, 0.0)
            prev = z
            wet = if (slide < 1) -1.0 else (chain / 4).coerceIn(0.0, 1.0)
            if (slide < 1) {
                // Unfold the paper as it slides out from under the retainer.
                val n = (slide * 5).roundToInt()
                rect(z.x - 3, z.y - n, 7, 2 + n, 'a')
                rect(z.x - 2, z.y - n, 5, 1 + n, if (n > 2) 'y' else 'o')
            }
        }
        if (wet >= 0) lamp(prev, wet, 0.0)
    }

    private fun Stage.garland(boat: P, peak: P, lower: Double) {
        val stern = boat.shift(-81.0, -27 + 18 * lower)
        val near = boat.shift(-21.0, -27 + 18 * lower)
        // The short end slides along a braced guide. The other end hangs from the halyard.
        stroke(boat.shift(-21.0, -31.0), boat.shift(-21.0, -8.0), 'j')
        stroke(boat.shift(-21.0, -31.0), boat.shift(-7.0, -6.0), 'k')
        stroke(boat.shift(-21.0, -8.0), boat.shift(-12.0, -5.0), 'k')
        stroke(peak, stern, 'h')
        stroke(peak, near, 'h')
        stroke(stern, near, 'k')
        stroke(stern.shift(0.0, 1.0), near.shift(0.0, 1.0), 'h')
        for (i in 0..5) {
            val tie = stern.shift(2.0 + 11 * i, 1.0)
            val release = .565 + i * .011
            val free = invited && t >= release
            val wait = max(0.0, t - release)
            val open = if (free) phase(release, release + .071) else 0.0
            val bob = sin(4 * sec + i * 1.7)
            val pendulum = (1 - lower) * 1.4 * sin(sec * 3.6 + i * .37)
            val z = if (free) {
                // Keep launch velocity. Separated cups no longer share the hull's heave.
                val at = hull(release).shift(-79.0 + 11 * i, 0.0)
                val cruise = 324 + 60 / (.625 * .875)
                val surge = 1 - exp(-wait * 7)
                val dx = cruise * wait - (5 - i) * 1.2 * surge - 56 * wait * wait
                val dy = (168 - at.y + 3) * open + bob * (.5 + open * .3)
                at.shift(dx, dy)
            } else tie.shift(pendulum, 8 + lower * bob * .5)
            val loop = tie.shift(pendulum, 2.0 - 1.5 * open)
            stroke(tie, loop, 'h')
            if (!free) stroke(loop, z.shift(0.0, -6.0), 'j')
            val wet = if (free) 1.0 else ((lower - .985) / .015).coerceIn(0.0, 1.0)
            lamp(z, wet, open)
        }
    }

    private fun hull(u: Double): P {
        val time = u * 16
        val cruise = push(((u - .375) / .625).coerceIn(0.0, 1.0))
        return P(-36 + 324 * u + 60 * cruise + .6 * sin(time * 3.6), 168 + .65 * sin(time * 2.8))
    }

    private fun Stage.lights() {
        val crane = variant % 2 != 0
        val reel = if (!crane && invited) phase(.46, .693) else 0.0
        val lower = if (crane) phase(.407, .553) - (if (invited) phase(.634, .732) else 0.0) else 0.0
        val oar = sec * 3.6
        val boat = hull(t)
        val x = boat.x
        val y = boat.y
        val peak = boat.shift(-5.0, -43.0)
        focus(x + 3, y - 10)
        reflect(x, y, 34)
        line(x - 26, y + 1, x - 9, y + 1, 'c')
        line(x - 22, y + 3, x - 15, y + 3, 'b')
        val base = boat.shift(-5.0, -6.0)
        stroke(base, peak, 'k')
        stroke(base.shift(1.0, 0.0), peak.shift(1.0, 0.0), 'h')
        line(x - 4, peak.y + 6, x + 13, y - 6, 'j')
        sprite(peak.x, peak.y + 1, ".iii./iyoyi/.iii.")
        if (crane) garland(boat, peak, lower) else tow(boat, peak, reel)
        val crank = 4 * PI * (reel + lower)
        val hand = boat.shift(-2 - 1.6 * sin(crank), -11 - 1.6 * cos(crank))
        val body = boat.shift(4 + 1.3 * sin(oar), -2.0)
        wheel(x - 2, y - 11, crank)
        arm(body.shift(-2.0, -9.0), hand, 'n')
        coat(body, 1, 2)
        sprite(body.x, body.y - 14, hats[2])
        for (j in 0..5) {
            val hue = when (j) { 0 -> 'h'; 1, 2 -> 'a'; 3 -> 'r'; else -> 'k' }
            rect(x - 17 + j, y - 5 + j, 36 - j * 2, 1, hue)
        }
        line(x - 15, y, x + 14, y, 'c')
        line(x + 16, y - 4, x + 21, y - 8, 'h')
        for (i in -2..2) dot(x + i * 6, y - 3, 'y')
        // Both ends of the oar turn about the gunwale. Only the working stroke dips.
        val pivot = boat.shift(7.0, -5.0)
        val blade = pivot.shift(8 * cos(oar), 6 + 3 * sin(oar))
        val grip = pivot.to(blade, -.55)
        stroke(grip, blade, 'j')
        stroke(pivot.to(blade, .64), blade, 'h')
        stroke(pivot.to(blade, .64).shift(1.0, 0.0), blade.shift(1.0, 0.0), 'h')
        arm(body.shift(2.0, -8.0), grip, 'b')
        if (blade.y >= y + 1) line(blade.x - 3, blade.y, blade.x + 1, blade.y, 'l')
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
