package com.tchellosimis.entretempo

import com.tchellosimis.entretempo.FolkloreArt as A
import kotlin.math.*

/** Pequenos ofícios do outro lado do lago. O tempo de cada gesto vem só do palco. */
object Folklore : Book {
    private const val SACI = "Saci"
    private const val IARA = "Iara"
    private const val LUA = "Dona Alva, cerzideira da lua"
    private const val GATO = "Breu, gato de sombra"
    private const val COBRA = "Boitatá"
    private const val MATA = "Curupira"
    private const val CASA = "Faroleiro, caramujo do lago"
    private const val ANTA = "Bruma, anta de asas"

    override val tales: List<Tale> = listOf(
        Tale("Vento de lado", SACI, "Uma rajada leva o gorro do Saci. Ele mede a distância e toma impulso.",
            listOf("Enfia a cabeça no gorro em pleno salto", "Apanha o gorro pela aba e leva na mão", "O gorro infla e carrega o Saci pela mão", "Um passarinho arrebata o gorro pelo bico"), "dry"),
        Tale("Faxina do vento", SACI, "O Saci pisa num monte de folhas secas e torce o pé para fazer vento.",
            listOf("Espalha as folhas por cima das copas", "O redemoinho o tira do chão", "Faz um cocar de folhas no gorro", "Salta por cima da onda de folhas que volta"), "autumn", seconds = 15.0),
        Tale("A sombra de uma perna só", SACI, "O Saci estica a perna. A sombra fica de pé e experimenta outros jeitos de ir embora.",
            listOf("Cria orelhas de lebre e ganha a corrida", "Abre as asas e sobe acima das copas", "Cria barbatanas e pula no lago", "Repete os pulos do Saci com um passo de atraso"), secret = true, seconds = 16.0),

        Tale("O pente no fundo", IARA, "O pente escapa do cabelo de Iara. Um dourado sobe com ele na testa.",
            listOf("O dourado catapulta o pente até o cabelo", "Iara esfrega o pente nas escamas do peixe", "O dourado desfila de coroa", "Iara mergulha com o pente e o peixe salta por cima")),
        Tale("Primeira travessia", IARA, "Uma folha com um filhote vem à deriva. Iara põe a mão sob a borda.",
            listOf("A folha dá impulso ao primeiro voo", "Iara nada empurrando a balsa", "O filhote troca a folha pelo cabelo de Iara", "A folha sobe num repuxo e o filhote decola"), "spring", seconds = 15.0),
        Tale("O fio do aguapé", IARA, "Iara puxa um talo do fundo. As flores se abrem uma a uma, fora da água.",
            listOf("Trança o colar de flores no cabelo", "Nada arrastando uma grinalda de aguapés", "Puxa as duas pontas e um dourado salta pelo arco", "Um dourado morde a ponta e desmancha o cordão"), secret = true, seconds = 17.0),

        Tale("Linha de pesca", LUA, "Dona Alva perde o carretel e a linha se estica até o lago.",
            listOf("Iça um peixe que solta a linha lá no alto", "O peso do carretel faz a agulha raspar na água", "O carretel engata num barco de papel e puxa o barco", "Dá um puxão e o carretel faz a volta por cima dela"), "dusk", seconds = 16.0),
        Tale("Bainha da lua", LUA, "Dona Alva fisga duas meias-luas com um fio de ouro.",
            listOf("Emenda as metades ponto a ponto e solta uma lua cheia", "Costura as duas pontas na agulha, como asas", "Une as pontas num pingente que balança sob a agulha", "Puxa as luas em fila, uma presa à outra"), "night", seconds = 16.0),
        Tale("Papel de nuvem", LUA, "A agulha de Dona Alva fura uma nuvem e a franze em pregas.",
            listOf("O vinco se abre num avião de papel", "Solta um barquinho que pousa no lago", "Empina uma pipa de retalhos", "Das pregas sai uma mariposa"), secret = true, seconds = 15.0),

        Tale("Novelo em fuga", GATO, "Breu se agacha para dar o bote num novelo que vem rolando.",
            listOf("Dá uma patada e dispara atrás da bola", "Fisga o novelo na ponta da cauda", "Leva o novelo entre os dentes", "O novelo passa por baixo de Breu e desenrola um tapete")),
        Tale("O ratinho da cauda", GATO, "A pontinha da cauda de Breu ganha orelhas e foge pelo chão.",
            listOf("O rato vai na frente e o gato vai atrás", "O rato dá a volta e passa a perseguir o gato", "O rato pula no lombo do gato", "O gato pesca o rato de volta com a cauda"), "dusk"),
        Tale("Isca de bigodes", GATO, "Breu põe a ponta da cauda na água. Um peixe vem beliscar a isca.",
            listOf("O peixe puxa o gato para um mergulho", "O gato lança o peixe de volta ao lago", "O peixe segue a cauda aos saltos", "O gato salta por cima do peixe e cada um vai para um lado"), secret = true, seconds = 15.0),

        Tale("Brasa molhada", COBRA, "A ponta da cauda do Boitatá bate na água. A luz se apaga escama por escama.",
            listOf("Sopra a brasa de perto e a chama volta pela cauda", "Uma labareda corre da cabeça até a ponta", "A brasa fria se solta e um peixe a recolhe", "A cauda encharcada arrasta a cobra inteira para o banho"), "rain", seconds = 14.0),
        Tale("Chocadeira de passagem", COBRA, "O Boitatá enrola o corpo em volta de um ovo que vem rolando. A casca racha.",
            listOf("O filhote bate as asas e voa", "O filhote pousa na testa quente", "A meia casca vira barco para o filhote", "A ave aprende a pular no dorso ondulado"), seconds = 16.0),
        Tale("A ponte respira", COBRA, "A proa de um barco de papel esbarra na cauda do Boitatá.",
            listOf("O corpo vira ponte e o barco passa por baixo", "A cobra mergulha para dar passagem", "Uma onda do corpo lança o barco pelos ares", "O barco sobe pela cauda até a cabeça"), secret = true, seconds = 16.0),

        Tale("Pegadas ao contrário", MATA, "O Curupira volta o rosto e vê brotar uma planta de cada pegada.",
            listOf("O vento leva as flores dos brotos", "Os brotos o seguem aos pulos", "Refaz os passos e colhe um buquê", "Os brotos crescem e fazem uma reverência"), "spring", seconds = 17.0),
        Tale("Bolota teimosa", MATA, "Uma semente grande rola até os pés virados do Curupira.",
            listOf("Chuta a semente de calcanhar", "Carrega a semente que germina na mão", "Desvia a semente para o lago e ela segue boiando", "Sobe na semente e corre em cima dela")),
        Tale("Ipê de mudança", MATA, "Uma muda vem andando de ré. O Curupira a ergue pelas raízes e ela estica os galhos.",
            listOf("O ipê florido segue o guardião", "O guardião se senta num galho e pega carona", "A copa vira vela e as raízes navegam", "O ipê se abaixa e um passarinho sai dos galhos"), secret = true, seconds = 18.0),

        Tale("Farol de bolso", CASA, "Uma mariposa pousa no vidro do farol e apaga o reflexo na água.",
            listOf("A mariposa levanta voo e a luz volta", "A mariposa rouba a luz e guia o caramujo", "O caramujo mergulha e a mariposa espera o farol voltar", "Uma antena dá carona à mariposa"), "night", seconds = 15.0),
        Tale("Chuva no farol", CASA, "Uma nuvenzinha encharca o telhado do Faroleiro.",
            listOf("O caramujo sai de baixo e a chuva cai no lago", "Nasce uma planta entre as telhas", "A nuvem desce para esfregar a janela", "A antena fisga a nuvem por um fio de chuva"), "rain"),
        Tale("A casa dos fundos", CASA, "Uma portinha se abre na concha e uma casa menor desce uma rampa até a água.",
            listOf("A casinha abre as asas e voa", "O caramujo reboca a casa flutuante", "A casa volta pela rampa e a porta se fecha", "A casa navega com uma vela de folha"), secret = true, seconds = 18.0),

        Tale("Cata-vento de ipê", ANTA, "Bruma sopra num ramo de ipê preso ao focinho. As flores começam a girar.",
            listOf("Solta a hélice de flores por cima das árvores", "O ramo cai na água e um peixe o leva", "O cata-vento puxa Bruma, de asas recolhidas", "As flores se desprendem em leque")),
        Tale("Pena emprestada", ANTA, "Uma ave perde uma pena e Bruma a apara com o focinho.",
            listOf("Devolve a pena no ar, direto ao bico", "Fica com a pena de bigode", "Faz cócegas na ave que pousou na pista", "Deixa a pena no lago e a ave desce para apanhá-la"), "dawn", seconds = 15.0),
        Tale("Escada de neblina", ANTA, "Bruma firma as patas numa nuvem baixa. A neblina se amassa sob o peso.",
            listOf("Arranca com um novo par de asas de nuvem", "A nuvem gruda nas patas como botas", "As patas espremem chuva e a anta sai a pé", "A nuvem se parte em dois degraus para a decolagem"), seconds = 15.0)
    )

    override fun play(f: Stage, index: Int) {
        with(f) {
            // Antes do convite, até os parceiros fora do quadro seguem a mesma trajetória.
            val b = if (invited) variant else variant % 2
            when (index) {
                0 -> gust(b); 1 -> sweep(b); 2 -> longShadow(b)
                3 -> lostComb(b); 4 -> ferry(b); 5 -> garland(b)
                6 -> spool(b); 7 -> hem(b); 8 -> fold(b)
                9 -> yarn(b); 10 -> mouse(b); 11 -> fishing(b)
                12 -> embers(b); 13 -> hatch(b); 14 -> bridge(b)
                15 -> tracks(b); 16 -> acorn(b); 17 -> walkingTree(b)
                18 -> light(b); 19 -> leak(b); 20 -> backDoor(b)
                21 -> pinwheel(b); 22 -> plumage(b); 23 -> tired(b)
            }
        }
    }

