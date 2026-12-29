package com.tchellosimis.entretempo

import com.tchellosimis.entretempo.LagoonArt as A
import kotlin.math.*

/** Two stretches of water: the reed line behind the duck and the near shallows. */
object Lagoon : Book {
    override val tales: List<Tale> = listOf(
        Tale("Chapéu de outono", "Cágado", "O cágado vem tomar ar bem debaixo de uma folha que boia no lago.",
            listOf("Afunda e deixa a folha à deriva", "Joga a folha para trás e ela pousa no casco",
                "Pega a ponta com a boca e leva a folha consigo", "Um espirro manda a folha de volta à água"), "autumn", false, 14.0),
        Tale("Tronco no caminho", "Cágado", "Uma cria de cágado se encolhe diante de um galho à deriva.",
            listOf("O adulto abaixa a cabeça e dá carona à cria pelo lado de cá do galho", "A cria mergulha sob o galho e o adulto a segue",
                "O adulto empurra o galho e a cria vai no vácuo", "A cria escala o galho e salta para o outro lado"), "any", false, 17.0),
        Tale("Ilha de passagem", "Cágado", "Uma semente quica no casco do cágado e cria raízes.",
            listOf("Uma flor se abre ao sol", "Desenrolam-se duas folhas de samambaia",
                "O peso do fruto dobra o caule e a fruta cai atrás do cágado", "A flor vira borboleta e levanta voo"), "spring", true, 16.0),
        Tale("Uma pitanga para três", "Cardume de lambaris", "Uma pitanga cai na água e três lambaris disputam a primeira mordida.",
            listOf("O líder salta com a fruta na boca", "O líder afunda com a fruta e arrasta o bando",
                "Na passagem, cada lambari arranca um gomo", "O último passa por baixo dos outros e volta com a pitanga"), "summer", false, 14.0),
        Tale("Vulto de couraça", "Cardume de lambaris", "Um cascudo atravessa o caminho de três lambaris.",
            listOf("O cardume se abre e torna a fechar", "Os três dão meia-volta e seguem o cascudo",
                "Os lambaris saltam um a um por cima da barbatana", "Os três mergulham sob o cascudo e voltam juntos"), "any", false, 14.0),
        Tale("Prata viva", "Cardume de lambaris", "Sete lambaris seguem um reflexo até desenhar uma figura com o corpo.",
            listOf("Imitam um peixe enorme", "Giram em torno da luz",
                "Fazem uma onda de saltos", "Dois focinhos se encostam para fechar a ponta de um coração"), "dusk", true, 15.0),
        Tale("Pedra com antenas", "Cascudo", "Ao raspar o limo de uma pedra, o cascudo dá de cara com um caramujo.",
            listOf("O caramujo pega carona na barbatana", "O peixe recua e o caramujo toma a pedra",
                "Um sopro derruba o caramujo na areia", "O peixe contorna o caramujo e raspa a outra ponta"), "any", false, 16.0),
        Tale("Ventosa", "Cascudo", "Uma raiz à deriva fisga a boca do cascudo.",
            listOf("A raiz o leva de ré", "A cauda bate e a raiz escapa para a superfície",
                "Arrasta a raiz até a areia e se solta", "Uma sacudida parte a raiz em dois"), "rain", false, 14.0),
        Tale("Seixo de estimação", "Lontra", "A lontra apanha um seixo no fundo e o atira para cima.",
            listOf("Amortece a queda nas patas", "Equilibra o seixo na ponta do nariz",
                "O seixo escapa e ela mergulha para recuperá-lo", "Um golpe de cauda devolve o seixo às patas"), "any", false, 14.0),
        Tale("Aula de natação", "Lontra", "Um filhote hesita na hora de acompanhar o mergulho da mãe.",
            listOf("A mãe volta e puxa o pequeno com a cauda", "O pequeno segue as bolhas e volta à tona atrás da mãe",
                "Mãe e filho saltam em sequência", "O pequeno passa por baixo e a mãe vai atrás"), "any", false, 16.0),
        Tale("Argola de ar", "Lontra", "A lontra sopra um anel de bolhinhas debaixo da água.",
            listOf("Atravessa a argola de focinho", "A argola se prende ao pescoço como um colar",
                "A pata separa a argola em duas", "Um lambari atravessa a argola antes dela"), "any", true, 15.0),
        Tale("Pesca de fôlego", "Mergulhão", "Um mergulhão dobra o pescoço e persegue um lambari por baixo da água.",
            listOf("Volta com o lambari atravessado no bico", "O peixe escapa em dois saltos",
                "O peixe passa sob a barriga da ave, que dá meia-volta", "Os dois somem no fundo e só a ave volta"), "any", false, 14.0),
        Tale("Costas listradas", "Mergulhão", "Uma cria listrada tenta alcançar o dorso do mergulhão.",
            listOf("Sobe pela cauda e se aninha nas penas", "Mergulha sob o adulto e reaparece na frente",
                "O adulto cobre a cria com a asa e ela espia de fora", "A cria usa as costas do adulto como trampolim"), "spring", false, 16.0),
        Tale("A dança das cristas", "Mergulhão", "Dois mergulhões se cortejam com ramos de um jardim submerso.",
            listOf("Erguem o peito e os ramos florescem juntos", "Um faz uma reverência e o outro leva os dois ramos",
                "Formam um arco de flores e trocam de lado por baixo dele", "Trançam um ninho e uma cria rompe a casca"), "any", true, 16.0),
        Tale("Seis pés secos", "Alfaiate-d’água", "Um besouro cai de costas na água diante do alfaiate.",
            listOf("O alfaiate empurra o besouro até uma folha", "O besouro sobe pela pata e ganha uma carona",
                "O alfaiate desvira o besouro e ele levanta voo", "Salta até a outra borda da folha e a traz ao náufrago"), "any", false, 14.0),
        Tale("Entre os pingos", "Alfaiate-d’água", "Um pingo quase acerta as pernas do alfaiate.",
            listOf("Salta sobre o respingo da segunda gota", "Recua e leva a folha como guarda-chuva",
                "Contorna os dois anéis pela frente", "Pega impulso na onda e desliza de volta"), "rain", false, 11.0),
        Tale("Vitória em miniatura", "Alfaiate-d’água", "Um toque da pata abre uma flor grande o bastante para servir de palco.",
            listOf("O alfaiate dança de pétala em pétala", "O miolo afunda e o lança como um trampolim",
                "As pétalas se fecham e o soltam do outro lado", "A flor se desfaz e o alfaiate patina entre as pétalas"), "dawn", true, 15.0),
        Tale("Fruta presa", "Caranguejo-de-rio", "Um caranguejo tenta arrancar uma fruta de um ramo submerso.",
            listOf("Corta o talo e leva a fruta", "Arrasta o galho inteiro pela pinça",
                "Parte a fruta com as duas pinças", "O ramo escapa da pinça e dispara a fruta"), "any", false, 14.0),
        Tale("Escudo de folha", "Caranguejo-de-rio", "Uma folha afunda e assusta um caranguejo.",
            listOf("Se esconde sob a folha e espia pela beirada", "Com dois cortes, faz três tiras da folha",
                "Rebate a folha com uma pinça", "Enterra a folha e volta a espiar por cima da areia"), "any", false, 14.0),
        Tale("Duas cascas", "Caranguejo-de-rio", "A carapaça se abre e o caranguejo sai de ré deixando uma cópia vazia.",
            listOf("Leva a casca vazia na pinça", "Enterra a muda na areia",
                "Um caramujo se instala na casca e sai com ela às costas", "Ele se abaixa e a corrente leva a casca por cima dele"), "night", true, 18.0),
        Tale("Ovos de vidro", "Girino", "Um girino encosta numa postura e acorda os irmãos menores.",
            listOf("Os pequenos seguem em fila", "Cada irmão parte para um lado",
                "O último só sai do ovo com um empurrão do irmão", "Os irmãos sobem juntos para tomar ar"), "spring", false, 14.0),
        Tale("Teto verde", "Girino", "Um girino à procura de ar esbarra na parte de baixo de uma folha.",
            listOf("Respira pela fenda na folha", "Uma rabada solta a bolha presa sob a folha",
                "Dá a volta pela borda e salta", "Empurra a folha até a margem e mergulha"), "any", false, 14.0),
        Tale("Peneira de nácar", "Mexilhão", "A corrente traz grãos e um graveto para a concha entreaberta.",
            listOf("O mexilhão filtra os grãos e cospe o graveto", "Fecha a concha e o graveto passa por cima",
                "Segura o graveto até a corrente virar", "Um caranguejo tira o graveto de entre as valvas"), "any", false, 15.0),
        Tale("Colar da maré", "Mexilhão", "De dentro do mexilhão sai um fio de pérolas, uma depois da outra.",
            listOf("A corrente desenrola o fio e o leva embora", "As pérolas se fecham em torno de outra conchinha",
                "O mexilhão recolhe o fio e fecha a concha", "Um caranguejo pesca o colar pela pérola maior e foge de lado"), "night", true, 17.0)
    )

    override fun play(f: Stage, index: Int) {
        with(f) {
            when (index) {
                0 -> visor()
                1 -> log()
                2 -> islet()
                3 -> windfall()
                4 -> crossing()
                5 -> constellation()
                6 -> algae()
                7 -> root()
                8 -> stone()
                9 -> swim()
                10 -> ball()
                11 -> chase()
                12 -> ferry()
                13 -> courtship()
                14 -> rescue()
                15 -> drizzle()
                16 -> stage()
                17 -> harvest()
                18 -> shield()
                19 -> moult()
                20 -> spawn()
                21 -> breath()
                22 -> sieve()
                23 -> necklace()
            }
        }
    }

    private val Stage.path get() = if (t < .45) 0 else variant
    private val Stage.bob get() = .52 * sin(3.1*sec) + .31 * sin(4.7*sec + .6)
    private fun Stage.hold(a: Double, b: Double, c: Double, d: Double) = phase(a,b) - phase(c,d)
    private fun mix(a: Double, b: Double, u: Double) = a + (b-a)*u
    private fun Stage.jump(a: Double, b: Double): Double {
        val q = linear(a,b)
        return 4*q*(1-q)
    }

    // Velocities in pixels per story. Match both tangents at capture, release and
    // water entry; a swimmer arrives under power and leaves the shot at speed.
    private fun Stage.coast(a: Double, b: Double, x: Double, y: Double, vx: Double, vy: Double): Double {
        val q = linear(a,b)
        return mix(x,y,q*q*(3-2*q)) + (b-a)*q*(1-q)*mix(vx,-vy,q)
    }

    private fun Stage.into(x: Double, a: Double, speed: Double = 0.0, from: Double = -39.0) =
        coast(0.0,a,from,x,1.18*(x-from)/a,speed)

    private fun Stage.out(x: Double, a: Double, speed: Double = 0.0, to: Double = 279.0) =
        coast(a,1.0,x,to,speed,1.04*(to-x)/(1-a))

    private fun Stage.run(x: Double, a: Double, speed: Double, exit: Double,
                          from: Double = -39.0, to: Double = 279.0) = when {
        t < a -> into(x,a,speed,from)
        t < exit -> x + (t-a)*speed
        else -> out(x + (exit-a)*speed,exit,speed,to)
    }

    private fun Stage.current(x: Double, a: Double, speed: Double, exit: Double, to: Double = -39.0) =
        run(x,a,speed,exit,279.0,to)

    private fun Stage.part(x: Double, y: Double, art: A.Joint, water: Double, lean: Double = 0.0, d: Int = 1) {
        val j = (art.range + lean.roundToInt()).coerceIn(0,2*art.range)
        val bottom = y.roundToInt() + art.range
        val cut = water.roundToInt()
        if (bottom > cut) sprite(x,bottom,art.deep[j],d)
        sprite(x,bottom,art.dry[j],d,cut)
    }

    // Bow wave and two receding strokes. Only the immersed length makes a wake.
    private fun Stage.wake(x: Double, y: Double, w: Int, depth: Double = 0.0, d: Int = 1, speed: Double = 1.0) {
        val wet = (1-abs(depth)/(if (depth<0) 3.5 else 10.0)).coerceIn(0.0,1.0)
        val width = (w*wet).roundToInt()
        if (width < 1) return
        shadow(x,y,width)
        // A broken reflection erodes from the bottom up on submersion. It
        // never flips direction as a block when a swimmer turns to face us.
        for (j in 0..2) {
            val n = (width*.39 - 1.8*j).roundToInt()
            if (n<=0) continue
            val start = x + 1.5*sin(4*sec+1.7*j)
            for (k in -n..n) if ((k+j) and 3 != 1)
                dot(start+k,y+1+2*j,if (j==1) 'c' else 'n')
        }
        for (i in 0..1) {
            val u = (sec*1.31+i*.5)%1
            val end = x - d*(width*.42 + u*(3+speed*10)*wet)
            val n = (wet*sin(PI*u)*speed*5).roundToInt()
            if (n > 0) {
                rect(end-n/2,y+1+u*3,n,1,'l')
                rect(end-n/2-d*2,y-1-u*2,n,1,'c')
            }
        }
    }

    private fun Stage.spray(x: Double, y: Double, at: Double, h: Double = 6.0) {
        val age = t-at
        ripple(x,y,age/.103)
        if (age < 0 || age > .067) return
        for (i in -2..2) {
            val u = age / (.046 + .007*abs(i) + .002*i)
            if (u >= 1) continue
            val px = x + i*(1+4*u)
            val py = y - (h+1.3*i)*4*u*(1-u)
            dot(px,py,'w'); dot(px,py+1,'l')
        }
    }

    private fun Stage.air(x: Double,y: Double,r: Double) {
        val n = r.roundToInt()
        if (n<1) return
        if (n==1) { dot(x,y,'l'); return }
        for (j in -n..n) {
            val dx = sqrt((n*n-j*j).toDouble()).roundToInt()
            dot(x-dx,y+j,'l'); dot(x+dx,y+j,'b')
            dot(x+j,y-dx,'l'); dot(x+j,y+dx,'t')
        }
        rect(x-n*.6,y-n*.55,if (n>4) 3 else 1,1,'w')
    }

    // Ejected air lags behind the swimmer; keep the source fixed in the lake.
    private fun Stage.exhale(x: Double, y: Double, at: Double, depth: Double = 11.0, d: Int = 1) {
        for (k in 0..2) {
            val q = (t-at-k*.014)/.09
            if (q in 0.0..1.0) air(x+d*(k*3 + 2*sin(5*q+k)),y+depth*(1-q*q),
                (2.45-.45*k)*min(1.0, min(q*6,(1-q)*8)))
        }
        ripple(x+3*d,y,(t-at-.088)/.087)
    }

    private fun Stage.pad(x: Double, y: Double) {
        shadow(x,y+1,17); sprite(x,y,A.pad)
        rect(x-3,y+1,5,1,'l')
    }

    // The bank is anchored to the bottom edge, never a tile floating up through
    // the water. Its lip can occlude a burrowing actor as well as its feet.
    private fun Stage.bank(x: Double, y: Double, half: Int = 24) {
        if (y > 234) return
        for (i in -half..half) {
            val j = (y + max(0,abs(i)-half/2)*.75 + .6*sin(i*1.33)).roundToInt()
            if (j > 233) continue
            rect(x+i,j,1,234-j,'n')
            rect(x+i,j,1,if (i and 3 == 0) 2 else 3,'s')
            if ((i and 3) != 1) dot(x+i,j,if ((i and 3)==2) 'h' else 'c')
            if ((i and 1)==0) dot(x+i,j+4+(i and 2),'s')
        }
    }

    private fun Stage.shelf(crest: Double = 219.0, leave: Double = .76) =
        254 + (crest-254)*phase(.04,.29) + (254-crest)*phase(leave,.98)

    // Counter-rotate the neck before the shell tips over. Paddles sweep aft
    // down in the water, fold and recover close to the belly.
    private fun Stage.terrapin(x: Double, y: Double, z: Double = 0.0, lift: Double = 0.0,
                              lean: Double = 0.0, pull: Double = 1.0) {
        val b = y+z
        val h = b-2-lift+lean
        val beat = sec*6.5
        focus(x+2,b-4)
        wake(x+2,y,21,z,speed=pull)
        for (i in -1..1 step 2) {
            val push = i*sin(beat)
            val px = x+5*i+2.6*i*cos(beat)*pull
            val py = b+1+push*(1.2+pull)+i*lean*.6
            line(x+4*i,b-2,px,py-2,'n')
            part(px,py,A.leg,y,d=i)
        }
        // The throat stays connected even at full extension. The crown is h-7,
        // the jaw h-2; both are used as supports rather than the shell pivot.
        line(x+4,b-4,x+9,h-3,'i')
        line(x+5,b-3,x+10,h-2,if (b>y+5) 'b' else 'm')
        line(x+6,b-3,x+11,h-2,if (b>y+5) 't' else 'g')
        part(x+10,h,A.nose,y)
        part(x,b,A.shell,y,lean)
        if (h-4 < y) {
            if ((sec+.25)%3.6 < .13 || lift < -2.6) rect(x+10,h-5,3,1,'g')
            dot(x+14,h-4,'i')
        }
        if (z in -1.0..7.0) rect(x-5+sin(beat),y,6,1,'l')
    }

