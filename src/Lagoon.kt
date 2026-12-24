package com.tchellosimis.entretempo

import com.tchellosimis.entretempo.LagoonArt as A
import kotlin.math.*

/** Two stretches of water: the reed line behind the duck and the near shallows. */
object Lagoon : Book {
    override val tales: List<Tale> = listOf(
        Tale("Folha no focinho", "Cágado", "Uma folha seca encobre os olhos do cágado quando ele vem respirar.",
            listOf("Mergulha e deixa a folha boiando", "Sacode a folha para cima do casco",
                "Abocanha a ponta e carrega a folha", "Espira e lança a folha longe"), "autumn", false, 14.0),
        Tale("Tronco no caminho", "Cágado", "Um filhote se encolhe diante de um galho que cruza a passagem.",
            listOf("O pequeno cruza nas costas do adulto", "Os dois passam por baixo em sequência",
                "O adulto empurra o galho para abrir caminho", "O pequeno trepa no galho e salta para o outro lado"), "any", false, 17.0),
        Tale("Ilha de passagem", "Cágado", "Uma semente cai no casco e brota antes da próxima braçada.",
            listOf("Uma flor se abre ao sol", "Cresce uma samambaia de duas frondes",
                "Um fruto amadurece e cai no lago", "A flor solta as asas e sai voando"), "spring", true, 16.0),
        Tale("Pitanga madura", "Cardume de lambaris", "Uma pitanga cai na água e os lambaris disputam a primeira mordida.",
            listOf("O líder salta com a fruta", "O bando puxa a fruta para o fundo",
                "A fruta se divide entre os três", "O último rouba a fruta e volta sozinho"), "summer", false, 14.0),
        Tale("Vulto de couraça", "Cardume de lambaris", "Um cascudo corta o caminho do cardume.",
            listOf("Os lambaris se separam e voltam a se juntar", "Todos dão meia-volta e seguem a cauda dele",
                "Saltam em fila por cima da barbatana", "O bando se esconde nas profundezas e volta em bloco"), "any", false, 14.0),
        Tale("Prata viva", "Cardume de lambaris", "Sete lambaris seguem um reflexo até desenhar uma figura com o corpo.",
            listOf("Imitam um peixe enorme", "Giram em torno da luz",
                "Fazem uma onda de saltos", "Fecham um coração em volta do reflexo"), "dusk", true, 15.0),
        Tale("Pedra com antenas", "Cascudo", "Ao raspar uma pedra coberta de limo o cascudo dá de cara com um caramujo.",
            listOf("O caramujo pega carona na nadadeira", "O cascudo recua e o caramujo toma a pedra",
                "O peixe sopra o caramujo para a areia", "O peixe dá a volta e raspa a outra ponta"), "any", false, 16.0),
        Tale("Ventosa", "Cascudo", "Uma raiz à deriva fisga a boca do cascudo.",
            listOf("Ele viaja grudado à raiz", "A cauda bate e a raiz escapa para a superfície",
                "Ele arrasta a raiz para o fundo", "Uma sacudida parte a raiz em dois"), "rain", false, 14.0),
        Tale("Malabarismo de bolso", "Lontra", "Uma lontra encontra uma pedrinha e testa o equilíbrio.",
            listOf("Apara a pedra com as patas", "Equilibra a pedra no nariz",
                "Mergulha atrás da pedra que escapou", "Rebate com a cauda e torna a pegar"), "any", false, 14.0),
        Tale("Aula de natação", "Lontra", "Um filhote hesita na hora de acompanhar o mergulho da mãe.",
            listOf("A mãe volta e dá uma carona", "O pequeno mergulha na trilha de bolhas",
                "Mãe e filho saltam em sequência", "O pequeno dispara e a mãe vai atrás"), "any", false, 16.0),
        Tale("Bola de ar", "Lontra", "A lontra sopra uma bolha tão grande que consegue brincar com ela.",
            listOf("Surfa no alto da bolha", "A bolha envolve a lontra e sobe",
                "As patas separam a bolha em duas", "A lontra cabeceia a bolha para o alto"), "any", true, 15.0),
        Tale("Pesca de fôlego", "Mergulhão", "O mergulhão dobra o pescoço e some atrás de um lambari.",
            listOf("Volta com o peixe no bico", "O peixe escapa aos saltos",
                "O peixe dá meia-volta e o pássaro erra o bote", "Os dois somem no fundo e só a ave volta"), "any", false, 14.0),
        Tale("Costas listradas", "Mergulhão", "Um filhote pede lugar entre as penas do mergulhão.",
            listOf("Sobe pela cauda e se aninha", "Nada por baixo e reaparece na frente",
                "O adulto abaixa o dorso para o pequeno subir", "O filhote salta das costas e sai nadando"), "spring", false, 16.0),
        Tale("Do outro lado da água", "Mergulhão", "O mergulhão bica o próprio reflexo e o reflexo ganha vida.",
            listOf("O reflexo sobe e os bicos se tocam", "A ave mergulha e troca de lugar com o reflexo",
                "O reflexo foge nadando de cabeça para baixo", "O reflexo se encolhe e vira um filhote"), "any", true, 16.0),
        Tale("Seis pés secos", "Alfaiate-d’água", "Um besouro cai na água diante do alfaiate.",
            listOf("O alfaiate empurra o besouro até a folha", "O besouro sobe nas costas do alfaiate",
                "O alfaiate vira o besouro e ele voa", "O alfaiate puxa a folha até o náufrago"), "any", false, 14.0),
        Tale("Entre os pingos", "Alfaiate-d’água", "Um pingo quase acerta as pernas do alfaiate.",
            listOf("Salta por cima do segundo pingo", "Recua para debaixo de uma folha",
                "Contorna os dois anéis pela frente", "Pega impulso na onda e desliza de volta"), "rain", false, 11.0),
        Tale("Vitória em miniatura", "Alfaiate-d’água", "Um toque da pata abre uma flor grande o bastante para servir de palco.",
            listOf("O alfaiate dança sobre as pétalas", "O miolo vira trampolim",
                "As pétalas se fecham e o soltam do outro lado", "A flor se desfaz e o alfaiate patina entre as pétalas"), "dawn", true, 15.0),
        Tale("Fruta presa", "Caranguejo-de-rio", "Um caranguejo tenta arrancar uma fruta de um ramo submerso.",
            listOf("Corta o talo e leva a fruta", "Puxa o galho inteiro para a toca",
                "Parte a fruta com as duas pinças", "Solta o ramo que arremessa a fruta"), "any", false, 14.0),
        Tale("Escudo de folha", "Caranguejo-de-rio", "Uma folha afunda e assusta um caranguejo.",
            listOf("Ele se cobre com a folha", "Recorta a folha em tiras",
                "Rebate a folha com uma pinça", "Enterra a folha e volta a espiar por cima da areia"), "any", false, 14.0),
        Tale("Duas cascas", "Caranguejo-de-rio", "A carapaça se abre e o caranguejo sai de ré deixando uma cópia vazia.",
            listOf("Ele leva a casca vazia na pinça", "Enterra a muda na areia",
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
        Tale("Lua de bolso", "Mexilhão", "O mexilhão abre a concha e revela uma lua escondida no fundo.",
            listOf("A lua sobe numa bolha", "A lua se parte em duas pérolas",
                "A lua volta para a concha e a tampa se fecha", "Um lambari leva a lua nas costas"), "night", true, 17.0)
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
                13 -> mirror()
                14 -> rescue()
                15 -> drizzle()
                16 -> stage()
                17 -> harvest()
                18 -> shield()
                19 -> moult()
                20 -> spawn()
                21 -> breath()
                22 -> sieve()
                23 -> lunar()
            }
        }
    }