    // Cruzeiro entre as coxias: só o começo da arrancada é acelerado. A entrada
    // percorre a mesma curva ao contrário. Objetos soltos conservam o impulso.
    private fun blend(a: Double, b: Double, u: Double) = a + (b-a)*u
    private fun ramp(u: Double): Double = if (u < .3) u*u/.51 else (u-.15)/.85
    private fun Stage.go(a: Double, end: Double = 1.0) = ramp(linear(a,end))
    private fun Stage.incoming(start: Double, stop: Double, at: Double) =
        blend(stop,start,ramp(1-linear(0.0,at)))
    private fun Stage.pass(stop: Double, enter: Double = .38, leave: Double = .64) =
        incoming(-36.0,stop,enter) + (281-stop)*go(leave)
    private fun Stage.hold(a: Double, b: Double, c: Double, d: Double) = phase(a,b)-phase(c,d)
    private fun parabola(u: Double) = 4*u*(1-u)
    private fun Stage.jump(a: Double, b: Double) = parabola(linear(a,b))
    private fun Stage.wave() = .8*sin(sec*3.2)
    // Tornozelo imóvel no apoio; só o pé que avança descreve o arco de retorno.
    private fun stride(d: Double) = d-14*floor(d/14)
    private fun plant(s: Double) = if (s < 7) 3.5-s else 10.5-s+7*sin((s-10.5)*PI/7)
    private fun lift(s: Double) = if (s < 7) 0.0 else 3*parabola((s-7)/7)
    private fun Stage.cord(x: Double, y: Double, u: Double, v: Double, sag: Double, dye: Char = 'y', clip: Int = 233) {
        var last = y
        for (i in 1..12) {
            val q = i/12.0
            val h = blend(y,v,q) + sag*parabola(q)
            if (last<=clip || h<=clip) {
                val a = x+(u-x)*(i-1)/12
                val b = blend(x,u,q)
                val edge = if (last>clip || h>clip) blend(a,b,(clip-last)/(h-last)) else a
                line(if (last>clip) edge else a,min(last,clip.toDouble()),
                    if (h>clip) edge else b,min(h,clip.toDouble()),dye)
            }
            last = h
        }
    }
    private fun Stage.arm(x: Double, y: Double, u: Double, v: Double, skin: Char = 'h') {
        val dx = if (abs(u-x)<abs(v-y)) 1 else 0
        val dy = 1-dx
        line(x-dx,y-dy,u-dx,v-dy,'i'); line(x+dx,y+dy,u+dx,v+dy,'i')
        line(x,y,u,v,skin)
        rect(u-1,v-1,3,3,'i'); rect(u-1,v-1,2,2,skin)
    }
    private fun Stage.chick(x: Double, y: Double, fly: Boolean, dir: Int = 1, clip: Int = 233) {
        sprite(x,y,A.bird,dir,clip)
        if (fly) {
            val up = sin(sec*17)
            val wing = when { up > .35 -> A.wing; up < -.35 -> A.wingLow; else -> A.foldedWing }
            sprite(x-2*dir,y-2-2*up,wing,dir,clip)
        } else if (y+1<=clip) { dot(x-1,y+1,'o'); dot(x+1,y+1,'o') }
    }
    // O espelho nasce de dentro para fora. Um objeto muito alto não deixa
    // um segundo desenho inteiro, desconectado dele, piscando no lago.
    private fun Stage.wake(x: Double, y: Double, width: Int, light: Char = 'l') {
        val w = (width*min(1.0, (y-149)/11)*(1-(y-163).coerceAtLeast(0.0)/10)).roundToInt()
        if (w<=0) return
        for (i in 0..3) {
            val half = (w-i*2)*(4-i)/9
            if (half<=0) continue
            val xx = x+1.6*sin(sec*3+i*1.9)
            for (j in -half..half) if ((j+i) and 3 != 1) dot(xx+j,163+2*i,if (i%2==0) light else 's')
        }
    }
    // O anel parte do ponto de contato. Cada gota nasce na lâmina e volta a ela.
    private fun Stage.impact(x: Int, q: Double) {
        if (q<0 || q>=1) return
        for (side in -1..1 step 2) {
            for (j in 0..2) {
                val age = q/(.46+.08*j)
                if (age>=1) continue
                val xx = x+side*(1+age*(6+j*4))
                val yy = 162-(5+j*3)*parabola(age)
                dot(xx,yy,'w'); dot(xx,yy+1,'l')
            }
            val tip = x+side*(1+q*17)
            val length = (5*parabola(q)).roundToInt()
            line(tip,162+2*q,tip-side*length,162+2*q,'l')
            if (length>1) line(tip,162-q,tip-side*length,162-q,'w')
        }
    }
    private fun Stage.breach(x: Double, y: Double, dir: Int = 1) {
        wake(x,y,10,'f')
        sprite(x,y,A.fish,dir,162)
        if (sin(sec*12)>.2) sprite(x-5*dir,y-2,A.finLift,dir,162)
    }
    private fun Stage.stem(x: Double, y: Double, h: Double, bend: Double, crown: String) {
        if (h < .5) return
        line(x,y,x+bend,y-h,'i'); line(x+1,y,x+bend+1,y-h,'g')
        sprite(x+bend,y-h+1+max(0.0,7-h),crown,clip=y.roundToInt())
    }

    // Saci. O apoio é uma fração do ciclo e não uma senoide da posição:
    // mesmo no último pulo ele chega ao chão com peso e dobra o joelho.
    private fun pitch(n: Double) = n-floor(n)
    private fun bounce(n: Double) = parabola(((pitch(n)-.12)/.76).coerceIn(0.0,1.0))
    private fun pace(n: Double) = floor(n)+((pitch(n)-.12)/.76).coerceIn(0.0,1.0)
    private fun Stage.saci(x: Double, y: Double, reach: Double, hat: Boolean = true, squat: Double = 0.0) {
        focus(x,y-11+2*squat); shadow(x,150,(11-(149-y)*.19).roundToInt().coerceAtLeast(3))
        val bend = ((149-y)*.51).coerceIn(0.0,3.0)
        val hip = y-6+2*squat
        arm(x,hip,x+bend+2*squat,y-4,'j'); arm(x+bend+2*squat,y-4,x-1-bend*.5,y-2,'j')
        sprite(x-1-bend*.5,y,A.foot)
        sprite(x,hip+1,A.saci)
        arm(x-2,hip-4,x+7,hip-1-reach*9,'j')
        if (hat) sprite(x-1,hip-10,A.cap)
    }
    private fun Stage.gust(b: Int) {
        val take = if (b==2) phase(.566,.634) else 0.0
        val n = 7*linear(.0,.384)+7*linear(.675,1.0)
        val run = 34*linear(.475,.635)
        val fly = if (b==2) go(.554) else 0.0
        val x = 93+18*(min(7.0,pace(n))-7)+run+22*max(0.0,pace(n)-7)*(1-take)+152*fly
        val squat = arc(.412,.475)+if (b==2) 0.0 else arc(.635,.68)
        val catch = if (b==0) .545 else .567
        val height = if (b==0) 24.0 else 16.0
        val y = 149-6*bounce(n)*(1-take)-height*jump(.475,.635)*(1-take)-take*(34+7*sin((t-.635)*18))
        val hand = hold(.265,.425,.635,.705)
        val reach = if (b==1 || b==2) hand+phase(.635,.705)*(if (b==2) 1.0 else .25) else hand
        val loose = phase(.207,.332)
        val hx = blend(x-1,86+152*(t-.33),loose)
        val hy = blend(y-16,104+7*sin((t-.375)*27),loose)-7*arc(.207,.332)
        val grip = phase(.483,catch)
        val tx = if (b==0) x-1 else x+8
        val ty = if (b==0) y-16+2*squat else y-7-reach*9+2*squat
        saci(x,y,reach,false,squat)
        if (b==3) {
            val u = 128+143*ramp(1-linear(.45,.566))-152*go(.576)
            val v = 92+16*phase(.39,.563)-17*phase(.565,.765)+1.4*sin(sec*5)
            chick(u,v,true,-1)
            sprite(blend(hx,u-5,grip),blend(hy,v+3,grip),A.cap)
        } else sprite(blend(hx,tx,grip),blend(hy,ty,grip),if (b==2 && take>.38) A.brim else A.cap)
        for (i in 0..2) {
            val q = t-i*.026
            sprite(-32+455*q,133-31*phase(.17,.33)+sin(q*28+i)*6, A.gustLeaf)
        }
    }
    private fun Stage.sweep(b: Int) {
        val n = 7*linear(.0,.38)+8*linear(.614,1.0)
        val lift = if (b==1) phase(.47,.64) else 0.0
        val x = 100+19*(pace(n)-7)*(1-lift)+lift*165*go(.546)
        val y = 149-bounce(n)*6*(1-lift)-lift*(30+5*sin(sec*2))-if (b==3) 19*jump(.465,.609) else 0.0
        val squat = arc(.375,.453)
        val reach = hold(.34,.43,.57,.68)
        for (layer in 0..1) {
            if (layer==1) saci(x,y,reach,squat=squat)
            for (i in 0..6) {
                val theta = sec*5.5+i*2.4
                if ((cos(theta)>0) != (layer==1)) continue
                val gather = phase(.306+i*.012,.416+i*.012)
                val start = .469+i*.017
                val q = phase(start,start+.151)
                val wind = if (b==3) 1-2*phase(.48,.545) else 1.0
                val spin = x+sin(theta)*(9+i)*wind
                val h = y-2-i*4+2*cos(theta)
                val u = blend(incoming(263.0+i*6,99.0+i*2,.315+i*.009),spin,gather)
                val v = blend(149.0,h,gather)
                val endX = when (b) {
                    0 -> 115+455*(t-start)
                    1 -> spin
                    2 -> x-1+sin(i*1.9)*4
                    else -> 106-395*(t-start)
                }
                val endY = when (b) {
                    0 -> 101+i*5+5*sin(sec*4+i)
                    1 -> h
                    2 -> y-20-i*1.6
                    else -> 149-abs(sin(theta))*4
                }
                sprite(blend(u,endX,q),blend(v,endY,q),if (i%2==0) A.dryLeaf else A.leaf)
            }
        }
    }
    private fun Stage.longShadow(b: Int) {
        val n = 7*linear(.0,.35)+8*linear(.604,.963)
        val x = 96+20*(pace(n)-7)
        val y = 149-6*bounce(n)-13*jump(.454,.586)
        val stretch = phase(.302,.424)
        val rise = phase(.379,.47)
        val end = x+33*stretch*(1-phase(.429,.509))
        line(x,149,end,149,'i'); line(x,148,end,148,'n')
        val jumpCount = 7*linear(.54,.917)
        val echo = 8*linear(.646,1.0)
        val u = x+33*stretch+when (b) {
            0 -> 22*pace(jumpCount)-20*max(0.0,pace(n)-7)
            1 -> 149*go(.536)-20*max(0.0,pace(n)-7)
            2 -> 37*linear(.535,.689)-20*max(0.0,pace(n)-7)
            else -> 20*(pace(echo)-max(0.0,pace(n)-7))
        }
        val h = when (b) {
            0 -> 149-10*bounce(jumpCount)
            1 -> 149-46*phase(.527,.747)+phase(.54,.65)*4*sin(sec*5)
            2 -> 149+25*linear(.535,.689)-26*jump(.535,.689)
            else -> 149-6*bounce(echo)-13*jump(.498,.63)
        }
        val fold = if (b==3) 0.0 else hold(.469,.501,.51,.532)
        val shape = if (t<.502 || b==3) A.twin else when (b) {
            0 -> A.rabbitShade; 1 -> if (sin(sec*12)>0) A.birdShade else A.swallow; else -> A.fishShade
        }
        val size = if (shape==A.twin) 15 else if (b==0) 11 else 8
        val floor = if (t<.536) 149 else 162
        sprite(u,h+15*(1-rise)+(size-3)*fold,shape,clip=floor)
        if (b==2) impact(162,(t-.675)/.129)
        saci(x,y,arc(.352,.55),squat=arc(.389,.454))
    }