    // Stationary point of entry. Each drop has its own return time in seconds.
    private fun Stage.inletHit(x: Double, y: Double, age: Double, height: Double) {
        if (age < 0 || age >= 1.2) return
        ripple(x,y,age/1.2)
        for (i in -1..1) {
            val v = sqrt(230*height*(1-.35*abs(i)))
            val h = age*(v-57.5*age)
            if (h>0) {
                val dx = i*(1+age*14)+age*2
                dot(x+dx,y-h,'w'); dot(x+dx,y-h+1,'l')
            }
        }
    }

    private fun Stage.visor() {
        val y = 166+bob
        val x = run(99.0,.36,54.0,.66)
        val pitch = -1.2*arc(.28,.39) + if (path==0) 1.5*arc(.46,.545)-arc(.64,.76) else 0.0
        val z = 15*(1-phase(.26,.385)) + when (path) {
            0 -> 15*hold(.46,.545,.64,.765)
            1 -> 1.4*arc(.599,.634)-.6*arc(.634,.68)
            3 -> 1.6*arc(.514,.568)
            else -> 0.0
        }
        val lift = when {
            t<.45 || path==0 -> 2.8*hold(.32,.40,.45,.495)
            path==2 -> 2.8-5.8*phase(.45,.525)+5*phase(.539,.604)-2*phase(.653,.75)
            t<.494 -> move(2.8,-1.6,.45,.494)
            t<.514 -> coast(.494,.514,-1.6,5.0,0.0,560.0)
            else -> coast(.514,.548,5.0,0.0,560.0,0.0)-1.4*arc(.548,.592)
        }
        terrapin(x,y,z,lift,pitch,.62+.38*phase(.53,.72))
        val h = y+z-2-lift+pitch
        var lx = mix(into(101.4,.305,-27.0,269.0),x+10,phase(.298,.32))
        var ly = min(y+1,h-7)
        var tilt = .6
        ripple(101.4,166,(t-.304)/.079)
        when (path) {
            0 -> if (t>=.506) {
                // The meniscus stops the leaf; the animal goes on underneath it.
                lx = current(116.884,.506,-48.0,.674)
                ly = y+1
                ripple(116.884,166,(t-.506)/.092)
                exhale(130.0,166.0,.55,8.0)
            }
            2 -> {
                // Slide clear of the eye first, then catch the low edge in the jaw.
                lx += 9*phase(.45,.515)
                ly = mix(ly,h,phase(.477,.528))
                tilt += .8*arc(.46,.53)-.6*phase(.531,.585)
                ripple(127.0,166,(t-.511)/.063)
            }
            else -> if (t>=.514) {
                val sneeze = path==3
                val end = if (sneeze) .64 else .599
                val u = linear(.514,end)
                // Light leaf: fast on release, increasing drag on the descent.
                val land = if (sneeze) y+1+arc(.64,.675) else y+z-8
                val bow = if (sneeze) 17.0 else 10.0
                ly = mix(y-14,land,u)-4*bow*u*(1-u)*(1+.32*(1-u))
                lx = when {
                    !sneeze -> x+10-11*u
                    u<1 -> 117.316+40*u*(1.45-.45*u)
                    else -> out(157.316,end,88.0)
                }
                tilt += 1.5*sin(2*PI*u)-.6*u
                if (sneeze) {
                    if (t<.53) rect(x+10,h-5,3,1,'g')
                    ripple(157.316,166,(t-end)/.081)
                }
            }
        }
        if (abs(lx-x)>14 || z>9) shadow(lx,y+1,(10-.24*(y-ly)).roundToInt())
        part(lx,ly,A.shield,y,tilt)
        if (path==2 && t>=.519) {
            line(x+12,h-2,x+15,h-2,'i')
            rect(x+12,h-1,3,1,'y')
        }
    }

    private fun Stage.log() {
        val y = 166+bob
        val x = run(86.0,.45,160.0,.69,from=-53.0)
        // At .55 the end of the log (126-9) meets the snout (102+15).
        val push = path==2 && t>=.55
        val bx = if (push) x+24 else current(128.0,.45,-20.0,.68)
        val dive = path==1 || path==3
        val lane = if (path==0) 16*hold(.45,.534,.754,.86) else 0.0
        val rock = when (path) {
            2 -> -arc(.55,.594)+.6*arc(.594,.643)
            3 -> -arc(.486,.531)+arc(.531,.575)-.7*arc(.575,.608)
            else -> 0.0
        }
        val sink = if (path==3) 1.3*hold(.496,.556,.566,.59) else 0.0
        var z = 0.0
        var lift = -.8*arc(.393,.45)
        var lean = 0.0
        var kx = into(112.0,.402,0.0,-18.0)-2*phase(.405,.45)
        var ky = y+1+arc(.406,.45)
        var tilt = arc(.405,.45)
        if (t>=.45) when (path) {
            0 -> {
                // The adult ducks to offer a ramp, then comes up under the calf.
                val reach = phase(.469,.526)
                val sit = phase(.518,.59)
                z = 2.2*arc(.45,.56)+arc(.59,.625)
                lift -= 3.2*hold(.45,.495,.552,.62)
                kx = mix(kx,x+10,reach)-11*sit
                ky = y+lane+mix(1.0,z-9-lift,reach)*(1-sit)+(z-8)*sit
                tilt = -arc(.466,.514)+arc(.544,.59)
            }
            1 -> {
                z = 16*hold(.479,.552,.732,.808)
                lean = 2*arc(.479,.56)-2*arc(.733,.802)
                kx = if (t<.56) coast(.45,.56,110.0,127.6,0.0,160.0) else x+24
                ky += 12*hold(.45,.497,.65,.708)
                tilt = arc(.45,.494)-arc(.65,.699)
                exhale(114.0,166.0,.483,8.0)
                ripple(152.0,166,(t-.69)/.079)
                ripple(156.0,166,(t-.762)/.081)
            }
            2 -> {
                // Duck past the paddles before taking up the sheltered position.
                kx = mix(kx,x-18,phase(.467,.626))
                ky += 13*hold(.45,.495,.566,.643)
                tilt = arc(.45,.497)-arc(.566,.642)
                lift -= 2.4*hold(.498,.55,.97,1.0)
                z = 1.2*arc(.55,.596)
                lean = .7*arc(.55,.609)
                ripple(117.0,166,(t-.55)/.077)
            }
            3 -> {
                z = 16*hold(.45,.523,.732,.808)
                lean = 2*arc(.45,.523)-2*arc(.733,.802)
                if (t<.566) {
                    val mount = phase(.48,.53)
                    kx = mix(kx,bx-9,phase(.45,.497))+11*phase(.49,.566)
                    ky += (-4+sink)*mount-1.6*arc(.49,.54)
                    tilt = -arc(.46,.525)+arc(.536,.56)
                } else {
                    // Push off the sagging fork, land at the water, not below it.
                    val u = linear(.566,.625)
                    kx = if (u<1) 127.68+23*u else mix(out(150.68,.625,255.0),x+26,phase(.665,.806))
                    ky = y-1.7*(1-u)-14.4*jump(.566,.625)+4*arc(.625,.665)+phase(.625,.673)
                    tilt = (2*u-1)*(1-phase(.625,.662))
                    if (u<1) shadow(kx,y,(9-.28*(y-ky)).roundToInt())
                    inletHit(150.68,166.0,(t-.625)*17,4.0)
                }
                ripple(156.0,166,(t-.762)/.081)
            }
        }
        if (dive) terrapin(x,y,z,lift,lean)
        val behind = path==1 || (path==2 && t>.482)
        if (behind) part(kx,ky,A.calf,y,tilt)
        shadow(bx,y+2,19)
        part(bx,y+1+sink,A.log,y,rock*2)
        if (!dive) terrapin(x,y+lane,z,lift,lean)
        if (!behind) {
            if ((path==0 && t in .47.. .577) || (path==3 && t in .485.. .566)) {
                val paw = if (t<.514) 4 else -3
                line(kx+paw,ky-2,kx+paw+1,ky+1,'m')
            }
            part(kx,ky,A.calf,y+lane,tilt)
        }
    }

    private val isletPitanga = A.Joint(A.fruit)
    private const val isletOpen = "ii.......ii/ivwi...iwvi/ivvvi.ivvvi/.ipviyivpi/.ivvyyyvvi/..ipiyipi/.....i"
    private const val isletHalf = "ii...ii/ivi.ivi/iwv.vwi/.ivyvi/.ipypi/..iii"
    private const val isletFold = ".ii/ivwi/ivvi/.ipyi/..iyi/..i"

    private fun Stage.islet() {
        val x = run(94.0,.34,69.0,.72)
        val y = 166+bob
        val grow = phase(.36,.547)
        val fruit = path==2 && t>=.59
        val fly = path==3 && t>=.607
        val load = if (fruit) hold(.59,.658,.658,.705) else 0.0
        val z = 1.6*arc(.34,.375)-.7*arc(.375,.42)+load
        val lift = -1.9*arc(.34,.387)+1.7*arc(.403,.54)+when (path) {
            1 -> -1.8*arc(.581,.664)
            2 -> 1.8*load-1.7*arc(.677,.728)
            3 -> 3.0*hold(.608,.695,.754,.834)
            else -> 2.2*arc(.54,.725)
        }
        terrapin(x,y,z,lift,arc(.34,.409)-load,.9-.4*grow+.5*phase(.696,.803))
        val foot = y+z-8
        if (t<.399) {
            val q = linear(.256,.34)
            val sx = if (q<1) 94+19*(1-q) else x-1.6*phase(.34,.375)
            sprite(sx,if (q<1) 57+101*q*q else foot-1.1*jump(.34,.358),A.seed)
        }
        if (grow<=0) return
        // The stem bows over the stern under the fruit's weight, then springs back.
        val bend = when {
            !fruit -> 0.0
            t<.658 -> coast(.596,.658,0.0,13.0,0.0,180.0)
            else -> coast(.658,.698,13.0,0.0,180.0,0.0)-2*arc(.698,.74)
        }
        val sun = if (path==0) 3*phase(.525,.62) else 0.0
        val wind = grow*(1.2*sin(4*sec)+sun-3*phase(.7,.84))*(1-load)
        val stem = x+wind-bend
        val top = foot-13*grow+2*load
        val elbowX = x+.5*wind-.28*bend
        val elbowY = top+5*grow
        for (i in 0..1) {
            val c = if (i==0) 'i' else 'g'
            line(x+i,foot+1,elbowX+i,elbowY,c)
            line(elbowX+i,elbowY,stem+i,top,c)
        }
        sprite(elbowX,elbowY+2,A.sprout,1,foot.roundToInt())
        if (path==1) {
            // Two fiddleheads unwind in sequence; the outer pairs stay curled last.
            for (d in -1..1 step 2) {
                var px = stem; var py = top
                val start = if (d<0) .45 else .508
                for (i in 1..5) {
                    val q = phase(start+.018*(i-1),start+.075+.018*i)
                    val tx = stem+d*i*2.6*q
                    val ty = top+q*(.8*(i-3)*(i-3)-6)+2*q*(1-q)
                    line(px,py,tx,ty,'m')
                    if (q>.1) sprite(tx,ty+4*(1-q),A.fern,d,ty.roundToInt())
                    px = tx; py = ty
                }
            }
            return
        }
        val open = phase(.493,.567)
        val fold = if (fruit) phase(.59,.63) else if (fly) phase(.607,.647) else 0.0
        val bloom = open*(1-fold)
        if (t>.45 && open<.72) sprite(stem,top+3*(1-phase(.45,.50)),A.bud,1,top.roundToInt())
        for (d in -1..1 step 2) if (bloom>.05)
            sprite(stem+6*d*bloom,top+5*(1-bloom),A.sidePetal,d,top.roundToInt())
        if (bloom>.08) sprite(stem,top+5*(1-bloom),A.flower,1,top.roundToInt())
        if (fruit) {
            val q = linear(.658,.691)
            val fx = when {
                t<.658 -> stem
                t<.691 -> 102.942-3.663*q
                else -> out(99.279,.691,-67.0,-25.0)
            }
            val fy = when {
                t<.658 -> top+2*fold
                t<.691 -> 150+16*q*q
                else -> y+3.8*arc(.691,.724)+1.7*phase(.691,.724)-arc(.724,.766)
            }
            if (t<.615) sprite(fx,fy,A.bit) else {
                shadow(fx,y+1,(8*phase(.62,.658)-3*jump(.658,.691)).roundToInt())
                part(fx,fy,isletPitanga,y)
            }
            inletHit(99.279,166.0,(t-.691)*16,3.5)
        } else if (fly && t>=.632) {
            val beat = (t-.632)*16
            val up = phase(.632,.702)
            val tx = x+wind+out(0.0,.645,0.0,72.0)+3*up*sin(3*beat)
            val ty = top-39*linear(.645,.943)+up*3*sin(5*beat)
            val flap = sin(beat*17)
            sprite(tx,ty,when {
                flap>.18 -> isletOpen
                flap<-.55 -> isletFold
                else -> isletHalf
            })
        }
    }

    // yaw runs from 1 to -1. Let the tail sweep through the turn instead of
    // reflecting a full-length sprite. In flight the fin follows the tangent.
    private fun Stage.fish(x: Double, y: Double, yaw: Double = 1.0, beat: Double = 0.0,
                           pitch: Double = 0.0, small: Boolean = false) {
        val d = if (yaw<0) -1 else 1
        val k = sin(sec*13+beat)
        if (!small) {
            val tx = x-yaw*(6+.7*abs(k))
            val ty = y-pitch*1.3+1.8*k+3*(1-abs(yaw))
            line(x,y,tx,ty,'n')
            sprite(tx,ty+3,if (abs(yaw)>.52) A.fin else A.finlet,d)
        }
        if (abs(yaw)<.43) sprite(x,y+3,A.turnFish,d)
        else part(x,y+(if (small) 2 else 3),if (small) A.school else A.minnow,234.0,pitch,d)
    }

    private fun Stage.sucker(x: Double, y: Double, yaw: Double = 1.0, force: Double = 1.0, pitch: Double = 0.0) {
        val d = if (yaw<0) -1 else 1
        val k = sin(8*sec)*force
        val px = x-11*yaw
        val py = y+3+2*k-pitch+4*(1-abs(yaw))
        sprite(px,py,A.plecoFin,d)
        when {
            abs(yaw)<.3 -> sprite(x,y+4,A.front)
            abs(yaw)<.68 -> sprite(x,y+4,A.quarter,d)
            else -> {
                part(x,y+4,A.mouth,234.0,pitch,d)
                line(x-2*d,y+1,x-(6+2*k)*d,y+4-pitch*.5,'h')
                rect(x+7*d,y+2+pitch,2,1,'y')
            }
        }
    }

    // A swimmer bends under the surface to push off, crosses it at speed, then
    // spends momentum below it. Only the interval between crossings is ballistic.
    private fun Stage.shoalRise(start: Double, span: Double, height: Double, rest: Double): Double {
        val v = 4*height/span
        val end = start+span
        return when {
            t<start -> coast(start-.034,start,rest,0.0,0.0,-v)
            t<end -> -height*jump(start,end)
            else -> coast(end,end+.042,0.0,rest,v,0.0)
        }
    }

    private fun Stage.shoalPitch(start: Double, span: Double): Double {
        val end = start+span
        return (4*linear(start,end)-2)*hold(start-.021,start,end,end+.022)+
            arc(start-.034,start-.021)-arc(end+.022,end+.05)
    }

    private fun Stage.shoalShadow(x: Double, surface: Double, depth: Double, size: Int) {
        if (depth<=0) shadow(x,surface+1,(size+.24*depth).roundToInt())
    }

    private const val bittenPitanga = "...img/..imii/.iroori/..yorri/.irorai/.iaaai/..iii"