    // Common approach. All choices, even the autonomous ones, can share an establishing shot.
    private val Stage.path get() = if (t < .45) 0 else variant
    private val Stage.bob get() = .65 * sin(3.8 * sec)
    private fun Stage.hold(a: Double, b: Double, c: Double, d: Double) = phase(a,b) - phase(c,d)
    private fun Stage.inlet(x: Double, end: Double = .41) = move(-34.0,x,-.025,end)
    private fun Stage.drift(x: Double, end: Double = .42) = move(265.0,x,-.02,end)
    private fun Stage.off(x: Double, start: Double = .69, dir: Int = 1) = move(x,120.0+dir*158,start,1.01)
    private fun Stage.jump(a: Double,b: Double): Double {
        val u = linear(a,b)
        return 4*u*(1-u)
    }

    // Wavelets leave the hull at the stroke frequency. Shorten their reach while coasting.
    private fun Stage.wake(x: Double, y: Double, w: Int, d: Int = 1, strength: Double = 1.0) {
        if (strength <= 0) return
        val width = (w*strength).roundToInt()
        shadow(x,y,width)
        reflect(x,y,width)
        val speed = .25 + .75*(1-hold(.26,.42,.69,.82))
        for (k in 0..1) {
            val q = (sec*1.1 + k*.5)%1
            val tail = x-d*(width*.46+q*(4+11*speed))
            val n = (sin(q*PI)*strength*(2+4*speed)).roundToInt()
            if (n>0) {
                rect(tail-n/2,y+1+q*3,n,1,'l')
                rect(tail-n/2-d*2,y-1-q*2,n,1,'c')
            }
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

    private fun Stage.trail(x: Double,y: Double,at: Double) {
        for (k in 0..2) {
            val q = (t-at-k*.018)/.115
            if (q>0 && q<1) air(x+k*3+2*sin(6*q+k),y-11*q,2.6*sin(PI*q))
        }
    }

    private fun Stage.pad(x: Double,y: Double) {
        shadow(x,y+1,17); sprite(x,y,A.pad)
    }

    // Shell and head have different buoyancy. Feet alternate their power strokes.
    private fun Stage.terrapin(x: Double,y: Double,z: Double = 0.0, lift: Double = 0.0) {
        val b=y+z
        val h=b-2-lift+sin(sec*3)*.6
        val cut=y.roundToInt()
        focus(x+2,b-4)
        wake(x+2,y,21,1,(1-z/9).coerceIn(0.0,1.0))
        for (i in -1..1 step 2) {
            val k=sin(sec*7)*i
            val px=x+5*i+2*k
            val py=b+2+cos(sec*7)*i
            sprite(px,py,A.wetFoot,i)
            sprite(px,py,A.paddle,i,cut)
        }
        sprite(x+10,h,A.wetHead); sprite(x,b,A.wetShell)
        sprite(x+10,h,A.turtle,1,cut); sprite(x,b,A.carapace,1,cut)
        if (z in 0.0..7.0) rect(x-6+sin(sec*4),y,6,1,'l')
    }

    private fun Stage.visor() {
        val x=off(inlet(105.0))
        val y=164+bob
        val dive=if (path==0) 13*hold(.46,.57,.7,.85) else 0.0
        val flick=when (path) { 1,3 -> 4*arc(.45,.53); else -> 0.0 }
        terrapin(x,y,dive,flick)
        val u=phase(.14,.4)
        var lx=move(254.0,116.0,.0,.4)+sin(sec*4)*6*(1-u)
        var ly=move(93.0,159.0,.0,.4)+bob
        when (path) {
            0 -> { lx=off(lx,.59,-1); ly+=5*phase(.46,.51); ripple(116,y,(t-.51)/.13) }
            1 -> { lx+=x-105-11*phase(.49,.62); ly-=3*phase(.49,.62)+15*jump(.49,.62)+flick }
            2 -> { lx+=x-105+6*phase(.46,.51); ly+=2*phase(.46,.51) }
            3 -> { lx=off(lx,.49); ly+=5*phase(.49,.72)-25*jump(.49,.72)-flick; splash(183,y,(t-.72)/.12) }
        }
        sprite(lx,ly,A.leaf)
    }

    private fun Stage.log() {
        val y=164+bob
        val x=off(inlet(98.0,.38),.61)
        val branch=drift(124.0,.35)
        val z=when(path) { 0 -> -4*arc(.55,.75); 1 -> 14*hold(.48,.56,.7,.79); else -> 0.0 }
        val bx=if (path==2) max(branch,x+23) else off(branch,.76,-1)
        val kid=move(-18.0,110.0,.0,.32)
        val kx=when(path) {
            0 -> kid+(x-inlet(98.0,.38))-11*phase(.45,.55)
            1 -> off(kid,.67)
            2 -> off(kid-28*phase(.46,.58),.68)
            else -> off(kid+15*phase(.45,.54)+23*phase(.57,.68),.7)
        }
        val ky=when(path) {
            0 -> y-8*phase(.45,.55)-4*jump(.45,.55)+z
            1 -> y+11*hold(.52,.6,.72,.82)
            3 -> y-5*hold(.45,.54,.57,.68)-9*jump(.45,.54)-15*jump(.57,.68)
            else -> y+2*arc(.46,.6)
        }
        if (path!=0) {
            sprite(kx,ky,A.deepCalf)
            sprite(kx,ky,A.hatchling,1,y.roundToInt())
        }
        if (path==1) terrapin(x,y,z)
        shadow(bx,y+1,18); sprite(bx,y,A.stick)
        if (path!=1) terrapin(x,y,z)
        if (path==0) sprite(kx,ky,A.hatchling)
        if (path==1) trail(112.0,y+10,.56)
        if (path==3) splash(148,y,(t-.68)/.1)
    }

    private fun Stage.islet() {
        val x=inlet(96.0,.37)+25*phase(.38,.76)+157*phase(.72,1.02)
        val y=165+bob
        terrapin(x,y)
        val h=12*phase(.34,.55)
        val top=y-8-h
        if (h>0) {
            line(x,y-8,x,top,'i'); line(x+1,y-8,x+1,top,'g')
            if (h>3) sprite(x,top+3,A.sprout)
        }
        if (t<.34) sprite(move(250.0,x,.0,.33),move(94.0,y-8,.0,.33)-2*jump(.32,.34),A.morsel)
        else if (path==1) {
            for (d in -1..1 step 2) for (k in 1..5) {
                val grow=phase(.45,.68)*6-k
                if (grow>0) sprite(x+d*(k*2-1),top+abs(3-k)+4*(1-min(1.0,grow)),A.sprout,d,(top+abs(3-k)).roundToInt())
            }
        } else {
            if (h>3 && t<.54) sprite(x,top,A.bud)
            if (t>=.54) {
                val a=phase(.54,.6)
                for (d in -1..1 step 2) sprite(x+d*3*a,top,A.bud,d)
                when {
                    path==2 && t>.61 -> {
                        val px=off(min(121.0,x)+11*phase(.66,.74),.78,-1)
                        sprite(px,top+20*phase(.66,.74),A.fruit)
                        ripple(133,y,(t-.74)/.12)
                    }
                    path==3 && t>.63 -> sprite(x+49*phase(.63,.93),top-50*phase(.63,.91)+3*sin(sec*6),if(sin(sec*16)>0) A.wings else A.bud)
                    t>.58 -> sprite(x,top,A.flower)
                }
            }
        }
    }

    private fun Stage.fish(x: Double,y: Double,d: Int=1,stroke: Double=0.0) {
        val k=sin(sec*14+stroke)
        sprite(x-d*(5+abs(k)),y+2+k,A.fin,d)
        sprite(x,y+3,A.silver,d)
    }

    private fun Stage.sucker(x: Double,y: Double,d: Int=1,beat: Double=1.0) {
        val k=sin(8*sec)*beat
        sprite(x-d*11,y+3+2*k,A.plecoFin,d)
        sprite(x,y+4,A.pleco,d)
        line(x-2*d,y+1,x-(6+2*k)*d,y+4,'h')
    }

    private fun Stage.windfall() {
        val y=208+bob
        var px=move(254.0,119.0,.0,.33)
        var py=move(108.0,y,.07,.33)-4*jump(.33,.385)
        splash(119,y,(t-.33)/.105)
        for (k in 2 downTo 0) {
            val delay=k*.035
            var x=move(-22.0,114.0-14*k,delay-.025,.44+delay)
            var yy=y+3+5*(k%2)+sin(sec*5+k)
            var d=1
            when (path) {
                0 -> {
                    val a=.47+delay
                    x=off(x+31*phase(a,a+.17),.7+delay)
                    yy-=21*jump(a,a+.17)
                    splash(145-k*14,y,(t-a-.17)/.1)
                }
                1 -> { x=off(x,.69+delay); yy+=12*hold(.48+delay,.62+delay,.73,.91) }
                2 -> {
                    x=off(x+14*k*phase(.45,.56)-k*9*phase(.57,.7),.73+delay)
                    yy+=(k-1)*10*hold(.55,.7,.78,.92)
                    if (t>.56) sprite(x+6,yy,A.morsel)
                }
                3 -> if (k==2) {
                    x=off(x+28*phase(.45,.57),.61,-1)
                    yy-=10*arc(.45,.58)
                    if (t>.6) d=-1
                } else {
                    x=off(x+19*arc(.47,.69),.71+delay)
                    yy+=7*arc(.45,.64)
                }
            }
            fish(x,yy,d,k*2.0)
            if (k==0) focus(x,yy)
            if (t>=.45 && k==(if(path==3) 2 else 0)) {
                val q=if(path==3) phase(.53,.58) else phase(.45,.49)
                px+=(x+5*(if(path==3) 1-2*phase(.585,.625) else 1.0)-px)*q
                py+=(yy+2-py)*q
            }
        }
        if (path!=2 || t<=.56) sprite(px,py,A.fruit)
    }

    private fun Stage.crossing() {
        val cx=drift(145.0,.45)-176*phase(.45,.98)
        val y=210+bob
        sucker(cx,y,-1)
        for (k in 0..2) {
            val a=.46+.052*k
            val x0=inlet(112.0-k*14,.40+.02*k)
            var x=off(x0,.46+.03*k)
            var yy=y+(k%2)*6+sin(sec*4+k)
            var d=1
            when(path) {
                0 -> yy+=(if(k==1) 7 else -12)*hold(a-.01,a+.08,.71,.83)
                1 -> {
                    x=off(x0+15*arc(a,a+.14),a+.08,-1)
                    yy+=13*arc(a,a+.24)
                    if (t>a+.07) d=-1
                }
                2 -> {
                    yy-=24*jump(a,a+.18)
                    // Pin each landing to its point on the outgoing glide.
                    val q=(a+.18-.46-.03*k)/(.55-.03*k)
                    val landing=x0+(278-x0)*q*q*(3-2*q)
                    ripple(x0,y,(t-a)/.105); splash(landing,y,(t-a-.18)/.1)
                }
                3 -> {
                    yy+=34*hold(.46,.58,.66,.78)
                    x=off(x0+34*phase(.56,.74),.74)
                }
            }
            fish(x,yy,d,k*1.5)
            if(k==0) focus(x,yy)
        }
    }

    private fun Stage.constellation() {
        val x=off(inlet(114.0),.76)
        val y=209+bob
        val u=hold(.45,.59,.72,.83)
        val lens=hold(.23,.37,.73,.82)
        if (lens>0) for (k in -1..1) {
            val w=((7-abs(k)*4)*lens).roundToInt()
            rect(x-w/2+2*sin(sec*3+k),y+3*k,w,1,if(k==0) 'w' else 'y')
        }
        for (k in 0..6) {
            val angle=2*PI*k/7
            val dx=12-10*(k%4)
            val dy=if(k<4) -4 else 4
            var tx=0.0; var ty=0.0
            when (path) {
                0 -> {
                    tx=when(k){0->22.0;1,6->10.0;2,5->-4.0;else->-21.0}
                    ty=when(k){0->0.0;1,2->-6.0;3->-9.0;4->9.0;else->6.0}
                }
                1 -> { tx=23*cos(angle+sec*1.9); ty=12*sin(angle+sec*1.9) }
                2 -> {
                    tx=(3-k)*11.0
                    val a=.5+.021*k
                    ty=-19*jump(a,a+.135)
                    ripple(x+tx,y,(t-a-.135)/.08)
                }
                3 -> {
                    val s=sin(angle)
                    tx=22*s*s*s; ty=-10*cos(angle)+6*cos(2*angle)+3*cos(3*angle)
                }
            }
            val fx=x+dx+(tx-dx)*u
            val fy=y+dy+(ty-dy)*u+sin(sec*6+k)
            sprite(fx,fy+2,A.shoal,if (path==1 && u>.8 && ty>0) -1 else 1)
        }
        focus(x,y)
    }

    private fun Stage.algae() {
        // The sand bank enters from below, as the silt settles around the stone.
        val bed=move(258.0,219.0,.01,.29)+40*phase(.79,.97)
        val y=bed-10
        val x=when(path) {
            1 -> off(inlet(111.0),.49,-1)
            3 -> off(inlet(111.0)+22*phase(.46,.61),.73)
            else -> off(inlet(111.0),.66)
        }
        val rub=hold(.34,.4,.46,.51)
        val fy=206+bob+2*rub*sin(15*sec)-when(path) {
            0 -> 7*hold(.49,.63,.74,.91)
            3 -> 12*arc(.46,.61)
            else -> 0.0
        }
        sprite(123,bed,A.sand); sprite(123,bed-3,A.rock)
        val clean=phase(.37,.54)
        sprite(119,y+4+clean*6,A.weed,1,(bed-5).roundToInt())
        sprite(129,y+4+6*(if(path==3) phase(.63,.75) else 0.0),A.weed,1,(bed-5).roundToInt())
        val snailX=when (path) {
            0 -> 123+(x-123)*phase(.48,.64)
            1 -> 123-6*phase(.5,.75)
            2 -> 123+15*phase(.48,.63)
            else -> 123-10*phase(.49,.61)
        }
        val snailY=y+7*(1-clean)+when (path) {
            0 -> (fy-7-y)*phase(.48,.64)
            2 -> 9*phase(.48,.63)-9*jump(.48,.63)
            else -> 0.0
        }
        if (path==2) trail(121.0,209.0,.47)
        val turn=when(path) {
            1 -> abs(t-.51)
            3 -> min(abs(t-.61),abs(t-.77))
            else -> 1.0
        }
        val d=if ((path==1 && t>.51)||(path==3 && t in .61.. .77)) -1 else 1
        when {
            turn<.013 -> sprite(x,fy+4,A.front)
            turn<.03 -> {
                sprite(x-6*d,fy+3,A.plecoFin,d)
                sprite(x,fy+4,A.quarter,d)
            }
            else -> sucker(x,fy,d,1-.8*rub)
        }
        if (t>.39) sprite(snailX,snailY,A.snail,1,(bed-4).roundToInt())
        focus(x,fy)
    }

    private fun Stage.root() {
        val x0=inlet(107.0,.4)
        var x=off(x0,.67)
        var y=207.0+bob
        var bx=drift(120.0,.4)
        var by=y+7
        when (path) {
            0 -> { x=off(x0,.45,-1); bx+=x-x0 }
            1 -> { by-=15*phase(.5,.64); bx=off(bx,.57,-1); y+=5*arc(.45,.56) }
            2 -> { y+=41*phase(.51,.95); by=y+7; bx=x+13 }
            3 -> { y-=9*arc(.45,.66); bx=off(bx,.53,-1) }
        }
        sucker(x,y); focus(x,y)
        if(path==3 && t>.53) {
            for(d in -1..1 step 2) {
                val px=off(120.0+d*4,.53,d)
                line(px-4,by,px+4,by-3,'i'); line(px-4,by-1,px+4,by-4,'h')
            }
            trail(120.0,by,.53)
        } else sprite(bx,by,A.stick)
    }

    private fun Stage.otter(x: Double, y: Double, z: Double, reach: Double=0.0) {
        val b=y+z+1
        val clip=y.roundToInt()
        val h=b-4-reach*2+sin(sec*3.5)*.55
        val wet=z>3
        focus(x+3,b-5)
        wake(x,y,20,1,(1-abs(z)/11).coerceAtLeast(0.0))
        for(k in 0..12) {
            val ty=b-3+sin(sec*6-k*.33)*(1+k*.16)
            val n=4-k/4
            rect(x-6-k,ty,2,n,if(wet) 'n' else 'i')
            if(n>1) rect(x-6-k,ty,1,n-1,if(wet) 'b' else 'j')
        }
        sprite(x,b,A.otterDeep); sprite(x,b,A.otter,1,clip)
        sprite(x+6,h,A.faceDeep); sprite(x+6,h,A.muzzle,1,clip)
        val px=x+4+7*reach+sin(sec*8)*(1-reach)
        val py=b-5*reach
        line(x+3,b-3,px,py-2,if(wet) 'n' else 'k')
        sprite(px,py,A.pawDeep); sprite(px,py,A.paw,1,clip)
        if(z in 0.0..7.0) rect(x-4+sin(sec*3),y,6,1,'l')
        if(z<3) {
            line(x+10,h-2,x+14,h-1,'h'); line(x+10,h-3,x+14,h-4,'f')
            if ((sec%3.7)<.13) rect(x+6,h-4,2,1,'h')
        }
    }

    private fun Stage.stone() {
        val x=off(inlet(104.0,.34)+if(path==2) 26*phase(.5,.68) else 0.0,.71)
        val y=204+bob
        val z=11*arc(.23,.41)+if(path==2) 16*hold(.52,.63,.68,.8) else 0.0
        val reach=phase(.29,.36)-if(path==1) phase(.56,.65) else 0.0
        val px=x+11; val py=y-6+z
        val bed=move(255.0,219.0,.015,.24)+40*phase(.51,.83)
        sprite(115,bed,A.sand)
        otter(x,y,z,reach)
        var sx=move(115.0,px,.33,.414)
        var sy=move(bed-4,py,.33,.414)-18*jump(.41,.53)
        when (path) {
            0 -> sy-=7*jump(.56,.65)
            1 -> { sx+=2*phase(.45,.52); sy-=5*phase(.45,.52) }
            2 -> {
                sx+=26*phase(.45,.58)-26*phase(.5,.68)
                sy+=5*hold(.53,.59,.6,.67)
                splash(136,y,(t-.55)/.11)
            }
            3 -> {
                sx-=27*hold(.45,.55,.55,.7)
                sy+=6*hold(.51,.55,.55,.65)-20*jump(.55,.7)
                ripple(88,y,(t-.55)/.1)
            }
        }
        sprite(sx,sy,A.pebble)
    }

    private fun Stage.swim() {
        var x=inlet(128.0,.4)
        val y=163+bob
        var z=11*arc(.33,.51)
        var kx=move(-30.0,87.0,.08,.385)
        var ky=y+sin(6*sec)
        when (path) {
            0 -> {
                x-=25*phase(.47,.58)
                kx+=(x-kx-3)*phase(.55,.65)
                ky-=7*phase(.55,.65)+8*jump(.55,.65)
            }
            1 -> {
                z+=10*arc(.51,.7); ky+=11*arc(.48,.72)
                kx+=23*phase(.46,.65); trail(110.0,y+12,.5)
            }
            2 -> {
                z-=14*jump(.51,.64); ky-=13*jump(.59,.73)
                x+=24*phase(.51,.64); kx+=40*phase(.59,.73)
                splash(152,y,(t-.64)/.1); splash(127,y,(t-.73)/.1)
            }
            3 -> { kx+=74*phase(.46,.66); ky+=5*arc(.46,.66); x+=10*phase(.58,.7) }
        }
        val start=if(path==3) .72 else .7
        x=off(x,start)
        kx=if(path==0 && t>.65) x-3 else off(kx,if(path==3) .65 else .74)
        otter(x,y,z)
        if (abs(ky-y)<3) wake(kx,y,9,1,1-abs(ky-y)/3)
        sprite(kx,ky,A.wetKit)
        sprite(kx,ky,A.kit,1,y.roundToInt())
    }

    private fun Stage.ball() {
        val y=205+bob
        val x=off(inlet(102.0),.73)
        var z=14*hold(.21,.34,.5,.69)
        var bx=x+14+9*phase(.32,.46)
        var by=y+7-8*phase(.45,.62)
        var r=11*phase(.32,.5)
        when(path) {
            0 -> { z-=13*hold(.45,.61,.72,.78); bx-=22*phase(.45,.61); by+=12*phase(.69,.78) }
            1 -> { bx-=20*phase(.45,.61); by-=5*phase(.45,.72); r+=5*phase(.45,.62) }
            2 -> { bx-=11*phase(.45,.56); r-=4*phase(.54,.65) }
            3 -> { bx-=11*phase(.45,.57); by-=25*jump(.57,.78)+10*phase(.45,.57); z-=6*arc(.51,.64) }
        }
        val reach=if(path==2) hold(.45,.57,.62,.75) else 0.0
        otter(x,y,z,reach)
        val split=if(path==2) 22*phase(.56,.73) else 0.0
        val pop=if(path==3) .74 else .78
        air(bx-split,by,r*(1-phase(pop,pop+.04)))
        if(split>0) air(bx+split,by-4*arc(.56,.78),r*(1-phase(.73,.77)))
        ripple(bx,y,(t-pop)/.1)
    }

    private fun Stage.grebe(x: Double,y: Double,z: Double=0.0,d: Int=1,tip: Double=0.0) {
        val clip=y.roundToInt()
        val b=y+2+z
        val h=b-5+tip*7+sin(sec*4)*.6
        val neck=x+d*(6+4*tip)
        focus(x+2*d,b-6)
        wake(x,y,19,d,(1-z/12).coerceIn(0.0,1.0))
        if (z>2) {
            val heel=x-d*(10+2*sin(11*sec))
            line(x-d*5,b-1,heel,b+2,'n'); rect(heel-2,b+2,4,1,'b')
        }
        if (tip>.62) {
            sprite(x,b,A.diveDeep,d); sprite(x,b,A.dive,d,clip)
        } else {
            sprite(x,b,A.grebeDeep,d); sprite(x,b,A.grebe,d,clip)
        }
        if (tip>.55) {
            sprite(neck,h,A.stoopDeep,d); sprite(neck,h,A.stoop,d,clip)
        } else {
            sprite(neck,h,A.crestDeep,d); sprite(neck,h,A.crest,d,clip)
        }
        if(z in 0.0..6.0) rect(x-4+sin(sec*4),y,7,1,'l')
    }

    private fun Stage.chase() {
        val y=201+bob
        var x=inlet(101.0,.365)+20*phase(.37,.51)
        var z=14*hold(.375,.46,.57,.72)
        val tip=hold(.3,.39,.43,.51)
        var fx=drift(139.0,.42)-4*phase(.42,.5)
        var fy=y+9+sin(sec*6)
        var d=1
        when(path) {
            0 -> { fx=off(fx,.69); fy+=(y-10+z-fy)*phase(.45,.55) }
            1 -> {
                fx=off(fx,.47); fy-=25*jump(.47,.61)+18*jump(.66,.78)
                x+=21*phase(.48,.68); splash(155,y,(t-.595)/.12)
                splash(206,y,(t-.764)/.12)
            }
            2 -> {
                fx=off(fx,.46,-1); fy+=11*arc(.45,.68)
                x-=27*phase(.59,.74); if(t>.61) d=-1
            }
            3 -> {
                fx+=16*phase(.45,.62); fy+=40*phase(.46,.63)
                x+=11*phase(.5,.68); z+=26*arc(.48,.71)
            }
        }
        x=off(x,.69,d)
        if (path==2 && abs(t-.61)<.027) {
            val spread=9*abs(t-.61)/.027
            val side=if(t<.61) 1 else -1
            if (spread>4) sprite(x-side*2,y+2+z,A.grebeDeep,side)
            if (spread>5) sprite(x+side*spread*.7,y+z-2,A.crestDeep,side)
            focus(x,y+z-4)
            sprite(x,y+2+z,A.wetChest)
            sprite(x,y+2+z,A.chest,1,y.roundToInt())
        } else grebe(x,y,z,d,tip)
        trail(111.0,y+14,.41)
        ripple(109,y,(t-.395)/.12)
        fish(fx,fy,if(path==1 && t>.47) 1 else -1)
    }

    private fun Stage.ferry() {
        val y=165+bob
        val x=off(inlet(122.0,.36),.7)
        val kx=move(-23.0,104.0,.08,.43)
        var px=kx; var py=y+sin(sec*5)
        var z=0.0
        when(path) {
            0 -> { px+=(x-kx-3)*phase(.45,.6); py-=6*phase(.45,.6)+6*jump(.45,.6) }
            1 -> { px=off(px+38*phase(.48,.67),.67); py+=13*hold(.45,.52,.65,.72) }
            2 -> { z=6*arc(.45,.68); px+=(x-kx-4)*phase(.5,.59); py-=6*phase(.56,.68) }
            3 -> {
                px=off(px+15*phase(.45,.54)+25*phase(.56,.72),.73)
                py-=6*hold(.45,.54,.56,.72)+8*jump(.45,.54)+17*jump(.56,.72)
                splash(144,y,(t-.72)/.12)
            }
        }
        if(abs(py-y)<3) wake(px,y,8,1,1-abs(py-y)/3)
        if(path==1) {
            sprite(px,py,A.wetChick)
            sprite(px,py,A.chick,1,y.roundToInt())
        }
        grebe(x,y,z)
        if(path!=1) sprite(px,py,A.chick)
    }

    private fun Stage.mirror() {
        val x=off(inlet(105.0,.385),.71)
        val y=203+bob
        val tip=arc(.31,.475)
        var rx=x; var ry=y+16
        var z=0.0
        var turn=0.0
        when(path) {
            0 -> { rx+=28*phase(.45,.62); turn=phase(.45,.61) }
            1 -> { rx+=21*phase(.45,.6); turn=phase(.45,.61); z=16*hold(.45,.62,.74,.9) }
            2 -> { rx=off(rx,.47,-1); ry+=3*arc(.47,.78) }
            3 -> { rx+=22*phase(.45,.6); turn=phase(.45,.61) }
        }
        val small=path==3 && t>.54
        if(turn<.42) {
            sprite(rx,ry-8-turn*9,A.mirrorBody)
            sprite(rx+6+tip*4,ry-8*tip-turn*15,A.mirrorHead)
        } else if (turn<.65) {
            sprite(rx,ry-11*turn,A.wetChest)
        } else if(small) sprite(rx,ry-16*turn,A.chick)
        else {
            val b=ry-14*turn
            sprite(rx,b,A.grebeDeep,-1); sprite(rx,b,A.grebe,-1,y.roundToInt())
            sprite(rx-6,b-5,A.crestDeep,-1); sprite(rx-6,b-5,A.crest,-1,y.roundToInt())
            wake(rx,y,17,-1,turn)
        }
        if(turn>0) splash(rx,y,(t-.505)/.12)
        grebe(x,y,z,1,tip)
        ripple(121,y,(t-.39)/.11)
    }

    // The dimples stay on the lake while the body lifts. Front feet feel ahead,
    // middle legs scull, hind legs trail with their tips further apart.
    private fun Stage.skate(x: Double,y: Double,up: Double=0.0,d: Int=1) {
        val b=y-4-up
        focus(x,b-2)
        val beat=sin(sec*9)
        for (side in -1..1 step 2) {
            for (i in -1..1) {
                val root=x+d*3*i
                val end=x+d*(10*i+beat*(if(i==0) 5 else 1)-2)
                val fy=y+side*(if (i==0) 5 else 3)-up
                val knee=(root+end)/2+d*i
                val ky=b-3+side+cos(sec*9)
                if (up<1) {
                    shadow(end,fy+1,5); rect(end-1,fy,3,1,'l')
                }
                line(root,b-1,knee,ky,'i'); line(knee,ky,end,fy,'i')
                dot(knee,ky,'h')
            }
            if (side==-1) sprite(x,b,A.strider,d)
        }
        if(up>0) shadow(x,y,10)
    }

    private fun Stage.rescue() {
        val y=164+bob
        var x=inlet(102.0,.4)
        var bx=move(259.0,114.0,.0,.36)
        var by=move(123.0,y,.15,.34)-4*jump(.34,.385)
        var lx=drift(156.0)
        var up=0.0
        splash(115,y,(t-.34)/.11)
        when(path) {
            0 -> {
                x+=37*phase(.46,.68); bx+=42*phase(.46,.69)
                by-=5*phase(.61,.69)+5*jump(.61,.69)
            }
            1 -> { bx-=12*phase(.46,.57); by-=8*phase(.46,.57)+5*jump(.46,.57) }
            2 -> { up=6*arc(.45,.55); by-=9*jump(.47,.57)+58*phase(.57,.9); bx+=152*phase(.5,.95) }
            3 -> {
                x+=44*hold(.45,.56,.56,.71)
                up=13*jump(.45,.56)
                lx-=37*phase(.56,.71); by-=4*phase(.65,.71)
            }
        }
        lx=off(lx,.74); x=off(x,.74)
        if(path!=2) bx=off(bx,.74)
        pad(lx,y); skate(x,y,up)
        sprite(bx,by,A.beetle)
        if(path==2 && t>.56 && sin(sec*19)>0) sprite(bx,by-4,A.wings)
    }

    private fun Stage.drop(x: Double,y: Double,at: Double) {
        if (t in (at-.10)..at) {
            val q=linear(at-.10,at)
            val h=55+(y-55)*q*q
            line(x+5-5*q,h-6,x,h,'l'); rect(x-1,h,2,2,'w')
        }
        splash(x,y,(t-at)/.135)
    }

    private fun Stage.drizzle() {
        val y=161+bob
        val lx=off(inlet(71.0),.72,-1)
        var x=inlet(104.0,.36)-9*arc(.36,.45)
        var up=0.0; var front=0.0
        drop(116.0,y,.355); drop(105.0,y,.549)
        when(path) {
            0 -> { x+=43*phase(.46,.63); up=19*jump(.46,.63) }
            1 -> x-=33*phase(.45,.54)
            2 -> { x+=35*phase(.46,.68); front=10*arc(.46,.71) }
            3 -> { x-=18*phase(.55,.61); up=5*jump(.55,.64) }
        }
        val d=if((path==3 && t>.54)||(path==1 && t>.46)) -1 else 1
        if(path!=1) pad(lx,y)
        skate(off(x,if(path==3) .62 else .72,d),y+front,up,d)
        if(path==1) pad(lx,y-2*hold(.45,.53,.67,.8))
        if(path==0) ripple(147,y,(t-.63)/.12)
        if(path==3) ripple(84,y,(t-.64)/.11)
    }

    private fun Stage.stage() {
        val y=208+bob
        val bx=off(drift(115.0),.76,-1)
        val bloom=phase(.385,.49)-if(path==2) arc(.535,.69) else 0.0
        val scatter=if(path==3) phase(.51,.68) else 0.0
        var x=inlet(104.0,.375)+11*phase(.38,.52)
        var up=7*phase(.38,.51)+6*jump(.385,.51)
        when(path) {
            0 -> { x+=6*sin(9*sec)*arc(.5,.71); up+=3*abs(sin(sec*8))*arc(.51,.73)-7*phase(.72,.78) }
            1 -> { x+=32*phase(.5,.72); up+=27*jump(.51,.72)-7*phase(.51,.72) }
            2 -> { x+=23*phase(.62,.7); up-=7*phase(.52,.6); up+=12*jump(.61,.7) }
            3 -> { x+=27*phase(.51,.72); up-=7*phase(.51,.6) }
        }
        x=off(x,.72)
        pad(bx,y)
        for(k in -2..2) {
            val px=bx+k*(4*bloom+13*scatter)
            val py=y-3-3*bloom+abs(k)*bloom+scatter*(if(k%2==0) 8 else -4)
            sprite(px,py,A.bud)
        }
        if (path==2) skate(x,y,up)
        val petals=bloom*(1-scatter)
        sprite(bx,y+4-10*petals,A.flower,1,(y-3).roundToInt())
        if (path!=2) skate(x,y,up)
        if(path==1) splash(147,y,(t-.72)/.12)
    }

    private fun Stage.crab(x: Double,y: Double,left: Double=0.0,right: Double=0.0, lead: Boolean=true) {
        if(lead) focus(x,y-5)
        shadow(x,y+1,21)
        for(d in -1..1 step 2) {
            for(k in 0..2) {
                val swing=sin(sec*12+k*PI+d)
                val knee=x+d*(10-k*2)+swing
                line(x+4*d,y-5,knee,y-6+k,'a')
                line(knee,y-6+k,knee+d*2,y+min(0.0,2*swing),'i')
            }
            val pinch=if(d<0) left else right
            val cx=x+d*(9+abs(pinch)*2)
            val cy=y-6-abs(pinch)*5+sin(sec*4+d)*.6
            line(x+d*4,y-3,cx,cy,'i'); line(x+d*4,y-4,cx,cy-1,'o')
            sprite(cx,cy,if(pinch<0) A.fist else A.claw,d)
        }
        sprite(x,y,A.crab)
    }

    private fun Stage.harvest() {
        val x=off(inlet(108.0),.69,-1)
        val y=218.0+sin(sec*8)*.55
        val pulled=hold(.35,.44,.46,.59)
        val bx=if(path==1) x+19 else off(drift(127.0),.67)
        val by=y-17+4*pulled
        val fx=when(path) {
            0 -> bx-8+(x+11-bx+8)*phase(.45,.55)
            2 -> bx-8-11*phase(.45,.55)
            3 -> off(bx-8,.49)
            else -> bx-8
        }
        val fy=if(path==3) by-16*jump(.48,.67) else by+phase(.45,.55)*3
        sprite(bx,by,A.stick)
        val pinch=hold(.33,.42,.46,.6)
        crab(x,y,if(path==2) phase(.45,.55) else 0.0,if(t>.45 && path!=3) -1.0 else pinch)
        if(path==2 && t>.55) {
            for(d in -1..1 step 2) sprite(x+d*11*phase(.55,.64),fy,A.morsel)
        } else sprite(fx,fy,A.fruit)
        if(path==3) ripple(155,202,(t-.58)/.12)
    }

    private fun Stage.shield() {
        val bed=move(250.0,222.0,.03,.31)+37*phase(.78,.96)
        val x=off(inlet(116.0),.7)
        val y=bed-4+3*arc(.35,.45)
        var lx=move(260.0,116.0,.0,.43)+4*sin(5*sec)*(1-phase(.31,.43))
        var ly=move(123.0,208.0,.04,.43)
        var lift=0.0
        when(path) {
            0 -> { lx+=x-inlet(116.0); ly+=3*phase(.45,.59) }
            1 -> lift=abs(sin(sec*6))*arc(.45,.65)
            2 -> { lx=off(lx,.48,-1); ly-=14*jump(.48,.64); lift=arc(.45,.56) }
            3 -> { lx-=7*phase(.45,.55); ly+=21*phase(.45,.61) }
        }
        crab(x,y+if(path==3) 8*arc(.48,.68) else 0.0,lift,if(path==1) -lift else 0.0)
        if(path==1 && t>.49) {
            for(k in -1..1) {
                val px=off(lx+k*19*phase(.49,.63),.68,if(k>0) 1 else -1)
                line(px,ly,px+3,ly-3,'i'); line(px+1,ly,px+4,ly-3,'o')
            }
        } else sprite(lx,ly,A.leaf,1,220)
        sprite(116,bed,A.sand)
    }

    private fun Stage.moult() {
        val bed=move(254.0,221.0,.02,.26)+43*phase(.77,.96)
        val x=off(116.0-22*phase(.37,.55)+sin(sec*9)*arc(.29,.48),.72,-1)
        val y=bed-3
        var hx=116.0
        var hy=y-2-3*arc(.34,.51)
        when(path) {
            0 -> { hx+=(x+10-hx)*phase(.55,.68); hy-=9*phase(.55,.68) }
            1 -> hy+=11*phase(.49,.66)
            2 -> sprite(move(260.0,118.0,.45,.71),y,A.snail,-1)
            3 -> { hx=off(116.0,.52,-1); hy-=16*arc(.49,.8) }
        }
        val duck=if(path==3) 6*arc(.52,.68) else 0.0
        crab(x+if(path==1) 10*arc(.53,.7) else 0.0,y+duck,0.0,if(path==0) -phase(.55,.68) else 0.0)
        sprite(hx,hy,A.husk)
        sprite(116,bed,A.sand)
    }

    private fun Stage.tadpole(x: Double,y: Double,d: Int=1) {
        focus(x,y)
        // Outward travelling wave; the tip moves more than the muscular base.
        for(k in 0..13) {
            val h=y+sin(10*sec-k*.34)*k*.31
            val px=x-d*(3+k)
            val w=4-k/4
            rect(px,h-w/2,1,w,'i')
            if(w>1) rect(px,h-w/2,1,w-1,'t')
        }
        sprite(x,y+4,A.larva,d)
    }

    private fun Stage.spawn() {
        val x=off(inlet(108.0)+if(path==2) 16*arc(.52,.72) else 0.0,.68)
        val y=211+bob-if(path==3) 10*arc(.47,.74) else 0.0
        val bed=move(251.0,221.0,.05,.32)+36*phase(.7,.87)
        sprite(123,bed,A.sand); sprite(116,bed-3,A.weed)
        tadpole(x,y)
        for(k in 0..2) {
            val hatch=if(path==2 && k==2) .625 else .46+.033*k
            val a=phase(hatch,hatch+.15)
            val dir=if(path==1 && k==2) -1 else 1
            val px=116.0+6*k
            val py=bed-8+k%2*3
            var fx=off(px,.65+k*.04,dir)
            var fy=py
            when(path) {
                0 -> { fx+=(x-12-10*k-fx)*a; fy+=(y+3*sin(sec*5+k)-py)*a }
                1 -> { fx+=dir*21*a; fy+=(208.0+k*5-py)*a }
                2 -> { fx+=(x+12+8*k-fx)*a; fy+=(y-4*k-py)*a }
                3 -> { fy+=(199+sin(sec*6+k)-py)*a; ripple(px,198,(t-hatch-.125)/.105) }
            }
            if (t<hatch) sprite(px,py,A.spawn)
            else {
                val q=(t-hatch)/.08
                if(q<1) air(px,py-2,3*(1-q))
                line(fx-dir,fy-1,fx-dir*6,fy-2+2*sin(sec*12+k),'n')
                sprite(fx,fy,A.fry,dir)
            }
        }
    }

    private fun Stage.breath() {
        val y=202+bob
        var x=inlet(110.0,.36)
        var fy=y+12-7*phase(.26,.38)+3*arc(.38,.46)
        var lx=drift(115.0,.345)
        var bubble=2.5
        when(path) {
            0 -> { x+=9*phase(.46,.57); fy-=7*arc(.51,.66) }
            1 -> { x+=14*arc(.46,.61); fy+=6*arc(.46,.67); bubble*=1-phase(.53,.62) }
            2 -> { x+=34*phase(.45,.7); fy-=17*jump(.56,.72) }
            3 -> { lx+=6*phase(.45,.55); x+=6*phase(.45,.55); fy-=3*phase(.45,.55) }
        }
        x=off(x,.7)
        lx=off(lx,.7,if(path==3) 1 else -1)
        air(lx+3+if(path==1) 10*phase(.47,.59) else 0.0,y+2,bubble)
        tadpole(x,fy)
        pad(lx,y)
        if(path==0 && t in .535.. .635) {
            // A break in the leaf, just wide enough for the mouth.
            rect(lx+3,y-3,4,2,'n'); rect(lx+4,y-4,2,1,'l')
        }
        when(path) {
            0 -> ripple(119,y,(t-.566)/.11)
            1 -> ripple(128,y,(t-.58)/.12)
            2 -> splash(144,y,(t-.71)/.12)
        }
    }

    private fun Stage.bivalve(x: Double,y: Double,gape: Double) {
        focus(x,y-6)
        shadow(x,y+1,24)
        sprite(x,y+3,A.sand)
        // Keep the hinge fixed and shade the mantle between the two valves.
        val lid=when { gape>.72 -> A.open; gape>.28 -> A.tilt; else -> A.lid }
        val apex=y-4-1.5*gape
        for (k in 0..5) {
            line(x-8+k,y-4,x-8+k,apex-k*gape,if(k<3) 'n' else 'p')
        }
        sprite(x-2*gape,apex,lid)
        sprite(x,y,A.clam)
    }

    private fun Stage.sieve() {
        val y=move(265.0,218.0,.0,.28)+49*phase(.77,.97)
        val x=116.0
        val gape=phase(.22,.4)-when(path) {
            0 -> .85*arc(.51,.64)
            1 -> hold(.45,.5,.65,.74)
            else -> .5*hold(.5,.55,.63,.68)
        }
        var bx=drift(133.0,.49); var by=211.0+bob
        for(k in 0..4) {
            val a=.4+.032*k
            val px=drift(111.0,a)
            if (t<a) {
                val py=210+sin(6*sec+k)*3*(1-phase(.25,a))
                rect(px,py,2,2,'m'); dot(px,py,'g')
            }
        }
        when(path) {
            0 -> { bx-=9*phase(.48,.55); bx=off(bx,.56); by-=13*arc(.56,.73); trail(126.0,by,.56) }
            1 -> { bx=off(bx,.49,-1); by-=16*hold(.44,.57,.67,.87) }
            2 -> { bx-=10*phase(.48,.54); bx=off(bx,.68,-1); by-=12*phase(.65,.78) }
            3 -> {
                val cx=off(move(261.0,144.0,.45,.64),.68)
                crab(cx,220.0,-phase(.49,.61),lead=false)
                bx-=9*arc(.47,.62)
                bx+=(cx-12-bx)*phase(.54,.63); by-=6*phase(.53,.64)
            }
        }
        sprite(bx,by,A.stick)
        bivalve(x,y,gape)
    }

    private fun Stage.lunar() {
        val x=118.0
        val y=move(258.0,218.0,.01,.27)+54*phase(.765,.96)
        val open=phase(.27,.455)-if(path==2) phase(.68,.755) else 0.0
        val rise=phase(.37,.56)
        var mx=x+5*rise; var my=y-4-12*rise
        var two=0.0
        when(path) {
            0 -> {
                mx+=4*sin(6*sec)*arc(.49,.77)
                my-=39*phase(.5,.84)+174*phase(.72,.99)
                air(mx,my-6,10*hold(.45,.59,.75,.84))
            }
            1 -> {
                two=13*phase(.54,.66)+142*phase(.69,.975)
                my-=5*arc(.5,.7)
            }
            2 -> { mx-=5*phase(.57,.7); my+=12*phase(.57,.7) }
            3 -> {
                val fx=off(move(-14.0,123.0,.45,.615),.68)
                val fy=206+sin(sec*4)
                fish(fx,fy)
                mx+=(fx-mx)*phase(.52,.63); my+=(fy-3-my)*phase(.52,.63)
            }
        }
        bivalve(x,y,open)
        if(open>.15) {
            val clip=(y-5).roundToInt()
            if(path==1 && t>.55) {
                for(d in -1..1 step 2) sprite(mx+d*two,my,A.pearl,d,clip)
            } else sprite(mx,my,if(rise<.58 || (path==2 && t>.65)) A.pearl else A.moon,1,clip)
            sprite(x,y,A.clam)
        }
    }
}