    // Iara: mão, extremidade do objeto e linha de corte usam a mesma pose.
    private fun Stage.iara(x: Double, y: Double, hx: Double, hy: Double) {
        focus(x,y-10)
        val tail = 2.2*sin(sec*5)
        wake(x-2,y,21)
        sprite(x-11,y+3+tail,A.fin,clip=162)
        sprite(x,y,A.iara,clip=162)
        if (y-6<=161 && hy<=163) arm(x+2,y-6,hx,min(161.0,hy))
        if (y in 156.0..164.0) {
            line(x-10,162,x-5,162,'l'); line(x+2,162,x+6,162,'w')
        }
    }
    private fun Stage.surface() = 187-28*phase(.024,.223)+31*phase(.779,.965)+wave()
    private fun Stage.lostComb(b: Int) {
        val x = incoming(38.0,100.0,.395)+54*go(.657)
        val y = surface()+if (b==3) 29*phase(.574,.751) else 0.0
        val lean = hold(.382,.5,.671,.735)
        val stroke = if (b==1) 3.5*arc(.503,.691)*sin((t-.503)*83) else 0.0
        val hx = x+7+4*lean+stroke
        val hy = y-6-3*lean
        val fish = 117-5*phase(.38,.51)+when (b) {
            0 -> 47*go(.521)
            1 -> (x-100)
            2 -> 153*go(.549)
            else -> 78*go(.555)
        }
        val fy = 180-20*phase(.345,.494)+wave()+when (b) {
            0 -> 19*phase(.61,.78)-7*jump(.484,.59)
            1 -> 24*phase(.71,.851)
            2 -> -5*jump(.572,.739)-3*jump(.739,.887)
            else -> 22*linear(.556,.805)-33*jump(.556,.805)
        }
        val dive = linear(.229,.386)
        val come = phase(.377,.418)
        val u = blend(blend(x+2,117.0,dive),fish,come)
        val v = blend(blend(y-15,172.0,dive)-10*parabola(dive),fy-7,come)
        val q = linear(.514,.667)
        val take = phase(.465,.525)
        val cx = when (b) { 0 -> blend(u,x+2,q); 2 -> u; else -> blend(u,hx,take) }
        val cy = when (b) {
            0 -> blend(v,y-15,q)-19*parabola(q)
            1 -> blend(v,fy-5+1.4*cos(sec*12),take)
            2 -> v
            else -> blend(v,hy+3,take)
        }
        ripple(54,162,(t-.087)/.15); ripple(115,162,(t-.361)/.119)
        breach(fish,fy)
        iara(x,y,hx,if (b==1) blend(hy,cy-3,take*(1-phase(.684,.738))) else hy)
        sprite(cx,cy,A.comb,clip=162)
        if (b==3) impact(142,(t-.768)/.141)
    }
    private fun Stage.ferry(b: Int) {
        val tow = if (b==1) 165*go(.489) else 0.0
        val x = incoming(42.0,105.0,.419)+tow+when (b) { 1 -> 0.0; 2 -> 166*go(.654); else -> 34*go(.691) }
        val y = 186-27*phase(.109,.344)+wave()+if (b==1 || b==2) 0.0 else 28*phase(.711,.928)
        val u = incoming(263.0,123.0,.425)+tow+when (b) {
            0 -> 18*go(.568); 2 -> 66*go(.55); 3 -> 22*go(.712); else -> 0.0
        }
        val push = hold(.326,.426,.465,.552)
        val spring = when (b) { 0 -> 10*jump(.462,.592); 3 -> 29*hold(.46,.609,.666,.791); else -> 0.0 }
        val sink = if (b==1) 0.0 else 16*phase(.745,.905)
        val v = 162+wave()+2*push-spring+sink
        val reach = hold(.314,.411,.491,.593)
        if (b==3 && spring>0) {
            for (i in -3..3) {
                line(u+i*2,162,u+i*1.3+sin(sec*7+i),v,if (i%2==0) 'l' else 'b')
                if (i%2!=0) dot(u+i,v+spring*pitch(sec*1.61+i*.34),'w')
            }
            ripple(123,162,(t-.46)/.332)
        }
        wake(u,v,17,'g')
        val press = if (b==1) phase(.3,.419) else reach
        iara(x,y,x+7+3*press,blend(y-5,min(v-2,y+2),press))
        sprite(u,v,A.pad,clip=162)
        when (b) {
            1 -> chick(u,v-6,false)
            2 -> {
                val q = linear(.501,.634)
                chick(blend(u,x+2,q),blend(v-6,y-18,q)-14*parabola(q),t in .501.. .634,if (t in .501.. .632) -1 else 1)
            }
            else -> {
                val a = if (b==3) .614 else .504
                val q = linear(a,1.0)
                val fly = phase(a,a+.156)
                chick(u+138*q,blend(v-6,107+sin(sec*4)*4,fly)-9*jump(a,a+.156),t>a)
            }
        }
    }
    private fun Stage.garland(b: Int) {
        val x = incoming(37.0,92.0,.39)+if (b==1) 214*go(.632) else 178*go(.709)
        val y = if (b==1) 187-28*phase(.024,.223)+wave() else surface()
        val pull = phase(.203,.439)
        val q = phase(.469,.683)
        val hx = x+9
        val hy = y-2-12*pull+if (b==0 || b==1) 7*q else 0.0
        val fish = 155-23*phase(.378,.544)+when (b) {
            2 -> -23*phase(.45,.54)+57*linear(.54,.806); 3 -> 90*go(.563); else -> 0.0
        }
        val fy = when (b) {
            2 -> 179-49*jump(.54,.806)
            3 -> 181-21*hold(.427,.559,.657,.842)+wave()
            else -> 181.0
        }
        val start = if (b==3) phase(.547,.657) else 0.0
        val a = blend(hx,fish-34,start)
        val h = blend(hy,fy-6,start)
        val end = when (b) {
            0 -> x-8; 1 -> x-44; 2 -> x+75; else -> fish-5
        }
        val k = if (b==3) phase(.45,.553) else q
        val u = blend(127.0,end,k)
        val v = blend(163.0,when (b) { 0 -> y-15; 1 -> y+1; 2 -> 162.0; else -> fy-4 },k)
        val bow = blend(-5*pull,when (b) { 0 -> -11.0; 1 -> 2.0; 2 -> -34.0; else -> -1.0 },q)
        if (b==2 || b==3) breach(fish,fy,if (b==2 || t>=.558) 1 else -1)
        if (b==2) { impact(115,(t-.566)/.105); impact(161,(t-.781)/.147) }
        if (b==3) ripple(131,162,(t-.513)/.112)
        iara(x,y,hx,hy)
        var lastX = a
        var lastY = h
        for (i in 0..6) {
            val r = i/6.0
            val grow = phase(.214+i*.033,.321+i*.033)
            val xx = blend(a,u,r)
            val yy = blend(168.0,blend(h,v,r)+bow*parabola(r)+sin(sec*3-i)*r,grow)
            if (i>0 && lastY<=162 && yy<=165) {
                line(lastX,lastY,xx,min(162.0,yy),'m'); line(lastX,lastY-1,xx,min(162.0,yy)-1,'g')
            }
            if (grow>0) sprite(xx,yy+2,if (grow<.83 || (b==3 && t>.549+i*.025)) A.bud else A.blossom,clip=162)
            lastX = xx; lastY = yy
        }
    }