    private fun Stage.windfall() {
        val surface = 196.0
        val fall = linear(.216,.33)
        var px = 115+26*(1-fall)
        var py = if (t<.33) surface-145*(1-fall*fall) else surface+3*phase(.33,.36)+
            4*arc(.33,.365)-1.7*arc(.365,.414)+.7*arc(.414,.45)
        if (t in .306.. .449) shadow(px,surface+1,(9*phase(.306,.33)).roundToInt())
        inletHit(115.0,surface,(t-.33)*14,7.0)
        for (k in 2 downTo 0) {
            val lag = .075*k
            val bite = .45+lag
            var x = run(108.0,.45,240.0,.664,to=291.0)-18*k
            val depth = 5.0+3*k+sin(sec*5+k)
            var yy = surface+depth*(1-phase(.355+lag,bite))
            var yaw = 1.0
            var pitch = -arc(.363+lag,bite)
            if (t>=.45) when (path) {
                0 -> if (k==0) {
                    val a = .49
                    val span = .088
                    val rest = 5*phase(a,a+span)
                    yy = surface+shoalRise(a,span,22.0,rest)
                    pitch = shoalPitch(a,span)
                    shoalShadow(x,surface,yy-surface,13)
                    ripple(117.6,surface,(t-a)/.067)
                    inletHit(138.72,surface,(t-a-span)*14,5.0)
                } else {
                    // The other two duck under the landing, no second flying fruit.
                    yy += (5+4*k)*hold(.49,.581,.631,.749)+4*phase(.68,.79)
                    pitch = arc(.49,.581)-arc(.631,.749)
                }
                1 -> {
                    val a = .45+.036*k
                    yy += (17-3*k)*hold(a,a+.096,.692+.016*k,.843)+4*phase(.75,.87)
                    pitch = 2*arc(a,a+.096)-arc(.692+.016*k,.843)
                    if (k==0) exhale(127.0,surface,.513,11.0)
                }
                2 -> if (t>=bite) {
                    // No convergence onto one pixel: each mouth reaches x=112 in turn.
                    yy = surface+(18-9*k)*phase(bite,bite+.092)+3*phase(.736,.834)
                    pitch = if (k<2) 1.7*arc(bite,bite+.091) else 0.0
                }
                3 -> if (k==2) {
                    // Overtake underneath, curl back and bite already facing left.
                    x = when {
                        t<.555 -> coast(.45,.555,72.0,131.0,240.0,0.0)
                        t<.613 -> coast(.555,.613,131.0,122.0,0.0,-164.0)
                        else -> out(122.0,.613,-164.0,-74.0)
                    }
                    yaw -= 2*phase(.531,.581)
                    yy = surface+mix(depth,20.0,phase(.45,.502))*(1-phase(.539,.613))+
                        13*phase(.613,.687)
                    pitch = 1.6*arc(.45,.502)-2*arc(.539,.613)+arc(.613,.687)
                } else {
                    val turn = .676-.026*k
                    x = if (t<turn) coast(.45,turn,108.0-18*k,128.0-18*k,240.0,0.0)
                        else out(128.0-18*k,turn,0.0,-39.0-18*k)
                    yy -= (8+3*k)*hold(.45,.524,.659,.755)-3*phase(.7,.772)
                    yaw -= 2*phase(turn-.034,turn+.034)
                }
            }
            fish(x,yy,yaw,k*2.0,pitch)
            if (k==0) focus(x,yy)
            if (path==2 && t>=bite) sprite(x+6,yy+1+pitch,A.bit)
            if ((path==3 && k==2 && t>=.613) || (path<2 && k==0 && t>=.45)) {
                px = x+7*yaw
                py = yy+3+pitch
            }
        }
        when {
            path!=2 || t<.45 -> sprite(px,py,A.fruit)
            t<.525 -> sprite(px+1,py,bittenPitanga)
            t<.60 -> sprite(px-1,py-2,A.bit)
        }
    }

    private fun Stage.crossing() {
        val y = 196.0
        val cx = current(140.0,.45,-215.0,.769,-89.0)
        // The pleco angles its snout down, then flattens its fin under the leaps.
        val dip = if (path==2) hold(.45,.51,.642,.707) else 0.0
        val nose = arc(.369,.45)-dip
        sucker(cx,y+3*dip,-1.0,1-.58*dip,nose)
        for (k in 0..2) {
            val pass = .45+(38+20*k)/470.0
            val start = pass-.044
            val a = .45+20*k/470.0
            var x = run(102.0,.45,255.0,.721,to=303.0)-20*k
            val depth = (k%2)*4+sin(sec*4+k)
            var yy = y+depth
            var yaw = 1.0; var pitch = 0.0
            when (path) {
                0 -> {
                    val lane = if (k==1) 13 else -18
                    val b = pass+.061
                    yy += lane*hold(a,a+.061,b,b+.088)
                    pitch = sign(lane.toDouble())*1.8*(arc(a,a+.061)-arc(b,b+.088))
                }
                1 -> {
                    // Swing round the tail on successively wider arcs. Each nose
                    // changes direction where its x velocity passes through zero.
                    val b = .631+.066*k
                    val turn = .593+.069*k
                    val trail = 26+18*k
                    if (t>=a) {
                        val stop = 140-215*(b-.45)+trail
                        x = if (t<b) coast(a,b,102-20*k+255*(a-.45),stop,255.0,-215.0) else cx+trail
                    }
                    yy += (17-depth)*hold(a,a+.062,b-.079,b)
                    yaw -= 2*phase(turn-.029,turn+.029)
                    pitch = 1.6*(arc(a,a+.062)-arc(b-.079,b))
                }
                2 -> {
                    // 255 - (-215) px/story: centre the flight over the dorsal fin.
                    val takeoff = 102-20*k+255*(start-.45)
                    yy = y+shoalRise(start,.088,22.0,depth)
                    pitch = shoalPitch(start,.088)
                    shoalShadow(x,y,yy-y,12)
                    ripple(takeoff,y,(t-start)/.059)
                    inletHit(takeoff+255*.088,y,(t-start-.088)*14,4.0)
                }
                3 -> {
                    val down = .45+.012*k
                    val deep = hold(down,down+.073,.686,.774)
                    yy += (16-depth+k)*deep
                    pitch = 2*(arc(down,down+.073)-arc(.686,.774))
                    if (k==0) exhale(116.0,y,.491,12.0)
                }
            }
            fish(x,yy,yaw,k*1.5,pitch)
            if (path==3) part(x,yy+3,A.minnow,y+11,pitch)
            if (k==0) focus(x,yy)
        }
    }

    private fun Stage.constellation() {
        // Keep the silver school on the darker water to the side of the sun path.
        val x = run(85.0,.45,68.0,.766,-52.0,294.0)
        val y = 201.0
        val wave = path==2
        val u = if (wave) hold(.45,.521,.75,.851) else hold(.45,.559,.784,.864)
        val lens = hold(.204,.333,.787,.866)
        val glint = x+34*(1-phase(.425,.552))+26*phase(.774,.867)
        val glintY = y + if (path==3) 6*phase(.583,.721) else 0.0
        for (k in -1..1) {
            val w = ((9-abs(k)*5)*lens).roundToInt()
            if (w>0) {
                val left = glint-w/2+1.6*sin(sec*3+k)
                shadow(glint,glintY+3*k+1,w+2)
                rect(left,glintY+3*k,w,1,if (k==0) 'w' else 'y')
            }
        }
        for (k in 0..6) {
            val order = if (k<4) 2*k else 13-2*k
            val dx = 15.0-7*order
            val dy = (if (k==0) 0 else if (k<4) -5 else 5)+sin(sec*5+k)
            val tx: Double
            val ty: Double
            var yaw = 1.0; var pitch = 0.0
            when (path) {
                0 -> {
                    // Gills, flank, forked tail. The same bend travels down both sides.
                    val rib = min(k,7-k)
                    val side = if (k<4) -1 else 1
                    val sweep = sin(6*sec-rib*1.2)
                    tx = when (rib) { 0 -> 19.0; 1 -> 8.0; 2 -> -4.0; else -> -17+abs(sweep)*2 }
                    ty = when (rib) { 0 -> 0; 1 -> 7; 2 -> 5; else -> 10 }*side+.95*rib*sweep
                    pitch = u*(if (rib==1 || rib==3) -side else side)*.85
                }
                1 -> {
                    val spin = linear(.548,.784)
                    val theta = 2*PI*(k/7.0+phase(.548,.784))
                    tx = 24*cos(theta); ty = -15*sin(theta)
                    val speed = 6*spin*(1-spin)*2*PI/.236
                    yaw = mix(1.0,((68-24*speed*sin(theta))/148).coerceIn(-1.0,1.0),u)
                    pitch = -u*cos(theta)*min(1.0,speed*.1)
                }
                2 -> {
                    tx = (3-order)*13.0
                    val a = .544+.021*order
                    val hit = a+.074
                    ty = shoalRise(a,.074,18.0,0.0)
                    pitch = .64*shoalPitch(a,.074)
                    // One short footprint per fish, fixed where its belly lands.
                    val q = linear(hit,hit+.048)
                    val end = 85+68*(hit-.45)+tx
                    if (q>0 && q<1) for (s in -1..1 step 2)
                        rect(end+s*(2+6*q),y+2*q,(4*(1-q)).roundToInt(),1,'l')
                }
                else -> {
                    // Two lobes first. Then the lower pair lean in, nose to nose.
                    val kiss = phase(.577,.676)
                    tx = when (k) { 0 -> 20.0; 1 -> 12.0; 2 -> 0.0; 3 -> -12.0
                        4 -> -20.0; 5 -> -10+5.5*kiss; else -> 10-5.5*kiss }
                    ty = when (k) { 1,3 -> -12.0; 2 -> -5.0; 5,6 -> 10+4*kiss; else -> 0.0 }
                    if (k==0 || k==3 || k==6) yaw -= 2*u
                    if (k==0 || k==4 || k>=5) pitch = u
                }
            }
            val fx = x+mix(dx,tx,u)
            val fy = y+mix(dy,ty,u)
            if (wave && ty<0) shoalShadow(fx,y,ty,9)
            fish(fx,fy,yaw,pitch=pitch,small=true)
            if (k==0) focus(fx,fy)
        }
    }

    // The shell comes out from behind the lip; its foot then needs support
    // from the stone, the moving back or the sand (not an interpolated cloud).
    private fun Stage.algae() {
        val bed = shelf()
        val brush = hold(.325,.365,.402,.433)
        val again = if (path==3) hold(.612,.647,.699,.724) else 0.0
        val rub = brush+again
        val clear = phase(.356,.431)
        val recoil = arc(.414,.492)
        val pass = if (path==3) phase(.47,.616) else 0.0
        val turn = when (path) {
            1 -> phase(.502,.595)
            3 -> hold(.537,.605,.727,.803)
            else -> 0.0
        }
        val blow = if (path==2) arc(.467,.521) else 0.0
        val scoop = if (path==0) phase(.47,.6) else 0.0
        val x = when (path) {
            1 -> run(102.0,.344,0.0,.539,to=-39.0)-7*phase(.462,.546)
            3 -> run(102.0,.344,0.0,.754)+26*pass
            2 -> run(102.0,.344,0.0,.632)+9*phase(.533,.611)+2*blow
            else -> run(102.0,.344,0.0,.64)+11*scoop
        }-3*recoil+.95*rub*sin(11*sec)
        val fy = 206+.55*sin(3*sec)+rub*(1+.55*sin(12*sec))-2*recoil+when (path) {
            0 -> 6*arc(.482,.594)-6*hold(.556,.661,.756,.908)
            2 -> -4*arc(.568,.731)+blow
            3 -> -15*arc(.47,.616)
            else -> -3*arc(.49,.603)
        }
        val tilt = 1.9*rub-1.4*recoil+when (path) {
            0 -> 1.7*arc(.484,.542)-1.7*arc(.556,.638)
            2 -> 1.7*arc(.551,.642)
            3 -> -1.8*arc(.47,.539)+1.8*arc(.54,.608)
            else -> 0.0
        }
        bank(115.0,bed,34)
        sprite(115,bed,A.rock)
        sprite(110,bed-5+clear*7,A.weed,1,(bed-4).roundToInt())
        val trim = if (path==3) phase(.641,.712) else 0.0
        sprite(121,bed-5+7*trim,A.weed,1,(bed-4).roundToInt())
        sucker(x,fy,1-2*turn,1-.76*rub,tilt)
        var sx = 115.0
        var sy = bed-6
        var tuck = 0.0
        when (path) {
            0 -> {
                // Slip the snout under the foot and slide it up the dorsal ridge.
                val ride = phase(.503,.62)
                sx = mix(sx,x-1,ride)
                val ridge = (1-(sx-x-1)/6).coerceIn(0.0,1.0)
                sy = min(sy, mix(sy,fy-3-5*ridge,phase(.517,.535)))
            }
            1 -> {
                sx += 5*phase(.491,.701)
                sy += max(0.0,sx-117)*.64
            }
            2 -> {
                // Jet, then a loaded shell sinking under water, then a short roll.
                val jet = linear(.48,.504)
                if (jet>0 && t<.532) {
                    val bx = 111+4*jet+3*phase(.504,.532)
                    air(bx,209-4*phase(.504,.532),2*arc(.48,.532))
                    air(bx-2,211-2*jet,1.3*arc(.48,.528))
                }
                val u = linear(.504,.573)
                sx += 14*u*(1.36-.36*u)+2*phase(.573,.614)
                sy += 6*u-6*jump(.504,.573)-arc(.573,.595)
                tuck = hold(.495,.508,.604,.661)
                if (u>0 && u<1) shadow(sx,bed,6)
            }
            else -> sx -= 3*phase(.533,.653)
        }
        val show = phase(.384,.438)
        val clip = (bed-6).roundToInt()
        if (show<1) sprite(sx,sy+7*(1-show),A.snail,1,clip)
        else {
            if (tuck>.58) sprite(sx,sy,"..iii/.iyori/iyhyoi/ioyrai/.iaai/..ii")
            else sprite(sx,sy,A.snail)
            val feel = (1-tuck)*phase(.437,.464)
            if (feel>.2) {
                line(sx+3,sy-3,sx+5,sy-3-3*feel,'i')
                dot(sx+5,sy-3-3*feel,'y')
                dot(sx+3,sy-4-feel,'i')
            }
        }
        focus(x,fy)
    }

    // Two continuous halves pivot on the same knot. Keep the teeth and the
    // pale exposed grain when they part; the left tip is the suction point.
    private fun Stage.rootLimb(x: Double, y: Double, d: Int, lift: Double, split: Boolean) {
        val tip = x+8*d
        val h = y+lift
        for (j in -1..2) {
            val c = when (j) { -1,2 -> 'i'; 0 -> 'h'; else -> 'k' }
            line(x,y+j,tip,h+j,c)
        }
        line(tip,h-1,tip,h+2,'i')
        line(tip-3*d,h,tip-d,h-3,'i')
        line(tip-2*d,h,tip-d,h-2,'j')
        dot(tip-4*d,y+lift*.5+1,'j')
        if (split) rect(x,y,1,2,'f')
    }

    private fun Stage.root() {
        val water = 194.0
        val bed = 244-19*phase(.502,.661)+23*phase(.769,.963)
        val deep = path==2
        val crack = path==3
        val drag = path==0
        val snag = arc(.37,.451)
        val tug = if (drag) hold(.454,.516,.605,.721) else 0.0
        val kick = if (path==1) arc(.46,.527)-arc(.527,.623) else 0.0
        val shake = if (crack) sin(5*PI*linear(.454,.552))*arc(.454,.552) else 0.0
        val down = if (deep) phase(.465,.682) else 0.0
        val free = if (deep) phase(.696,.788) else 0.0
        val x = when {
            t<.37 -> into(100.0,.37,70.0)
            drag -> out(100.0,.486,0.0,-39.0)+3*tug
            deep -> out(100.0,.72)+12*down
            else -> out(100.0,.593)+5*kick-2*shake
        }+1.4*snag
        val fy = 205+bob*(1-down+free)+2*snag-3*tug+4*kick+3.3*shake+
            15*down-19*free+(if (crack) 7*arc(.552,.677) else 0.0)
        val tilt = 1.6*snag+tug+2*kick+1.7*shake+1.9*arc(.47,.675)*down-2*arc(.69,.783)*down
        if (deep) bank(127.0,bed)
        sucker(x,fy,force=1-.68*tug+.32*abs(kick+shake),pitch=tilt)
        focus(x,fy)
        // Socket at (x+7,fy+2+tilt). The far end lags the fish, not vice versa.
        val hinge = when {
            t<.37 -> into(115.0,.37,-54.0,274.0)
            deep -> 115+12*down+1.4*snag
            else -> x+15
        }
        val lean = .85*sin(4*sec)+1.6*tug+1.9*shake-1.6*down
        val lip = if (deep && t>=.682) bed-3 else fy+2+tilt
        for (d in -1..1 step 2) {
            var bx = hinge
            var by = lip+lean
            var slope = d*lean
            if (path==1 || crack) {
                val at = if (crack) .552 else .527
                val hit = if (!crack) .631 else if (d<0) .669 else .639
                val u = linear(at,hit)
                val floating = phase(hit-.025,hit+.02)
                val rise = u*u*(2-u)
                if (t>=at) {
                    val to = if (!crack || d<0) -39.0 else 279.0
                    val speed = if (crack) 150.0*d else -72.0
                    bx = out(115.0,at,speed,to)
                    // Buoyancy resists both the tail kick and the last, abrupt shake.
                    val first = 207+bob+.85*sin(4*sec)
                    by = mix(first,water+bob,rise)-2.4*arc(hit,hit+.048)+.8*arc(hit+.048,hit+.091)
                    slope = d*(.85*sin(4*sec)+(if (crack) 2.2 else 1.6)*arc(at,hit))
                    val mx = bx+4*d
                    if (floating>0) {
                        shadow(mx,water+2,(9*floating).roundToInt())
                        if (floating>.5) rect(mx-2,water+1,5,1,'l')
                    }
                }
            }
            rootLimb(bx,by,d,slope,crack && t>=.552)
        }
        if (crack) exhale(115.0,water,.552,14.0)
        if (deep) exhale(127.0,water,.682,27.0)
    }

