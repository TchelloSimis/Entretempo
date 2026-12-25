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
            listOf("O adulto leva a cria no casco pela frente do galho", "Os dois mergulham em fila sob o galho",
                "O adulto empurra o galho e a cria vai no vácuo", "A cria escala o galho e salta para o outro lado"), "any", false, 17.0),
        Tale("Ilha de passagem", "Cágado", "Uma semente cai no casco e brota antes da próxima braçada.",
            listOf("Uma flor se abre ao sol", "Desenrolam-se duas folhas de samambaia",
                "Um fruto amadurece, cai e boia no lago", "A flor bate as asas e deixa o casco"), "spring", true, 16.0),
        Tale("Uma pitanga para três", "Cardume de lambaris", "Uma pitanga cai na água e três lambaris disputam a primeira mordida.",
            listOf("O líder salta com a fruta na boca", "O líder afunda com a fruta e arrasta o bando",
                "Cada lambari ganha um gomo", "O último fura a fila e volta com a pitanga"), "summer", false, 14.0),
        Tale("Vulto de couraça", "Cardume de lambaris", "Um cascudo atravessa o caminho de três lambaris.",
            listOf("O cardume se abre e torna a fechar", "Os três dão meia-volta e seguem o cascudo",
                "Os lambaris saltam um a um por cima da barbatana", "O cardume mergulha e volta em bloco"), "any", false, 14.0),
        Tale("Prata viva", "Cardume de lambaris", "Sete lambaris seguem um reflexo até desenhar uma figura com o corpo.",
            listOf("Imitam um peixe enorme", "Giram em torno da luz",
                "Fazem uma onda de saltos", "Fecham um coração em volta do reflexo"), "dusk", true, 15.0),
        Tale("Pedra com antenas", "Cascudo", "Ao raspar o limo de uma pedra o cascudo dá de cara com um caramujo.",
            listOf("O caramujo pega carona na barbatana", "O peixe recua e deixa a pedra para o caramujo",
                "Um sopro do peixe derruba o caramujo na areia", "O peixe contorna o caramujo e raspa a outra ponta"), "any", false, 16.0),
        Tale("Ventosa", "Cascudo", "Uma raiz à deriva fisga a boca do cascudo.",
            listOf("Ele viaja grudado à raiz", "A cauda bate e a raiz escapa para a superfície",
                "Ele arrasta a raiz para o fundo", "Uma sacudida parte a raiz em dois"), "rain", false, 14.0),
        Tale("Seixo de estimação", "Lontra", "A lontra apanha um seixo no fundo e o atira para cima.",
            listOf("Amortece a queda nas patas", "Equilibra o seixo na ponta do nariz",
                "O seixo escapa e ela mergulha para recuperá-lo", "Um golpe de cauda devolve o seixo às patas"), "any", false, 14.0),
        Tale("Aula de natação", "Lontra", "Um filhote hesita na hora de acompanhar o mergulho da mãe.",
            listOf("A mãe volta e puxa o pequeno com a cauda", "O pequeno mergulha na trilha de bolhas",
                "Mãe e filho saltam em sequência", "O pequeno dispara e a mãe vai atrás"), "any", false, 16.0),
        Tale("Argola de ar", "Lontra", "A lontra sopra um anel de bolhinhas debaixo da água.",
            listOf("Atravessa a argola de focinho", "A argola se prende ao pescoço como um colar",
                "A pata divide a argola em duas", "Um lambari atravessa a argola antes dela"), "any", true, 15.0),
        Tale("Pesca de fôlego", "Mergulhão", "Um mergulhão dobra o pescoço e persegue um lambari por baixo da água.",
            listOf("Volta com o lambari atravessado no bico", "O peixe escapa em dois saltos",
                "O peixe passa sob a barriga da ave, que dá meia-volta", "Os dois somem no fundo e só a ave volta"), "any", false, 14.0),
        Tale("Costas listradas", "Mergulhão", "Uma cria listrada tenta alcançar o dorso do mergulhão.",
            listOf("Sobe pela cauda e se aninha nas penas", "Nada por baixo e sai na frente",
                "O adulto ergue a asa e esconde o pequeno", "A cria usa as costas do adulto como trampolim"), "spring", false, 16.0),
        Tale("A dança das cristas", "Mergulhão", "Dois mergulhões se cortejam com ramos de um jardim submerso.",
            listOf("Erguem o peito e os ramos florescem juntos", "Um faz uma reverência e entrega o ramo ao outro",
                "Os ramos formam um arco e as aves mergulham por baixo", "Os ramos viram um ninho e uma cria sai de dentro"), "any", true, 16.0),
        Tale("Seis pés secos", "Alfaiate-d’água", "Um besouro cai na água diante do alfaiate.",
            listOf("O alfaiate empurra o besouro até uma folha", "O besouro sobe nas costas do alfaiate",
                "O alfaiate desvira o besouro e ele levanta voo", "O alfaiate traz uma folha para o náufrago"), "any", false, 14.0),
        Tale("Entre os pingos", "Alfaiate-d’água", "Um pingo quase acerta as pernas do alfaiate.",
            listOf("Salta por cima do segundo pingo", "Recua e se abriga sob uma folha",
                "Contorna os dois anéis pela frente", "Pega impulso na onda e desliza de volta"), "rain", false, 11.0),
        Tale("Vitória em miniatura", "Alfaiate-d’água", "Um toque da pata abre uma flor grande o bastante para servir de palco.",
            listOf("O alfaiate dança sobre as pétalas", "O miolo vira trampolim",
                "As pétalas se fecham e o soltam do outro lado", "A flor se desfaz e o alfaiate patina entre as pétalas"), "dawn", true, 15.0),
        Tale("Fruta presa", "Caranguejo-de-rio", "Um caranguejo tenta arrancar uma fruta de um ramo submerso.",
            listOf("Corta o talo e leva a fruta", "Arrasta o galho inteiro pela pinça",
                "Parte a fruta com as duas pinças", "Solta o ramo e a fruta dispara"), "any", false, 14.0),
        Tale("Escudo de folha", "Caranguejo-de-rio", "Uma folha afunda e assusta um caranguejo.",
            listOf("Ele se cobre com a folha", "Recorta a folha em tiras",
                "Rebate a folha com uma pinça", "Enterra a folha e volta a espiar por cima da areia"), "any", false, 14.0),
        Tale("Duas cascas", "Caranguejo-de-rio", "A carapaça se abre e o caranguejo sai de ré deixando uma cópia vazia.",
            listOf("Leva a casca vazia na pinça", "Enterra a muda na areia",
                "Um caramujo ocupa a casca", "Uma corrente levanta a casca e ele se abaixa"), "night", true, 18.0),
        Tale("Ovos de vidro", "Girino", "Um girino encosta numa postura e acorda os irmãos menores.",
            listOf("Os pequenos seguem em fila", "Cada irmão parte para um lado",
                "O último demora a romper a membrana e ganha ajuda", "Os irmãos sobem juntos para tomar ar"), "spring", false, 14.0),
        Tale("Teto verde", "Girino", "Um girino à procura de ar esbarra na parte de baixo de uma folha.",
            listOf("Respira pela fenda na folha", "Bate a cauda e solta o ar preso",
                "Dá a volta pela borda e salta", "Empurra a folha à frente até a margem"), "any", false, 14.0),
        Tale("Peneira de nácar", "Mexilhão", "A corrente traz grãos e um graveto para a concha entreaberta.",
            listOf("O mexilhão filtra os grãos e cospe o graveto", "Fecha a concha antes da batida",
                "Segura o graveto até a corrente virar", "Um caranguejo tira o graveto de entre as valvas"), "any", false, 15.0),
        Tale("Colar da maré", "Mexilhão", "De dentro do mexilhão sai um fio de pérolas, uma depois da outra.",
            listOf("A corrente desenrola o fio e o leva embora", "As pérolas se fecham em torno de outra conchinha",
                "O mexilhão recolhe o fio e fecha a concha", "Um caranguejo pesca o colar e foge de lado"), "night", true, 17.0)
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
        val h = b-2-lift+lean+.48*sin(sec*3)
        val beat = sec*6.5
        focus(x+2,b-4)
        wake(x+2,y,21,z,speed=pull)
        for (i in -1..1 step 2) {
            val px = x+5*i+i*2.4*cos(beat)*pull
            val py = b+1+i*1.6*sin(beat)+i*lean*.6
            part(px,py,A.leg,y,d=i)
        }
        line(x+5,b-4,x+10,h-2,if (b>y+5) 'b' else 'm')
        part(x+10,h,A.nose,y)
        part(x,b,A.shell,y,lean)
        if (h-4 < y) {
            if ((sec+.25)%3.6 < .13) rect(x+10,h-5,3,1,'g')
            dot(x+14,h-4,'i')
        }
        if (z in -1.0..7.0) rect(x-5+sin(beat),y,6,1,'l')
    }

    private fun Stage.visor() {
        val y = 166+bob
        val x = run(99.0,.39,46.0,.65)
        val dive = 14*(1-phase(.28,.39)) + if (path==0) 15*hold(.46,.545,.64,.78) else 0.0
        val flick = when(path) {
            1,3 -> -2*arc(.45,.485) + 3*arc(.485,.535)
            2 -> -2*arc(.45,.515)
            else -> 0.0
        }
        val head = 3*hold(.322,.41,.44,.53)+flick
        val tip = -1.4*arc(.29,.394)+if (path==0) 1.7*arc(.459,.53) else 0.0
        terrapin(x,y,dive,head,tip,.85)
        val contact = phase(.335,.36)
        val onHead = y+dive-6-head+tip+.48*sin(sec*3)
        var lx = mix(into(107.6,.36,-27.0,269.0),x+10,contact)
        var ly = mix(y,onHead,contact)
        var tilt = -.8
        when (path) {
            0 -> {
                val release = phase(.461,.5)
                lx = mix(lx,current(114.0,.5,-46.0,.64),release)
                ly = mix(ly,y,release)
                ripple(114,y,(t-.493)/.095)
                exhale(114.0,y,.51)
            }
            1 -> {
                val u = linear(.508,.607)
                lx -= 11*u; ly = mix(ly,y-8,u)-10*jump(.508,.607)
                tilt += 2.5*jump(.508,.607)
            }
            2 -> {
                val q = phase(.47,.56)
                lx += 7*q; ly = mix(ly,y-2,q)
                tilt += 2*q
            }
            3 -> if (t>.506) {
                lx = if (t<.658) 114.34+300*(t-.506) else out(159.94,.658,163.0)
                ly = y-11*(1-linear(.506,.658))-17*jump(.506,.658)
                tilt += 2*arc(.506,.68)
                spray(160.0,y,.658,3.0)
            }
        }
        if (ly>=y-1) shadow(lx,y+1,10)
        part(lx,ly,A.shield,y,tilt)
    }

    private fun Stage.log() {
        val y = 166+bob
        val x = run(94.0,.45,105.0,.66)
        val bx = if (path==2 && t>=.506) x+23 else current(124.0,.45,-20.0,.68)
        val dive = path==1 || path==3
        val z = when (path) {
            1 -> 15*hold(.475,.56,.677,.762)
            3 -> 15*hold(.46,.52,.637,.723)
            else -> 0.0
        }
        val lane = if (path==0) 9*hold(.45,.532,.694,.824) else 0.0
        var kx = run(108.0,.42,13.0,.7)
        var kz = 1.0 + .48*sin(5*sec)
        when (path) {
            0 -> {
                val climb = phase(.451,.548)
                kx = mix(kx,x-2,climb)
                kz = mix(kz,-7.6,climb)-3*jump(.464,.548)
            }
            1 -> {
                kx += 45*phase(.452,.659)
                kz += 12*hold(.45,.492,.607,.686)
                exhale(108.0,y,.505)
                spray(156.0,y,.654,4.0)
            }
            2 -> {
                val tuck = phase(.45,.593)
                kx = mix(kx,x-18,tuck)
                kz += 5*arc(.45,.6)
            }
            3 -> {
                kx = mix(kx,bx-1,phase(.45,.525))
                kz -= 5*phase(.45,.524)+4*jump(.456,.525)
                if (t>.558) {
                    kx = if (t<.68) 120.84+260*(t-.558) else out(152.56,.68,185.0)
                    kz += 5*linear(.558,.68)-13*jump(.558,.68)
                }
                spray(153.0,y,.68,5.0)
            }
        }
        val rock = if (path==2) arc(.502,.585) else if (path==3) -arc(.523,.59) else 0.0
        if (dive) terrapin(x,y,z,lean=if (path==1) 2*arc(.468,.56)-2*arc(.675,.768)
                                      else 2*arc(.45,.53)-2*arc(.64,.74))
        if (path==1 || path==2) part(kx,y+kz,A.calf,y,arc(.45,.5))
        shadow(bx,y+2,19)
        part(bx,y+1+abs(rock),A.log,y,rock*2)
        if (!dive) terrapin(x,y+lane,z,lean=rock)
        if (path==0 || path==3) part(kx,y+lane+kz,A.calf,y+lane,-arc(.45,.54))
    }

    private fun Stage.islet() {
        val x = run(94.0,.34,69.0,.72)
        val y = 166+bob+1.5*arc(.336,.405)
        terrapin(x,y,lean=arc(.34,.42))
        val grow = phase(.35,.547)
        val top = y-8-13*grow
        val sway = grow*(1.2*sin(4*sec)-3*phase(.7,.84))
        val stem = x+sway
        if (t<.37) {
            val q = linear(.19,.34)
            sprite(x+49*(1-q),if (t<.34) 57+101*q*q else y-8-2*jump(.34,.37),A.seed)
        }
        if (grow<=0) return
        line(x,y-7,stem,top,'i'); line(x+1,y-7,stem+1,top,'g')
        sprite(stem,top+6,A.sprout,1,(y-8).roundToInt())
        if (path==1) {
            for (d in -1..1 step 2) {
                var px = stem; var py = top
                for (i in 1..5) {
                    val q = phase(.452+.021*i,.518+.025*i)
                    val tx = stem+d*i*2*q
                    val ty = top+q*(abs(i-3)-3)
                    line(px,py,tx,ty,'m')
                    if (q>.2) sprite(tx,ty+4*(1-q),A.fern,d,ty.roundToInt())
                    px = tx; py = ty
                }
            }
            return
        }
        val bloom = phase(.503,.576)
        if (grow>.25 && bloom<.8) sprite(stem,top,A.bud)
        val fruit = path==2 && t>.59
        val fly = path==3 && t>.62
        val petal = bloom*(1-if (fruit) phase(.59,.64) else if (fly) phase(.62,.65) else 0.0)
        for (d in -1..1 step 2) if (petal>.05)
            sprite(stem+4*d*petal,top+5*(1-petal),A.sidePetal,d,top.roundToInt())
        when {
            fruit -> {
                val q = linear(.643,.737)
                val fx = if (q<1) mix(stem,134.0,q) else out(134.0,.737,52.0)
                val fy = mix(top+3,y+2,q*q)+3*arc(.737,.782)
                sprite(fx,fy,if (t<.607) A.bit else A.fruit)
                spray(134.0,y,.737,3.5)
            }
            fly -> {
                val u = phase(.62,.71)
                val tx = out(113.0,.62,46.0)+sway*(1-u)
                val ty = top-37*linear(.62,.978)+u*4*sin(sec*5)
                sprite(tx,ty,if (sin(sec*18)>.05) A.wings else A.nymph)
            }
            bloom>.4 -> sprite(stem,top,A.flower)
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

    private fun Stage.windfall() {
        val y = 201+bob
        val q = linear(.126,.33)
        var px = 111-9*(t-.33)+35*(1-q)
        var py = if (q<1) 59+144*q*q else y+2+5*arc(.33,.389)-arc(.389,.44)
        spray(111.0,y,.33,8.0)
        for (k in 2 downTo 0) {
            val lag = k*.032
            val delay = k*.019
            var x = run(105.0-14*k,.45+delay,70.0,.665+delay)
            var yy = y+4+(k%2)*6+sin(sec*5+k)
            var yaw = 1.0; var pitch = 0.0
            when (path) {
                0 -> {
                    val a = .48+lag
                    val u = linear(a,a+.133)
                    val launch = 107.1-14*k+70*(lag-delay)
                    if (t>a) x = if (u<1) launch+35*u else out(launch+35,a+.133,246.0)
                    yy -= (23-3*k)*jump(a,a+.133)
                    pitch = (4*u-2)*hold(a-.028,a,a+.133,a+.167)
                    spray(launch+33,y,a+.126,5.0)
                }
                1 -> {
                    yy += 14*hold(.46+lag,.6+lag,.716,.878)
                    pitch = 1.6*(arc(.464+lag,.6+lag)-arc(.716,.878))
                }
                2 -> {
                    val close = phase(.455,.58)
                    x += (k*15.5)*close-k*15*phase(.58,.726)
                    yy = mix(yy,y+4,close)+(k-1)*(8*arc(.45,.58)+11*phase(.58,.7))
                    if (t>=.58) sprite(x+5,yy+1,A.bit)
                }
                3 -> if (k==2) {
                    x = mix(x,119.0,phase(.45,.568))
                    if (t>.568) x = out(119.0,.568,0.0,-39.0)
                    yy -= 12*jump(.46,.58)-8*phase(.576,.664)
                    yaw -= 2*phase(.566,.624)
                } else yy += 8*arc(.45,.644)
            }
            fish(x,yy,yaw,k*2.0,pitch)
            if (k==0) focus(x,yy)
            if (k==(if (path==3) 2 else 0)) {
                val bite = if (path==3) phase(.535,.568) else phase(.45,.479)
                px = mix(px,x+6*yaw,bite); py = mix(py,yy+2+pitch,bite)
            }
        }
        if (path!=2 || t<.58) sprite(px,py,A.fruit)
    }

    private fun Stage.crossing() {
        val y = 207+bob
        val cx = current(138.0,.45,-188.0,.706,-72.0)
        sucker(cx,y,-1.0)
        for (k in 0..2) {
            val a = .463+.044*k
            var x = run(106.0-15*k,.45,161.0,.69,to=289.0)
            var yy = y+(k%2)*5+sin(sec*4+k)
            var yaw = 1.0; var pitch = 0.0
            when (path) {
                0 -> yy += (if (k==1) 8 else -13)*hold(a-.012,a+.071,.637+.024*k,.785)
                1 -> {
                    x = mix(x,cx+21+14*k,phase(a,a+.174))
                    yy += 15*arc(a,a+.193)
                    yaw -= 2*phase(a+.079,a+.164)
                }
                2 -> {
                    yy -= 22*jump(a,a+.144)
                    pitch = (4*linear(a,a+.144)-2)*hold(a-.023,a,a+.144,a+.173)
                    val hit = 106.0-15*k+161*(a+.144-.45)
                    spray(hit,y,a+.144,5.0)
                }
                3 -> {
                    yy += 36*hold(.45+.009*k,.558+.009*k,.597,.729)
                    pitch = 2*(arc(.45,.557)-arc(.597,.729))
                    exhale(111.0-13*k,y,.492+.009*k,14.0)
                }
            }
            fish(x,yy,yaw,k*1.5,pitch)
            if (k==0) focus(x,yy)
        }
    }

    private fun Stage.constellation() {
        val x = run(106.0,.427,67.0,.705,-44.0,287.0)
        val y = 206+bob
        val u = hold(.45,.576,.722,.846)
        val lens = hold(.23,.37,.73,.82)
        for (k in -1..1) {
            val w = ((7-abs(k)*4)*lens).roundToInt()
            if (w>0) rect(x-w/2+2*sin(sec*3+k),y+3*k,w,1,if (k==0) 'w' else 'y')
        }
        for (k in 0..6) {
            val angle = 2*PI*k/7
            val dx = 19-11*min(k,7-k)-if (k>=4) 6 else 0
            val dy = if (k==0) 0 else if (k<4) -5 else 5
            var tx = 0.0; var ty = 0.0; var yaw = 1.0; var leap = 0.0
            when (path) {
                0 -> {
                    tx = when(k) { 0 -> 22.0; 1,6 -> 10.0; 2,5 -> -4.0; else -> -21.0 }
                    ty = when(k) { 0 -> 0.0; 1,2 -> -6.0; 3 -> -9.0; 4 -> 9.0; else -> 6.0 }
                }
                1 -> {
                    val theta = angle + 2*PI*linear(.49,.784)
                    tx = 23*cos(theta); ty = -13*sin(theta)
                    yaw = mix(yaw,(-2*sin(theta)).coerceIn(-1.0,1.0),u)
                }
                2 -> {
                    tx = (3-(if (k<4) 2*k else 13-2*k))*11.0
                    val a = .533+.014*(3-tx/11)
                    leap = 20*jump(a,a+.108)
                    ripple(106+67*(a+.108-.427)+tx,y,(t-a-.108)/.08)
                }
                3 -> {
                    // Reserve two separate places at the point: their noses meet.
                    tx = when (k) { 0 -> 21.0; 1 -> 13.0; 2 -> 0.0; 3 -> -13.0
                        4 -> -21.0; 5 -> -5.0; else -> 5.0 }
                    ty = when (k) { 1,3 -> -12.0; 2 -> -5.0; 5,6 -> 12.0; else -> 0.0 }
                    if (k==6) yaw -= 2*u
                }
            }
            val fx = x+mix(dx.toDouble(),tx,u)
            val fy = y+mix(dy.toDouble(),ty,u)+sin(sec*6+k)-leap
            fish(fx,fy,yaw,small=true)
        }
        focus(x,y)
    }

    private fun Stage.algae() {
        val bed = shelf()
        val rub = hold(.334,.409,.45,.493) + if (path==3) hold(.616,.651,.703,.731) else 0.0
        val rock = 115.0
        val pass = if (path==3) phase(.462,.633) else 0.0
        val turn = when(path) {
            1 -> phase(.45,.535)
            3 -> hold(.544,.639,.709,.791)
            else -> 0.0
        }
        val x = when(path) {
            1 -> run(103.0,.4,0.0,.494,to=-39.0)
            3 -> run(103.0,.4,0.0,.754)+24*pass
            else -> run(103.0,.4,0.0,.607)
        }
        val fy = 206+.55*sin(3*sec)+rub*sin(12*sec)-when(path) {
            0 -> 6*hold(.491,.63,.74,.897)
            3 -> 14*arc(.462,.633)
            else -> 0.0
        }
        bank(rock,bed)
        sprite(rock,bed,A.rock)
        val clear = phase(.363,.499)
        sprite(110,bed-5+clear*7,A.weed,1,(bed-4).roundToInt())
        sprite(121,bed-5+6*(if (path==3) phase(.63,.715) else 0.0),A.weed,1,(bed-4).roundToInt())
        val sx = when (path) {
            0 -> mix(rock,x-1,phase(.465,.62))
            1 -> rock-6*phase(.5,.752)
            2 -> rock+16*phase(.478,.625)
            else -> rock-9*phase(.49,.652)
        }
        val sy = when(path) {
            0 -> mix(bed-6,fy-8,phase(.463,.627))-3*arc(.471,.61)
            2 -> bed-6+6*phase(.478,.625)-8*jump(.478,.625)
            else -> bed-6+max(0.0,abs(sx-rock)-5)*.69
        }
        if (path==2) exhale(113.0,197.0,.463)
        sucker(x,fy,1-2*turn,1-.76*rub,1.9*(rub+sin(PI*pass)))
        sprite(sx,sy+6*(1-clear),A.snail,1,(bed-5+5*clear).roundToInt())
        focus(x,fy)
    }

    private fun Stage.root() {
        val y = 205+bob
        val drag = path==0
        val deep = path==2
        val pull = if (drag) phase(.45,.576) else 0.0
        val x = if (drag) run(100.0,.411,0.0,.466,to=-39.0)
                else run(100.0,.411,0.0,if (deep) .766 else .6)
        val shake = if (path==3) 3.4*sin(16*sec)*arc(.45,.589) else 0.0
        val fy = y+shake+when (path) {
            1 -> 5*arc(.45,.54)-6*arc(.54,.687)
            2 -> 42*phase(.491,.907)
            else -> 0.0
        }
        val tilt = when(path) {
            1 -> 1.8*arc(.45,.54)-2*arc(.54,.618)
            2 -> 2*arc(.489,.775)
            else -> .4*shake
        }
        sucker(x,fy,force=1-.61*pull,pitch=tilt)
        // Air trapped under the root breaks free. It rises where the wood
        // went down, not underneath the fish as it swims off the bottom.
        if (deep) exhale(112.0,195.0,.722,39.0)
        focus(x,fy)
        val by = fy+7+tilt
        if (path==3 && t>=.534) {
            for (d in -1..1 step 2) {
                val px = out(114.0+d*4,.534,d*106.0,120.0+d*159)
                val py = y+5-11*phase(.534,.681)+3*d*arc(.534,.776)+sin(sec*5+d)
                line(px-4,py,px+4,py-3,'i'); line(px-4,py-1,px+4,py-4,'h')
                line(px-4,py+1,px+4,py-2,'k')
            }
            exhale(114.0,197.0,.534)
        } else {
            val free = if (path==1) phase(.526,.65) else 0.0
            val bx = if (t<.411) into(114.0,.411,0.0,274.0) else if (path==1) out(114.0,.526,0.0,-39.0) else x+14
            val height = mix(by,194+bob,free)-2*arc(.652,.756)*free
            part(bx,height,A.log,234.0,sin(4*sec)+tilt*.6)
            if (free>.88) shadow(bx,195,16)
        }
    }

    // A disturbance at the hips reaches the tail tip later. Keep short, connected
    // segments: the silhouette stays closed on the way into and out of a dive.
    private fun Stage.otter(x: Double, y: Double, z: Double, pitch: Double = 0.0,
                            reach: Double = 0.0, slap: Double = 0.0, tow: Double = 0.0) {
        val b = y+z+1
        val h = b-4+pitch-reach*1.5+.47*sin(sec*3.5)
        val beat = sec*6
        focus(x+3,b-5)
        if (z < -2) shadow(x,y,14)
        wake(x,y,20,z)
        var lx = x-4; var ly = b-3-pitch*.5
        for (k in 1..15) {
            val q = k/15.0
            val px = x-4-k
            val swing = sin(beat-k*.255)*(1+q*1.8)*(1-tow*q)
            val py = b-3+swing-pitch*(.5+q)-slap*q*q*5-tow*q*(6*q-3)
            val width = 4-k/5
            for (j in 0 until width) {
                val dark = j==0 || j==width-1
                val hue = if (py+j>y) { if (dark) 'n' else 'b' } else if (dark) 'i' else 'j'
                line(lx,ly+j,px,py+j,hue)
            }
            lx = px; ly = py
        }
        part(x,b,A.back,y,pitch)
        part(x+6,h,A.face,y,pitch*.56)
        val px = x+4+7*reach+sin(sec*8)*(1-reach)
        val py = b-4*reach+pitch*.55
        line(x+3,b-3,px,py-2,if (py>y+1) 'n' else 'k')
        line(x+3,b-4,px,py-3,if (py>y+1) 'b' else 'j')
        part(px,py,A.hand,y)
        if (z in -1.0..7.0) rect(x-4+sin(sec*4),y,6,1,'l')
        if (h-1<y) {
            line(x+10,h-2,x+14,h-1,'h'); line(x+10,h-3,x+14,h-4,'f')
            if ((sec%3.7)<.13) rect(x+6,h-5,2,1,'h')
        }
    }

    private fun Stage.stone() {
        val y = 201+bob
        val miss = path==2
        val tail = path==3
        val x = run(98.0,.335,0.0,.65)+if (miss) 31*phase(.5,.649) else 0.0
        val z = 23*hold(.197,.327,.338,.416)-1.5*arc(.416,.473)+when(path) {
            2 -> 22*hold(.525,.641,.654,.764)
            0 -> 2*arc(.55,.619)
            else -> 0.0
        }
        val pitch = 2.8*(arc(.189,.34)-arc(.34,.419))+when(path) {
            1 -> -1.6*hold(.475,.542,.69,.821)
            2 -> 2.9*(arc(.512,.646)-arc(.653,.762))
            else -> 0.0
        }
        val reach = phase(.264,.326)-if (path==1) phase(.492,.575) else 0.0
        val bed = shelf(220.0,.68)
        bank(112.0,bed,37)
        exhale(93.0,y,.282,13.0)
        val kick = if (tail) arc(.547,.603) else 0.0
        otter(x,y,z,pitch,reach,kick)
        var sx = x+11
        var sy = y+z-6+.55*pitch
        // Keep the upwards velocity of the throw across the choice. Only the
        // catch height and time change; gravity brings the stone down to it.
        fun flight(end: Double, landing: Double): Double {
            val u = linear(.45,end)
            val v = -190*(end-.45)
            return -21.65+u*(v+u*(landing+21.65-v))
        }
        when {
            t<.336 -> { sx=109.0; sy=bed-1 }
            t<.45 -> sy -= 17*jump(.413,.538)
            path==0 -> sy = y+flight(.551,-6+z)
            path==1 -> {
                val u = linear(.45,.534)
                sx += 1.5*u
                sy = y+flight(.534,-7+pitch*1.5)
            }
            miss -> {
                val u = linear(.45,.566)
                sx = 109+27*u+4*linear(.566,.649)
                sy = y+flight(.566,0.0)+16*linear(.566,.649)
                if (t>.649) { sx=x+11; sy=y+z-6+.55*pitch }
                spray(136.0,y,.566,4.0)
                exhale(136.0,y,.617,11.0)
            }
            tail -> {
                val a = linear(.45,.571)
                val b = linear(.571,.696)
                sx = mix(109.0,80.0,a)+29*b+(x-98)*b
                sy = y+flight(.571,-6.0)-18*jump(.571,.696)
                ripple(80,y,(t-.571)/.077)
            }
        }
        sprite(sx,sy,A.pebble)
    }

    private fun Stage.swim() {
        val y = 166+bob
        var x = run(121.0,.45,71.0,.656,to=289.0)
        var z = 16*hold(.306,.402,.431,.527)
        var pitch = 2.7*(arc(.291,.387)-arc(.443,.531))
        var kx = run(84.0,.41,28.0,.716)
        var kz = 1+.6*sin(6*sec)
        var tilt = 0.0
        exhale(108.0,y,.367)
        ripple(99,y,(t-.347)/.113)
        when (path) {
            0 -> {
                x -= 25*phase(.47,.581)
                val grab = phase(.542,.637)
                kx = mix(kx,x-15,grab)
                kz = mix(kz,-1.8,grab)-2*jump(.564,.631)
                z += arc(.609,.666)
                tilt = -arc(.54,.597)+arc(.6,.647)
            }
            1 -> {
                z += 14*hold(.545,.614,.628,.736)
                pitch += 2*(arc(.545,.615)-arc(.628,.74))
                kz += 13*hold(.461,.536,.609,.681)
                tilt = 2*(arc(.453,.522)-arc(.612,.681))
                kx += 25*phase(.46,.646)
                exhale(108.0,y,.55)
                spray(116.0,y,.666,4.5)
            }
            2 -> {
                x += 24*linear(.497,.64)
                z -= 16*jump(.507,.64)-3*arc(.64,.698)
                pitch += (6*linear(.507,.64)-3)*hold(.501,.518,.65,.707)
                kx += 39*linear(.569,.716)
                kz += 4*arc(.531,.573)-13*jump(.573,.716)+2*arc(.716,.767)
                tilt = (4*linear(.573,.716)-2)*hold(.545,.577,.724,.77)
                spray(158.5,y,.64,8.0); spray(132.0,y,.716,5.0)
            }
            3 -> {
                kx += 78*phase(.459,.742)
                kz += 9*arc(.46,.713)
                x += 16*phase(.626,.783)
                pitch = pitch-1.8*arc(.637,.725)
                spray(160.0,y,.707,4.0)
            }
        }
        otter(x,y,z,pitch,tow=if (path==0) phase(.533,.608) else 0.0)
        wake(kx,y,10,kz)
        if (kz < -2 && path==2) shadow(kx,y,8)
        line(kx-3,y+kz-2-tilt,kx-9,y+kz-1+1.6*sin(sec*7)-tilt,'n')
        part(kx,y+kz,A.cub,y,tilt)
    }

    // Half of a bubble torus behind the swimmer, half in front. The ring
    // contracts around the fur or unwinds upwards when it hits the surface.
    private fun Stage.hoop(x: Double, y: Double, r: Double, front: Boolean) {
        if (r<1) return
        val count = 12
        for (k in 0 until count) {
            val theta = k*2*PI/count + sec*1.24
            if ((cos(theta)<0)!=front) continue
            val tx = x+r*cos(theta)*.63
            val ty = y+r*sin(theta)
            if (r>4) {
                rect(tx-1,ty-1,3,3,'n')
                dot(tx,ty-1,'w')
            }
            air(tx,ty,min(1.65,r*.34)+.21*sin(k+sec*4))
        }
    }

    private fun Stage.ball() {
        val y = 198+bob
        val pass = path==0 || path==3
        val x = run(75.0,.413,42.0,.701)+when(path) {
            0 -> 49*phase(.473,.714)
            1 -> 22*phase(.49,.665)
            2 -> 13*phase(.46,.571)
            else -> 49*phase(.582,.746)
        }
        val surface = if (path==3) .758 else .707
        val z = 21*hold(.202,.337,.514,surface)
        val lean = 2.4*arc(.191,.342)-1.8*arc(.547,surface)
        val pop = if (path==1) .68 else if (path==3) .724 else .665
        val grow = phase(.307,.464)
        val split = if (path==2) phase(.56,.705) else 0.0
        val caught = if (path==1) phase(.501,.636) else 0.0
        val radius = (11.0-4*split-4*caught)*grow*(1-phase(pop,pop+.056))
        val cx = mix(109+39*(t-.45),x+13,1-grow)
        val bx = mix(cx,x+3,caught)
        val by = mix(y+14-12*phase(.46,pop+.039),y+z-5,caught)
        for (half in 0..1) {
            hoop(bx-15*split,by,radius,half==1)
            if (split>.0) hoop(bx+15*split,by-3*split,radius,half==1)
            if (half==0) {
                otter(x,y,z,lean,if (path==2) hold(.45,.554,.597,.71) else 0.0)
                if (path==3) {
                    val fx = if (t<.46) 279.0 else coast(.46,.906,279.0,-39.0,-1024.0,-721.0)
                    fish(fx,by+2*sin(sec*4),-1.0)
                }
            }
        }
        ripple(120.0,y,(t-pop-.018)/.092)
        if (pass) spray(if (path==3) 140.0 else 128.0,y,surface-.023,4.0)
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

    private fun Stage.chase() {
        val y = 199+bob
        var x = run(101.0,.39,141.0,.669)
        val escape = path==2
        var z = 18*hold(.364,.478,.559,.682)
        val tip = hold(.299,.379,.404,.496)
        var pitch = 3*arc(.33,.462)-2.6*arc(.579,.695)
        var fx = current(126.0,.452,-112.0,.653)
        var fy = y+8+sin(sec*6)
        var yaw = 1.0; var dir = -1.0; var slope = 0.0
        when (path) {
            0 -> {
                val grip = phase(.456,.495)
                fx = mix(fx,x+13,grip)
                fy = mix(fy,y-10+z+pitch*.55+.52*sin(sec*4),grip)
                slope = -grip*(1+.7*sin(10*sec))
            }
            1 -> {
                dir += 2*phase(.45,.497)
                fx = if (t<.492) coast(.45,.492,126.22,124.0,-112.0,0.0)
                     else if (t<.794) coast(.492,.794,124.0,212.0,138.0,316.0)
                     else out(212.0,.794,316.0)
                fy -= 27*jump(.487,.616)+23*jump(.648,.786)
                slope = (4*linear(.487,.616)-2)*hold(.47,.492,.616,.645) +
                        (4*linear(.648,.786)-2)*hold(.63,.648,.786,.81)
                spray(149.5,y,.605); spray(205.0,y,.772)
            }
            2 -> {
                fy += 15*arc(.456,.649)
                yaw -= 2*phase(.538,.639)
                x = if (t<.585) coast(.45,.585,109.46,120.0,141.0,0.0)
                    else out(120.0,.585,0.0,-39.0)
            }
            3 -> {
                fx += 33*phase(.454,.587)
                fy += 44*phase(.456,.61)
                z += 39*hold(.473,.584,.616,.754)
                pitch += 2*arc(.474,.585)
            }
        }
        exhale(115.0,y,.427,9.0)
        ripple(112,y,(t-.379)/.113)
        val rise = when { escape -> 118.0; path==3 -> 149.0; else -> 134.0 }
        spray(rise,y,if (path==3) .712 else .62,5.0)
        grebe(x,y,z,yaw,tip,pitch)
        fish(fx,fy,dir,pitch=slope)
        focus(x+2*yaw,y+z-4)
    }

    private fun Stage.ferry() {
        val y = 166+bob
        val x = run(114.0,.444,53.0,.68)
        val wing = if (path==2) hold(.465,.565,.594,.689) else 0.0
        val z = when(path) {
            0 -> 1.7*arc(.567,.648)
            2 -> 4*arc(.45,.623)
            3 -> 3*arc(.533,.598)
            else -> 0.0
        }
        val climb = phase(.45,if (path==3) .542 else .607)
        var px = run(96.0,.435,63.0,.681)
        var kz = 1+.54*sin(sec*5)
        if (path==1) {
            px += 43*phase(.482,.699)
            kz += 14*hold(.453,.532,.614,.705)
            exhale(104.0,y,.512,10.0)
            spray(154.0,y,.679,3.5)
        } else {
            px = mix(px,x-3,climb)
            kz = mix(kz,z-5,climb)-(if (path==2) 1.0 else 4.0)*jump(.468,if (path==3) .542 else .6)
            if (path==2) kz += 4*phase(.595,.681)
            if (path==3 && t>.568) {
                px = if (t<.701) 117.57+288*(t-.568) else out(155.87,.701,225.0)
                kz = mix(-2.0,1.0,linear(.568,.701))-16*jump(.568,.701)
                spray(156.0,y,.701,5.0)
            }
        }
        val tuck = if (path==2) phase(.58,.678) else 0.0
        wake(px,y,9,kz)
        if (path==1) part(px,y+kz,A.little,y,arc(.45,.546)-arc(.61,.701))
        grebe(x,y,z,tip=.26*arc(.468,.605),pitch=-arc(.448,.6))
        if (path!=1) part(px,y+kz,A.little,y,-arc(.45,.57))
        if (wing+tuck>0) sprite(x-3,y+z+6-10*wing-7*tuck,A.wing,1,(y+z).roundToInt())
        focus(x+2,y+z-4)
    }

    // Courtship rush. Two independent birds, each carrying a cutting. The
    // boughs meet at their bills before the transfer, arch or floating nest.
    private fun Stage.courtship() {
        val y = 203+bob
        val join = phase(.429,.531)
        val arch = if (path==2) phase(.537,.653) else 0.0
        val nest = if (path==3) phase(.544,.664) else 0.0
        val cross = path==2
        val show = if (path==0) hold(.462,.568,.654,.736) else 0.0
        val turn = if (cross) 0.0 else phase(.672,.755)
        val leave = if (cross) .589 else .704
        val left = into(95.0,.426)+8*join+out(0.0,leave,0.0,if (cross) 180.0 else -145.0)
        val right = 232-left
        val pitch = 1.5*show*sin(9*sec)
        val lift = -show*(2+1.1*sin(9*sec))
        val bow = if (path==1) arc(.45,.564) else 0.0
        val z = lift+if (cross) 19*hold(.554,.637,.709,.795) else 0.0
        val tip = if (cross) hold(.53,.581,.59,.648) else 0.0
        val drift = out(116.0,.726,0.0,-62.0)
        if (cross) {
            exhale(106.0,y,.64)
            spray(153.0,y,.762); spray(79.0,y,.762)
        }
        for (d in 1 downTo -1 step 2) {
            val x = if (d==1) left else right
            val yaw = d*(1-2*turn)
            val low = if (d==1) bow else 0.0
            val depth = z+if (cross && d<0) 10*hold(.574,.644,.72,.788) else 0.0
            grebe(x,y,depth,yaw,tip,pitch+low*2,show)
            if (show>.2) ripple(x,y,((t-.469)% .092)/.092)
        }
        focus(left+2*(1-2*turn),y+z-4)
        val handoff = if (path==1) phase(.528,.574) else 0.0
        val garden = max(arch,nest)
        for (d in 1 downTo -1 step 2) {
            val owner = if (d>0) handoff else 1.0
            val side = 1-2*owner
            val bill = mix(left,right,owner)+side*(13-2*show)*(1-2*turn)
            val by = y-10+lift-4*show+pitch*.55+.52*sin(sec*4)+bow*(1-owner)+2*(1-abs(1-2*turn))
            val release = if (cross || path==3) phase(.533,.604) else 0.0
            val rootX = mix(bill,drift-10*d*arch,release)
            val rootY = mix(by,y,release)
            var px = rootX; var py = rootY
            for (i in 1..4) {
                val u = i*.25
                val tx = mix(rootX-d*7*u+sin(3*sec+i)*u,
                    drift-d*(arch*10*cos(u*PI*.5)+nest*9*u),garden)
                val ty = mix(rootY-(8+3*show)*u,
                    y-arch*20*sin(u*PI*.5)-nest*(1+2*u*u),garden)
                line(px,py,tx,ty,'i'); line(px,py-1,tx,ty-1,'g')
                if (i==2) sprite(tx,ty+1,A.sprout,d)
                px=tx; py=ty
            }
            sprite(px,py,if (show+garden>.38) A.carmine else A.bud,d)
        }
        if (arch>.1) {
            for (d in -1..1 step 2) {
                val foot = drift+10*d*arch
                val width = (11*arch).roundToInt()
                shadow(foot,y+1,width)
                sprite(foot,y+5*(1-arch),A.ribbon,d,y.roundToInt())
            }
        }
        if (nest>0) {
            val hatch = phase(.655,.751)
            shadow(drift,y+1,15)
            sprite(drift,y+10-13*hatch,A.chick,1,(y-1).roundToInt())
            sprite(drift,y+6-6*nest,A.ribbon,1,y.roundToInt())
        }
    }

    // The middle pair sculls. Dimple length varies with pressure; knees fold
    // on the return. The other two pairs touch down first after a jump.
    private fun Stage.skate(x: Double, y: Double, up: Double = 0.0, yaw: Double = 1.0,
                            load: Double = 0.0) {
        val d = if (yaw<0) -1 else 1
        val b = y-4-up+2*load
        focus(x,b-2)
        val beat = sec*8.1
        if (up>1) shadow(x,y,10)
        for (side in -1..1 step 2) {
            for (i in -1..1) {
                val stroke = if (i==0) 5.0 else 1.4
                val lift = if (i==0) max(0.0,-2*sin(beat)) else 0.0
                val root = x+d*3*i
                val fold = min(1.0,up/9)
                val end = x+d*(10*i*(1-.24*fold)+cos(beat)*stroke-1-2*fold)
                val fy = y+side*(if (i==0) 5 else 3)-up-lift-fold
                val knee = (root+end)/2+d*i
                val ky = b-3+side+sin(beat)
                if (up+lift<1.0) {
                    shadow(end,fy+1,5); rect(end-1,fy,3,1,'l')
                }
                line(root,b-1,knee,ky,'i'); line(knee,ky,end,fy,'i')
                dot(knee,ky,'h')
            }
            if (side==-1) sprite(x,b,A.strider,d)
        }
    }

    private fun Stage.rescue() {
        val y = 166+bob
        val fall = linear(.174,.352)
        var bx = if (t<.352) 113+149*(1-fall) else 113-21*(t-.352)
        var by = if (t<.352) 91+75*fall*fall else y+3*arc(.352,.394)
        var lx = current(153.0,.45,-33.0,.702)
        var x = run(99.0,.45,27.0,.664)
        var up = 0.0
        spray(113.0,y,.352)
        when(path) {
            0 -> {
                val board = phase(.582,.65)
                x += 30*phase(.451,.64)
                bx = mix(mix(bx,x+12,phase(.37,.45)),lx,board)
                by -= 4*board+3*jump(.59,.649)
                x += 4*arc(.58,.666)
            }
            1 -> {
                val climb = phase(.451,.571)
                bx = mix(bx,x-2,climb)
                by -= 8*climb+5*jump(.467,.571)
            }
            2 -> {
                up = 5*jump(.48,.567)
                by -= 11*jump(.484,.588)+51*linear(.584,.939)+2*sin(8*sec)*phase(.577,.639)
                bx = out(111.0,.483,68.0)
            }
            3 -> {
                if (t<.557) {
                    x = coast(.45,.557,99.0,139.5,210.0,206.0)
                    up = 13*jump(.451,.557)
                } else {
                    val pull = phase(.566,.708)
                    lx = mix(lx,111.0,pull)
                    if (t>.708) lx = out(111.0,.708,0.0,-39.0)
                    x = lx-10.0
                    bx = mix(bx,lx,phase(.655,.728))
                    by -= 4*phase(.65,.723)
                }
            }
        }
        pad(lx,y)
        skate(x,y,up,load=if (path==2) arc(.45,.48) else 0.0)
        val flip = t > when(path) { 0 -> .615; 1 -> .522; 2 -> .527; else -> .691 }
        sprite(bx,by,if (flip) A.beetle else A.beetleBack)
        if (path==2 && t>.55 && sin(sec*21)>0) sprite(bx,by-4,A.wings)
    }

    private fun Stage.drop(x: Double, y: Double, at: Double) {
        if (t in (at-.127)..at) {
            val q = linear(at-.127,at)
            val h = 55+(y-55)*q*q
            val px = x+10*(1-q)
            line(px+.5,h-5,px,h,'l'); rect(px-1,h,2,2,'w')
        }
        spray(x,y,at,7.0)
    }

    private fun Stage.drizzle() {
        val y = 164+bob
        val lx = run(67.0,.41,17.0,.644,to=-39.0)
        var x = into(104.0,.355)-10*phase(.355,.432)
        var yaw = 1.0; var up = 0.0; var front = 0.0
        drop(116.0,y,.355); drop(108.0,y,.549)
        when(path) {
            0 -> {
                if (t>.47) x = if (t<.611) 94+307*(t-.47) else out(137.287,.611,246.0)
                up = 19*jump(.47,.611)
                ripple(137,y,(t-.611)/.096)
            }
            1 -> {
                x = mix(x,lx,phase(.454,.547))
                yaw -= 2*phase(.497,.559)
            }
            2 -> { x=out(94.0,.47,73.0); front=14*arc(.45,.737) }
            3 -> {
                x = out(94.0,.605,-210.0,-39.0)
                yaw -= 2*phase(.58,.647)
                up = 6*jump(.605,.687)
                ripple(73,y,(t-.687)/.1)
            }
        }
        if (path!=1) pad(lx,y)
        skate(x,y+front,up,yaw,if (path==0) arc(.45,.47) else 0.0)
        if (path==1) {
            val lift = 8*hold(.45,.53,.67,.8)
            if (lift>1) {
                line(lx-6,y,lx-5,y-lift,'i')
                line(lx-5,y,lx-4,y-lift,'g')
                shadow(lx,y+1,17)
            }
            if (lift<1.0) pad(lx,y-lift) else sprite(lx,y-lift,A.pad)
        }
    }

    private fun Stage.stage() {
        val y = 205+bob
        val bx = current(112.0,.397,-37.0,.692,-54.0)
        val close = if (path==2) hold(.519,.582,.613,.671) else 0.0
        val bloom = phase(.373,.482)*(1-close)
        val scatter = if (path==3) phase(.524,.781) else 0.0
        var x = mix(into(101.0,.369),bx,phase(.37,.472))
        var up = 8*phase(.37,.475)+5*jump(.384,.473)
        val push = when(path) { 0 -> .694; 1 -> .532; 2 -> .61; else -> .523 }
        if (t>push) {
            val v = when(path) { 0 -> 176.0; 1 -> 277.0; 2 -> 251.0; else -> 173.0 }
            x = out(112-37*(push-.397),push,v)
        }
        when(path) {
            0 -> {
                x += 5*sin(8*sec)*arc(.48,.689)
                up += 3*abs(sin(sec*7))*arc(.49,.69)-8*linear(.694,.755)+3*jump(.694,.755)
            }
            1 -> {
                up += 23*jump(.532,.704)-8*linear(.532,.704)-2*arc(.486,.532)
                spray(163.0,y,.704,5.0)
            }
            2 -> up += 14*jump(.61,.721)-8*phase(.52,.582)
            3 -> up -= 8*phase(.525,.582)
        }
        pad(bx,y)
        if (path==2) skate(x,y,up)
        for (k in -2..2) {
            val px = bx+k*(4*bloom+15*scatter)
            val py = y-3-3*bloom+abs(k)*bloom+scatter*(if (k%2==0) 9 else -4)
            sprite(px,py,if (bloom>.45) A.sidePetal else A.bud,if (k>0) -1 else 1)
        }
        val petals = bloom*(1-scatter)
        sprite(bx,y+4-10*petals,A.flower,1,(y-3).roundToInt())
        if (path!=2) skate(x,y,up)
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
        val x = run(103.0,.394,0.0,.608,to=-39.0)-3*arc(.416,.502)
        val y = 218.0
        val tension = hold(.393,.469,.497,.577)
        val pull = 1.0-tension*.53
        val both = if (path==2) hold(.455,.54,.567,.647) else 0.0
        var bx = current(122.0,.399,0.0,.612,to=279.0)-2*tension
        var by = y-16+4*tension
        if (path==1) {
            bx = mix(bx,x+18,phase(.45,.533))
            by += 2*phase(.504,.6)+sin(sec*5)*phase(.534,.666)
        }
        if (path==3) {
            bx += 5*arc(.5,.644)
            by -= 7*arc(.496,.58)-2*arc(.58,.667)
        }
        part(bx,by,A.log,234.0,2*tension)
        val cut = if (path==3) .538 else .483
        val severed = path!=1 && t>=cut
        val raise = if (path==3) pull*(1-phase(.495,.546)) else pull
        crab(x,y,if (path==2) -phase(.45,.539) else .54*tension,
            if (t<.426 || path==3 && t>.495) raise else -raise,grip=.77*both)
        val px = bx-8; val py = by+3
        if (!severed) line(px+1,py-4,bx-5,by-4,'m')
        when {
            !severed -> sprite(px,py,A.fruit)
            path==3 -> {
                val fx = out(118.0,.538,466.0)
                val fy = 198-16*jump(.538,.706)+9*phase(.538,.786)+sin(sec*4)
                sprite(fx,fy,A.fruit)
            }
            path==2 && t>=.565 -> for (d in -1..1 step 2) {
                sprite(x+d*11*(1-.77*both),y-13,A.point,d)
            }
            else -> {
                val close = phase(.483,.554)
                sprite(mix(px,x+11*(1-.77*both),close),mix(py,y-13,close),A.fruit)
            }
        }
    }

    private fun Stage.shield() {
        val bed = shelf(219.0,.764)
        val x = run(106.0,.381,0.0,.659)
        val y = 218.0
        val q = linear(.066,.439)
        var lx = 97+166*(1-q)+4*sin(5*sec)*(1-q)
        var ly = 160+46*q+4*sin(sec*3)*(1-q)
        var tilt = -1.5*sin(sec*4)*(1-q)
        val tuck = 3*arc(.365,.494)+if (path==3) 6*arc(.49,.687) else 0.0
        var lift = phase(.392,.47)
        when (path) {
            0 -> {
                lx += (x-106)*phase(.46,.59)+9*phase(.456,.581)
                ly += 3*phase(.456,.581)-2*arc(.47,.57)
                tilt = mix(tilt,1.1,phase(.47,.59))
            }
            1 -> {
                lift -= .54*abs(sin(sec*7))*arc(.45,.646)
                lx += 7*phase(.456,.531)
            }
            2 -> {
                lx = out(97.0,.488,-224.0,-39.0)
                ly -= 14*jump(.488,.656)-7*phase(.488,.782)
                tilt += 2*sin(sec*5)*phase(.489,.54)
                lift = 1-phase(.527,.605)
            }
            3 -> {
                lx += 3*phase(.45,.55)
                ly += 21*phase(.45,.639)+(bed-219)*(if (t>.7) 1 else 0)
                lift -= phase(.45,.542)
            }
        }
        crab(x,y,if (path==1 && t>.484) -lift else lift,
            if (path==1) lift*phase(.45,.525) else 0.0,tuck=tuck,
            grip=if (path==1) .74*hold(.45,.524,.554,.639) else 0.0)
        if (path==1 && t>.536) {
            for (k in -1..1) {
                val px = out(104.0+k*3,.536,140.0*k,if (k>0) 279.0 else -39.0)
                val py = ly+7*k*phase(.536,.669)+2*sin(4*sec+k)
                line(px,py,px+3,py-4,'i'); line(px+1,py,px+4,py-4,'o')
                line(px+2,py,px+5,py-4,'r')
            }
        } else part(lx,ly,A.shield,234.0,tilt)
        bank(106.0,bed,27)
    }

    private fun Stage.moult() {
        val bed = shelf(219.0,.741)
        val slip = phase(.37,.536)
        val x = 112.0-16*slip+sin(sec*9)*arc(.294,.485)+out(0.0,.663,0.0,-145.0)
        val y = 218.0 + (bed-219)*(1-phase(.292,.357))
        var hx = 112.0
        var hy = bed-3-4*arc(.34,.497)+2*slip
        var wave = 0.0
        var claw = 0.0
        when (path) {
            0 -> {
                val grab = phase(.521,.642)
                hx = mix(hx,x+11,grab)
                hy -= 11*grab
                claw = -grab
            }
            1 -> {
                hy += 10*phase(.527,.656)
                wave = 7*arc(.54,.661)
                claw = abs(sin(10*sec))*arc(.484,.668)
            }
            2 -> {
                val crawl = phase(.46,.706)
                sprite(135-23*crawl,bed+5-6*phase(.46,.55),A.snail,-1)
                hy -= 2*phase(.645,.716)
            }
            3 -> {
                hx = out(112.0,.512,-104.0,-39.0)
                hy -= 18*arc(.505,.769)
                exhale(111.0,200.0,.516,13.0,-1)
            }
        }
        val duck = if (path==3) 5*arc(.53,.687) else 0.0
        crab(x+wave,y,0.0,claw,tuck=duck)
        sprite(hx,hy,A.husk)
        bank(112.0,bed,32)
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

    private fun Stage.spawn() {
        val bed = shelf(220.0,.711)
        val x = run(103.0,.403,0.0,.591,to=296.0)+when (path) {
            0 -> 44*phase(.457,.656)
            2 -> 13*phase(.49,.611)
            else -> 0.0
        }
        val climb = if (path==3) hold(.472,.597,.687,.764) else 0.0
        val y = 211+bob-10*climb+when (path) {
            0 -> -10*arc(.456,.61)
            2 -> 5*arc(.451,.578)
            else -> 0.0
        }
        sprite(113,bed,A.weed)
        sprite(121,bed+1,A.weed)
        bank(116.0,bed)
        tadpole(x,y,-1.1*climb,1-.65*hold(.32,.405,.484,.613),climb)
        for (k in 0..2) {
            val hatch = if (path==2 && k==2) .618 else .456+.034*k
            val a = phase(hatch,hatch+.145)
            val dir = if (path==1 && k==2) -1 else 1
            val px = 110.0+6*k
            val py = bed-7+k%2*2
            if (t<hatch) {
                val rock = if (path==2 && k==2) arc(.509,.617)*1.8*sin(sec*11) else 0.0
                sprite(px+rock,py,A.spawn)
                dot(px+rock,py-2,'i')
                continue
            }
            var fx = out(px,.647+k*.026,0.0,if (dir<0) -39.0 else 279.0)
            var fy = py
            when (path) {
                0 -> {
                    fx = mix(fx,x-20-10*k,a)
                    fy = mix(py,y+3*sin(sec*5+k),a)-3*jump(hatch,hatch+.145)
                }
                1 -> { fx+=dir*21*a; fy=mix(py,if (k==1) 241.0 else 199.0+k*6,a) }
                2 -> { fx=mix(fx,x+11+9*k,a); fy=mix(py,y-4*k,a)-6*jump(hatch,hatch+.145) }
                3 -> {
                    fx += 5*k*a
                    fy = mix(py,199+sin(sec*6+k),a)+10*phase(.688,.794)
                    ripple(px+5*k,198,(t-hatch-.13)/.091)
                }
            }
            val age = (t-hatch)/.076
            if (age<1) air(px,py-2-5*age,3*(1-age))
            line(fx-dir,fy-1,fx-dir*6,fy-2+2*sin(sec*12+k),'n')
            sprite(fx,fy,A.fry,dir)
        }
    }

    private fun Stage.breath() {
        val y = 201+bob
        var x = run(103.0,.388,0.0,.645)
        var fy = y+14-9*phase(.269,.391)+4*arc(.392,.472)
        var lx = current(108.0,.37,0.0,.646)
        var gulp = 0.0; var kick = 0.0; var rise = 0.0
        var pitch = -1.7*arc(.283,.398)+arc(.398,.477)
        val bump = -1.7*arc(.383,.438)
        when(path) {
            0 -> {
                gulp = hold(.498,.559,.62,.682)
                pitch -= 1.8*gulp
                x += 5*phase(.465,.561); fy -= 4*gulp
                ripple(112,y,(t-.567)/.094)
            }
            1 -> {
                kick = arc(.454,.615)
                x += 22*phase(.451,.552); fy += 2*arc(.465,.674)
                rise = phase(.55,.622)
                pitch += 2*kick
                ripple(124,y,(t-.602)/.105)
            }
            2 -> {
                x += 37*linear(.461,.712)
                fy -= 18*jump(.569,.711)
                pitch += (4*linear(.569,.711)-2)*hold(.531,.569,.719,.77)
                spray(139.0,y,.701,4.0)
            }
            3 -> {
                lx = mix(lx,x+11,phase(.455,.547))
                fy -= 3*phase(.45,.552)
                kick = phase(.5,.596)
            }
        }
        val bubble = 2.5*(1-phase(.508,.576)*if (path==0) 1.0 else 0.0)*(1-phase(.609,.635)*rise)
        air(lx+3+13*rise,y+2-7*rise+bump,bubble)
        tadpole(x,fy,pitch,1+kick*.6,gulp)
        pad(lx,y+bump)
        if (gulp>.28) {
            rect(lx+2,y-3,5,2,'n'); rect(lx+3,y-4,3,1,'l')
            rect(x+3,y-3,3,1,'y')
        }
    }

    // Build the upper valve in columns around the hinge. No instant substitution
    // of open/closed silhouettes. The current and the objects pass between valves.
    private fun Stage.bivalve(x: Double, y: Double, gape: Double) {
        focus(x,y-6)
        bank(x,y+2)
        shadow(x,y+1,22)
        val w = (17-5*gape).roundToInt()
        for (i in 0..w) {
            val q = i.toDouble()/w
            val px = x-8+i
            val h = y-5-12*q*gape
            val height = (1+4.8*sin(PI*q)).roundToInt()
            if (i<5) line(px,h,px,y-4,if (i<2) 'n' else 'p')
            rect(px,h-height,1,height+2,'i')
            if (height>1) {
                rect(px,h-height+1,1,height-1,if (i%3==1) 'p' else 'v')
                if (q<.65) dot(px,h-height+1,if (i%3==1) 'v' else 'w')
            }
        }
        sprite(x,y,A.clam)
    }

    private fun Stage.sieve() {
        val y = shelf(218.0,.772)
        val x = 106.0
        val gape = phase(.221,.394)-when(path) {
            0 -> .78*arc(.516,.625)
            1 -> hold(.45,.496,.627,.735)
            else -> .6*hold(.507,.563,.644,.701)
        }
        bivalve(x,y,gape)
        for (k in 0..5) {
            val a = .398+.026*k
            val px = into(106.0,a,-171.0,276.0)
            if (t<a && (path!=1 || k<3)) {
                val py = 209+sin(6*sec+k)*3*(1-phase(.25,a))
                rect(px,py,2,2,'m'); dot(px,py,'g')
            } else if (path==1 && k>=3) {
                val dx = current(106.0,a,-171.0,.61)
                val py = 209+sin(6*sec+k)*3*(1-phase(.25,a))-11*phase(.45,.551)
                rect(dx,py,2,2,'m'); dot(dx,py,'g')
            }
        }
        if (path==2 && t>.45) {
            // Debris still arrives from the right while the stick is trapped.
            // The return current reaches the loose grains before the twig.
            for (k in 0..2) {
                val at = .614+.013*k
                val px = if (t<at) coast(.45,at,254.0,123.0+7*k,-896.0,0.0)
                         else out(123.0+7*k,at)
                val py = 201+sin(sec*4+k)*1.6-2*k
                rect(px,py,2,1,'g'); dot(px+1,py+1,'m')
            }
        }
        val cx = if (t<.45) 275.0 else if (t<.62) coast(.45,.62,275.0,133.0,-912.0,0.0)
                 else out(133.0,.659)
        var bx = current(130.0,.451,-181.0,.591)
        var by = 210.0+.58*sin(sec*4)
        var tilt = .9*sin(sec*3)
        when(path) {
            0,2,3 -> {
                if (t>.451) bx = coast(.451,.549,130.0,114.0,-181.0,0.0)
                if (path==0) {
                    if (t>.568) bx = out(114.0,.568,526.0)
                    by -= 12*arc(.568,.738)
                    exhale(119.0,197.0,.563)
                } else if (path==2) {
                    if (t>.672) bx = out(114.0,.672,0.0,279.0)
                    by -= 10*phase(.672,.777)
                    tilt += 1.4*arc(.652,.799)
                } else {
                    val take = phase(.621,.686)
                    bx = mix(bx,cx-18,take)
                    by -= 4*take
                }
            }
            1 -> {
                by -= 16*hold(.45,.542,.648,.856)
                tilt += 1.4*arc(.45,.555)
            }
        }
        part(bx,by,A.log,234.0,tilt)
        sprite(x,y,A.clam)
        if (path==3) crab(cx,218.0,-phase(.55,.625),lead=false)
    }

    private fun Stage.necklace() {
        val x = 114.0
        val y = shelf(218.0,.773)
        val retract = path==2
        val open = phase(.234,.39)-if (retract) phase(.694,.757) else 0.0
        bivalve(x,y,open)
        val circle = if (path==1) phase(.558,.693) else 0.0
        // The little shell rises into the loop. A swell lifts the whole
        // strand, with the loose end trailing until the clasp catches.
        val heave = 1.65*sin((sec-10.8)*3.4)*circle
        val tug = 2.1*sin((sec-10.8)*2.8)*circle
        val cx = if (t<.45) 276.0 else if (t<.625) coast(.45,.625,276.0,160.0,-756.0,0.0)
                 else out(160.0,.646,to=306.0)
        val take = if (path==3) phase(.547,.626) else 0.0
        val flow = when(path) {
            0 -> out(0.0,.575,96.0)
            1 -> out(0.0,.714)+tug
            else -> 0.0
        }
        if (path==3) crab(cx,218.0,-phase(.571,.626),lead=false)
        var lastX = 0.0; var lastY = 0.0
        for (k in 0..7) {
            val a = .326+.026*k
            val pull = if (retract) phase(.516+.017*(7-k),.595+.017*(7-k)) else 0.0
            val u = phase(a,a+.123)*(1-pull)
            if (u<=0) continue
            val angle = k*PI/4
            val swing = sin(4*sec-k*.7)
            val px = mix(x+2, mix(148-5.0*k,133+9*cos(angle),circle),u)+flow+(cx-159)*take
            val py = mix(y+3, mix(197+2*swing+1.3*k,197+9*sin(angle),circle),u)+heave+
                     take*(9-1.3*k)+if (path==0) 5*arc(.568,.834) else 0.0
            if (k>0) line(lastX,lastY,px,py,'p')
            sprite(px,py,if (k==0) A.pearl else A.wink,1,(y-5).roundToInt())
            lastX=px; lastY=py
        }
        if (path==1) {
            if (circle>.98) {
                val lock = phase(.682,.714)
                line(lastX,lastY,mix(lastX,142+flow,lock),mix(lastY,197+heave,lock),'p')
            }
            val lift = phase(.457,.649)
            val shellY = 247-47*lift+heave
            val shellX = 133+flow+4*sin(PI*lift)
            sprite(shellX,shellY,A.daughter)
            sprite(shellX,shellY-3-2*circle,A.wink)
        }
        sprite(x,y,A.clam)
    }
}