    // O olho, a ponta e a mão sobem com a agulha. Ela inclina o bico contra
    // a tração, em vez de pairar parada enquanto a linha trabalha sozinha.
    private fun Stage.alva(x: Double, y: Double, hx: Double, hy: Double, tilt: Double) {
        focus(x,y-11)
        for (i in -1..1) line(x-15,y-4-tilt+i,x+18,y-4+tilt+i,if (i==0) 'w' else 'i')
        sprite(x-14,y-2-tilt,".iiiii/iwllwwi/iwi.ili/.iiiii")
        line(x+17,y-4+tilt,x+20,y-4+tilt,'w')
        sprite(x,y,A.tailor); arm(x-2,y-10,hx,hy)
    }
    private fun Stage.spool(b: Int) {
        val x = incoming(-32.0,91.0,.413)+50*(t-.413)+185*go(.652)
        val fall = linear(.221,.418)
        val tension = hold(.357,.434,.459,.543)
        val pull = hold(.446,.554,.641,.731)
        val dip = if (b==1) hold(.464,.627,.711,.862) else 0.0
        val y = 114+wave()+2*sin(sec*1.8)+8*tension+50*dip-6*pull*(1-dip)
        val hx = x+7; val hy = y-8-6*pull+3*tension
        val q = phase(.486,.711)
        val bx = hx+21*fall
        val by = blend(hy+2,161+wave(),fall*fall)
        val wind = linear(.488,.749)
        val u = when (b) {
            0 -> blend(bx,hx,q)
            1 -> blend(bx,hx,phase(.592,.736))
            2 -> blend(bx,x-33,phase(.589,.788))
            else -> blend(bx,hx,wind)+22*sin(2*PI*wind)
        }
        val v = when (b) {
            0 -> blend(by,hy+3,q)
            1 -> blend(by,hy+3,phase(.592,.736))
            2 -> by-5*phase(.535,.592)
            else -> blend(by,hy+3,wind)-44*parabola(wind)
        }
        if (b==2) {
            val boat = u+5+136*ramp(1-linear(.45,.579))
            wake(boat,162.0,16); sprite(boat,162+wave(),A.boat,-1)
        }
        if (b==0) {
            val fishX = u+27*linear(.624,.757)
            val fishY = blend(178.0,v+6,phase(.451,.522)) + 91*linear(.624,.766).pow(2)
            breach(fishX,fishY)
            impact(150,(t-.725)/.121)
        }
        ripple(119,162,(t-.418)/.146)
        if (b==1) { wake(x,y,27); ripple(110,162,(t-.616)/.137) }
        val slack = (1-tension)*(1-pull)*min(5.0,abs(hy-v)*.11)
        cord(hx,hy,u,v-3,slack,'r')
        alva(x,y,hx,hy,2*tension-2*pull+2*dip)
        sprite(u,v,if ((v-hy)>10 && sin(sec*12)>0) A.bobbinSide else A.bobbin,clip=162)
    }
    private fun Stage.hem(b: Int) {
        val x = incoming(-34.0,88.0,.345)+45*(t-.345)+190*go(.667)
        val y = 121+2*sin(sec*1.9)+5*arc(.279,.48)-6*arc(.574,.811)
        val q = phase(.461,.697)
        val sew = hold(.265,.408,.636,.721)*sin(sec*11)
        val hx = x+7; val hy = y-9-3*sew
        val thread = phase(.266,.361)-if (b==0) phase(.681,.755) else 0.0
        val join = if (b==0) phase(.523,.68) else 0.0
        val center = x+30+123*go(.693)
        val mid = y-10-23*phase(.675,.884)+3*sin(sec*3.2)
        val angle = .66*cos((t-.688)*18)*q
        val drop = 24*cos(angle)
        var lastX = hx; var lastY = hy
        for (i in 0..1) {
            val side = 2*i-1
            val start = incoming(274.0+22*i,118.0+side*13,.389+i*.035)+45*(t-.345)
            val h = 117+5*sin(sec*2+i)+side*3
            val end = when (b) {
                0 -> center+side*(9-5*join)
                1 -> x+side*12
                2 -> x+24*sin(angle)+side*5
                else -> x-29-i*21
            }
            val finish = when (b) {
                0 -> mid
                1 -> y-3-abs(sin(sec*5+i*.3))*8
                2 -> y+drop
                else -> y+7+i*6+3*sin(sec*3-i)
            }
            val u = blend(start,end,q)
            val v = blend(h,finish,q)-if (b==1 || b==3) 12*side*arc(.46,.694) else 0.0
            val link = if (b==3 && i==1) q else 0.0
            val sx = blend(hx,lastX,link); val sy = blend(hy,lastY,link)
            if (thread>0) cord(sx,sy,blend(sx,u,thread),blend(sy,v-5,thread),thread*(4-3*q),'f')
            if (join in .001.. .999) {
                // A primeira carreira sai da ponta de cada crescente até encontrar a outra.
                val stitch = phase(.523,.563)
                line(u,v-10,blend(u,center,stitch),blend(v-10,mid-10,stitch),'f')
            }
            if (join<1) sprite(u,v,A.moon,-side)
            if (b==1 && q>.77) line(x+side*8,y-4,u,v-2,'y')
            lastX = u; lastY = v-5
        }
        if (join>.16) sprite(center,mid,A.stitch,clip=(mid-12+join*13).roundToInt())
        alva(x,y,hx,hy,1.6*sew-2*q)
    }
    private fun Stage.fold(b: Int) {
        val x = incoming(-40.0,91.0,.413)+58*(t-.38)+176*go(.68)
        val y = 120+wave()+4*arc(.374,.517)-5*arc(.534,.792)
        val seam = hold(.302,.417,.519,.591)
        val fold = phase(.398,.548)
        val hx = x+7; val hy = y-9+seam*2*sin(sec*12)
        val u = blend(incoming(262.0,115.0,.404),x+15,phase(.385,.444))
        val v = blend(118+3*sin(sec*3),y-1,phase(.331,.401))-4*fold
        alva(x,y,hx,hy,seam*2*sin(sec*8))
        if (t<.552) {
            sprite(u,v+6*fold,A.cloud,clip=v.roundToInt())
            if (fold>0) sprite(u,v,A.pleat,clip=(v-7+fold*8).roundToInt())
            if (seam>0) cord(hx,hy,blend(hx,u+3,seam),blend(hy,v-4,seam),2.0,'f')
        } else when (b) {
            0 -> sprite(116+345*(t-.552),v-19*jump(.552,.975)+7*phase(.705,.905),A.plane)
            1 -> {
                val q = linear(.552,.749)
                val bx = 116+105*(t-.552)+111*go(.712)
                val by = blend(v,162+wave(),q*q)-4*parabola(q)+2*jump(.749,.79)
                wake(bx,by,14); sprite(bx,by,A.boat); ripple(137,162,(t-.749)/.125)
            }
            2 -> {
                val q = phase(.552,.767)
                val kx = u-(55+5*sin(sec*2.6))*q
                val ky = v-(19+5*sin(sec*3.6))*q-9*jump(.552,.765)
                cord(hx,hy,kx,ky,4*q,'k')
                if (q>0) sprite(kx+3*q,ky+5*q,A.bow)
                sprite(kx,ky,A.kite)
            }
            else -> butterfly(116-332*(t-.552),v-16*phase(.55,.788)+5*sin(sec*5)*phase(.55,.628))
        }
    }