    // Impact is a place in the lake, not a follower of the departing swimmer.
    // Each drop inherits the plane's scale. Seconds below, not fractions of a tale.
    private fun Stage.shallowsImpact(x: Double, water: Double, at: Double, seconds: Double,
                                     height: Double, g: Double = 115.0) {
        val age = sec-at*seconds
        if (age<0 || age>1.12) return
        ripple(x,water,age/1.12)
        for (k in -2..2) {
            val v = sqrt(2*g*height*(1-.19*abs(k)+.065*k))
            if (age>=2*v/g) continue
            val px = x+k*(1+6.5*age)
            val py = water-age*(v-g*age*.5)
            dot(px,py,'w'); dot(px,py+1,'l')
        }
    }

    // A disturbance at the hips reaches the tail tip later. Keep short, connected
    // segments: the silhouette stays closed on the way into and out of a dive.
    private fun Stage.otter(x: Double, y: Double, z: Double, pitch: Double = 0.0,
                            reach: Double = 0.0, slap: Double = 0.0, tow: Double = 0.0) {
        otterPose(x,y,z,pitch,reach,slap,tow)
    }

    // The wrist and muzzle have independent pivots. Look up before taking a
    // weight on the nose; pin the last joint of the tail only while in use.
    private fun Stage.otterPose(x: Double, y: Double, z: Double, pitch: Double, reach: Double,
                                slap: Double, tow: Double, lift: Double = 0.0,
                                wrist: Double = 0.0, nose: Double = 0.0, look: Double = 0.0,
                                trail: Double = 1.0) {
        val b = y+z+1
        val h = b-4+pitch-.65*reach-2*nose-look+.47*sin(sec*3.5)*(1-nose)
        val beat = sec*6
        focus(x+3,b-7)
        if (z < -2) shadow(x,y,14)
        wake(x,y,20,z,speed=trail)
        var lx = x-4; var ly = b-3-pitch*.5
        for (k in 1..15) {
            val q = k/15.0
            val px = x-4-k
            val pin = max(tow,slap.coerceIn(0.0,1.0))
            val swing = sin(beat-k*.255)*(1+q*1.8)*(1-pin*q)
            val py = b-3+swing-pitch*(.5+q)-slap*q*q*5-tow*q*(4*q-3)
            val width = max(2,4-k/5)
            for (j in 0 until width) {
                val dark = j==0 || j==width-1
                val hue = if (py+j>y) { if (dark) 'n' else 'b' } else if (dark) 'i' else 'j'
                line(lx,ly+j,px,py+j,hue)
            }
            lx = px; ly = py
        }
        part(x,b,A.back,y,pitch)
        line(x+2,b-5,x+4,h-2,if (h>y) 'b' else 'j')
        part(x+6,h,A.face,y,pitch*.56*(1-nose))
        val px = x+4+10*reach+sin(sec*8)*(1-reach)+wrist
        val py = b-3*reach+pitch*.55-lift
        val elbow = x+4+5*reach
        val bend = b-1+pitch*.5-lift*.25
        for (j in 0..2) {
            val ink = if (j==1) { if (py>y+1) 'b' else 'j' } else 'i'
            line(x+2,b-4+j,elbow,bend-2+j,ink)
            line(elbow,bend-2+j,px,py-3+j,ink)
        }
        part(px,py,A.hand,y)
        if (z in -1.0..7.0) rect(x-4+sin(sec*4),y,6,1,'l')
        if (h-3<y) {
            line(x+10,h-2,x+14,h-1,'h'); line(x+10,h-3,x+14,h-4,'f')
            if (look>.5 || nose>.5) dot(x+8,h-6,'w')
            if (nose>.1) rect(x+11,h-4,3,2,'i')
            if ((sec%3.7)<.13 && look<.5) rect(x+6,h-5,2,1,'h')
        }
    }

    private fun Stage.stone() {
        val y = 201.0
        val miss = path==2
        val tail = path==3
        val balance = path==1
        val bed = shelf(220.0,.717)
        val x = when {
            t<.331 -> into(98.0,.331)
            miss -> out(131.0,.732)-33*(1-phase(.53,.654))
            else -> out(98.0,.652)
        }
        val caughtAt = if (tail) .63 else .56
        val nose = if (balance) phase(.486,.553) else 0.0
        val pluck = 24*hold(.214,.329,.344,.421)
        val dive = if (miss) 24*hold(.548,.654,.672,.761) else 0.0
        val sink = if (miss) 0.0 else (2.7-1.1*nose)*arc(caughtAt,caughtAt+.031)-.9*arc(caughtAt+.031,caughtAt+.069)
        val z = pluck+dive+sink+bob*(1-hold(.202,.244,.677,.742))
        val pitch = 2.5*(arc(.2,.322)-arc(.347,.42))-2*nose+
            if (miss) 2.6*(arc(.535,.647)-arc(.674,.764)) else 0.0
        val reach = phase(.258,.318)-nose
        // From rest into a 196 ms wrist flick. Match its last velocity to the
        // chord of the flight plus gravity. Neither bob nor swimmer moves the arc.
        val endX = when (path) { 1 -> 110.0; 2 -> 138.0; 3 -> 79.0; else -> 112.0 }
        val endY = when (path) { 1 -> -11.0; 2 -> 0.0; 3 -> -7.0; else -> -6.0 }
        val vx = (endX-112)/1.12
        val vy = (endY+10)/1.12-57.5*1.12
        val load = phase(.451,.466)
        val flick = linear(.466,.48)
        val drive = .098*(flick*flick-load)
        val follow = arc(.48,.503)
        val lift = 4*phase(.427,.451)-vy*drive+2.2*follow-4*phase(.497,.542)
        val wrist = vx*(drive+.034*follow)
        val slap = if (tail) coast(.525,.56,0.0,1.0,0.0,42.0)+.34*arc(.56,.586)-phase(.586,.633) else 0.0
        val look = hold(.45,.49,.51,.552)
        var sx = x+14+wrist
        var sy = y+z-6+pitch*.55-lift
        when {
            t<.331 -> { sx=112.0; sy=bed-1 }
            t<.48 -> Unit
            t<.56 -> {
                val dt = 14*(t-.48)
                sx = 112+vx*dt
                sy = y-10+dt*(vy+57.5*dt)
            }
            balance -> { sx=x+12; sy=y+z-11 }
            miss && t<.654 -> {
                // Penetration, rapid loss of speed to drag, settle on the shelf.
                sx = coast(.56,.654,138.0,145.0,195.0,0.0)
                sy = y+coast(.56,.654,0.0,18.0,545.0,78.0)
            }
            tail && t<.63 -> {
                val dt = 14*(t-.56)
                sx = 79+33*dt/.98
                sy = y-7+dt*(1/.98-57.5*(.98-dt))
            }
        }
        val flying = t>=.48 && t<caughtAt
        if (flying) shadow(sx,y+1,5)
        ripple(84,y,(t-.251)/.082)
        exhale(104.0,y,.285,10.0)
        shallowsImpact(106.0,y,.39,14.0,3.0)
        if (miss) {
            shallowsImpact(138.0,y,.56,14.0,5.0)
            exhale(141.0,y,.62,14.0)
            shallowsImpact(138.0,y,.721,14.0,4.0)
        }
        if (tail) ripple(79,y,(t-.532)/.084)
        otterPose(x,y,z,pitch,reach,slap,0.0,lift,wrist,nose,look)
        bank(124.0,bed,45) // Occlude the fingertips, not the retrieved stone.
        sprite(sx,sy,A.pebble)
        if (!flying && nose==0.0 && t>=.331 && (!miss || t<.48 || t>=.654)) {
            // Thumb over the front edge, including during the recovery dive.
            rect(sx-2,sy,2,1,if (sy>y) 'b' else 'h')
            dot(sx+2,sy,'i')
        }
    }

    private fun Stage.swim() {
        val y = 166.0
        val dip = hold(.298,.391,.424,.524)
        var x = run(120.0,.45,56.0,.632)
        var z = 16*dip+bob*(1-dip)
        var pitch = 2.6*(arc(.292,.388)-arc(.429,.523))
        var kx = into(84.0,.407,0.0,-53.0)
        // The kit tests the water but draws back before putting its ears under.
        var kz = 1+.65*sin(6*sec)+2*arc(.35,.402)-1.8*arc(.403,.469)
        var tilt = 1.8*arc(.333,.384)-1.4*arc(.386,.448)
        var tow = 0.0
        ripple(104,y,(t-.326)/.092)
        exhale(121.0,y,.37,9.0)
        if (t>=.45) when (path) {
            0 -> {
                // Back the tip up to the kit's chin; take up the slack only
                // once the forepaws close. Both swim at the same speed then.
                x = if (t<.58) coast(.45,.58,120.0,108.0,56.0,0.0) else out(108.0,.608,to=291.0)
                tow = phase(.527,.578)
                z += 1.6*arc(.593,.659)
                kx = mix(kx,x-24,phase(.58,.604))
                kz = mix(kz,z,phase(.547,.589))
                tilt += -1.4*arc(.528,.578)+arc(.583,.634)
                ripple(89,y,(t-.581)/.082)
            }
            1 -> {
                // Follow the *first* dive. A trail at the mother's last breath
                // marks the bend; the kit surfaces behind her, not through her.
                x = if (t<.655) coast(.45,.655,120.0,148.0,56.0,189.0) else out(148.0,.655,189.0,292.0)
                kx = if (t<.655) coast(.469,.655,84.0,123.0,0.0,189.0) else x-25
                val follow = hold(.488,.561,.593,.672)
                kz = mix(kz,13.0,follow)
                tilt += 2*arc(.468,.546)-2*arc(.594,.67)
                pitch -= 1.4*arc(.531,.61)
                exhale(128.0,y,.45,8.0)
                exhale(107.0,y,.562,10.0)
                shallowsImpact(123.0,y,.637,16.0,3.0,96.0)
            }
            2 -> {
                // Far water. Take-off and entry share the full horizontal
                // velocity; compress below the surface before each launch.
                x = when {
                    t<.534 -> coast(.45,.534,120.0,132.0,56.0,320.0)
                    t<.604 -> 132+320*(t-.534)
                    else -> out(154.4,.604,320.0)
                }
                kx = when {
                    t<.606 -> coast(.475,.606,84.0,113.0,0.0,350.0)
                    t<.663 -> 113+350*(t-.606)
                    else -> out(132.95,.663,350.0,263.0)
                }
                z = z*(1-phase(.45,.53))+4*arc(.473,.534)-15*jump(.534,.604)+
                    5*arc(.604,.655)-1.2*arc(.655,.701)+bob*phase(.663,.716)
                pitch += (5.6*linear(.534,.604)-2.8)*hold(.513,.534,.604,.653)
                kz = kz*(1-phase(.556,.606))+3*arc(.563,.606)-10*jump(.606,.663)+
                    3*arc(.663,.711)+phase(.681,.729)*(1+.5*sin(6*sec))
                tilt += (4*linear(.606,.663)-2)*hold(.583,.606,.663,.708)
                ripple(132,y,(t-.534)/.074); ripple(113,y,(t-.606)/.07)
                shallowsImpact(154.4,y,.604,16.0,7.0,96.0)
                shallowsImpact(132.95,y,.663,16.0,4.5,96.0)
            }
            3 -> {
                // Overtake underneath. Do not come up until clear of her face.
                kx = if (t<.68) coast(.467,.68,84.0,166.0,0.0,351.0) else out(166.0,.68,351.0,315.0)
                x = if (t<.68) coast(.45,.68,120.0,132.0,56.0,102.0) else out(132.0,.68,102.0,281.0)
                val race = hold(.462,.532,.611,.685)
                kz += 14*race-1.8*arc(.685,.723)
                tilt += 2*arc(.458,.532)-2*arc(.611,.681)
                pitch += 1.8*arc(.55,.615)-1.9*arc(.619,.701)
                ripple(87,y,(t-.489)/.084)
                shallowsImpact(159.0,y,.652,16.0,4.5,96.0)
            }
        }
        // While airborne the shadow can touch the water, not the trailing
        // strokes. Rebuild those only as the first splash falls behind.
        if (path==2) {
            otterPose(x,y,z,pitch,0.0,0.0,0.0,trail=1-hold(.517,.535,.604,.646))
            wake(kx,y,10,kz,speed=1-hold(.592,.606,.663,.706))
        } else {
            otter(x,y,z,pitch,tow=tow)
            wake(kx,y,10,kz)
        }
        if (kz < -2) shadow(kx,y,8)
        val tailY = y+kz-1+1.6*sin(sec*7)-tilt
        line(kx-3,y+kz-2-tilt,kx-9,tailY,'i')
        line(kx-3,y+kz-1-tilt,kx-8,tailY+1,if (tailY>y) 'b' else 'j')
        part(kx,y+kz,A.cub,y,tilt)
        if (tow>.88) {
            line(kx+2,y+kz-1,kx+5,y+z-3,'i')
            rect(kx+4,y+z-3,3,2,'h')
            dot(kx+6,y+z-2,'i')
        }
    }

    // The far semicircle goes behind the swimmer. The near one can catch
    // on the neck. At the surface the bubbles break from the top down.
    private const val HOOP_WATER = 198.0
    private fun Stage.hoop(x: Double, y: Double, r: Double, front: Boolean) {
        if (r<1) return
        for (k in 0 until 12) {
            val theta = (k+.5)*PI/6
            if ((cos(theta)<0)!=front) continue
            val tx = x+r*cos(theta)*.63
            val ty = y+r*sin(theta)
            if (ty<=HOOP_WATER) continue
            if (r>4) {
                rect(tx-1,ty-1,3,3,'n')
                rect(tx,ty-1,1,2,'l')
                dot(tx-1,ty-1,'w')
                if (k%3==0 && r>7) air(tx,ty,2.0)
            } else air(tx,ty,r*.39)
        }
    }

    private fun Stage.ball() {
        val y = HOOP_WATER
        val guest = path==3
        val collar = path==1
        val cut = path==2
        val x = when {
            t<.45 -> into(75.0,.417)
            guest -> if (t<.784) coast(.61,.784,75.0,132.0,0.0,220.0)-4*arc(.537,.61)
                     else out(132.0,.784,220.0)
            collar -> if (t<.59) coast(.45,.59,75.0,104.0,0.0,47.0) else run(104.0,.59,47.0,.715)
            cut -> out(85.0,.666)-10*(1-phase(.45,.536))-3*arc(.554,.64)
            t<.666 -> coast(.45,.666,75.0,130.0,0.0,150.0)
            else -> out(130.0,.666,150.0)
        }
        val climb = when (path) { 1 -> .626; 2 -> .62; 3 -> .716; else -> .596 }
        val surface = when (path) { 1 -> .758; 2 -> .74; 3 -> .825; else -> .727 }
        val deep = hold(.204,.333,climb,surface)
        val z = 23*deep+bob*(1-deep)
        val lean = 2.4*arc(.193,.332)-1.6*arc(climb,surface)+when (path) {
            1 -> 1.4*arc(.574,.622)
            3 -> -1.8*arc(.552,.622)
            else -> 0.0
        }
        val grow = phase(.321,.45)
        val caught = if (collar) phase(.566,.616) else 0.0
        val split = if (cut) phase(.536,.641) else 0.0
        val reach = if (cut) hold(.464,.536,.564,.629) else 0.0
        val pop = if (guest) .728 else .633
        val cx = if (t<.45) mix(x+12,104.0,grow) else 104+20*(min(t,pop)-.45)
        val cy = y+16-5.5*phase(.45,pop)
        val bx = mix(cx,x+3,caught)
        val by = mix(cy,y+z-6,caught)
        val r = grow*(10.5-4.5*caught-4*split)*(1-caught*phase(.729,.755))
        ripple(54,y,(t-.243)/.082)
        for (half in 0..1) {
            val front = half==1
            if (split>0) {
                // The leading half peels up first. Keep each last bead over
                // its own point of contact, well away from the other ripple.
                val first = phase(.536,.682)
                val last = phase(.536,.736)
                val left = phase(.682,.753)
                val right = phase(.736,.802)
                hoop(bx-14*split,mix(by,y+r,first)-1.55*r*left,r*(1-left),front)
                hoop(bx+14*split,mix(by,y+r,last)-1.55*r*right,r*(1-right),front)
            } else {
                val collapse = if (collar) 0.0 else phase(pop,pop+.087)
                // Rise faster than the ring contracts: each bead must cross
                // the meniscus before it bursts, not coalesce below it.
                hoop(bx,by-1.55*collapse*r,r*(1-collapse),front)
            }
            if (!front) {
                if (guest) {
                    val fx = if (t<.57) coast(.45,.57,256.0,106.4,-1600.0,-476.0)
                             else out(106.4,.57,-476.0,-39.0)
                    val duck = hold(.574,.62,.658,.769)
                    fish(fx,cy+12*duck,-1.0,pitch=1.8*arc(.571,.621)-1.7*arc(.666,.759))
                }
                otterPose(x,y,z,lean,reach,0.0,0.0,lift=4.5*reach)
            }
        }
        when (path) {
            1 -> ripple(111.7,y,(t-.69)/.094)
            2 -> {
                ripple(cx-14,y,(t-.682)/.082)
                ripple(cx+14,y,(t-.736)/.082)
            }
            else -> ripple(cx,y,(t-pop)/.09)
        }
    }

    // Dipping is led by the head, not by the centre of the bird. The high
    // crest, half-bow and closed neck overlap the same shoulder throughout.
    private fun Stage.grebe(x: Double, y: Double, z: Double = 0.0, yaw: Double = 1.0,
                            tip: Double = 0.0, pitch: Double = 0.0, display: Double = 0.0) {
        val d = if (yaw<0) -1 else 1
        val b = y+2+z
        val h = b-5+tip*8+pitch*.55+.52*sin(sec*4)-4*display
        val neck = x+yaw*(6+5*tip-2*display)
        val kick = sin(sec*10)
        if (abs(yaw)>.55) {
            val foot = x-yaw*(9+2*kick)
            val low = b+max(0.0,2*cos(sec*10))-.85*pitch
            line(x-5*d,b-1,foot,low,'n'); rect(foot-2,low,4,1,'b')
        }
        wake(x,y,19,z,d,abs(yaw)*(1-.6*display))
        val side = abs(yaw)
        if (side>.22) {
            part(x,b,if (side<.57) A.foreshortened else A.breast,y,pitch,d)
            if (display>.15 && side>.57) {
                part(x-2*d,b-1-display*3,A.breast,y,-display*2,d)
                sprite(x-5*d,b-3-display*5,A.wing,d)
            }
            if (side>.34) {
                val head = when { tip>.72 -> A.peck; tip>.315 -> A.bowed; else -> A.head }
                line(x+4*d,b-4,neck,h-1,if (z>4) 'b' else 'h')
                part(neck,h,head,y,tip,d)
                if (display>.1 && side>.57) {
                    sprite(neck-4*d,h-8-display*3,A.fan,d,h.roundToInt()-10)
                    sprite(neck-2*d,h-6-display*2,A.fan,-d,h.roundToInt()-7)
                }
            }
        }
        if (side<=.34) part(x,b,A.turn,y)
        if (z in -1.0..6.0) rect(x-4+sin(sec*4),y,7,1,'l')
    }

    // A fish held crosswise: tip over the belly, tail still kicking below.
    private fun Stage.grebeCatch(mx: Double, my: Double, wriggle: Double) {
        val tx = mx+2.5*wriggle
        line(mx,my+2,tx,my+6,'i')
        sprite(tx,my+8,".iii/.ioi/ioyoi/ii.ii")
        sprite(mx,my+5,"..ii/.iywi/ityyii/iliywi/itwwli/iwwlli/itllbi/.ibbi/..ii")
        rect(mx-4,my,6,1,'y'); dot(mx+2,my,'o')
    }

    private fun Stage.chase() {
        val y = 199.0
        var x = run(106.0,.45,120.0,.663)
        val plunge = hold(.356,.482,.552,.69)
        var z = 18*plunge+bob*(1-plunge)
        var tip = hold(.288,.364,.381,.447)
        var pitch = 3*arc(.328,.459)-2.6*arc(.557,.69)
        var fx = current(132.0,.45,-148.0,.64)
        var fy = y+8+sin(sec*6)
        var yaw = 1.0
        var dir = -1.0
        var slope = 0.0
        val grip = path==0 && t>=.481
        when (path) {
            0 -> {
                // The bill reaches the near flank, then rolls the catch upright.
                pitch -= 1.3*arc(.474,.537)+1.2*arc(.661,.738)
                val take = phase(.471,.506)
                fx = mix(fx,x+14,take)
                fy = mix(fy,y+z-10+pitch*.55+.52*sin(sec*4),take)
                dir += phase(.483,.506)
                slope = -2*take
                z += 1.7*arc(.69,.751)
            }
            1 -> {
                x = if (t<.62) coast(.45,.62,106.0,143.0,120.0,265.0) else out(143.0,.62,265.0)
                tip += .66*arc(.628,.704)
                pitch += 1.7*arc(.621,.691)-1.5*arc(.706,.783)
                dir += 2*phase(.454,.497)
                fx = if (t<.534) coast(.45,.534,132.0,138.0,-148.0,322.0) else 138+322*(t-.534)
                // Belly skims y at both ends. Between the jumps the fish
                // drives down, changes pitch under water, then thrusts up.
                val u = linear(.616,.679)
                fy = when {
                    t<.495 -> fy
                    t<.534 -> coast(.495,.534,y+8+sin(.495*14*6),y-3,0.0,-76/.082)
                    t<.616 -> y-3-19*jump(.534,.616)
                    t<.679 -> y-3+.063*u*(1-u)*mix(76/.082,44/.063,u)
                    t<.742 -> y-3-11*jump(.679,.742)
                    else -> coast(.742,.786,y-3,y+8,44/.063,0.0)+sin(sec*6)*phase(.786,.821)
                }
                slope = (4*linear(.534,.616)-2)*hold(.495,.532,.616,.645)+
                    (4*linear(.679,.742)-2)*hold(.648,.679,.742,.781)
                if (fy<y-3) shadow(fx,y,9)
                ripple(138,y,(t-.534)/.069)
                shallowsImpact(164.404,y,.616,14.0,5.0)
                ripple(184.69,y,(t-.679)/.061)
                shallowsImpact(204.976,y,.742,14.0,3.5)
            }
            2 -> {
                // Clear the belly first. Only then does the bird notice the
                // escape, put on the brakes and turn through the frontal pose.
                fx = if (t<.579) coast(.45,.579,132.0,101.0,-148.0,-262.0) else out(101.0,.579,-262.0,-39.0)
                fy += 17*hold(.452,.509,.545,.657)
                slope = 2*arc(.452,.51)-2*arc(.548,.656)
                x = if (t<.589) coast(.45,.589,106.0,120.0,120.0,0.0) else out(120.0,.589,0.0,-39.0)
                yaw -= 2*phase(.576,.658)
                tip += .53*arc(.481,.569)
                pitch += 1.7*arc(.467,.544)
            }
            3 -> {
                x = if (t<.674) coast(.45,.674,106.0,140.0,120.0,153.0) else out(140.0,.674,153.0)
                dir += 2*phase(.451,.491)
                fx = coast(.45,.64,132.0,158.0,-148.0,204.0)
                fy += 50*phase(.463,.593)
                slope = 1.8*arc(.467,.577)
                z = 18*phase(.356,.482)+34*phase(.48,.593)-52*phase(.619,.779)+
                    bob*(1-phase(.356,.482)+phase(.619,.779))
                pitch = 3*arc(.328,.459)+2.5*arc(.485,.582)-2.8*arc(.655,.773)
                tip += .8*arc(.492,.583)+.51*arc(.798,.899)
                exhale(126.0,y,.512,14.0)
                exhale(132.0,y,.551,32.0)
            }
        }
        exhale(114.0,y,.432,9.0)
        ripple(107,y,(t-.376)/.108)
        when (path) {
            1 -> shallowsImpact(145.0,y,.608,14.0,4.0)
            2 -> ripple(119.0,y,(t-.615)/.106)
            3 -> shallowsImpact(158.0,y,.724,14.0,6.0)
            else -> shallowsImpact(129.0,y,.608,14.0,4.0)
        }
        grebe(x,y,z,yaw,tip,pitch)
        // Keep the tips of the crown folded over the shorter diving pose.
        if (tip>.315 && tip<.54 && yaw==1.0) {
            val top = y+z-10+8*tip+.55*pitch+.52*sin(sec*4)
            val cx = x+6+5*tip
            val n = (4*(.54-tip)/.225).roundToInt()
            if (n>0) {
                rect(cx-3,top-n,5,n,'i')
                if (n>1) rect(cx-2,top-n+1,3,n-1,if (top>y) 'b' else 's')
            }
        }
        if (grip && t>=.506) {
            val beak = y+z-10+pitch*.55+.52*sin(sec*4)
            grebeCatch(x+14,beak,sin(sec*12)*(1-.73*phase(.562,.781)))
        } else {
            fish(fx,fy,dir,pitch=slope)
            if (grip) rect(x+10,fy,5,1,'y')
        }
        focus(x+2*yaw,y+z-4)
    }

    // age in seconds, not story time. Only the spray moves; the ring is
    // centred on the point of contact, even if the swimmer is already ahead.
    private fun Stage.lagoonLanding(x: Double, y: Double, age: Double, height: Double, ring: Double = 1.16) {
        if (age < 0 || age >= ring) return
        ripple(x,y,age/ring)
        if (age >= .85) return
        for (i in -2..2) {
            val h = height*(1-.19*abs(i)+.04*i)
            val z = age*(sqrt(230*h)-57.5*age)
            if (z <= 0) continue
            val px = x+i*(1+8*age)
            dot(px,y-z,'w'); dot(px,y-z+1,'l')
        }
    }

    private fun Stage.ferry() {
        val y = 166.0
        val x = run(93.0,.409,58.0,.68)
        val dive = path==1
        val cover = path==2
        val spring = path==3
        val step = if (dive) 0.0 else phase(.458,.516)
        val seat = if (dive) 0.0 else phase(.505,.555)
        val lean = arc(.371,.461)+.84*step*(1-seat)
        // Lower the stern to offer a foothold. The second stroke compresses
        // both bodies before the chick leaves; no swimming wake on the back.
        val push = if (spring) arc(.552,.593) else 0.0
        val z = .48*bob + .72*lean + 1.4*arc(.519,.588)*seat + 2.6*push -
            (if (spring) 1.2*arc(.593,.629) else 0.0)
        val pitch = -1.6*lean-1.3*push+if (dive) 1.4*arc(.527,.665) else 0.0
        val tip = .16*lean+if (dive) .53*arc(.54,.674) else 0.0
        var px = x-13-12*(1-phase(.19,.435))+6*step+4*seat
        var kz = mix(1+.6*sin(sec*6),z-3,step)-3*seat-1.4*arc(.475,.512)*step
        var tilt = -arc(.452,.528)
        val wing = if (cover) hold(.453,.517,.568,.647) else 0.0
        val tuck = if (cover) phase(.569,.646) else 0.0
        if (dive) {
            val sink = hold(.453,.541,.594,.662)
            px += 38*phase(.477,.679)
            kz += 15*sink-2*arc(.662,.706)
            tilt = arc(.453,.531)-arc(.591,.662)
            exhale(96.0,y,.533,10.0)
            ripple(83,y,(t-.46)/.078)
            lagoonLanding(132.0,y,16*(t-.662),3.0)
        } else if (spring && t>=.593) {
            val u = linear(.593,.665)
            px = x-3+34*u+4*(1-(1-linear(.665,.69)).pow(3))
            // Seat is 6 px above the lake. T=1.152 s; g=114.5 px/s².
            kz = -6*(1-u)-19*jump(.593,.665)+3*arc(.665,.687)-arc(.687,.716)+phase(.665,.7)
            tilt = (2*u-1)*(1-phase(.665,.69))
            if (t<.665) shadow(px,y,7)
            lagoonLanding(138.848,y,16*(t-.665),5.5)
        } else if (cover) {
            val peek = phase(.704,.758)
            px -= 2*tuck
            kz += 5.6*tuck-5.8*peek
            tilt += .8*arc(.681,.741)
        } else if (!spring) {
            kz += 1.6*phase(.562,.616)-.7*arc(.624,.714)
        }
        if (step<.83 || spring && t>=.665) wake(px,y,9,kz)
        if (dive) part(px,y+kz,A.little,y,tilt)
        grebe(x,y,z,tip=tip,pitch=pitch)
        if (wing>0) sprite(x-5-4*wing,y+z+3-9*wing,A.wing,-1,(y+z).roundToInt())
        if (spring && t in .593.. .665) {
            val spread = arc(.593,.665)
            val end = px-3-5*spread
            val h = y+kz-3-5*spread
            line(px-2,y+kz-3,end,h,'i'); line(px-2,y+kz-4,end,h-1,'w')
            line(px-2,y+kz-5,end,h-2,'i')
        }
        if (!dive) part(px,y+kz,A.little,y,tilt)
        if (tuck>0) {
            val hem = y+z+1-6*arc(.569,.646)
            sprite(x-4,y+z+9-9*tuck,"....iiiiii/..iicwwwcci/.iccsssssci/issssnnsssi/isnsnnnssi/.innnnnsi/..isssii/...iii",1,hem.roundToInt())
        }
        focus(x+2,y+z-4)
    }

    // The stem follows the yellow pixel of the crest, including the display
    // pose. Release it only after the two bills have met above the water.
    private fun Stage.courtship() {
        val y = 203+.55*bob
        val cross = path==2
        val nest = path==3
        val gift = path==1
        val show = if (path==0) hold(.517,.572,.656,.719) else 0.0
        val weave = if (cross || nest) phase(.525,.567) else 0.0
        val grow = if (cross || nest) phase(.553,.65) else 0.0
        val drift = out(116.0,.762,0.0,-58.0)
        val turn = if (cross) 0.0 else phase(.703,.772)
        val left = when {
            t<.508 -> into(103.0,.508)
            cross && t<.743 -> coast(.569,.743,103.0,157.0,0.0,430.0)
            cross -> out(157.0,.743,430.0)
            else -> 103-11*phase(if (nest) .55 else .59,.696)+out(0.0,.714,0.0,-134.0)
        }
        val stride = sin(10*sec)
        val pitch = 1.5*show*stride
        val lift = -show*(2+stride)
        val bow = if (gift) arc(.45,.516)+.72*arc(.556,.645) else 0.0
        val handoff = if (gift) phase(.509,.545) else 0.0
        val setDown = if (cross || nest) .3*hold(.503,.543,.56,.595) else 0.0
        val bend = if (nest) .3*arc(.606,.706) else 0.0
        for (d in 1 downTo -1 step 2) {
            val x = if (d>0) left else 232-left
            val yaw = d*(1-2*turn)
            val low = if (d>0) bow else 0.0
            val plunge = if (cross) {
                if (d>0) 15*hold(.566,.627,.697,.754) else 25*hold(.564,.63,.699,.777)
            } else 0.0
            val tip = setDown+if (cross) .74*hold(.55,.578,.589,.635) else bend
            grebe(x,y,lift+plunge+low*2,yaw,tip,pitch+low*2,show)
            if (path==0) {
                ripple(116-13*d,203,(t-.58)/.07)
                ripple(116-20.77*d,203,(t-.658)/.07)
            }
            if (cross) {
                exhale(116.0,203.0,.624,if (d>0) 10.0 else 18.0,d)
                if (d>0) lagoonLanding(162.0,203.0,16*(t-.754),4.0)
                else lagoonLanding(60.0,203.0,16*(t-.777),4.0)
            }
            if (d>0) focus(x+2*yaw,y+lift+plunge+low*2-4)
        }
        // The giver lets go before the birds part. Two stems, one grip, a
        // persistent fan of flowers rather than one bud covering the other.
        for (d in 1 downTo -1 step 2) {
            val owner = if (d>0) handoff else 1.0
            val side = 1-2*owner
            val yaw = 1-2*turn
            val bill = mix(left,232-left,owner)+side*(yaw*(6+5*setDown-2*show)+6.5*(yaw/.56).coerceIn(-1.0,1.0))
            val by = y-10+8*setDown+lift-4*show+pitch*.55+.52*sin(sec*4)+3.1*bow*(1-owner)+2*(1-abs(yaw))
            val rootX = mix(bill,drift-d*(if (cross) 11 else 3),weave)
            val rootY = mix(by,y-1,weave)
            var px = rootX; var py = rootY
            for (i in 1..5) {
                val u = i*.2
                val dx = if (cross) 11*cos(u*PI*.5) else 3-13*u
                val dy = if (cross) 21*sin(u*PI*.5) else 1+4*u*u
                val tx = mix(rootX-d*(7*u+.8*sin(3*sec+i)*u),drift-d*dx,grow)
                val ty = mix(rootY-(9+2*show)*u,y-dy,grow)
                line(px,py,tx,ty,'i'); line(px,py-1,tx,ty-1,'g')
                if (i==2) sprite(tx,ty+1,A.sprout,d)
                px=tx; py=ty
            }
            val bloom = when { cross || nest -> grow; gift -> handoff; else -> phase(.54,.578) }
            sprite(px,py,when { bloom<.32 -> A.bud; bloom<.72 -> A.wink; else -> A.carmine },d)
        }
        if (cross && weave>0) for (d in -1..1 step 2) {
            val foot = drift+11*d
            shadow(foot,y+1,(11*weave).roundToInt())
            sprite(foot,y+5*(1-weave),A.ribbon,d,y.roundToInt())
        }
        if (nest && weave>0) {
            val hatch = phase(.645,.711)
            val rim = y+6*(1-weave)
            shadow(drift,y+1,(18*weave).roundToInt())
            sprite(drift,rim-8*grow+3+8*hatch,A.pearl,1,y.roundToInt())
            sprite(drift,rim+5-10*hatch,A.chick,1,(y-2).roundToInt())
            for (d in -1..1 step 2) {
                sprite(drift+d*(2+3*hatch),rim-3*hatch,"i..i/ifwi/.ii",d,y.roundToInt())
                sprite(drift+d*3,rim,A.ribbon,d,y.roundToInt())
            }
        }
    }