    // Breu. A cauda sai sempre da anca. O último pixel é também a isca,
    // o ponto de pega do novelo e o ninho de onde nasce o rato.
    private fun Stage.cat(x: Double, y: Double, tx: Double, ty: Double, dir: Int = 1,
                          paw: Double = 0.0, wet: Boolean = false, crouch: Double = 0.0) {
        focus(x,y-8)
        if (wet) wake(x,y,16)
        if (y<155) {
            val w = if (y<143) 9 else 16
            shadow(x,150,(w*(1-((y-149)/6).coerceIn(.0,1.0))).roundToInt())
        }
        val clip = if (wet) 162 else 233
        val body = y-3+2*crouch
        val floating = ((149-y)/6).coerceIn(0.0,1.0)
        for (i in 0..3) {
            val side = if (i%2==0) -1 else 1
            val near = i>1
            val s = stride(x+if ((side==1)==near) 7.0 else 0.0)
            val a = x+dir*(side*4.5+if (near) 0 else -2)
            val press = if (i==3) paw else 0.0
            val u = blend(a+blend(plant(s),dir*side*3.0,floating),x+dir*10,press)
            val v = blend(y-lift(s)*(1-floating)-floating,y-2,press)
            if (v<=clip && body<=clip) {
                line(a,body-2,u,v,if (near) 'n' else 'i')
                line(u,v,u+dir*2,v,'i'); if (near) dot(u+dir,v-1,'c')
            }
        }
        val base = x-6*dir
        val sag = -4-abs(tx-base)*.21
        cord(base,body-3,tx,ty,sag,'l',clip); cord(base,body-2,tx,ty+1,sag,'i',clip)
        cord(base,body-1,tx,ty+2,sag,'n',clip)
        sprite(x,body,A.cat,dir,clip)
    }
    private fun Stage.yarn(b: Int) {
        val x = pass(103.0,.43,.599)
        val paw = hold(.35,.439,.476,.561)
        val y = 149-11*jump(.302,.431)-when (b) { 0 -> 7*jump(.484,.557); 3 -> 22*jump(.493,.638); else -> 0.0 }
        val hook = if (b==1) hold(.453,.554,.565,.698) else 0.0
        val tx = x-15+sin(sec*4)*2+28*hook
        val ty = y-11+2*cos(sec*4)+7*hook
        val hit = incoming(261.0,116.0,.436)
        val grip = phase(.455,.529)
        val bx = when (b) {
            0 -> hit+164*linear(.462,.919)
            1 -> blend(hit,tx,phase(.51,.554))
            2 -> blend(hit,x+10,grip)
            else -> hit-155*go(.497,.889)
        }
        val by = when (b) {
            0 -> 149-27*jump(.462,.653)-13*jump(.653,.794)-5*jump(.794,.886)
            1 -> blend(149.0,ty+4,phase(.51,.554))
            2 -> blend(149.0,y-3,grip)
            else -> 149-4*jump(.46,.551)
        }
        val unroll = if (b==3) phase(.493,.604) else 0.0
        val thread = blend(bx+16,x+22,unroll)
        val end = blend(by-1,149.0,unroll)
        if (unroll>0) {
            val a = max(bx,x-41)
            val w = (thread-a).roundToInt()
            rect(a,148,w,3,'a'); line(a,148,thread,148,'r')
            for (i in 2 until w step 4) dot(thread-i,149,'y')
        }
        val rollUp = if (b==3) phase(.597,.752) else 0.0
        cord(blend(bx,max(bx,x-41),rollUp),by-2,thread,end,2.0,'r')
        shadow(bx,150,if (by>145) 9 else 4)
        cat(x,y,tx,ty,paw=paw,crouch=arc(.244,.302)+arc(.431,.484))
        sprite(bx,by,if (sin(bx*.28)>0) A.ball else A.roll)
    }
    private fun Stage.mouse(b: Int) {
        val x = pass(103.0,.345,.619)
        val y = 149-13*jump(.448,.575)
        val tx = x-16; val ty = y-9+2*sin(sec*4)
        val run = linear(.318,.518)
        val q = phase(.522,.683)
        val u = tx+36*run+when (b) { 0 -> 11*q; 1 -> -46*q; 2 -> -20*q; else -> -36*q }
        val v = blend(ty,149.0,run)-9*parabola(run)-when (b) {
            2 -> 12*q+13*jump(.534,.681)
            3 -> (149-ty)*q+7*jump(.522,.683)
            else -> 0.0
        }
        val fish = if (b==3) hold(.461,.545,.545,.683) else 0.0
        cat(x,y,blend(tx,u,fish),blend(ty,v-3,fish))
        val size = phase(.223,.322)-if (b==3) phase(.682,.757) else 0.0
        if (size>0) {
            val dir = if ((b==1 || b==2 || b==3) && t in .525.. .651) -1 else 1
            val hop = if (b<2) 2*bounce((u-123)/9)*phase(.52,.569) else 0.0
            if (size>.8) cord(u-3*dir,v-1-hop,u-8*dir,v-2-hop,-2.0,'l')
            sprite(u,v+6*(1-size)-hop,A.mouse,dir,v.roundToInt())
        }
    }
    private fun Stage.fishing(b: Int) {
        val x = incoming(267.0,132.0,.378)-when (b) {
            0 -> 47*go(.505,.814); 3 -> 165*go(.468); else -> 165*go(.628)
        }
        val y = 149+when (b) { 0 -> 44*linear(.522,.81)-18*jump(.522,.753); 3 -> -32*jump(.484,.691); else -> 0.0 }
        val lunge = phase(.224,.419)-when (b) {
            0 -> 0.0; 1 -> phase(.484,.598); 2 -> phase(.485,.688); else -> phase(.482,.607)
        }
        val tx = x+15-33*lunge
        val ty = y-10+19*lunge-if (b==1) 17*jump(.478,.604) else 0.0
        val fx = blend(75.0,109.0,phase(.197,.437))
        val u = when (b) {
            0 -> fx+(x-132)-19*phase(.575,.729)
            1 -> blend(blend(fx,tx-5,phase(.451,.477)),130+350*(t-.55),phase(.534,.552))
            2 -> blend(fx,tx+6,phase(.478,.625))
            else -> fx+160*go(.506)
        }
        val v = 180-18*phase(.193,.427)+when (b) {
            0 -> 25*phase(.526,.698)
            1 -> blend((ty-158)*phase(.451,.477),-26+43*linear(.551,.76)-23*jump(.551,.76),phase(.534,.552))
            2 -> -22*bounce(3*linear(.473,.933))
            else -> -13*jump(.496,.655)+wave()*phase(.5,.65)
        }
        val wet = b==0 && t>.52
        if (b==0) impact(106,(t-.696)/.181)
        if (b==1) impact(193,(t-.731)/.152)
        ripple(94,162,(t-.328)/.15)
        val bite = if (b==0) phase(.45,.494) else 0.0
        val lip = u+5-10*phase(.487,.536)
        cat(x,y,blend(tx,lip,bite),blend(ty,v-4,bite),-1,wet=wet)
        breach(u,v,if ((b==0 || b==2) && t>.51) -1 else 1)
    }

    // Uma espinha só, inclusive para os passageiros. Em s=0 fica a cabeça,
    // em s=1 a ponta fria. A crista quente e o seu reflexo percorrem o corpo.
    private fun boneX(x: Double, s: Double, loop: Double) =
        x+blend(-46*s, -14*(1-cos(2*PI*s))+4*s,loop)
    private fun Stage.boneY(y: Double, s: Double, loop: Double, arch: Double, tail: Double) =
        y+blend(-3.1*(1+sin(10*s-sec*4.2))*sin(PI*s)-arch*sin(PI*s),
            10*sin(2*PI*s)-5*s,loop)+tail*s*s*s

    private fun Stage.serpent(x: Double, y: Double, loop: Double = 0.0, arch: Double = 0.0,
                              cold: Double = 0.0, tail: Double = 0.0, ember: Boolean = true,
                              relight: Double = 0.0, water: Boolean = false) {
        focus(x,y-5)
        for (j in 36 downTo 1) {
            val s = j/36.0
            val xx = boneX(x,s,loop)
            val yy = boneY(y,s,loop,arch,tail)
            val dark = s>1-cold && s<=1-relight
            val heat = .5+.5*sin(sec*7-15*s)
            if (j%4==0 && yy<172) {
                if (water || yy>151) {
                    wake(xx,yy,9,if (dark) 'b' else if (heat>.5) 'y' else 'o')
                } else {
                    shadow(xx,150,6)
                    if (!dark && yy>141) {
                        line(xx-2,150,xx+1,150,if (heat>.42) 'o' else 'a')
                        dot(xx,151,'r')
                    }
                }
            }
        }
        for (j in 36 downTo 1) {
            val s = j/36.0
            val xx = boneX(x,s,loop)
            val yy = boneY(y,s,loop,arch,tail)
            val dark = s>1-cold && s<=1-relight
            val heat = .5+.5*sin(sec*7-15*s)
            if (j%6==3 && !dark && j>=6) sprite(xx,yy-2-heat*2,A.hot,clip=162)
            sprite(xx,yy,when { dark -> A.scaleCool; heat>.72 -> A.coalGlow; else -> A.scale },clip=162)
            if (j==36 && ember) sprite(xx,yy-3,if (dark) A.coal else A.flame,clip=162)
        }
        sprite(x-3,y-7+sin(sec*9),A.crest,clip=162)
        sprite(x,y,A.snake,clip=162)
        if (sin(sec*5)>.45 && y<=162) {
            line(x+5,y-3,x+8,y-3,'o'); dot(x+9,y-4,'r'); dot(x+9,y-2,'r')
        }
    }
    private fun Stage.embers(b: Int) {
        val drag = if (b==3) phase(.467,.718) else 0.0
        val x = pass(134.0,.375,.673)+17*go(.673)-26*drag
        val dip = 19*hold(.223,.347,.362,.452)+34*drag
        val loop = if (b==0) hold(.46,.611,.654,.799) else 0.0
        val y = 149-9*loop+if (b==3) 39*phase(.59,.847) else 0.0
        val cold = .69*phase(.318,.451)*(1-when (b) {
            0 -> phase(.717,.771); 1 -> phase(.496,.747); 2 -> phase(.586,.749); else -> 0.0
        })
        val relight = if (b==0) phase(.607,.749) else 0.0
        val drip = .531
        impact(75,(t-.301)/.137)
        if (b==2) {
            val u = 88+92*go(.613,.922)
            val v = 179-18*hold(.473,.594,.686,.874)
            breach(u,v); ripple(88,162,(t-.559)/.147)
            val fall = linear(drip,.598)
            if (t>=drip) sprite(u,blend(146.0,v-6,fall*fall),A.coal,clip=162)
        }
        serpent(x,y,loop,3.0,cold,dip,b!=2 || t<drip,relight)
        if (b==3) { ripple(82,162,(t-.551)/.142); impact(110,(t-.69)/.18) }
    }
    private fun Stage.hatch(b: Int) {
        val x = pass(131.0,.363,.663)+17*go(.663)
        val curl = hold(.306,.467,.576,.713)
        val y = 149-9*curl
        val ex = incoming(260.0,119.0,.373)
        val q = linear(.551,.689)
        val u = if (b==2) ex+155*go(.555) else ex-27*go(.56,.738)
        val v = 149-7*curl+if (b==2) 13*q-4*parabola(q)+wave()*q else 23*linear(.556,.758).pow(2)
        serpent(x,y,curl)
        if (b==2) { wake(u,v,10); ripple(148,162,(t-.696)/.176) }
        val crack = phase(.449,.513)
        if (crack>0) {
            val rise = phase(.467,.554)
            val s = .5+.24*sin(sec*4)
            val bx = when (b) {
                0 -> ex+151*go(.548)
                1 -> blend(ex,x,q)
                2 -> u
                else -> blend(ex,boneX(x,s,curl),q)
            }
            val by = when (b) {
                0 -> 151-7*curl-10*rise-34*phase(.541,.718)+3*sin(sec*5)*q
                1 -> blend(151-7*curl-10*rise,y-11,q)-13*parabola(q)
                2 -> v+1-5*rise
                else -> blend(151-7*curl-10*rise,boneY(y,s,curl,0.0,0.0)-7,q)-11*parabola(q)-9*bounce(5*linear(.689,.979))
            }
            chick(bx,by,(b==0 && rise>.64) || (b!=2 && q>0 && q<1),clip=if (rise<.91) (v-3).roundToInt() else 162)
        }
        sprite(u,v,when { crack<.11 -> A.egg; crack<.86 -> A.crack; else -> A.shell },clip=162)
    }
    private fun Stage.bridge(b: Int) {
        val coast = incoming(-26.0,150.0,.419)+24*(t-.419)
        val x = coast+146*go(if (b==3) .672 else .743)
        val y = 162+wave()+if (b==1) 25*hold(.465,.568,.734,.877) else 0.0
        val arch = when (b) { 0 -> 25*hold(.451,.568,.758,.899); 2 -> 14*jump(.479,.644); else -> 0.0 }
        val nose = coast-53-55*ramp(1-linear(.0,.414))
        val rider = linear(.47,.702)
        val u = when (b) {
            3 -> blend(nose,x,rider)
            2 -> nose+177*linear(.477,.993)
            else -> nose+187*go(.492,.991)
        }
        val v = when (b) {
            2 -> 162+wave()-39*jump(.477,.744)
            3 -> blend(y,boneY(y,1-rider,0.0,0.0,0.0)-7-4*rider,phase(.47,.519))
            else -> 162+wave()
        }
        val buoy = 2*arc(.411,.468)
        wake(u,v,15)
        if (b==0) sprite(u,v+buoy,A.boat)
        serpent(x,y,arch=arch,water=true)
        if (b!=0) sprite(u,v+buoy,A.boat)
        ripple(104,162,(t-.415)/.12)
        if (b==1) ripple(132,162,(t-.5)/.17)
        if (b==2) impact(196,(t-.744)/.14)
    }