    // The sculling pair sweeps back relative to travel, then recovers clear
    // of the surface. Front and rear pairs glide. A reaching toe leaves its
    // dimple and has a separate target (passenger, stem or flower).
    private fun Stage.skate(x: Double, y: Double, up: Double = 0.0, yaw: Double = 1.0,
                            load: Double = 0.0, reach: Double = 0.0, tx: Double = x,
                            ty: Double = y, rear: Boolean = false, perch: Double = 0.0,
                            brace: Double = 0.0) {
        val d = if (yaw<0) -1 else 1
        val b = y-4-up+2*load
        focus(x,b-2)
        val beat = x*.236
        val fold = ((up-10*perch)/8).coerceIn(0.0,1.0)
        val wet = up<.6 && perch<.1
        if (!wet && perch==0.0) shadow(x,y,10)
        for (side in -1..1 step 2) {
            for (i in -1..1) {
                val tap = if (i==(if (rear) -1 else 1) && side>0) reach else 0.0
                val lift = if (i==0 && wet) max(0.0,-2.5*sin(beat))*(1-brace) else 0.0
                val root = x+yaw*3*i
                val sweep = if (i==0 && wet) 4.5*cos(beat)*(1-brace) else 0.0
                val toe = x+yaw*(i*(10-3*fold-3*perch)-2*fold)+sweep
                val end = mix(toe,tx,tap)
                val h = if (i==0) 5.0-2.64*brace else 3.0
                val fy = mix(y+side*h*(1-.8*perch)-up-lift-2*fold,ty,tap)
                val knee = (root+end)*.5+yaw*i*(1+load)
                val ky = min(b-3+side-load-fold,fy-2)
                if (wet && lift<.6 && tap<.12) {
                    val pressure = if (i==0) (2*sin(beat)).roundToInt() else 0
                    shadow(end,fy+1,4+pressure+(2*load).roundToInt())
                    rect(end-1,fy,3,1,'l')
                }
                line(root,b-1,knee,ky,'i'); line(knee,ky,end,fy,'i')
                dot(knee,ky,'h')
                if (tap>.7) dot(end,fy,'y')
            }
            if (side==-1) {
                if (abs(yaw)<.28) sprite(x,b,"...iii/..iywyi/.iyriyri/..iojoi/..ikki/...ii")
                else if (abs(yaw)<.66) sprite(x,b,"......iiii/..iiiiywwyi/.iffoiiyri/ihookjjii/.ikkkkii/..iiii",d)
                else sprite(x,b,A.strider,d)
            }
        }
    }

    private fun Stage.rescue() {
        val y = 166.0
        // Wings fold at .26. Drag increases with speed: a falls from 116
        // to 40 px/s². Match the incoming horizontal speed at the stall.
        val fall = linear(.26,.352)
        var bx = when {
            t<.26 -> into(153.0,.26,-40/.092,269.0)
            t<.352 -> 153-40*fall
            else -> 111+2*(1-linear(.352,.388)).pow(3)
        }
        var by = 91+75*fall*fall*(1.28-.28*fall)-3*arc(.151,.26).pow(2)+
            2.6*arc(.352,.371)-arc(.371,.398)
        val stranded = hold(.374,.425,.45,.526)
        var lx = current(149.0,.45,-33.0,.67)
        var ly = y+14+bob
        var x = into(99.0,.431)
        var up = 0.0
        var yaw = 1.0
        var load = .72*arc(.361,.414)
        var reach = stranded
        var tx = bx-2
        var ty = by-1
        var roll = 0.0
        lagoonLanding(113.0,y,14*(t-.352),5.0)
        when(path) {
            0 -> {
                val shove = phase(.45,.607)
                val board = phase(.57,.637)
                x += 30*shove+out(0.0,.642,0.0,-168.0)
                yaw -= 2*phase(.647,.707)
                if (t>.602) lx = out(149-33*(.602-.45),.602,74.0)
                ly += (y-ly)*phase(.45,.565)+1.8*arc(.602,.644)
                bx = mix(bx+30*shove,lx,board)
                by += (ly-y-4)*board-2.5*arc(.57,.626)
                reach = hold(.374,.425,.604,.648)
                tx = bx-2; ty = by-1
                load += .54*arc(.528,.598)
                roll = phase(.579,.613)
            }
            1 -> {
                val mount = phase(.456,.561)
                x += out(0.0,.578,0.0,180.0)
                load += .8*arc(.489,.546)+.54*arc(.554,.584)
                val shoulder = phase(.523,.574)
                bx = mix(bx,x-2,mount)
                by += 2*load*mount-8*phase(.456,.531)-1.5*arc(.499,.559)
                reach = 1-shoulder
                tx = max(x+2,bx-2); ty = by-1+mount
                roll = phase(.457,.489)
            }
            2 -> {
                val flick = linear(.479,.502)
                val flight = 14*max(0.0,t-.502)
                val coast = min(.4,flight)
                x += out(0.0,.59,0.0,180.0)
                load += arc(.45,.491)
                bx = 111+2.47*flick.pow(3)+23*flight+2*flight*flight
                by = y-3*flick.pow(5)-46*coast+57.5*coast*coast-
                    43*phase(.531,.866)+1.2*sin(7*sec)*phase(.53,.58)
                reach = 1-phase(.502,.542)
                tx = min(bx-2,112.0); ty = max(y-6,by-1)
                roll = phase(.493,.527)
            }
            3 -> {
                // Land beyond the leaf. Catch the far rim *before* towing
                // it back so that neither helper nor leaf crosses the beetle.
                val land = 149-33*(.548-.45)+18
                val board = phase(.697,.76)
                val hook = phase(.567,.609)
                if (t>.609) lx = if (t<.724) coast(.609,.724,149-33*(.609-.45),117.0,-33.0,-9.0)
                    else out(117.0,.724,-9.0,-39.0)
                ly += (y-ly)*phase(.45,.546)+arc(.609,.658)+1.6*arc(.719,.762)
                if (t<.548) x += (land-99)*linear(.48,.548)
                else x = lx+18+4*arc(.548,.59)
                yaw -= 2*phase(.496,.544)
                up = 13*jump(.48,.548)
                load += arc(.45,.48)+arc(.548,.58)+.54*arc(.609,.695)
                reach = stranded*(1-phase(.45,.477))+hook
                tx = mix(bx-2,lx+6,hook); ty = mix(by-1,ly-3,hook)
                bx = mix(bx,lx,board)
                by += (ly-y-4)*board-2*arc(.702,.751)
                roll = phase(.697,.738)
                lagoonLanding(land,y,14*(t-.548),2.0)
            }
        }
        pad(lx,ly)
        skate(x,y,up,yaw,load,reach,tx,ty)
        val flying = t<.26 || path==2 && t>.525
        val body = when {
            flying || roll>.69 -> A.beetle
            roll>.28 || t in .26.. .274 -> "..ii/.iroi/irroi/.iai/..i"
            else -> A.beetleBack
        }
        val dir = if (t<.352) -1 else 1
        val clip = if (t in .352.. .398) 166 else 233
        sprite(bx,by,body,dir,clip)
        if (flying) {
            val open = if (t in .247.. .26) -1.0 else sin(sec*23)
            sprite(bx,by-3-open,if (open>0) A.wings else "ii.....ii/iyiiiiiyi/.ioooooi/..iaaai",dir)
        } else if (roll==0.0 && t in .378.. .7) {
            for (d in -1..1 step 2) line(bx+d,by-3,bx+3*d,by-5+d*sin(19*sec),'i')
        }
    }

    private fun Stage.drop(x: Double, y: Double, at: Double) {
        if (t>=at-.127 && t<at) {
            val q = linear(at-.127,at)
            val h = 55+(y-55)*q*q
            val px = x+10*(1-q)
            line(px+1,h-8,px,h-1,'l')
            sprite(px,h,"..i/.ili/ilwi/.ii")
        }
        // The first ring persists long enough to skirt both fronts. The
        // steeper second one catches the middle feet at x=94, t=.659.
        val span = if (at<.45) .306 else .14
        val age = (t-at)/span
        lagoonLanding(x,y,11*(t-at),6.0,11*span)
        if (age in .06.. .96) for (d in -1..1 step 2) {
            val edge = x+d*(3+14*age)
            val h = 3*age
            line(edge,y-h,edge+d,y,'b'); line(edge+d,y,edge,y+h,'b')
            dot(edge,y-h,'w'); dot(edge,y+h,'l')
        }
    }

    private fun Stage.drizzle() {
        val y = 164.0
        val duck = path==1
        val lx = run(74.0,.45,8.0,if (duck) .612 else .525,from=-76.0,to=-39.0)
        var x = into(104.0,.355)-10*phase(.355,.432)
        var yaw = 1.0; var up = 0.0; var front = 0.0
        var load = .85*arc(.355,.389)
        var reach = 0.0
        var lift = 0.0
        drop(116.0,y,.355); drop(108.0,y,.549)
        when(path) {
            0 -> {
                if (t>.544) x = if (t<.649) 94+43*linear(.544,.649) else out(137.0,.649,287.0)
                load += arc(.502,.544)+arc(.649,.681)
                up = 19*jump(.544,.649)
                lagoonLanding(137.0,y,11*(t-.649),3.0)
            }
            1 -> {
                reach = phase(.45,.478)
                lift = 11*phase(.478,.541)+arc(.541,.571)
                x = mix(x,lx+1,phase(.459,.56))
                load += .55*arc(.456,.518)
            }
            2 -> {
                // Round the rings in depth before turning back to the far lane.
                front = 16*hold(.45,.542,.638,.752)
                if (t>.516) x = if (t<.695) coast(.516,.695,94.0,145.0,0.0,320.0)
                    else out(145.0,.695,320.0)
                load += .65*arc(.475,.548)+.6*arc(.62,.691)
            }
            3 -> {
                yaw -= 2*phase(.556,.628)
                load += arc(.615,.659)+.75*arc(.718,.752)
                if (t>.659) x = if (t<.718) 94-22*linear(.659,.718) else out(72.0,.718,-306.0,-39.0)
                up = 6*jump(.659,.718)
                lagoonLanding(72.0,y,11*(t-.718),2.0)
            }
        }
        if (!duck || lift==0.0) pad(lx,y) else {
            shadow(lx,y+1,17)
            line(lx-6,y,lx-4,y-lift,'i'); line(lx-5,y,lx-3,y-lift,'g')
            sprite(lx,y-lift,A.pad)
        }
        skate(x,y+front,up,yaw,load,reach,lx+6-10*phase(.48,.55),y-2-lift,rear=true,
            brace=if (path==3) hold(.597,.649,.659,.688) else 0.0)
    }

    private fun Stage.stage() {
        val y = 205.0
        val bx = current(112.0,.397,-37.0,.692,-64.0)
        val tap = hold(.321,.36,.377,.412)
        val bloom = phase(.36,.43)
        val close = if (path==2) hold(.501,.565,.588,.616) else 0.0
        val scatter = if (path==3) phase(.48,.586) else 0.0
        val push = when(path) { 0 -> .692; 1 -> .54; 2 -> .616; else -> .506 }
        val land = when(path) { 0 -> .744; 1 -> .625; 2 -> .685; else -> .558 }
        val leap = when(path) { 1 -> 23.0; 2 -> 15.4; else -> 8.75 }
        val span = when(path) { 0 -> 25.0; 1 -> 52.0; 2 -> 37.0; else -> 17.0 }
        val origin = 112-37*(push-.397)
        val landing = origin+span
        val brace = when(path) {
            0 -> .65*arc(.668,push)
            1 -> 1.7*arc(.47,push).pow(2)
            2 -> 1.2*close
            else -> .75*arc(.465,push)
        }
        // Each step has a separate stance. Only loaded petals bend; the
        // foot, flower and rider share the same vertical displacement.
        var press = arc(.43,.463)+brace
        var x = mix(into(100.0,.357,-37.0),bx-13,phase(.303,.356))+13*linear(.39,.43)
        var up = 10*linear(.39,.43)+5.2*jump(.39,.43)
        var load = arc(.363,.39)+.6*press
        if (path==0) {
            x += -4*linear(.485,.515)+8*linear(.564,.594)-4*linear(.638,.668)
            up += 3*jump(.485,.515)+3*jump(.564,.594)+3*jump(.638,.668)
            val step = arc(.515,.544)+arc(.594,.623)
            press += step; load += .68*step
        }
        val front = if (path==3) -7*linear(push,land)+16*phase(land,.652)-9*phase(.652,.744) else 0.0
        if (t>=push) {
            x = if (t<land) origin+span*linear(push,land) else out(landing,land,.77*span/(land-push))
            up += leap*jump(push,land)-10*linear(push,land)
            load += arc(land,land+.032)
            press -= .85*arc(push,push+.039)
        }
        val water = if (path==3) y-7 else y
        lagoonLanding(landing,water,15*(t-land),if (path==1) 4.5 else 2.0)
        // Project all the way from takeoff, underneath the opaque pad.
        if (t>=.39 && t<land) shadow(x,y+front+1,10)
        pad(bx,y)
        val base = y-3-2*bloom+press
        if (scatter<1) {
            line(bx,y-3,bx,base,'m')
            sprite(bx,base+10*scatter,if (bloom<.35) A.bud else A.flower,1,(y-2).roundToInt())
        }
        for (d in -1..1 step 2) for (k in 1..2) {
            val px = bx+d*k*(5*bloom+20*scatter)
            val surface = y+(if (k==1) 10 else -6)+.6*sin(sec*4+k+d)
            val py = mix(base,surface,scatter)-3*arc(.48,.586)*scatter
            if (scatter>.8) shadow(px,surface+1,5)
            sprite(px,py,if (bloom<.35) A.bud else A.sidePetal,-d)
        }
        val perch = phase(.39,.43)-phase(push,land)
        skate(x,y+front,up-max(0.0,press)*perch,load=load,reach=tap,tx=bx-1,ty=y-5-bloom*4,perch=perch)
        // Two curling lips on the near side meet over the head, then peel
        // back before release. The rear corolla stays behind the animal.
        if (close>0) for (d in -1..1 step 2) {
            val n = (10*close).roundToInt()
            for (j in 0 until n) {
                val xx = bx+d*(9-j)
                val bottom = base+2-max(0,4-j)*.8
                val top = base-2-close*(15-abs(j-6)*1.55)
                line(xx,bottom,xx,top,'i')
                if (j>0 && j<n-1) {
                    val fold = mix(top,bottom,.25+.06*j)
                    line(xx,bottom-1,xx,top+1,'p')
                    line(xx,fold,xx,top+1,'v')
                    if (j in 3..6) dot(xx,top+1,'w')
                    if (j>3 && close>.45) line(xx,bottom-2,xx,fold+1,'v')
                }
            }
        }
    }

    // Tripod gait in lake coordinates. A planted toe has zero horizontal speed;
    // only the knee travels over it. Reverse motion without swapping the pose.
    private fun Stage.crab(x: Double, y: Double, left: Double = 0.0, right: Double = 0.0,
                           lead: Boolean = true, tuck: Double = 0.0, grip: Double = 0.0) {
        if (lead) focus(x,y-5+tuck)
        shadow(x,y+1,22)
        val belly = y+tuck
        for (d in -1..1 step 2) {
            for (k in 0..2) {
                val step = x/7 + .5*k + .25*d
                val u = ((step-floor(step))-.5).coerceAtLeast(0.0)*2
                val toe = (floor(step)+u*u*(3-2*u)-.5*k-.25*d+.25)*7 + d*(13-3*k)
                val knee = (toe+x+d*6)*.5+d
                val h = belly-7+k+.56*sin(4*sec+k)
                line(x+4*d,belly-5,knee,h,'a')
                line(knee,h,toe,y-2.3*sin(PI*u),'i')
                dot(knee,h,'h')
            }
            val pinch = if (d<0) left else right
            val cx = x+d*(9+abs(pinch)*2)*(1-grip)
            val cy = belly-6-abs(pinch)*5+.38*sin(sec*4+d)
            line(x+d*4,belly-3,cx,cy,'i'); line(x+d*4,belly-4,cx,cy-1,'o')
            sprite(cx,cy,if (pinch<-.1) A.fist else A.claw,d)
        }
        sprite(x,belly,A.crab)
        if ((sec+.35)%3.55<.135) for (d in -1..1 step 2) rect(x+3*d-1,belly-8,3,1,'h')
    }

    private fun Stage.harvest() {
        val y = 218.0
        val split = path==2
        val fling = path==3
        val drag = path==1
        val strain = phase(.395,.488)
        val settle = phase(.5,.57)
        val heave = if (drag) arc(.554,.688) else 0.0
        val recoil = if (fling) arc(.5,.562) else 0.0
        val both = if (split) hold(.5,.553,.579,.654) else 0.0
        val grip = .78*both
        val x = into(103.0,.388)-5*strain-4*recoil-6*heave+
            out(0.0,if (drag) .653 else .628,0.0,-143.0)
        val pull = strain*(1-settle)+heave
        val tuck = 1.2*pull-.6*recoil
        val lift = when { split -> .64*phase(.5,.55); drag -> -.24*settle; else -> .38*settle }
        val raise = 1-.45*pull+lift-.8*recoil
        val right = if (t<.402 || fling && t>=.5) raise else -raise
        val left = if (split) mix(.58*pull,-raise,phase(.45,.536)) else .58*pull+.95*recoil
        // Same hinge and vertical tremor as the shared crab. The stem bends
        // with the hand until the cut; the twig then recovers independently.
        val handX = x+(9+2*abs(right))*(1-grip)
        val handY = y+tuck-6-5*abs(right)+.38*sin(4*sec+1)
        val take = phase(.37,.395)
        val knot = into(114.0,.385,0.0,279.0)
        var fx = mix(knot,handX,take)-2.4*both
        var fy = mix(y-14,handY-2.5,take)
        val cutX = 98+9+2*.55
        val cutY = y+1.2-6-5*.55+.38*sin(4*14*.5+1)-2.5
        var tipX = fx
        var tipY = fy
        if (fling && t>=.5) {
            val age = 14*max(0.0,t-.538)
            // Release at the tangent of the straightening twig. Linear drag
            // relative to a 20 px/s current, terminal sinking speed 8 px/s.
            val lag = .5*(1-exp(-2*age))
            fx = coast(.5,.538,cutX,128.0,0.0,44*14.0)+20*age+24*lag
            fy = coast(.5,.538,cutY,198.0,0.0,-38*14.0)+8*age-46*lag
            tipX = if (age==0.0) fx else out(128.0,.612,0.0,291.0)+44*age*exp(-3.5*age)
            tipY = if (age==0.0) fy else 198-38*age*exp(-3.5*age)+6*phase(.538,.67)
        } else if (!drag && t>=.5) {
            tipX = cutX+11*phase(.5,.59)+out(0.0,.625,0.0,151.0)
            tipY = cutY-5*phase(.5,.594)-2*arc(.5,.555)
        }
        // Pivot the stalk past the right fork before release, so the fruit
        // has a clear trajectory and never travels back through the wood.
        val swing = if (fling) phase(.5,.548) else 0.0
        val bx = tipX+8+3*pull-20*swing
        val by = tipY-9-2*pull
        part(bx,by,A.log,234.0,2*pull-2*recoil)
        val attached = drag || t<(if (fling) .538 else .5)
        val end = if (attached) tipY-5 else by+1
        val fork = bx-5+10*swing
        line(fork,by-3,tipX+1,end,'i'); line(fork+1,by-3,tipX+2,end,'g')
        if (split && t>=.579) {
            for (d in -1..1 step 2) {
                val cx = x+d*(9+abs(raise)*2)*(1-grip)
                val cy = y+tuck-6-5*abs(raise)+.38*sin(4*sec+d)
                sprite(cx,cy-3.5,"..iii/.iwwyi/.ifyori/.iyrrai/..iaai/...ii",d)
            }
        } else sprite(fx,fy,A.fruit)
        crab(x,y,left,right,tuck=tuck,grip=grip)
    }

    // Three cuts of the same ink: a snip releases columns, never substitutes
    // a different leaf. Build these tiny masks once, outside the frame loop.
    private const val sunkenLeaf = "............iii.../.........iiiyoii../......iiiyoyorri../....iiyooyyorrai../" +
        "..iiyyooyfooraaai./.iyoyoyfforraaai../iooyyfforraraai.../.irrfrraaraaii..../..iiiaaaaiii....../..ijiiiii........."
    private val wholeShield = A.Joint(sunkenLeaf,2)
    private val shieldRibs = Array(3) { k ->
        A.Joint(sunkenLeaf.split('/').joinToString("/") { it.substring(k*6,k*6+6) },2)
    }

    // The foreground lip hides both the digging tool and the buried object.
    private fun Stage.siltHeap(x: Double, bed: Double, depth: Double) {
        if (depth<=0 || bed-depth>233) return
        for (i in -13..13) {
            val h = (depth*(1-i*i/169.0)).roundToInt()
            if (h==0) continue
            val top = bed-h
            rect(x+i,top,1,h+2,'s')
            dot(x+i,top,if (i and 3==1) 'h' else 'c')
            if (h>2 && i and 1==0) dot(x+i,top+2,'n')
        }
    }

    private fun Stage.shield() {
        val bed = shelf(219.0,.778)
        val bury = if (path==3) phase(.47,.594) else 0.0
        val x = run(103.0,.358,0.0,.665,to=260.0)-3*bury
        val fall = linear(.048,.435)
        val drift = (1-fall)*(174+6*sin(4*sec))
        var lx = 92.4+drift
        var ly = 204.8-(1-fall)*(39+3*sin(2.8*sec))
        var tilt = 1.9*sin(4*sec)*(1-fall)
        // Look up, catch on the left, give under the load before choosing.
        var tuck = 1.8*phase(.38,.428)+1.5*arc(.435,.487)
        var left = .8*phase(.348,.427)
        var right = 0.0
        var grip = 0.0
        val drawIn = phase(.45,.53)
        val slices = path==1 && t>=.535
        if (t>=.435) {
            when (path) {
                0 -> {
                    val peek = hold(.562,.6,.644,.699)
                    grip = .48*drawIn-.15*peek
                    right = .87*drawIn
                    left += .24*drawIn-.44*peek
                    tuck += 1.6*drawIn-2.9*peek-1.8*phase(.718,.79)
                    lx = x-10.6*(1-drawIn)-2*peek
                    tilt = 1.2*drawIn-3*peek
                }
                1 -> {
                    val snip = arc(.516,.554)+arc(.578,.616)
                    grip = .55*drawIn+.18*snip
                    right = drawIn
                    left += .2*drawIn
                    tuck *= 1-phase(.49,.575)
                    lx = x-10.6*(1-drawIn)
                    if (snip>.53) {
                        if (t<.56) left = -left else right = -right
                    }
                    if (t>.598) {
                        left *= 1-phase(.598,.674)
                        right *= 1-phase(.598,.674)
                        grip *= 1-phase(.598,.68)
                    }
                }
                2 -> {
                    val spring = phase(.477,.51)
                    left += .4*spring-1.2*phase(.51,.612)
                    tuck += 1.3*arc(.45,.497)-1.8*spring+1.4*arc(.51,.598)
                    lx = x-9-2*left
                    if (t>=.51) {
                        val age = (t-.51)*14
                        // Upward impulse, water drag, then 8 px/s terminal fall.
                        lx = out(91.6,.51,-550.0,-39.0)
                        ly = 201+8*age-15.3*(1-exp(-age/.34))
                        tilt = 2*sin(5*age)
                    }
                }
                else -> {
                    val dig = hold(.464,.562,.617,.696)
                    tuck += 6.8*dig-1.8*phase(.625,.696)
                    left *= 1-bury
                    right = .6*arc(.46,.57)
                    grip = .18*dig
                    lx = mix(x-10.6,91.0,bury)
                    tilt = -1.6*bury
                }
            }
            if (path!=2 || t<.51) ly = 207+tuck-5*abs(left)
            if (path==3) ly = mix(ly,bed+5,phase(.55,.628))
        }
        crab(x,218.0,left,right,tuck=tuck,grip=grip)
        if (slices) {
            for (k in 0..2) {
                val cut = if (k==0) .535 else .597
                val age = max(0.0,(t-cut)*14)
                val dx = 103.0+6*(k-1)
                val px = if (k==1) dx+7*phase(.597,.76) else
                    out(dx,cut,310.0*(k-1),if (k==0) -39.0 else 279.0)
                val py = 202+if (k==1) 47*phase(.597,.889) else 2.5*age-5*sin(min(PI,age*2))
                part(px,py,shieldRibs[k],234.0,1.7*sin(age*4))
            }
        } else part(lx,ly,wholeShield,234.0,tilt)
        bank(100.0,bed,28)
        if (path==3) siltHeap(91.0,bed,7*phase(.541,.629))
    }

    // The same two plates first lift apart, then travel together as a hollow roof.
    private fun Stage.splitMoult(x: Double, y: Double, seam: Double, roll: Double) {
        sprite(x-4-seam,y+roll,"...iii./..ihhhi/.ihffhh/ihhjhhj/ijjjjji/.ijji../..ii...")
        sprite(x+3+seam,y-roll,".iii.../iihhi../hhffhi./jhhjhhi/ijjjjji/..ijji./...ii..")
        if (seam>.49) line(x-2,y-4+roll,x+1,y-4-roll,'j')
    }

    private fun Stage.moult() {
        val bed = shelf(219.0,.768)
        val split = arc(.304,.49)
        val slide = phase(.371,.519)
        val loose = phase(.425,.519)
        var x = 133-20*slide+1.2*sin(11*sec)*split
        var hx = 133.0
        var hy = bed-4-5*split+3*loose
        var roll = split
        var claw = 0.0
        var tuck = 2.1*split
        var cover = 0.0
        when (path) {
            0 -> {
                val reach = phase(.516,.567)
                val lift = phase(.57,.653)
                x += 5*reach+out(0.0,.679,0.0,-168.0)
                tuck += 3.4*arc(.517,.617)
                claw = if (t<.567) 0.0 else -.18-.82*lift
                hx = mix(hx,x+15,reach)
                hy = mix(hy,213+tuck-5*abs(claw),reach)
                roll -= arc(.558,.655)+.8*sin(x*.6)*lift
            }
            1 -> {
                val rake = hold(.52,.577,.648,.701)
                x += 7*rake+out(0.0,.701,0.0,-154.0)
                tuck += 4.0*arc(.569,.668)
                claw = .66*arc(.512,.591)+.42*arc(.604,.673)
                hy += 6*phase(.578,.669)
                cover = 5*phase(.584,.683)
            }
            2 -> {
                val crawl = phase(.493,.699)
                val push = phase(.636,.703)
                val carry = 10*phase(.698,.823)
                val sx = 151-18*crawl-carry
                val sy = bed+6-7*phase(.456,.532)
                x += out(0.0,.682,0.0,-155.0)-3*arc(.654,.728)
                claw = .8*arc(.612,.734)
                sprite(sx,sy,A.snail,-1)
                line(sx-3,sy-2,sx-6,sy-4+sin(sx),'g')
                dot(sx-6,sy-4+sin(sx),'f')
                hx -= carry
                hy -= 4*push
                roll += 2*arc(.614,.695)
            }
            3 -> {
                // A pocket of air escapes the lower edge as the current lifts it.
                val surge = phase(.495,.59)
                hx = if (t<.646) coast(.495,.646,133.0,109.0,0.0,-225.0)
                     else out(109.0,.646,-225.0,-38.0)
                hy -= 8.5*surge+5*arc(.637,.831)+sin(4*sec)*surge
                roll -= 1.6*sin(4*sec)*surge
                tuck += 5*hold(.526,.565,.654,.71)
                x += out(0.0,.713,0.0,-157.0)
                claw = .8*arc(.674,.769)
                val u = linear(.508,.621)
                if (u>0 && u<1) air(132-12*u,215-20*u,2.5*min(1.0,6*min(u,1-u)))
            }
        }
        crab(x,bed-1-(bed-219)*phase(.304,.36),right=claw,tuck=tuck)
        splitMoult(hx,hy,1.5*split,roll)
        bank(133.0,bed,42)
        siltHeap(133.0,bed,cover)
    }

    private fun Stage.tadpole(x: Double, y: Double, pitch: Double = 0.0,
                              power: Double = 1.0, gulp: Double = 0.0) {
        focus(x,y)
        var prev = y
        for (k in 0..14) {
            val q = k/14.0
            val h = y+sin(11*sec-k*.31)*q*4.3*power-pitch*q*3.1
            val px = x-3-k
            val width = 5-k/3
            for (i in 0 until width) {
                val offset = i-width/2
                val tint = when (i) { 0 -> 'l'; width-1 -> 'n'; else -> 't' }
                line(px+1,prev+offset,px,h+offset,tint)
            }
            prev = h
        }
        part(x,y+4,A.kid,234.0,pitch)
        if (gulp>.1) {
            val h = y-2+pitch-2*gulp
            rect(x+3,h,3,2,'y'); rect(x+4,h,2,1,'i')
            dot(x+1,y+2,'w')
        }
    }

    // A stroke through the jelly travels from egg to egg. The two arcs of
    // membrane peel off the actual hatch point; a tail unfolds in their place.
    private fun Stage.glassEgg(x: Double, y: Double, k: Int, hatch: Double) {
        val tap = .403+.028*k
        val late = path==2 && k==2
        val shake = if (late) 1.35*sin(sec*14)*arc(.498,.603) else 0.0
        val rx = x+1.45*arc(tap,tap+.048)+shake+if (late) 1.8*arc(.607,hatch) else 0.0
        val ry = y-1.5*arc(tap,tap+.048)
        if (t<hatch) {
            sprite(rx,ry+1,"..nnn./.nlwlln/nlwwbbln/nlbtttln/nbtiitbn/.ntttbn/..nnnn")
            if (late && t>.552) line(rx-1,ry-5,rx+1,ry-3,'w')
        } else if (t<hatch+.057) {
            val peel = linear(hatch,hatch+.057)
            val n = (4*(1-peel)).roundToInt()
            if (n>0) for (d in -1..1 step 2) {
                val rim = x+d*(3+2*peel)
                line(rim,y-3+3*peel,rim,y-3+3*peel+n,'l')
                dot(rim-d,y-4+3*peel,'w')
            }
        }
    }

    private fun Stage.fryBreath(x: Double, at: Double) {
        val age = linear(at,at+.067)
        if (age<=0 || age>=1) return
        val w = (4*(1-age)).roundToInt()
        for (d in -1..1 step 2) line(x+d*(2+7*age),189,x+d*(2+w+7*age),189,'l')
    }

    private fun Stage.spawn() {
        val bed = shelf(220.0,.746)
        val meet = into(83.0,.403,54.0)
        var x = meet-2*arc(.403,.45)
        var y = 209+bob*(1-phase(.306,.398))
        var pitch = -.6*arc(.333,.403)+.75*arc(.403,.45)
        var gulp = 0.0
        when (path) {
            0 -> {
                x += if (t<.663) coast(.454,.663,0.0,68.0,0.0,290.0)
                     else out(68.0,.663,290.0,226.0)
                y -= 17*phase(.452,.509)-11*phase(.577,.691)
                pitch -= 1.65*arc(.452,.516)-.9*arc(.577,.686)
            }
            1 -> {
                x += out(0.0,.598,0.0,199.0)-8*arc(.453,.596)
                y += 4*arc(.451,.588)-5*phase(.62,.695)
                pitch += arc(.451,.541)-arc(.557,.646)
            }
            2 -> {
                // Make room for the first two; nose x+5 reaches the last rim
                // at 108. Spring back as it yields, then escort the latecomer.
                x += when {
                    t<.607 -> coast(.51,.607,0.0,20.0,0.0,140.0)
                    t<.638 -> coast(.607,.638,20.0,17.0,140.0,0.0)
                    else -> out(17.0,.638,0.0,211.0)
                }
                y += 3*arc(.457,.599)-9*phase(.654,.745)
                pitch += arc(.462,.525)-arc(.539,.604)+arc(.607,.64)
            }
            else -> {
                val up = hold(.475,.585,.694,.781)
                y -= 16*up
                pitch -= 1.3*up
                gulp = hold(.566,.587,.68,.717)
                x += out(0.0,.708,0.0,181.0)
                fryBreath(87.0,.585)
            }
        }
        for (k in 0..2) {
            val px = 91.0+10*k
            val py = bed-9-3*(k%2)
            sprite(px,bed+1,A.weed)
            line(px-1,bed-4,px,py,'m')
            val hatch = if (path==2 && k==2) .632 else .465+.04*k
            glassEgg(px,py,k,hatch)
            if (t<hatch) continue
            val start = phase(hatch,hatch+.047)
            val dir = if (path==1 && k==0) -1 else 1
            var fx = px
            var fy = py
            when (path) {
                0 -> {
                    // Rightmost egg joins first. No reversing through the clutch.
                    val queue = phase(.589,.699+.012*k)
                    fx += 3*start*(1-queue)+max(0.0,x-22-11*(2-k)-px)*queue
                    fy = mix(py-8*start,y+2+2*sin(sec*5+k),queue)-2*arc(hatch,hatch+.11)
                }
                1 -> {
                    fx = out(px,hatch+.025,0.0,if (k==0) -38.0 else 268.0+14*k)
                    fy += (if (k==2) 4.0 else -20.0-8*k)*phase(hatch,hatch+.101)
                    fy += 2*sin(5*sec+k)*start
                }
                2 -> {
                    val lead = phase(hatch,hatch+.14)
                    fx = mix(px,x+12+10*(2-k),lead)
                    fy = mix(py,y-6*(2-k)+1.4*sin(sec*5+k),lead)-10*arc(hatch,hatch+.14)
                }
                else -> {
                    val surface = .596+.032*k
                    val u = phase(hatch,surface)
                    fx += 6*u+out(0.0,.708,0.0,181.0)
                    fy = mix(py,191.0,u)+15*phase(.705+.011*k,.791+.011*k)
                    fryBreath(px+7,surface)
                    if (t>=surface && t<.705+.011*k) dot(fx+1,187,'y')
                }
            }
            val tip = fy-2+2*sin(sec*12+k)*start
            line(fx-dir,fy-1,fx-dir*(2+5*start),tip,'n')
            line(fx-dir,fy-2,fx-dir*(2+4*start),tip-1,'t')
            sprite(fx,fy,A.fry,dir)
        }
        bank(101.0,bed,30)
        tadpole(x,y+phase(.71,.787)*bob,pitch,1-.7*hold(.324,.4,.453,.53),gulp)
    }