    // Os pés são virados, não a marcha. O olhar muda independentemente dos
    // calcanhares; mão e carga atravessam o tronco juntas quando ele se vira.
    private fun Stage.curupira(x: Double, y: Double, look: Int, hx: Double, hy: Double,
                               ride: Double = 0.0, kick: Double = 0.0, run: Double = x, squat: Double = 0.0) {
        focus(x,y-12)
        if (ride<.9) shadow(x,150,11)
        val hip = y-6+2*squat
        for (i in 0..1) {
            val s = stride(run+i*7)
            val step = if (i==0) kick else 0.0
            val u = x+blend(plant(s),i*5-2.0,ride)*(1-step)+step*6
            val v = y-lift(s)*(1-ride)-step*3
            arm(x+i*2-1,hip,u,v-1,'j'); sprite(u-1,v,if (step>.3) A.heel else A.backFoot)
        }
        val bob = abs(sin(run*PI/7))*(1-ride)
        sprite(x,hip+1-bob,A.ranger,look)
        arm(x-look,hip-4,hx,hy,'j')
    }
    private fun Stage.tracks(b: Int) {
        val back = if (b==2) 53*hold(.477,.665,.696,.884) else 0.0
        val x = pass(133.0,.401,.688)-back
        val turn = hold(.357,.419,.669,.753)
        val look = if (turn>.5) -1 else 1
        val hx = x+7-14*turn
        val stoop = if (b==2) hold(.46,.494,.661,.728) else 0.0
        val hy = 141+5*stoop-4*arc(.352,.456)-if (b==2) 3*phase(.661,.755) else 0.0
        curupira(x,149.0,look,hx,hy,squat=stoop)
        for (i in 0..3) {
            val ox = 72.5+14*i
            // Na ida o pé em apoio cobre esta pegada. A planta espera o pé passar.
            val seed = .236+i*.0283
            val grow = phase(seed,seed+.114)
            val lean = 1.8*sin(sec*3+i)
            val follow = phase(.486+i*.009,.632+i*.009)
            val pickTime = when (i) { 3 -> .533; 2 -> .572; 1 -> .607; else -> .653 }
            val pick = if (b==2) phase(pickTime-.016,pickTime+.023) else 0.0
            val fly = if (b==0) go(.56+i*.026,.891+i*.032) else 0.0
            val bow = if (b==3) arc(.621+i*.012,.802+i*.012) else 0.0
            val shrink = when (b) {
                0 -> phase(.621+i*.021,.819+i*.023)
                3 -> phase(.798+i*.01,.923+i*.01)
                else -> 0.0
            }
            val h = grow*(1-shrink)*(8+if (b==3) 15*phase(.462,.617)-11*bow else 0.0)
            val u = when (b) {
                1 -> blend(ox,x-12*(4-i),follow)+12*go(.818)
                2 -> blend(ox,hx,pick)
                else -> ox
            }
            val v = when (b) {
                1 -> 149-5*bounce((u-ox)/13)*follow
                2 -> blend(149.0,hy,pick)
                else -> 149.0
            }
            val bend = lean*grow+(i-1.5)*3.2*pick+13*bow
            if (h>.4) {
                line(u,v,u+bend,v-h,'m'); line(u+1,v,u+bend+1,v-h,'g')
                sprite(u+bend,v-h+5+7*(1-grow+shrink),A.twig,clip=v.roundToInt())
            }
            val bloom = phase(.408+i*.021,.497+i*.021)
            if (bloom>0 && (b==0 || h>.4)) {
                val px = u+bend+193*fly
                val py = v-h+5*(1-bloom)+(if (b==0) -8*shrink else 7*shrink)-fly*(51-i*6)+5*fly*sin(sec*5+i)
                sprite(px,py,if (bloom<.55) A.bud else A.yellow,clip=v.roundToInt())
            }
        }
    }
    private fun Stage.acorn(b: Int) {
        val climb = if (b==3) linear(.488,.638) else 0.0
        val x = pass(105.0,.412,.605)+10*climb
        val y = 149-10*climb-16*parabola(climb)
        val bend = hold(.345,.44,.471,.558)
        val kick = if (b==0 || b==2) arc(.455,.548) else 0.0
        val hx = x+6+4*bend
        val hy = y-8+4*bend
        val q = if (b==1) phase(.461,.578) else 0.0
        val ox = incoming(267.0,115.0,.408)
        val u = when (b) {
            1 -> blend(ox,hx,q)
            3 -> blend(ox,x,phase(.566,.643))
            else -> ox+153*linear(.492,1.0)
        }
        val drop = linear(.492,.639)
        val v = when (b) {
            0 -> 149-31*jump(.492,.704)-14*jump(.704,.845)-6*jump(.845,.93)
            1 -> blend(149.0,hy+1,q)
            2 -> 149+13*drop-9*parabola(drop)+wave()*drop+2*arc(.639,.695)
            else -> 149.0
        }
        if (b==2) { ripple(159,162,(t-.639)/.164); wake(u,v,10,'y') }
        if (b!=2 || t<.613) shadow(u,150,7)
        if (b==1) stem(u,v-8,11*phase(.585,.758),2.0,A.twig)
        val spin = if (b==1 && t>.41 || b==2 && drop>=1) 0 else floor(u/4).toInt().mod(4)
        sprite(u,v,when (spin) { 0 -> A.nut; 2 -> A.nutDown; else -> A.nutSide },if (spin==3) -1 else 1)
        curupira(x,y,1,hx,hy,ride=if (b==3) arc(.488,.638) else 0.0,kick=kick,run=x+(u-115)*climb,squat=bend)
    }
    private fun Stage.walkingTree(b: Int) {
        val x = pass(98.0,.381,.65)
        val grow = phase(.432,.641)
        val carried = hold(.359,.39,.455,.543)
        val ride = if (b==1) linear(.496,.652) else 0.0
        val bow = if (b==3) arc(.62,.794) else 0.0
        val u = incoming(261.0,109.0,.387)+when (b) {
            0 -> (x-24-109)*phase(.498,.68)
            1 -> max(0.0,x-98)
            2 -> 157*go(.536)
            else -> 161*go(.679)
        }
        val slip = if (b==2) linear(.518,.636) else 0.0
        val v = 149-8*jump(.389,.526)+13*slip+wave()*slip-when (b) {
            0 -> 15*jump(.503,.683); 1 -> -3*arc(.65,.709); else -> 0.0
        }
        val h = 7+20*grow-11*bow
        val top = u+if (b==2) 9*grow else 1.6*sin(sec*3)*grow+8*bow
        val seat = v-h+12*grow
        val y = blend(149.0,seat,ride)-18*parabola(ride)
        val hx = blend(x+6,u-2,carried)
        val hy = blend(y-8,v-4,carried)
        if (slip>0) wake(u,v,15,'g') else shadow(u,150,14)
        for (i in -1..1) {
            val s = stride(u+7*i)
            val foot = u+i*5+plant(s)*(1-slip)
            val fy = v-lift(s)*(1-slip)
            line(u,v-6,foot,fy,'k'); line(foot,fy,foot+2,fy,'j')
        }
        if (b==1) {
            line(u,seat-2,u-16*grow,seat,'k'); line(u,seat-1,u-16*grow,seat+1,'j')
        }
        for (i in -1..1) {
            val branch = top+i*9*grow
            val end = v-h+abs(i)*5*grow
            line(u,v-h*.55,branch,end,'k'); line(u+1,v-h*.55,branch+1,end,'j')
            sprite(branch,end+2,A.leaves,clip=v.roundToInt())
            if (grow>.11) sprite(branch,end,A.yellow,clip=(end-6+7*grow).roundToInt())
        }
        line(u,v-3,top,v-h,'j'); line(u-1,v-3,top-1,v-h,'k')
        if (b==3 && t>.575) {
            val launch = linear(.684,.994)
            val bx = blend(top,116-148*launch,phase(.679,.719))
            val by = blend(v-h-7,106+3*sin(sec*4),phase(.684,.819))-9*jump(.684,.814)
            chick(bx,by,launch>0,-1,(by-8+9*phase(.575,.647)).roundToInt())
        }
        curupira(x,y,1,hx,hy,ride=if (b==1) phase(.493,.589) else 0.0,squat=arc(.337,.389))
    }