    private const val slitPad = ".....iiiiiiiiiii....../...iigggggggggmmi...../..iggyggggmmmmmiiiiii./" +
        ".igggggmmtggggii....../iggggmmtggggmi...iimi./immmmgggggggmiiiiimgmi/" +
        ".immmtmmmgmgggmmmmmmi./...iiimmmmmmmmmmiii.../......iiiiiiiiii......"

    // A few droplets from each crossing; the water ring stays at the source.
    private fun Stage.padSplash(x: Double, at: Double, power: Double) {
        val age = (t-at)*14
        if (age<0 || age>1.12) return
        ripple(x,196,age/1.12)
        for (i in -1..1) {
            val speed = power-5*abs(i)
            val z = age*(speed-57.5*age)
            if (z>0) {
                val px = x+(15*i-5)*age
                dot(px,196-z,'w'); dot(px,197-z,'b')
            }
        }
    }

    private fun Stage.padShore(edge: Double) {
        if (edge>240) return
        for (i in 0..26) {
            val lip = 196.0-min(6.0,i*.44)
            rect(edge+i,lip,1,6,'n')
            rect(edge+i,lip,1,if (i%3==0) 2 else 3,'s')
            dot(edge+i,lip,if (i and 1==0) 'h' else 'c')
            if (i%8==3) sprite(edge+i+3,lip,A.weed)
        }
    }

    private fun Stage.breath() {
        // Touch at .38: the head pushes from below, the pad rebounds overhead.
        var x = into(96.0,.376)
        var lx = into(103.0,.376,0.0,277.0)
        var roof = 196+bob*(1-phase(.321,.377))-2*arc(.38,.428)
        var fy = roof+5+12*(1-phase(.247,.38))+4*phase(.394,.45)
        var pitch = -1.5*arc(.313,.439)+.5*arc(.407,.45)
        var gulp = 0.0
        var power = 1-.45*arc(.37,.444)
        var radius = 3.0
        var drift = 0.0
        var up = 0.0
        var shore = 272.0
        when (path) {
            0 -> {
                val reach = hold(.462,.556,.629,.704)
                x += 6*phase(.454,.539)+out(0.0,.694,0.0,169.0)
                lx += out(0.0,.686,0.0,-137.0)
                fy -= 8*reach
                gulp = hold(.506,.563,.621,.679)
                pitch -= 1.6*reach
                radius *= 1-phase(.499,.551)
                ripple(106,196,(t-.556)/.086)
            }
            1 -> {
                // x-17 is the tip of the tail. It sweeps through x=104..106
                // at the very top of its stroke, freeing the trapped pocket.
                x += 27*phase(.45,.56)+out(0.0,.639,0.0,148.0)
                pitch += 1.15*hold(.505,.54,.549,.595)
                power += .2*arc(.476,.557)
                val slip = phase(.54,.604)
                lx -= 4*slip+out(0.0,.648,0.0,141.0)
                roof -= 1.5*arc(.54,.596)
                drift = 16*slip
                up = 3*phase(.581,.62)
                radius *= 1-phase(.62,.641)
                ripple(118,196,(t-.62)/.097)
            }
            2 -> {
                lx -= 7*phase(.456,.581)+out(0.0,.636,0.0,137.0)
                // From last push to first belly contact: 0.84 s, g=115 px/s².
                // The underwater strokes meet the free arc at ±48.3 px/s.
                val age = (t-.6)*14
                x += when {
                    t<.6 -> coast(.45,.6,0.0,26.0,0.0,400.0)
                    t<.66 -> 26+400*(t-.6)
                    else -> out(50.0,.66,400.0,184.0)
                }
                if (t>=.45) fy = when {
                    t<.55 -> 205+6*phase(.45,.55)
                    t<.6 -> coast(.55,.6,211.0,192.0,0.0,-676.2)
                    t<.66 -> 192+57.5*age*(age-.84)
                    else -> coast(.66,.705,192.0,210.0,676.2,0.0)-6*phase(.705,.841)
                }
                pitch += arc(.452,.526)+(3*linear(.6,.66)-1.5)*hold(.528,.588,.664,.721)
                power += .52*arc(.527,.594)-.8*hold(.583,.607,.659,.691)
                val span = (15*hold(.573,.596,.666,.704)).roundToInt()
                if (span>0) reflect(x-4,196,span)
                padSplash(122.0,.6,22.0)
                padSplash(146.0,.66,32.0)
            }
            else -> {
                val brace = phase(.487,.548)
                val dock = phase(.846,.88)
                val recede = out(0.0,.905,0.0,53.0)
                shore = coast(.487,.803,272.0,220.0,-143.0,0.0)+recede
                val push = coast(.548,.846,0.0,106.0,0.0,104.0)
                lx += push+recede
                x += -14*phase(.45,.499)+5*brace+push+out(0.0,.878,0.0,84.0)
                fy -= 10*brace-15*phase(.846,.908)
                pitch += .9*arc(.453,.498)-1.1*brace+2.4*dock-1.3*phase(.877,.923)
                power += .56*hold(.503,.579,.802,.861)
                roof += arc(.846,.893)
                ripple(219,196,(t-.846)/.088)
            }
        }
        shadow(lx,roof+1,21)
        air(lx+3+drift,roof+3-up,radius)
        tadpole(x,fy,pitch,power,gulp)
        sprite(lx,roof,slitPad)
        if (gulp>.33) {
            // Only the mouth comes through the slot; the near lip stays in front.
            val tip = fy-2+pitch-2*gulp
            rect(x+3,tip,3,2,'y'); dot(x+4,tip,'i')
            line(lx+2,roof-2,lx+6,roof-2,'m')
        }
        rect(lx-4,roof+1,7,1,'l')
        if (path==3) padShore(shore)
    }

    // The back of the hinge and the front lips are separate planes. The stick,
    // grains and the first knot of the necklace pass between them.
    private fun Stage.bivalve(x: Double, y: Double, gape: Double) {
        focus(x,y-6)
        bank(x,y+2)
        shadow(x,y+1,22)
        val throat = y-6-5*gape
        for (i in 0..6) {
            val h = (gape*i*.72).roundToInt()
            rect(x-8+i,y-6-h,1,h+2,if (i<3) 'n' else 'p')
        }
        line(x-6,y-6,x-2,throat,'v')
    }

    private fun Stage.valveLips(x: Double, y: Double, gape: Double) {
        val w = (17-5*gape).roundToInt()
        for (i in 0..w) {
            val q = i.toDouble()/w
            val px = x-8+i
            val h = y-7-14*q*gape
            val height = (1+4.8*sin(PI*q)).roundToInt()
            rect(px,h-height,1,height+2,'i')
            if (height>1) {
                rect(px,h-height+1,1,height-1,if (i%3==1) 'p' else 'v')
                if (q<.65) dot(px,h-height+1,if (i%3==1) 'v' else 'w')
            }
            if (i>2) dot(px,h,if (i%4==0) 'v' else 'f')
        }
        sprite(x,y,A.clam)
    }

    private fun Stage.sieve() {
        val y = shelf(218.0,.778)+5*phase(.778,.98)
        val x = 94.0
        val take = if (path==3) phase(.627,.693) else 0.0
        val pinch = if (path==3) phase(.61,.632) else 0.0
        val cx = if (t<.62) coast(.45,.62,198.0,122.0,-405.0,0.0)
                 else out(122.0,.66,0.0,274.0)
        // Grains are small enough to swallow. A twig only leaves a 6 px gap.
        val gape = phase(.218,.368)-.09*arc(.392,.439)-when (path) {
            0 -> .56*hold(.525,.561,.574,.605)
            1 -> hold(.478,.513,.637,.735)
            2 -> .56*hold(.525,.561,.638,.691)
            else -> .56*hold(.525,.561,.632,.69)+.17*arc(.704,.784)
        }
        bivalve(x,y,gape)
        for (k in 0..5) {
            val a = .365+.024*k
            if (t>=a) continue
            val px = into(89.0,a,-205.0,276.0)
            val swallowed = phase(a-.048,a)
            val py = mix(207+3*sin(sec*5+k),212.0,swallowed)
            rect(px,py,3,2,'m'); dot(px,py,'g'); dot(px+1,py,'f')
        }
        if (path==2) {
            // The return current reaches the light scraps first, then the fork.
            for (k in 0..2) {
                val at = .595+.024*k
                val to = 119.0+8*k
                val px = if (t<at) coast(.45,at,254.0,to,-936.0,0.0)
                         else out(to,at)
                val py = 201-3*k+1.6*sin(4*sec+k)-4*phase(at,at+.073)
                line(px,py,px+3,py-1,'m'); dot(px+1,py,'g')
            }
        }
        var bx = if (t<.45) into(124.0,.45,-300.0,270.0)
                 else coast(.45,.54,124.0,103.0,-300.0,-170.0)
        val drift = 1-phase(.416,.536)
        var by = 211+.9*sin(sec*4)*drift
        var tilt = 1.1*sin(sec*3)*drift
        when (path) {
            0 -> {
                if (t>=.588) {
                    bx = out(103.0,.588,715.0)
                    val u = (t-.588)*15
                    by -= 12*(1-exp(-u*2.4))-4*phase(.659,.817)
                    tilt -= 1.6*arc(.588,.71)
                    for (k in 0..2) {
                        val q = (u-.09*k)/.95
                        if (q>0 && q<1) air(98+21*q,208-13*q,2.4*min(1.0,5*min(q,1-q)))
                    }
                }
            }
            1 -> {
                if (t>=.45) bx = out(124.0,.45,-300.0,-39.0)
                by -= 9*hold(.45,.521,.607,.8)+3*arc(.498,.591)
                tilt += 1.8*arc(.45,.541)-arc(.541,.643)
            }
            2 -> {
                if (t>=.661) bx = out(103.0,.661,0.0,279.0)
                by -= 13*phase(.664,.77)
                tilt -= 1.7*arc(.596,.755)
            }
            else -> {
                val pull = 1.6*arc(.619,.678)
                bx = mix(bx,cx-19,take)+pull
                by -= 5*take
                tilt -= 1.4*arc(.617,.711)
                val reach = .61*phase(.526,.604)+.39*take
                // Climb into view from the near edge, then plant before pulling.
                val feet = 251-33*phase(.45,.59)
                crab(cx+pull,feet,if (pinch>.45) -reach else reach,lead=false)
            }
        }
        part(bx,by,A.log,234.0,tilt)
        if (pinch>.45) {
            // Outside finger wraps the fork; don't redraw the whole crab over it.
            line(bx+7,by-1,bx+9,by-3,'i')
            line(bx+8,by-1,bx+10,by-3,'o')
        }
        valveLips(x,y,gape)
    }

    private fun Stage.necklace() {
        val x = 114.0
        val y = shelf(218.0,.776)+5*phase(.776,.98)
        val thread = 7.8
        val full = 4+7*thread
        val back = if (path==2) phase(.545,.728) else 0.0
        // One feed length, measured from the pore. The beads keep their pitch
        // in both directions; even the first knot emerges behind the near lip.
        val paid = (full+5)*(phase(.292,.532)-back)-5
        val pulse = sin(PI*paid/thread)
        val open = phase(.205,.31)-when (path) {
            2 -> .18*arc(.537,.728)*pulse*pulse+phase(.718,.794)
            else -> .27*arc(.565,.756)
        }
        bivalve(x,y,open)
        val lift = if (path==3) phase(.61,.675) else 0.0
        val cx = if (t<.606) coast(.45,.606,270.0,186.4,-730.0,0.0)
                 else out(186.4,.636,0.0,323.0)
        if (path==3) {
            val wrist = .86*phase(.521,.599)+.28*lift
            crab(cx,218.0,if (t<.606) wrist else -wrist,lead=false,tuck=1.5*arc(.598,.649))
        }
        val released = t>=.532 && path!=2
        val originX = x+3
        val originY = 210.0
        val slope = .365-if (path==3) .285*phase(.45,.594) else 0.0
        val wave = if (path==0) phase(.532,.659) else 0.0
        val stream = if (path==0) out(0.0,.532,0.0,148.0) else 0.0
        val sweep = if (path==1) phase(.532,.662) else 0.0
        val drift = if (path==1) out(0.0,.716,0.0,147.0) else 0.0
        val midX = originX+(full-3.5*thread)*cos(.365)+drift
        val midY = originY-(full-3.5*thread)*sin(.365)-sweep*(13.8+1.25*sin(3*sec))
        // Bend a straight line through an arc of constant chord. Neighbours
        // never pass through one another to close the clasp around the shell.
        val turn = if (path==1) PI*.25*phase(.553,.703) else 0.0
        val radius = if (turn>.0001) thread/(2*sin(turn*.5)) else 0.0
        val centroid = if (radius>0) sin(4*turn)/(8*sin(turn*.5)) else 0.0
        val angle = .365*(1-phase(.532,.622))
        if (path==1) {
            val rise = phase(.479,.652)
            val shellY = mix(247.0,midY+4,rise)
            val shellX = midX+3*sin(PI*rise)
            sprite(shellX,shellY,A.daughter)
            sprite(shellX,shellY-3-2*sweep,A.wink)
        }
        var lastX = originX; var lastY = originY
        var firstX = originX; var firstY = originY
        for (k in 0..7) {
            val s = paid-k*thread
            if (s<=-4) break
            var px = originX+s*cos(slope)
            var py = originY-s*sin(slope)+1.35*max(0.0,-s)
            if (released) when (path) {
                0 -> {
                    if (k==0) {
                        px += stream
                        py += wave*(4+2*sin(sec*3))
                    } else {
                        val bend = .365+wave*(.25*sin(3*sec-.64*k)-.365)
                        px = lastX-thread*cos(bend)
                        py = lastY+thread*sin(bend)
                    }
                }
                1 -> {
                    val j = 3.5-k
                    val dx = if (radius>0) radius*sin(j*turn) else j*thread
                    val dy = radius*(centroid-cos(j*turn))
                    px = midX+dx*cos(angle)+dy*sin(angle)
                    py = midY+dy*cos(angle)-dx*sin(angle)
                }
                3 -> {
                    if (k==0) {
                        if (t>=.606) {
                            px = cx-11
                            py += 1.5*arc(.598,.649)-2*lift
                        }
                    } else {
                        val bend = slope+lift*(.33*cos(.45*k)+.18*sin(.7*k-4*sec))
                        px = lastX-thread*cos(bend)
                        py = lastY+thread*sin(bend)
                    }
                }
            }
            if (k==0) {
                firstX=px; firstY=py
            } else line(mix(lastX,px,.33),mix(lastY,py,.33),px,py,'v')
            if (!released && s<=thread) line(originX,originY,px,py,'p')
            sprite(px,py+if (k==0) 3 else 2,if (k==0) A.pearl else A.wink,
                clip=if (s<0) 213 else 233)
            lastX=px; lastY=py
        }
        if (path==1 && t>.693) {
            val lock = phase(.693,.721)
            line(mix(lastX,firstX,.24),mix(lastY,firstY,.24),mix(lastX,firstX,.24+.43*lock),
                mix(lastY,firstY,.24+.43*lock),'f')
        }
        if (path==3 && t>=.606) {
            line(firstX-2,firstY+3,firstX+2,firstY+3,'i')
            line(firstX,firstY+2,firstX+2,firstY+1,'o')
        }
        valveLips(x,y,open)
    }
}