    // Faixas de luz na água, não um halo no céu. A janela, a ponta da
    // antena e o patamar da casa são pontos de montagem da própria concha.
    private fun Stage.antenna(y: Double) = y-12+1.2*sin(sec*3+1)
    private fun Stage.snail(x: Double, y: Double, dim: Double = 0.0, watch: Double = 0.0) {
        focus(x,y-10)
        wake(x,y,19)
        val beam = ((1-dim)*(1-phaseDepth(y))*15).roundToInt()
        for (j in 0..3) {
            val w = beam*(4-j)/6
            val u = x-2+2*sin(sec*3+j*1.4)
            for (i in -w until w) if ((i+j) and 3 != 1) dot(u+i,164+2*j,if (j<2) 'f' else 'y')
        }
        for (i in 0..1) {
            val tip = x+5+i*6+watch*2
            val h = y-11-i+1.2*sin(sec*3+i)
            if (h<162) {
                val wet = ((162-h)/(y-4-h)).coerceIn(0.0,1.0)
                line(blend(tip,x+6,wet),min(162.0,y-4),tip,h,'i')
            }
            sprite(tip,h+1,A.eye,clip=162)
        }
        sprite(x,y,A.snail,clip=162); sprite(x-2,y-10,A.lantern,clip=162)
        if (dim>0) sprite(x-2,y-13,A.dim,clip=min(162,(y-16+dim*3).roundToInt()))
        if (y<164) {
            line(x-10,162,x-6,162,'l'); dot(x+8,162,'w')
        }
    }
    private fun phaseDepth(y: Double) = ((y-163)/14).coerceIn(.0,1.0)
    private fun Stage.butterfly(x: Double, y: Double, lit: Boolean = false, landed: Boolean = false) {
        val open = landed || sin(sec*13)>-.35
        sprite(x,y,if (open) { if (lit) A.lightWings else A.moth } else ".ii/ivvi/ivwi/ivpi/.ii")
        if (lit) rect(x-1,y-4,3,3,'y')
    }
    private fun Stage.light(b: Int) {
        val x = incoming(-26.0,99.0,.421)+59*(t-.421)+137*go(.64)
        val dive = if (b==2) 26*hold(.486,.59,.613,.741) else 0.0
        val y = 162+wave()+dive
        val dark = phase(.393,.441)-when (b) {
            1 -> 0.0; 2 -> phase(.678,.749); else -> phase(.478,.544)
        }
        val q = phase(.469,.644)
        val land = phase(.302,.395)
        val mx = blend(incoming(262.0,96.0,.398),x-2,land)
        val my = blend(104+6*sin(sec*4)+40*phase(.165,.389),y-12,land)
        val u = when (b) {
            0 -> mx-317*go(.48)
            1 -> mx+(23+4*sin(sec*3))*q
            2 -> mx+q*(13*cos(sec*2.6))
            else -> mx+15*q
        }
        val v = when (b) {
            0 -> my-45*q+4*sin(sec*4)*q
            1 -> my-13*q+3*sin(sec*4)*q
            2 -> my-dive-14*jump(.47,.762)-21*phase(.779,.933)
            else -> blend(my,antenna(y)-1,q)-13*jump(.469,.644)
        }
        if (b==2) { ripple(107,162,(t-.505)/.132); ripple(118,162,(t-.671)/.147) }
        snail(x,y,dark,q)
        butterfly(u,v,b==1 && t>.479,t in .391.. .481 || b==3 && t>.644)
    }
    private fun Stage.leak(b: Int) {
        // Cada gota conserva a posição de emissão, mesmo se a nuvem mudar
        // de rumo. O telhado intercepta a queda, sem esticar a chuva até o chão.
        val duration = tales[19].seconds
        fun at(q: Double, a: Double, b: Double) = ((q-a)/(b-a)).coerceIn(.0,1.0)
        fun ease(q: Double, a: Double, b: Double): Double {
            val u = at(q,a,b)
            return u*u*(3-2*u)
        }
        fun house(q: Double) = 106-137*ramp(1-at(q,.0,.39))+46*(q-.39)+147*ramp(at(q,.582,1.0))
        fun cloud(q: Double): Double {
            val before = 104+168*ramp(1-at(q,.0,.391))
            val shift = ease(q,.477,.678)
            val hit = house(q)-2
            return blend(before,hit,ease(q,.287,.379))+when (b) {
                0 -> -320*ramp(at(q,.471,1.0))
                1 -> -321*ramp(at(q,.55,1.0))
                2 -> 4*sin(q*duration*7)*shift
                else -> 27*shift
            }
        }
        fun height(q: Double) = 121+.8*sin(q*duration*3.2)+when (b) {
            2 -> 29*(ease(q,.469,.607)-ease(q,.737,.894))
            3 -> 27*sin(PI*at(q,.466,.609))-8*ease(q,.617,.799)
            else -> 0.0
        }
        val x = house(t)
        val y = 162+wave()
        val q = phase(.477,.678)
        val u = cloud(t)
        val v = height(t)
        val end = when (b) { 0 -> 1.0; 1 -> .55; 2 -> .484; else -> .521 }
        for (i in -2..2) {
            val age = pitch(sec*.96+i*.21)
            val birth = t-age/(.96*duration)
            if (birth<0 || birth>end) continue
            val px = cloud(birth)+3*i+age*2
            val fall = min(1.0,age/.82)
            val h = blend(height(birth),162.0,fall*(.43+.57*fall))
            val roof = abs(px-house(min(t,birth+.041))+2)
            if (roof<6 && h>y-21+roof*.8) continue
            if (age<.82) {
                line(px,h-3,px,h,'l'); dot(px,h,'w')
            } else {
                val ring = (age-.82)*21
                dot(px-ring,162,'l'); dot(px+ring,162,'l')
            }
        }
        snail(x,y,watch=q)
        if (b==1) stem(x-2,y-20,14*phase(.486,.698),2.0,A.bulb)
        if (b==3) {
            val k = phase(.48,.527)
            if (k>0) cord(u,v,u+(x+11+2*q-u)*k,blend(v,antenna(y),k),5*q,'l')
        }
        sprite(u,v,A.cloud)
    }
    private fun Stage.backDoor(b: Int) {
        val x = incoming(-34.0,119.0,.378)+53*(t-.378)+157*go(.702)
        val y = 162+wave()
        val out = phase(.387,.551)-if (b==2) phase(.621,.769) else 0.0
        val door = phase(.269,.349)-if (b==2) phase(.777,.84) else phase(.587,.673)
        val travel = if (b==0 || b==3) phase(.537,.639) else 0.0
        val u = blend(x-3-24*out,102-300*(t-.549),travel)
        val v = y-3+3*out+when (b) {
            0 -> -46*phase(.595,.799)+3*travel*sin(sec*5)
            1 -> 1.3*sin(sec*3)*phase(.55,.632)
            else -> 0.0
        }
        val plank = hold(.302,.385,if (b==2) .773 else .56,if (b==2) .837 else .659)
        snail(x,y)
        if (door>0) {
            val h = (door*8).roundToInt()
            rect(x-7,y-2-h,9,h,'k'); line(x-7,y-2-h,x+1,y-2-h,'h')
            line(x-7,y-2-h,x-7,y-2,'o')
        }
        if (plank>0) {
            line(x-5,y-3,x-5-22*plank,y-3+3*plank,'i')
            line(x-5,y-4,x-5-22*plank,y-4+3*plank,'h')
            for (i in 1..5) if (i*4<22*plank) dot(x-4-4*i,y-4+i*.55,'k')
        }
        if (b==1 && out>0) cord(x-6,y-4,u,v-4,2.0,'f')
        if (out>0) {
            val visible = (out*3).coerceAtMost(1.0)
            if (out>.7) wake(u,147+15*(out-.7)/.3+(v-y),10,'y')
            if (b==0) for (i in -1..1 step 2) {
                val spread = phase(.553,.601)
                val beat = sin(sec*13)
                if (spread>0) sprite(u+i*6*spread,v-3-2*beat*spread,if (beat>.1) A.wing else A.wingLow,-i)
            }
            if (b==3) stem(u,v-6,9*phase(.542,.657),0.0,A.sproutSail)
            sprite(u,v+8*(1-visible),A.cabin,clip=min(162,v.roundToInt()))
        }
    }

    // Bruma. A ponta de cada asa fica atrasada em relação ao ombro. O corpo
    // sobe depois da batida; em planeio as pontas fletidas ainda cedem ao ar.
    private fun Stage.beat() = sec*8.3+.53*sin(sec*2.41)
    private fun Stage.heave() = 1.35*sin(beat()-1.13)+2.1*sin(sec*2.27)
    private fun Stage.wing(x: Double, y: Double, strength: Double, far: Boolean, mist: Double) {
        val a = beat()+if (far) .34 else 0.0
        val hinge = x+if (far) 1.0 else -1.0
        val up = sin(a-.4)
        val span = ((11+4*(1-abs(up)))*(.72+.28*strength)).roundToInt()
        val size = if (far) .8 else 1.0
        for (j in 0..span) {
            val r = j.toDouble()/span
            val flex = sin(a-.62*r)
            val height = blend(2*r-1,10*flex*r+3*sin(PI*r),strength)*size
            val w = (1+parabola(r)*size*(2.7+1.4*abs(flex)*strength)).roundToInt()
            val px = hinge-j
            val py = y-height
            line(px,py-w,px,py+w,'i')
            if (j==span) continue
            for (d in 1-w until w) {
                val ocellus = abs(j-span*.56)+abs(d)*1.1
                val ink = when {
                    r>1-mist && far -> if (d<0) 'w' else 'l'
                    far -> if (d>0) 'p' else 'v'
                    d==1-w && r>.46 -> 'w'
                    ocellus<1.2 -> 'f'
                    ocellus<2.3 -> 'y'
                    d>=w-2 || (j+d)%4==1 && d>0 -> 'p'
                    else -> 'v'
                }
                dot(px,py+d,ink)
            }
        }
    }
    private fun Stage.bruma(x: Double, y: Double, flap: Double, tx: Double, ty: Double,
                            ground: Double = 0.0, tuck: Double = 1.0, squash: Double = 0.0,
                            mist: Double = 0.0, boots: Double = 0.0) {
        focus(x,y-8)
        shadow(x,150,(6+12*((y-118)/31).coerceIn(0.0,1.0)).roundToInt())
        val body = y-3+2*squash
        wing(x+2+5*mist,body-7-3*mist,flap,true,mist)
        for (i in 0..3) {
            val s = stride(x+(if (i==1 || i==2) 7.0 else 0.0))
            val a = x+(if (i%2==0) -4 else 5)+(if (i<2) -2 else 0)
            val u = a+plant(s)*ground-tuck*(2+.55*sin(beat()-.3*i))
            val v = y-lift(s)*ground-1.5*tuck
            line(a-1,body-2,u-1,v,'i'); line(a,body-2,u,v,'s'); line(a+1,body-2,u+1,v,'i')
            line(u-1,v,u+2,v,'i')
            if (boots>0 && i>1) sprite(u,v+2+6*(1-boots),A.puff,clip=(v+2).roundToInt())
        }
        sprite(x,body,A.tapir)
        val nose = body-4
        cord(x+7,nose-1,tx,ty-1,1.4,'i'); cord(x+7,nose+1,tx,ty+1,1.4,'i')
        cord(x+7,nose,tx,ty,1.4,'c'); dot(tx,ty,'i')
        wing(x-1,body-5,flap,false,mist)
    }
    private fun Stage.glide() = incoming(-32.0,94.0,.368)+109*(t-.394)+112*go(.684)
    private fun Stage.pinwheel(b: Int) {
        val brake = arc(.381,.479)
        val blow = arc(.473,.559)
        val pull = if (b==2) phase(.514,.668) else 0.0
        val x = glide()-5*brake+5*blow+23*pull
        val y = 119+heave()*(1-pull)+6*brake-5*blow-19*pull+3*pull*sin(sec*2.5)
        val tx = x+12+2*blow
        val ty = y-7-5*blow
        val settle = phase(.283,.394)
        val stem = blend(254-354*t,tx,settle)
        val h = blend(96+37*t+5*sin(sec*4),ty,settle)
        val spin = sec*.78+46*go(.427)
        val q = linear(.519,.718)
        val rx = when (b) {
            0 -> stem+7+144*linear(.519,.974)
            1 -> blend(stem+7,157.0,q)+57*go(.719,.935)
            else -> stem+7
        }
        val ry = when (b) {
            0 -> h-22*jump(.519,.951)
            1 -> blend(h,159.0,q)-12*parabola(q)+27*phase(.761,.934)
            else -> h
        }
        if (b==1) {
            val fy = 184-22*hold(.606,.718,.761,.934)
            breach(rx+5,fy,if (t<.729) -1 else 1)
            ripple(157,162,(t-.709)/.146)
        }
        bruma(x,y,1-pull,tx,ty)
        val split = if (b==3) phase(.522,.611) else 0.0
        if (split<1 && ry<=162) {
            line(rx-7+6*split,ry,rx,ry,'m')
            line(rx-7+6*split,ry-1,rx,ry-1,'g')
        }
        for (i in 0..3) {
            val angle = spin+i*PI/2
            val drift = if (b==3) linear(.529,.883+i*.026) else 0.0
            val dx = 5*cos(angle)
            val dy = 5*sin(angle)
            val px = rx+dx+147*drift
            val py = ry+dy+drift*((i-1.5)*17+4*sin(sec*3+i))
            if (split<1 && ry<=162) line(rx,ry,rx+dx*(1-split),min(162.0,ry+dy*(1-split)),'m')
            sprite(px,py+2,if (i==0) A.amber else A.petal,clip=162)
        }
        if (ry<162 && split<1) {
            val half = (1-split).roundToInt()
            rect(rx-half,ry-half,2*half+1,2*half+1,'o')
        }
    }
    private fun Stage.plumage(b: Int) {
        val rest = if (b==2) hold(.465,.588,.69,.832) else 0.0
        val x = if (b==2) glide()-109*(t-.581)*rest else glide()
        val y = blend(124+heave(),149.0,rest)
        val toss = if (b==0) arc(.46,.531) else 0.0
        val tx = x+12+2*toss
        val ty = y-6-4*toss+rest*sin(sec*14)*2
        val take = phase(.242,.413)
        val glide = incoming(263.0,128.0,.423)
        val glideY = 99+3*sin(sec*4)
        val bird = when (b) {
            0 -> glide-158*go(.557)
            1 -> glide-158*go(.459)
            2 -> blend(glide,x+22,phase(.466,.582))+116*go(.692)
            else -> glide+35*phase(.47,.721)+114*go(.711)
        }
        val by = when (b) {
            0 -> glideY+8*arc(.453,.612)
            2 -> blend(glideY,148.0,hold(.455,.583,.674,.815))
            3 -> blend(glideY,161.0,hold(.535,.704,.726,.925))
            else -> glideY
        }
        val px = blend(glide+4,tx+3,take)+8*arc(.242,.413)*sin(sec*5)
        val py = blend(glideY-1,ty+2,take)
        bruma(x,y,1-rest,tx,ty,ground=rest,tuck=1-rest)
        val turns = (b==2 && t>.685) || (b==3 && t>.719)
        if (rest>0) shadow(bird,150,(9*rest).roundToInt())
        chick(bird,by,b!=2 || t !in .583.. .674,if (turns) 1 else -1)
        when (b) {
            0 -> {
                val q = linear(.497,.566)
                sprite(blend(px,bird-7,q),blend(py,by,q)-7*parabola(q),A.feather)
            }
            1,2 -> sprite(px,py,A.feather)
            else -> {
                val fall = linear(.46,.655)
                val grip = phase(.689,.722)
                val u = blend(blend(px,158.0,fall),bird-5+10*phase(.707,.747),grip)
                val v = blend(blend(py,162+wave(),fall*fall),by,grip)
                sprite(u,v,A.feather,clip=162); ripple(158,162,(t-.655)/.124)
            }
        }
    }
    private fun Stage.tired(b: Int) {
        val x = incoming(-29.0,102.0,.401)+76*(t-.4)+134*go(.667)+if (b==3) 18*phase(.492,.635) else 0.0
        val touch = phase(.226,.365)
        val press = phase(.365,.449)
        val start = blend(incoming(267.0,102.0,.393),x,phase(.309,.373))
        val top = 111+wave()+13*press
        val push = arc(.389,.475)
        val split = if (b==3) phase(.466,.581) else 0.0
        val shoe = if (b==1) phase(.471,.59) else 0.0
        val dissolve = if (b==2) phase(.475,.669) else 0.0
        val ascent = when (b) {
            0 -> -23*phase(.487,.724)
            1 -> -19*phase(.556,.827)
            2 -> 0.0
            else -> -13*phase(.495,.621)-14*jump(.492,.635)-15*phase(.69,.879)
        }
        val fly = 1-phase(.313,.393)+when (b) {
            0 -> phase(.47,.581); 1 -> phase(.503,.63); 2 -> 0.0; else -> phase(.659,.763)
        }
        val walk = if (b==2) phase(.661,.703) else 0.0
        val y = blend(blend(99+heave(),top,touch)+ascent+heave()*phase(.501,.646)*fly,149.0,dissolve)
        val wing = if (b==0) phase(.467,.61) else 0.0
        val clouds = max(wing,shoe)
        for (i in -1..1 step 2) {
            val right = i==1
            val cx = when (b) {
                0,1 -> start+i*5-5*wing
                2 -> start+i*5
                else -> if (right) start+5+16*phase(.471,.576)-18*phase(.492,.635)-351*go(.69)
                        else start-5-18*phase(.492,.635)-350*go(.491)
            }
            val cy = when (b) {
                0 -> top+5-11*wing
                1 -> top+5-3*shoe
                2 -> y+5
                else -> if (right) top+5-13*phase(.482,.617)+2*arc(.635,.69) else top+5
            }
            val mask = max(clouds,dissolve)
            if (mask<1) sprite(cx,cy+6*mask,A.puff,clip=cy.roundToInt())
        }
        if (b==2 && t in .469.. .769) for (i in -3..3) {
            val drop = pitch(sec*1.32+i*.24)
            if (t-.051*drop in .469.. .683) {
                val h = blend(y+2,162.0,drop*drop)
                line(x+i*3,h-3,x+i*3,h,'l')
            }
        }
        val tuck = (1-touch)+fly*phase(.531,.687)
        bruma(x,y,fly,x+12,y-6+2*push,walk,tuck,push+arc(.636,.701)*split,wing,shoe)
    }
}
