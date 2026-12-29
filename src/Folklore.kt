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
            listOf("Enfia a cabeça no gorro em pleno salto", "Apanha o gorro pela aba e leva na mão", "O gorro infla e carrega o Saci pela mão", "Um passarinho leva o gorro no bico e o Saci volta atrás"), "dry"),
        Tale("Faxina do vento", SACI, "O Saci pisa num monte de folhas secas e torce o pé para fazer vento.",
            listOf("Espalha as folhas por cima das copas", "O redemoinho o tira do chão", "Faz um cocar de folhas no gorro", "Salta por cima da onda de folhas que volta"), "autumn", seconds = 15.0),
        Tale("A sombra de uma perna só", SACI, "O Saci estica a perna. A sombra fica de pé e experimenta outros jeitos de ir embora.",
            listOf("Cria orelhas de lebre e ganha a corrida", "Abre as asas e sobe acima das copas", "Cria barbatanas e pula no lago", "Repete os pulos do Saci com um passo de atraso"), secret = true, seconds = 16.0),

        Tale("O pente no fundo", IARA, "O pente escapa do cabelo de Iara. Um dourado sobe com ele na testa.",
            listOf("O dourado catapulta o pente até o cabelo", "Iara penteia as escamas do peixe antes de guardar o pente", "Iara ajeita a coroa e o dourado desfila com ela", "Iara mergulha com o pente e o dourado salta por cima dela")),
        Tale("Primeira travessia", IARA, "Uma folha com um filhote vem à deriva. Iara põe a mão sob a borda.",
            listOf("A folha dá impulso ao primeiro voo", "Iara nada empurrando a balsa", "O filhote troca a folha pelo cabelo de Iara", "A folha sobe num repuxo e o filhote decola"), "spring", seconds = 15.0),
        Tale("O fio do aguapé", IARA, "Iara puxa um talo do fundo. As flores se abrem uma a uma, fora da água.",
            listOf("Trança o colar de flores no cabelo", "Nada de costas e puxa a grinalda pela água", "Ergue um arco de flores e um dourado salta por dentro", "Um dourado puxa a ponta e as flores se soltam uma a uma"), secret = true, seconds = 17.0),

        Tale("Linha de pesca", LUA, "Dona Alva perde o carretel e a linha se estica até o lago.",
            listOf("Iça um dourado que larga o carretel e salta de volta ao lago", "O peso do carretel faz a agulha raspar na água", "O carretel engata na proa de um barco de papel e o reboca", "Dá um puxão e o carretel faz a volta por cima dela"), "dusk", seconds = 16.0),
        Tale("Bainha da lua", LUA, "Dona Alva fisga duas meias-luas com um fio de ouro.",
            listOf("Emenda as metades ponto a ponto e solta uma lua cheia", "Costura uma asa de lua em cada ponta da agulha", "Une as pontas num pingente que balança na agulha", "Puxa as luas em fila, uma presa à outra"), "night", seconds = 16.0),
        Tale("Papel de nuvem", LUA, "A agulha de Dona Alva fura uma nuvem e a franze em pregas.",
            listOf("O vinco se abre num avião de papel", "Solta um barquinho que pousa no lago", "Empina uma pipa de retalhos", "Uma mariposa sai das pregas, pousa no dedo e voa"), secret = true, seconds = 15.0),

        Tale("Novelo em fuga", GATO, "Breu se agacha para dar o bote num novelo que vem rolando.",
            listOf("Dá uma patada e dispara atrás da bola", "Fisga o novelo com a cauda e o passa por cima das orelhas", "Leva o novelo entre os dentes", "Breu salta sobre o novelo e cai num tapete que se enrola de volta")),
        Tale("O ratinho da cauda", GATO, "A pontinha da cauda de Breu ganha orelhas e foge pelo chão.",
            listOf("O rato vai na frente e o gato vai atrás", "O rato dá meia-volta, passa sob Breu e sai atrás dele", "O rato pula no lombo de Breu e pega carona", "O gato pesca o rato de volta com a cauda"), "dusk"),
        Tale("Isca de bigodes", GATO, "Breu põe a ponta da cauda na água. Um peixe vem beliscar a isca.",
            listOf("O peixe puxa Breu para um mergulho e os dois saem a nado", "Breu usa a cauda para lançar o peixe de volta ao lago", "O peixe segue a cauda aos saltos", "O gato salta por cima do peixe e cada um vai para um lado"), secret = true, seconds = 15.0),

        Tale("Brasa molhada", COBRA, "A ponta da cauda do Boitatá bate na água. A luz se apaga escama por escama.",
            listOf("Enrola a cauda e sopra a brasa até a chama voltar", "Uma labareda corre da cabeça até a ponta", "Um peixe apara a brasa fria na testa", "A cauda encharcada arrasta a cobra inteira para o banho"), "rain", seconds = 14.0),
        Tale("Chocadeira de passagem", COBRA, "O Boitatá enrola o corpo em volta de um ovo que vem rolando. A casca racha.",
            listOf("O filhote bate as asas e voa", "O filhote pousa na testa e o Boitatá abaixa a cabeça", "A meia casca vira barco para o filhote", "A ave aprende a pular no dorso ondulado"), seconds = 16.0),
        Tale("A ponte respira", COBRA, "A proa de um barco de papel esbarra na cauda do Boitatá.",
            listOf("O corpo vira ponte e o barco passa por baixo", "A cobra mergulha para dar passagem", "A cauda se curva e lança o barco pelos ares", "O barco sobe pela cauda até a cabeça"), secret = true, seconds = 16.0),

        Tale("Pegadas ao contrário", MATA, "O Curupira volta o rosto e vê brotar uma planta de cada pegada.",
            listOf("O vento leva as flores dos brotos", "Ele chama os brotos, que vão atrás dele aos pulos", "Refaz os passos e colhe um buquê", "Os brotos crescem e retribuem a reverência"), "spring", seconds = 17.0),
        Tale("Bolota teimosa", MATA, "Uma semente grande rola até os pés virados do Curupira.",
            listOf("Chuta de calcanhar e a semente sai quicando", "Carrega a semente que germina na mão", "Desvia a semente para o lago e ela segue boiando", "Sobe na semente e corre em cima dela")),
        Tale("Ipê de mudança", MATA, "Uma muda vem andando de ré. O Curupira a ergue pelas raízes e ela estica os galhos.",
            listOf("O guardião salta sobre a muda e o ipê florido vai atrás", "O guardião se senta num galho e pega carona", "A copa vira vela e as raízes navegam", "O ipê se abaixa e um passarinho pousa na mão do guardião"), secret = true, seconds = 18.0),

        Tale("Farol de bolso", CASA, "Uma mariposa pousa no vidro do farol e apaga o reflexo na água.",
            listOf("A mariposa levanta voo e a luz volta", "A mariposa rouba a luz e leva o reflexo adiante", "A mariposa espera o caramujo voltar do mergulho e pousa no telhado", "A antena se curva para dar carona à mariposa"), "night", seconds = 15.0),
        Tale("Chuva no farol", CASA, "Uma nuvenzinha encharca o telhado do Faroleiro.",
            listOf("O caramujo sai de baixo e a chuva cai no lago", "Um botão amarelo brota entre as telhas", "A nuvem desce para esfregar a janela", "A antena fisga a nuvem por um fio de chuva"), "rain"),
        Tale("A casa dos fundos", CASA, "Uma portinha se abre na concha e uma casa menor desce uma rampa até a água.",
            listOf("A casinha abre as asas e voa", "O caramujo reboca a casa flutuante", "O caramujo recolhe a casa pelo cabo e fecha a porta", "Uma vela de folha leva a casinha na direção contrária"), secret = true, seconds = 18.0),

        Tale("Cata-vento de ipê", ANTA, "Bruma sopra num ramo de ipê preso ao focinho. As flores começam a girar.",
            listOf("Solta a hélice de flores por cima das árvores", "O ramo bate na água e um dourado o leva para o fundo", "O cata-vento puxa Bruma, de asas recolhidas", "As flores saem em leque e sobra o ramo nu")),
        Tale("Pena emprestada", ANTA, "Uma ave perde uma pena e Bruma a apara com o focinho.",
            listOf("Devolve a pena no ar, direto ao bico", "Fica com a pena de bigode", "Faz cócegas na ave, que dá dois pulinhos na pista", "Deixa a pena no lago e a ave desce para apanhá-la"), "dawn", seconds = 15.0),
        Tale("Escada de neblina", ANTA, "Bruma firma as patas numa nuvem baixa. A neblina se amassa sob o peso.",
            listOf("Arranca com um novo par de asas de nuvem", "A nuvem vira botas e Bruma pedala no ar", "Bruma espreme a chuva, cai na pista e sai a pé", "A nuvem se parte em dois degraus para a decolagem"), seconds = 15.0)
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
    // O arco acrescenta g·Δs²/8 à reta entre os dois apoios. A altura
    // dos pulos curtos vem só dos 76% de ciclo em que o pé está no ar.
    private fun lendaHeight(seconds: Double) = 115.0*seconds*seconds/8
    private fun saciKnee(n: Double, count: Int): Double {
        if (n<=0 || n>=count) return 0.0
        val q = (pitch(n+.12)/.24).coerceAtMost(1.0)
        return .74*parabola(q)*min(1.0,min(n,count-n)/.12)
    }
    private fun Stage.saciPose(x: Double, y: Double, reach: Double, squat: Double,
                               dir: Int = 1, hat: Boolean = true, twist: Double = 0.0, stretch: Double = 0.0) {
        val hip = y-6+2*squat
        val bend = ((149-y)*.53).coerceIn(0.0,3.0)
        val heel = x-dir*(1+bend*.64)+stretch
        val knee = x+dir*(bend+2*squat+2*twist)
        focus(x,hip-5)
        shadow(heel,150,(12-(149-y)*.21).roundToInt().coerceAtLeast(3))
        arm(x,hip,knee,y-4,'j'); arm(knee,y-4,heel,y-2,'j')
        sprite(heel,y,A.foot,if (twist>.55) -dir else dir)
        // Braço livre faz contrapeso; o calcanhar não passeia no apoio.
        arm(x,hip-4,x-dir*(5+bend),hip-1-bend+2*reach,'j')
        sprite(x,hip+1,A.saci,dir)
        if (reach>.58) {
            dot(x+dir,hip-9,'i'); dot(x+dir,hip-8,'w')
        }
        arm(x+dir,hip-4,x+7*dir,hip-1-11*reach,'j')
        if (hat) sprite(x-dir,hip-10,A.cap,dir)
    }

    private fun Stage.gust(b: Int) {
        val n = 7*linear(.0,.38)
        val strideOut = 6*linear(.645,1.0)
        val high = b==0 || b==2
        val land = if (high) .593 else .575
        val grab = when (b) { 3 -> .556; 1 -> .534; else -> .543 }
        val balloon = b==2 && t>=grab
        val chase = b==3 && t>=.613
        val dir = if (chase) -1 else 1
        val load = arc(.42,.493)+saciKnee(n,7)
        val squat = load+if (balloon) 0.0 else arc(land,land+.044)+saciKnee(strideOut,6)
        val height = lendaHeight(13*(land-.493))
        val lift = if (balloon) phase(grab,grab+.1) else 0.0
        val x = if (balloon) 109+320*(t-grab)+10*go(grab) else
            93+18*(pace(n)-7)+32*linear(.493,land)+dir*(if (chase) 24 else 22)*pace(strideOut)
        val y = if (balloon) 149-height-lift*(10+3*sin((t-grab)*29)) else
            149-lendaHeight(13*.38*.76/7)*bounce(n)-height*jump(.493,land)-lendaHeight(13*.355*.76/6)*bounce(strideOut)
        val reach = hold(.255,.377,.419,.479)*.62+hold(.479,.53,land,land+.061)+when (b) {
            0 -> .72*arc(.66,.744)
            1 -> .29*phase(land,land+.061)
            2 -> phase(land,land+.061)+.17*lift
            else -> .45*arc(.615,.702)
        }
        val hip = y-6+2*squat
        val handY = hip-1-11*reach
        val loose = phase(.213,.356)
        val drift = linear(.356,if (high) .543 else .534)
        // O vento tem destino fixo; a rajada do convite só desvia a
        // trajetória a partir de .45. A aba não persegue a cabeça.
        val gust = phase(.45,grab)
        val meetX = if (high) 108.0 else 117.0
        val meetY = 149-height-(if (high) 16 else 18)
        var capX = blend(x-1,blend(87.0,meetX,drift),loose)
        var capY = blend(hip-10,blend(104.0,meetY,drift)-3*sin(2*PI*drift),loose)-6*arc(.213,.356)
        if (b==2) { capX+=9*gust; capY-=2*gust }
        if (b==3) { capX+=19*gust; capY+=(110-meetY)*gust }
        for (i in 0..2) {
            val q = t-.024*i
            sprite(-57+470*q,134-29*phase(.19,.348)+4*sin(q*32+i),A.gustLeaf)
        }
        saciPose(x,y,reach,squat,dir,false)
        if (b==3 && t>=.45) {
            val approach = linear(.45,grab)
            val u = 144+113*(1-approach)-400*max(0.0,t-grab)
            val v = 108-14*(1-approach)-17*phase(grab,.73)+2*phase(grab,.61)*sin(sec*6)
            if (t>=grab) { capX=u-8; capY=v+2 }
            sprite(capX,capY,A.cap)
            chick(u,v,true,-1)
        } else {
            if (t>=grab) {
                capX = if (b==0) x-1 else x+8
                capY = if (b==0) hip-10 else handY
            }
            sprite(capX,capY,if (lift>.16) A.brim else A.cap)
            if (b!=0 && t>=grab) {
                dot(x+7,handY,'h'); dot(x+8,handY,'j')
                if (lift>.16) {
                    line(capX-4,capY-2,capX-1,capY,'a')
                    line(capX+5,capY-2,capX,capY,'r')
                }
            }
        }
    }

    private fun Stage.sweep(b: Int) {
        val n = 7*linear(.0,.342)
        val out = 7*linear(.63,1.0)
        val stomp = hold(.335,.373,.411,.465)
        val lift = if (b==1) phase(.467,.627) else 0.0
        val leap = if (b==3) linear(.523,.601) else 0.0
        val x = 100+19*(pace(n)-7)+22*leap+if (b==1) 167*go(.543)+3*lift*sin(sec*3) else 22*pace(out)
        val y = 149-lendaHeight(15*.342*.76/7)*bounce(n)-lendaHeight(15*.078)*parabola(leap)-
            (if (b==1) lift*(32+4*sin(sec*2)) else lendaHeight(15*.37*.76/7)*bounce(out))
        val squat = saciKnee(n,7)+stomp+when (b) {
            1 -> .54*arc(.45,.48)
            3 -> arc(.474,.523)+arc(.601,.63)+saciKnee(out,7)
            else -> saciKnee(out,7)+.47*arc(.556,.616)
        }
        val reach = hold(.356,.45,.492,.59)+when (b) {
            1 -> .55*phase(.492,.59)
            2 -> .94*hold(.512,.594,.621,.677)
            3 -> .36*arc(.513,.596)
            else -> .36*arc(.538,.631)
        }
        for (layer in 0..1) {
            if (layer==1) saciPose(x,y,reach,squat,twist=arc(.347,.423))
            for (i in 0..5) {
                // A pisada termina em .336. A espiral nasce no chão; as
                // folhas mais altas passam por trás do rosto, não pelos olhos.
                val theta = 4.8*(sec-5.1)+2.4*i
                val gather = phase(.351+i*.009,.444+i*.008)
                val homeX = incoming(265.0+i*6,96.0+i*2,.294+.006*i)
                val axis = if (b==1) x else 100.0
                val spinX = axis+sin(theta)*(10+1.55*i+3*lift)
                val spinY = (if (b==1) y else 149.0)-1-i*4.8+2*cos(theta)
                var u = blend(homeX,spinX,gather)
                var v = blend(149.0-(i%2)*.7,spinY,gather)
                val start = .46+.016*i
                when (b) {
                    0 -> {
                        val q = phase(start,start+.127)
                        u = blend(u,108+392*(t-start)+4*sin(3*sec+i),q)
                        v = blend(v,107-i*2.4+5*sin(3.6*sec+i),q)
                    }
                    2 -> {
                        val q = phase(start,start+.096)
                        val fan = i-2.5
                        u = blend(u,x-1+3.3*fan,q)
                        v = blend(v,y-26+abs(fan)*2+2*squat,q)-6*parabola(q)
                    }
                    3 -> {
                        // O vento dobra na frente dele; a crista atravessa
                        // a pista durante o salto, sem inverter a órbita.
                        val q = phase(.45,.524)
                        u = blend(u,132.0+2*i,q)-460*max(0.0,t-.524)
                        v = blend(v,148.0-abs(sin(theta))*3-(i%3)*2,q)
                    }
                }
                val pinned = b==2 && t>start+.079
                val front = !pinned && cos(theta)>0 && (abs(u-x)>6 || v>y-8 || v<y-18)
                if (front!=(layer==1)) continue
                if (pinned) line(x-1,y-19+2*squat,u,v-2,'o')
                val turn = when {
                    b==2 && t>start+.047 -> if (i<3) -1 else 1
                    gather<.5 -> if (i%2==0) -1 else 1
                    else -> if (cos(theta)<0) -1 else 1
                }
                // Vira de perfil nas extremidades, onde o deslocamento lateral cessa.
                if (gather>=.5 && !pinned && abs(cos(theta))<.22) sprite(u,v-1,A.gustLeaf,turn,149)
                else sprite(u,v,if (i%2==0) A.dryLeaf else A.leaf,turn,149)
            }
        }
    }

    private fun Stage.longShadow(b: Int) {
        val n = 7*linear(.0,.35)
        val out = 8*linear(.59,.96)
        val side = if (b%2==0) 1 else -1
        val lean = side*hold(.337,.404,.436,.46)
        val x = 96+20*(pace(n)-7)+23*pace(out)-3*lean
        val y = 149-lendaHeight(16*.35*.76/7)*bounce(n)-lendaHeight(16*.06)*jump(.46,.52)-
            lendaHeight(16*.37*.76/8)*bounce(out)
        val squat = saciKnee(n,7)+arc(.419,.46)+arc(.52,.562)+saciKnee(out,8)
        val turn = if (side<0 && t>=.356 && t<.574) -1 else 1
        val stretch = phase(.334,.402)
        val rise = phase(.378,.45)
        val root = 96+20*(pace(n)-7)
        val tip = root+side*27*stretch
        val heel = root-turn
        val end = blend(tip,heel,phase(.427,.463))
        if (t<.463) {
            line(heel,149,end,149,'i'); line(heel,148,end,148,'n')
            line(heel,147,end,147,'l')
        }
        val race = 7*linear(.536,.921)
        val echo = 8*linear(.626,.996)
        val dive = linear(.54,.62)
        val u = tip+when (b) {
            0 -> 22*pace(race)
            1 -> 208*go(.524)
            2 -> 36*dive+10*linear(.62,.645)
            else -> 23*pace(echo)
        }
        val h = when (b) {
            0 -> 149-lendaHeight(16*.385*.76/7)*bounce(race)+saciKnee(race,7)
            1 -> 149-49*phase(.508,.68)+3*phase(.523,.621)*sin(sec*5)
            2 -> 149+13*dive-lendaHeight(16*.08)*parabola(dive)+16*linear(.62,.645)
            else -> 149-lendaHeight(16*.06)*jump(.496,.556)-lendaHeight(16*.37*.76/8)*bounce(echo)+
                2*(arc(.455,.496)+arc(.556,.598)+saciKnee(echo,8))
        }
        // Dobra a sombra até sobrar uma nesga de luz. A forma nova
        // desdobra do mesmo ponto em vez de substituir a silhueta de pé.
        val twin = t<.495 || b==3
        val flap = sin(sec*11)
        val shape = if (twin) A.twin else when (b) {
            0 -> A.rabbitShade
            1 -> when {
                flap>.36 -> A.birdShade
                flap<-.36 -> A.swallow
                else -> "..ll/.linl.....ll/.linnlllllni/..linnnnnyi/..iinnnnyi/.liinnnni/li..inni/....iii"
            }
            else -> A.fishShade
        }
        val height = when {
            twin -> 15
            b==0 -> 11
            b==2 || flap<-.36 -> 7
            flap>.36 -> 9
            else -> 8
        }
        val fold = if (b==3) 0.0 else hold(.462,.49,.501,.533)
        val foot = h+15*(1-rise)+(height-2)*fold
        val clip = if (b==2 && t>=.54) 162 else 149
        sprite(u,foot,shape,clip=clip)
        if (twin && rise>.68 && fold<.38) {
            val salute = if (b==3) arc(.46,.583) else 0.0
            line(u,foot-7,u+5,foot-6-6*salute,'n')
            line(u+1,foot-8,u+5,foot-7-6*salute,'l')
        }
        if (!twin && b==2) {
            wake(u,h,11,'n'); impact(159,(sec-.62*16)/1.39)
        }
        saciPose(x,y,arc(.424,.547)+.44*arc(.56,.622),squat,turn,stretch=3*lean)
    }

    // Iara: o corte da água vale também para a mão. O punho pode ser
    // a última coisa a afundar, ou a primeira a romper a superfície.
    private fun Stage.iara(x: Double, y: Double, hx: Double, hy: Double) {
        focus(x,y-10)
        // A crista de pressão chega à superfície um pouco antes do
        // pente/cabelo e se fecha atrás deles na imersão.
        val swell = min(184-y,(y-170)*.75).roundToInt()
        if (swell>0) {
            line(x+1-swell,162,x+1+swell,162,'l')
            if (swell>=3) line(x+2-swell,162,x,162,'w')
        }
        wake(x-2,y,21)
        sprite(x-9,y+2+2.4*sin(sec*5),A.fin,clip=162)
        sprite(x,y,A.iara,clip=162)
        val shoulder = y-6
        if (min(shoulder,hy)<=161) {
            val cut = if (max(shoulder,hy)>161) blend(x+2,hx,(161-shoulder)/(hy-shoulder)) else hx
            arm(if (shoulder>161) cut else x+2,min(161.0,shoulder),if (hy>161) cut else hx,min(161.0,hy))
        }
        if (hy<y-12 && y<=173) {
            dot(x+4,y-13,'i'); dot(x+4,y-12,'w')
        }
        val edge = (5-abs(y-160)).roundToInt()
        if (edge>0) {
            line(x-5-edge,162,x-5,162,'l'); line(x+2,162,x+1+edge,162,'w')
        }
    }
    private fun Stage.dourado(x: Double, y: Double, dir: Int) {
        wake(x,y,11,'f')
        val tail = sin(sec*12)
        sprite(x-5*dir,y-1-2*tail,A.finLift,dir,162)
        sprite(x,y,A.fish,dir,162)
        if (y>=160 && y<167) line(x-4*dir,162,x-dir,162,'l')
    }
    private fun Stage.surface() = 187-28*phase(.024,.223)+31*phase(.779,.965)+wave()

    private fun Stage.lostComb(b: Int) {
        val x = incoming(38.0,100.0,.276)+if (b==3) 164*go(.756) else 58*go(.698)
        val dip = if (b==3) hold(.573,.687,.748,.848) else 0.0
        val y = if (b==3) 187-28*phase(.024,.223)+wave()+25*dip else surface()
        val slip = phase(.212,.276)
        val fall = linear(.276,.324)
        val drag = linear(.324,.37)
        val offer = phase(.381,.472)
        val pitchUp = linear(.527,.54)
        val soar = linear(.612,.72)
        var fish = 118-5*offer
        var fy = 181-21*phase(.37,.466)+wave()*phase(.4,.466)
        when (b) {
            0 -> {
                fish += -pitchUp*pitchUp+39*go(.593)
                fy = blend(fy,164.0,phase(.484,.527))-6*pitchUp*pitchUp-
                    2*arc(.54,.563)+22*phase(.573,.745)
            }
            1 -> { fish += 25*go(.67); fy += 22*phase(.701,.829) }
            2 -> {
                fish += 153*go(.552)
                fy = blend(fy,162.0,phase(.564,.633))+2*arc(.492,.565)-lendaHeight(13*.047)*jump(.633,.68)-
                    lendaHeight(13*.04)*jump(.757,.797)
            }
            3 -> {
                fish += 5*phase(.523,.612)-47*soar-13*(1-(1-linear(.72,.78)).pow(2))
                fy = blend(fy,162.0,phase(.56,.612))-lendaHeight(13*.108)*parabola(soar)+
                    21*(1-(1-linear(.72,.781)).pow(3))
            }
        }
        // O pente tem duas travessias da lâmina: os dentes tocam em
        // (118,162); já submerso, perde velocidade até assentar no peixe.
        var cx = if (t<.37) x+1+7*slip+10*fall else fish
        var cy = if (t<.37) blend(y-15,144.0,slip)+18*fall-lendaHeight(13*.048)*parabola(fall)+
            12*drag*(2-drag) else fy-7
        var hx = x+7-3*hold(.146,.207,.222,.265)+3*hold(.236,.306,.32,.427)
        var hy = y-7-9*hold(.146,.207,.3,.389)
        when (b) {
            0 -> {
                if (t>=.54) {
                    val q = linear(.54,.624)
                    cx = blend(112.0,x+1,q)
                    cy = blend(151.0,144.0,q)-lendaHeight(13*.084)*parabola(q)+
                        phase(.624,.649)*(y-159)+2*arc(.624,.653)
                }
                val settle = hold(.55,.618,.66,.729)
                hx -= 2*settle; hy -= 9*settle
            }
            2 -> {
                // Iara endireita a coroa, abre a mão e deixa o rei passar.
                val crown = hold(.45,.503,.54,.599)
                cy += 1.5*arc(.504,.548)
                hx = blend(hx,cx-3,crown); hy = blend(hy,cy-2,crown)
            }
            else -> {
                val take = phase(.45,.505)
                val rub = if (b==1) 3*arc(.513,.673)*sin((t-.513)*PI*30) else 0.0
                val put = if (b==1) phase(.676,.757) else phase(.52,.611)
                cx = blend(cx+rub,x+1,put)
                cy = blend(cy+take,y-15,put)-6*parabola(put)
                val hold = take*(1-phase(if (b==1) .759 else .621,if (b==1) .81 else .682))
                hx = blend(hx,cx-2+5*put,hold); hy = blend(hy,cy-3,hold)
            }
        }
        ripple(118,162,(t-.324)/.095)
        ripple(117,162,(t-.41)/.109)
        if (b==3) {
            impact(118,(sec-.612*13)/1.39); impact(71,(sec-.72*13)/1.39)
        }
        if (b==2) {
            ripple(113+153*ramp((.68-.552)/.448),162,(t-.68)/.07)
            ripple(113+153*ramp((.797-.552)/.448),162,(t-.797)/.07)
        }
        dourado(fish,fy,if (b==3 || t<.542) -1 else 1)
        iara(x,y,hx,hy)
        sprite(cx,cy,A.comb,clip=162)
        if (abs(hx-cx)<=4 && abs(hy-cy+3)<2 && hy<162) dot(hx,hy,'h')
    }

    private fun Stage.ferry(b: Int) {
        val tow = if (b==1) 161*go(.491) else 0.0
        val x = incoming(42.0,105.0,.404)+tow+when (b) {
            1 -> 0.0; 2 -> 163*go(.65); else -> 37*go(.702)
        }
        val feet = if (b==2) arc(.563,.598) else 0.0
        val y = 186-27*phase(.109,.344)+wave()*(1-hold(.41,.49,.563,.605))+1.8*feet+
            (if (b==1 || b==2) 0.0 else 28*phase(.704,.938))
        // A folha vazia sobe de novo e segue a corrente. A mão permanece
        // debaixo da borda só enquanto transmite força, não acompanha o voo.
        val drift = when (b) { 0 -> .524; 2 -> .498; 3 -> .714; else -> 1.0 }
        val u = incoming(263.0,124.0,.409)+tow+if (b==1) 0.0 else 141*go(drift)
        val rise = phase(.478,.601)
        val drop = linear(.668,.714)
        val spring = lendaHeight(15*.05)
        val v = when (b) {
            0 -> 162+2*arc(.45,.474)-spring*jump(.474,.524)+2*arc(.524,.549)
            2 -> 162+1.6*arc(.46,.498)-1.5*arc(.498,.527)
            3 -> 162+2*arc(.45,.478)-27*(rise-drop*drop)+2*arc(.714,.739)
            else -> 162+1.1*phase(.45,.53)*sin(sec*4.3)
        }+wave()*(1-hold(.317,.404,drift,drift+.067))
        val reach = when (b) {
            0 -> hold(.312,.405,.486,.542)
            1 -> phase(.312,.405)
            2 -> hold(.312,.405,.498,.56)
            else -> hold(.312,.405,.472,.518)
        }
        val hx = x+7+3*reach
        val hy = blend(y-6,min(161.0,v-1),reach)
        if (b==3 && t>=.478 && t<.714) {
            val jet = 27*rise*(1-phase(.668,.692))
            for (i in -3..3) {
                val tip = u+i*1.8+sin(sec*6+i)
                line(u+i,162,tip,162-jet,if (i%2==0) 'l' else 'b')
                if (jet>4 && i%2!=0) dot(u+i*1.3,162-jet*pitch(sec*1.54+i*.18),'w')
            }
            ripple(124,162,(t-.478)/.236)
        }
        if (b==3) impact(124,(sec-.714*15)/1.39)
        if (b==0) ripple(124,162,(t-.524)/.092)
        wake(u,v,17,'g')
        iara(x,y,hx,hy)
        sprite(u,v,A.pad,clip=162)
        if (reach>.94 && hy<=161) dot(hx,hy,'h')
        when (b) {
            1 -> {
                val step = phase(.501,.578)
                chick(u+3*step,v-5-arc(.501,.578),t>=.511 && t<.567,if (t<.473) -1 else 1)
            }
            2 -> {
                val q = linear(.498,.563)
                val perch = if (t<.498) v-5+arc(.47,.498) else blend(157.0,y-18,q)-lendaHeight(15*.065)*parabola(q)
                chick(if (t<.498) u else blend(124.0,x+1,q),perch,
                    t>=.498 && t<.576,if (t<.609) -1 else 1)
            }
            else -> {
                val start = if (b==3) .613 else .49
                val climb = linear(start,start+.151)
                val takeoff = if (b==3) 130.0 else 157-spring*parabola(.32)
                val altitude = if (b==3) 34.0 else 39.0
                val cy = if (t<start) v-5+arc(start-.026,start) else
                    takeoff-altitude*climb*(2-climb)+climb*(3*sin(sec*3.7)+sin(sec*17))
                val cx = if (t<start) u else 124+140*linear(start,1.0)
                chick(cx,cy,t>=start-.011,if (t<.454) -1 else 1)
            }
        }
    }

    private fun Stage.aguapeStem(x: Double, y: Double, u: Double, v: Double) {
        if (min(y,v)>162) return
        val edge = if (max(y,v)>162) blend(x,u,(162-y)/(v-y)) else u
        val a = if (y>162) edge else x
        val b = if (v>162) edge else u
        val h = min(y,162.0)
        val k = min(v,162.0)
        line(a,h,b,k,'i'); line(a,h-1,b,k-1,'g')
    }
    private fun Stage.garland(b: Int) {
        val pull = phase(.2,.435)
        val braid = phase(.467,.68)
        val arch = hold(.458,.584,.682,.774)
        val tug = phase(.535,.585)
        val free = phase(.679,.749)
        val x = incoming(37.0,92.0,.39)+when (b) {
            0 -> 183*go(.705)
            1 -> -171*go(.558)
            else -> 38*go(.749)
        }
        val y = if (b==1) 187-28*phase(.024,.223)+wave() else surface()
        val hx = x+9+when (b) {
            0 -> -4*braid
            1 -> -2*arc(.498,.637)
            2 -> 2*arch
            else -> 2*tug-5*free
        }
        val hy = y+4-17*pull+when (b) {
            0 -> -4*braid+11*phase(.684,.752)
            1 -> 10*braid
            2 -> -2*arch+10*phase(.712,.806)
            else -> (148-y+13)*tug*(1-free)+7*free
        }
        val leap = linear(.59,.671)
        val fish = if (b==2) 101+10*linear(.554,.59).pow(2)+45*leap+14*linear(.671,.699) else
            126+5*phase(.45,.535)+20*tug+115*go(.59,.906)
        val fy = if (b==2) 181-19*linear(.522,.59).pow(5)-lendaHeight(17*.081)*parabola(leap)+
            21*(1-(1-linear(.671,.715)).pow(3)) else
            181-17*phase(.455,.535)-4*tug+22*phase(.74,.853)
        if (b==2) {
            impact(111,(sec-.59*17)/1.39); impact(156,(sec-.671*17)/1.39)
            if (leap<.5) dourado(fish,fy,1)
        }
        if (b==3) ripple(130,162,(t-.503)/.082)
        val a = when (b) { 0 -> x+9-4*braid; 3 -> blend(hx,fish-47,free); else -> hx }
        val h = when (b) { 0 -> y+4-17*pull-4*braid; 3 -> blend(hy,fy-3,free); else -> hy }
        val end = when (b) {
            1 -> blend(136.0,x+58,braid)
            2 -> 136+28*arch
            3 -> if (t<.535) 136.0 else fish+5
            else -> 136.0
        }
        val tip = when (b) {
            1 -> 160+wave()*braid
            2 -> 160+2*arch+19*phase(.723,.84)
            3 -> if (t<.535) 160.0 else fy-4
            else -> 160.0
        }
        val bow = -6*pull+when (b) { 1 -> 7*braid; 2 -> -30*arch; 3 -> 4*tug; else -> 0.0 }
        var lastX = a
        var lastY = h
        for (i in 1..5) {
            val r = i/5.0
            val grow = phase(.198+i*.033,.281+i*.033)
            var xx = blend(a,end,r)
            var yy = blend(168.0,blend(h,tip,r)+bow*parabola(r),grow)
            if (b==0) {
                // Passa por cima, desce por trás da orelha e prende no cabelo.
                xx = blend(xx,x+5-16*sin(r*PI/2),braid)
                yy = blend(yy,y-17-3*sin(PI*r)+12*r*r,braid)-18*r*parabola(braid)
            }
            aguapeStem(lastX,lastY,xx,yy)
            lastX = xx; lastY = yy
            if (b==3) {
                // A tensão vai da boca à mão. Cada flor conserva o seu
                // próprio ponto de ruptura quando o talo corre por baixo.
                val tear = .59+(5-i)*.018
                if (t>=tear) {
                    val mouth = 156+115*ramp((tear-.59)/.316)
                    val age = sec-tear*17
                    xx = blend(103.0,mouth,r)+149*go(tear)
                    val from = blend(148.0,156.0,r)-2*parabola(r)
                    yy = min(161.0,from+57.5*age*age)+wave()*phase(tear+.03,tear+.062)
                }
            }
            val flower = when {
                grow<.72 -> A.bud
                grow<.92 || (b==0 && braid>.47+.046*i) -> ".ii.ii/ivvivwi/ipvyvpi/.ipppi/..imi"
                else -> A.blossom
            }
            sprite(xx,yy+1,flower,clip=162)
        }
        if ((b==2 && leap>=.5) || b==3) dourado(fish,fy,1)
        iara(x,y,hx,hy)
    }

    // O olho, a ponta e a mão sobem com a agulha. Ela inclina o bico contra
    // a tração, em vez de pairar parada enquanto a linha trabalha sozinha.
    private fun Stage.alva(x: Double, y: Double, hx: Double, hy: Double, tilt: Double) {
        focus(x,y-11)
        val tip = y-4+tilt
        for (j in -1..1) line(x-15,y-4-tilt+j,x+18,min(162.0,tip+j),if (j==0) 'w' else 'i')
        sprite(x-14,y-2-tilt,".iiiii/iwllwwi/iwi.ili/.iiiii")
        line(x+17,tip,x+20,tip,'w')
        sprite(x,y,A.tailor,clip=162)
        arm(x-1,y-10,hx,hy); dot(hx+1,hy-1,'f')
    }

    private fun Stage.spool(b: Int) {
        val tow = b==2
        val x = incoming(-38.0,87.0,.34)+32*(t-.35)+191*go(if (tow) .632 else .725)
        val slip = linear(.325,.35)
        val drop = linear(.35,.409)
        val tug = hold(.409,.439,.45,.498)
        val dip = if (b==1) hold(.473,.605,.666,.776) else 0.0
        val haul = when (b) {
            0 -> hold(.502,.573,.628,.699)
            1 -> hold(.64,.707,.743,.81)
            2 -> hold(.587,.643,.704,.81)
            else -> hold(.491,.545,.586,.663)
        }
        val drift = (1-phase(.27,.343)+phase(.418,.53))*(1-dip)
        val y = 115+2*sin(sec*2)*drift+6*tug+47*dip-6*haul*(1-dip)
        val hx = x+6+4*slip*slip-3*phase(.35,.392)-2*haul
        val hy = y-8+3*tug-5*haul
        val tilt = 2.5*tug+4*dip-2*haul*(1-dip)
        // A mão solta a peça a (97,110). Queda de 52 px em 0,944 s;
        // só depois do choque a linha freia a agulha e a água freia o eixo.
        val floatY = 162+2*jump(.409,.431)+wave()*phase(.432,.474)
        var u = if (t<.35) hx else 97+20*drop
        var v = when { t<.35 -> hy+3; t<.409 -> 110+52*drop*drop; else -> floatY }
        ripple(117,162,(t-.409)/.089)
        var tight = tug+haul
        if (t>=.45) when (b) {
            0 -> {
                val lift = phase(.512,.625)
                val reel = phase(.636,.718)
                u = blend(blend(u,x+24,lift),hx,reel)
                v = blend(blend(v,120.0,lift),hy+3,reel)
                // Boca no flange; depois da soltura a posição já não depende da linha.
                val dt = max(0.0,sec-10)
                val fx = if (dt>0) 114.8+32*dt else u-5-17*(1-phase(.45,.508))
                val fy = if (dt>0) 123-18*dt+57*dt*dt else blend(174.0,v+3,phase(.45,.508))
                breach(fx,fy)
                impact(147,(sec-11)/1.35)
                tight += hold(.5,.538,.625,.642)
            }
            1 -> {
                val reel = phase(.604,.693)
                u = blend(u,hx,reel); v = blend(v,hy+3,reel)
                tight += dip
                val tip = y-4+tilt
                wake(x+12,tip,24); wake(x-5,y-4,17,'v')
                ripple(115,162,(t-.605)/.085)
                if (tip>=161.5) line(x+16,162,x+21,162,'l')
            }
            2 -> {
                val boat = blend(110.0,-24.0,ramp(1-linear(.45,.594)))+161*go(.692)
                val hook = phase(.579,.608)
                val bow = 162+wave()-2*arc(.594,.625)
                u = blend(u,boat+7,hook); v = blend(v,bow-2,hook)
                wake(boat,bow,17); sprite(boat,bow,A.boat,clip=162)
                tight += phase(.655,.696)
            }
            else -> {
                // Primeiro encurta o fio; só então a peça passa por cima do coque.
                val cast = phase(.51,.57)
                val turn = phase(.51,.764)
                val a = .29+2*PI*turn
                val length = 27*(1-phase(.765,.831))
                u = blend(u,hx+length*sin(a),cast)
                v = blend(v,hy+3+length*cos(a),cast)
                tight += hold(.49,.518,.763,.829)
            }
        }
        wake(u,v,9,'r')
        val slack = (1-min(1.0,tight))*min(5.0,abs(hy-v+3)*.14)
        cord(hx,hy,u,v-3,slack,'r',162)
        alva(x,y,hx,hy,tilt)
        val spin = if (t<.409) drop*drop*10 else abs(v-162)*.41
        val side = abs(v-hy-3)>5 && sin(spin)<0
        sprite(u,v,if (side) A.bobbinSide else A.bobbin,clip=162)
        if (abs(u-hx)<4 && abs(v-hy-3)<4) rect(hx-1,hy,2,2,'h')
    }

    // As pontas têm a mesma abscissa na emenda. A carreira avança de
    // cima para baixo entre elas, sem trocar as duas silhuetas por um disco.
    private const val alvaCrescent = "....iii/...iywi/..iyfi/.iywi/iyfi/iywi/iyfi/iywi/iyfi/.iywi/..iyfi/...iyfi/....iii"
    private const val alvaSeam = ".....iii/...iifwfi/..ifyyoyfi/.iyyyfywwfi/iyfyoyyfywfi/iyyyfyoyyywfi/iyfyyyooyyyfi/iyyyofyfyoyfi/ifyoyyoyyyfi/.iyyyfyyofi/..ioyyoyyi/...iioooi/.....iii"

    private fun Stage.hem(b: Int) {
        val x = incoming(-38.0,87.0,.358)+42*(t-.358)+193*go(.704)
        val knot = phase(.464,.614)
        val flap = if (b==1) knot*sin((sec-9.8)*5.3) else 0.0
        val y = 119+2*sin(sec*1.9)+4*arc(.289,.475)-6*arc(.576,.818)+2*flap
        val sew = hold(.268,.389,.657,.733)*sin(sec*11)
        val tilt = 1.3*sew-2*knot+flap
        val hx = x+8-3*arc(.47,.583)
        val hy = y-9-3*sew-4*arc(.602,.714)
        val stitch = phase(.61,.716)
        val free = phase(.728,.788)
        val center = x+34-6*knot+84*go(.746)
        val mid = y-8-18*phase(.722,.906)+1.5*sin(sec*3)
        // O peso fica 24 px abaixo da ponta. No arranque, atrasa para trás.
        val dt = max(0.0,sec-.614*16)
        val angle = .77*cos(2.2*dt)*exp(-.29*dt)-.35*arc(.71,.839)
        val px = x+17+24*sin(angle)
        val py = y-4+tilt+24*cos(angle)
        var tailX = 0.0; var tailY = 0.0
        for (i in 0..1) {
            val side = 2*i-1
            val past = blend(x+34+side*13,271.0+27*i,ramp(1-linear(.0,.389+i*.035)))
            val high = 115+4*sin(sec*2+i)+side*3
            val hook = phase(.249+i*.045,.34+i*.048)
            val pivot = x+side*15
            val pivotY = y-4+side*tilt
            val end = when (b) {
                0 -> center+side*3
                1 -> pivot+side*(5-2*flap)
                2 -> px+side*3
                else -> x-54+i*21+2*sin(sec*3+i)
            }
            val finish = when (b) {
                0 -> mid
                1 -> pivotY-2-6*flap
                2 -> py+12
                else -> y+13-6*i+4*sin(sec*3-1+i)
            }
            val over = if (b==1 || b==3) arc(.464,.614) else 0.0
            val u = blend(past,end,knot)
            val v = blend(high,finish,knot)-side*15*over
            var anchorX = hx; var anchorY = hy
            var loopX = u+3*side; var loopY = v-6
            var slack = 4.0-3*knot
            when (b) {
                0 -> {
                    loopX = blend(loopX,u-3*side,knot)
                    loopY = blend(loopY,v-12+12*stitch,knot)
                    slack *= 1-stitch
                }
                1 -> {
                    anchorX = blend(hx,pivot,knot); anchorY = blend(hy,pivotY,knot)
                    loopX = blend(loopX,u-3*side,knot); loopY += 5*knot
                }
                2 -> {
                    anchorX = blend(hx,x+17,knot); anchorY = blend(hy,y-4+tilt,knot)
                    loopX = blend(loopX,u-3*side,knot); loopY -= 6*knot
                    slack *= 1-knot
                }
                else -> {
                    anchorX = blend(hx,x-14,knot); anchorY = blend(hy,y-3-tilt,knot)
                    // A lua da frente se enrosca no fio da de trás.
                    if (i==1 && t>.583) {
                        // No equador, o ouro está a um pixel do eixo, não nas pontas.
                        val link = phase(.583,.645)
                        cord(tailX,tailY,blend(tailX,u+1,link),blend(tailY,v-6,link),2*link,'y')
                    }
                }
            }
            val length = when {
                b==0 -> hook-free
                b==3 && i==0 -> hook-phase(.642,.689)
                else -> hook
            }
            if (length>0) cord(anchorX,anchorY,blend(anchorX,loopX,length),blend(anchorY,loopY,length),slack*length,'f')
            sprite(u,v,alvaCrescent,-side)
            if (b==1 && knot>.86) {
                line(pivot,pivotY,u,v-2,'y')
                dot(pivot,pivotY-1,'w')
            }
            tailX = u-1; tailY = v-6
        }
        if (b==0 && stitch>0) {
            sprite(center,mid,alvaSeam,clip=(mid-12+stitch*12).roundToInt())
            for (i in 1..5) if (stitch*12>=2*i) {
                line(center-1,mid-12+2*i,center+1,mid-13+2*i,'o')
                dot(center,mid-13+2*i,'w')
            }
        }
        alva(x,y,hx,hy,tilt)
        if (b==2 && knot>.94) {
            rect(x+16,y-5+tilt,3,2,'y'); dot(px,py,'w')
        }
    }

    private fun Stage.fold(b: Int) {
        val x = incoming(-40.0,91.0,.37)+50*(t-.38)+183*go(.695)
        val gather = phase(.392,.487)
        val pinch = phase(.488,.53)
        val open = phase(.531,.56)
        val push = arc(.496,.592)
        val knot = hold(.32,.387,.49,.542)*sin(sec*12)
        val perch = if (b==3) hold(.598,.648,.714,.754) else 0.0
        val taut = if (b==2) phase(.56,.712) else 0.0
        val y = 120+(wave()+3*arc(.355,.499))*(1-phase(.487,.56))-2*phase(.497,.56)+
                (wave()-6*arc(.562,.805))*phase(.56,.615)-3*taut
        val hx = x+7+2*push+3*perch; val hy = y-9+2*knot-5*perch-4*taut
        val tilt = 2*knot-2*arc(.509,.56)-taut
        val u = incoming(267.0,116.0,.398)+(x+19-116)*phase(.367,.412)-4*arc(.407,.551)
        val v = blend(118+3*sin(sec*3),y-1,phase(.309,.375))-2*gather
        alva(x,y,hx,hy,tilt)
        // A ponta sai pelo outro lado do tecido; três pregas fecham uma por vez.
        if (t<.56) {
            val sew = phase(.358,.398)-if (b==2) 0.0 else phase(.52,.56)
            if (sew>0) cord(hx,hy,blend(hx,u+4-4*open,sew),blend(hy,v-3-open,sew),sew*(1+2*open),'f')
            if (gather<1) sprite(u,v+9*gather,A.cloud,clip=v.roundToInt())
            if (gather>0 && pinch<1) {
                sprite(u,v+6*pinch,A.pleat,clip=(v-6+6*gather).roundToInt())
                for (i in 0..2) if (3*gather>i) dot(u-5+5*i,v-3+min(3.0,pinch*6),'y')
            }
            if (pinch>0 && open<1) sprite(u,v+5*open,"....ii/...iwwi/..iwfwli/.iclwllci/..iiiiii",clip=v.roundToInt())
            if (sew>0 && x+20>=u-6) {
                val tip = min(x+20,u+5)
                line(u-6,y-4+tilt,tip,y-4+tilt,'s'); dot(tip,y-4+tilt,'w')
            }
            if (open>0) {
                val piece = when (b) { 0 -> A.plane; 1 -> A.boat; 2 -> A.kite; else -> A.moth }
                sprite(u,v+(1-open)*(if (b==2) 10 else 7),piece,clip=v.roundToInt())
            }
            return
        }
        // Todas as saídas usam o mesmo último vinco (119,115), não a altura
        // da condutora depois de soltar o papel.
        val dt = sec-8.4
        when (b) {
            0 -> {
                val plane = 119+24*dt
                val h = 115-18*arc(.56,.865)+6*phase(.73,.884)-7*phase(.875,.96)
                sprite(plane,h,A.plane)
                line(plane-3,h-4,plane+2,h-5,'y')
            }
            1 -> {
                // O casco aberto oferece resistência: acelera até 24 px/s,
                // balança na descida e afunda dois pixels no primeiro contato.
                val hit = 47.0/24+.12
                val wet = dt-hit
                val fall = if (dt<.24) 50*dt*dt else 24*(dt-.12)
                val sway = sin(PI*min(1.0,dt/hit))
                val bx = 119+14*dt+5*sway*sin(dt*4)+38*go(.727)
                val by = if (wet<0) 115+fall else 162+2*parabola((wet/.29).coerceAtMost(1.0))+sin(4*wet)*.7
                wake(bx,by,15); ripple(119+14*hit,162,wet/1.3)
                sprite(bx,by,A.boat,clip=162)
            }
            2 -> {
                val kx = x+19-(58+4*sin(sec*2.6))*taut
                val ky = y-3-(17+4*sin(sec*3.6))*taut-12*arc(.56,.721)
                cord(hx,hy,kx,ky-4,3-2*taut,'f')
                val endX = kx+taut*(9+4*sin(sec*4))
                val endY = ky+taut*(11+2*sin(sec*3))
                cord(kx,ky,endX,endY,taut,'i')
                if (taut>.22) sprite((kx+endX)/2,(ky+endY)/2+1,A.bow)
                if (taut>.62) sprite(endX,endY+1,A.bow)
                sprite(kx,ky,A.kite)
            }
            else -> {
                // A mariposa volta para pousar no dedo que acabou a costura.
                val back = phase(.56,.658)
                val off = phase(.704,.792)
                val left = go(.704)
                val mx = blend(119.0,hx+1,back)+13*arc(.56,.658)-321*left
                val my = blend(115.0,hy-1,back)-16*arc(.56,.658)-16*off+3*sin(sec*6)*off
                butterfly(mx,my,landed=t in .655.. .705)
            }
        }
    }

    // Breu. A cauda sai sempre da anca. O último pixel é também a isca,
    // o ponto de pega do novelo e o ninho de onde nasce o rato.
    private fun Stage.cat(x: Double, y: Double, tx: Double, ty: Double, dir: Int = 1,
                          paw: Double = 0.0, wet: Boolean = false, crouch: Double = 0.0) {
        val body = y-3+2*crouch
        focus(x,body-5)
        if (wet) wake(x,y,18)
        if (y<155) {
            val w = 16-min(10.0,abs(y-149)*.51)
            shadow(x,150,(w*(1-((y-149)/6).coerceIn(.0,1.0))).roundToInt())
        }
        val clip = if (wet) 162 else 233
        val floating = ((149-y)/5).coerceIn(0.0,1.0)
        for (i in 0..3) {
            val side = if (i%2==0) -1 else 1
            val near = i>1
            // x=105 e x=133: os dois pares chegam ao apoio, sem pedalar na espera.
            val s = stride(x-105+if ((side==1)==near) 7.0 else 0.0)
            val a = x+dir*(side*4.5+if (near) 0 else -2)
            val press = if (i==3) paw else 0.0
            val u = blend(a+blend(plant(s),dir*side*3.0,floating),x+dir*10,press)
            val v = blend(y-lift(s)*(1-floating)-floating,y-2,press)
            if (body-2<=clip) {
                line(a,body-2,u,min(v,clip.toDouble()),if (near) 'n' else 'i')
                if (v<=clip) {
                    line(u,v,u+dir*2,v,'i')
                    if (near) line(u,v-1,u+dir,v-1,'c')
                }
            }
        }
        val base = x-6*dir
        val sag = -3.5-abs(tx-base)*.2
        cord(base,body-4,tx,ty-1,sag,'l',clip); cord(base,body-3,tx,ty,sag,'i',clip)
        cord(base,body-2,tx,ty+1,sag,'n',clip)
        sprite(x,body,A.cat,dir,clip)
        if (body-3<=clip) line(x+6*dir,body-4,x+9*dir,body-3,'c')
    }

    private fun Stage.breuLooksBack(x: Double, body: Double, dir: Int) {
        // Pupilas contra o sentido da marcha; a orelha de trás acompanha.
        dot(x+2*dir,body-5,'i'); dot(x+3*dir,body-5,'y')
        dot(x+5*dir,body-5,'i'); dot(x+6*dir,body-5,'y')
        line(x+2*dir,body-10,x-dir,body-11,'l')
    }

    private fun Stage.yarn(b: Int) {
        val strike = if (b==0) hold(.475,.492,.51,.535) else 0.0
        val paw = hold(.36,.427,.451,.478)+strike
        val carry = if (b==2) phase(.484,.563) else 0.0
        val tail = if (b==1) hold(.455,.539,.554,.705) else 0.0
        val coil = if (b==1) phase(.554,.705) else 0.0
        val vault = if (b==3) linear(.493,.588) else 0.0
        val x = incoming(-32.0,93.0,.317)+12*linear(.354,.421)+14*vault+
            176*go(when (b) { 0 -> .511; 1 -> .653; 2 -> .597; else -> .629 })
        val y = 149-11*jump(.354,.421)-22*parabola(vault)-if (b==0) 7*jump(.663,.716) else 0.0
        val crouch = arc(.298,.354)+arc(.421,.468)+when (b) {
            0 -> arc(.622,.663)+arc(.716,.751)
            1 -> .6*arc(.531,.584)
            2 -> hold(.462,.493,.51,.563)
            else -> arc(.468,.493)+arc(.588,.628)
        }
        val hook = if (b==1) 17*arc(.455,.539)+16*arc(.554,.705) else 0.0
        val tx = x-16+30*tail+1.5*sin(sec*4)*(1-tail)
        val ty = y-11+7*tail+1.5*cos(sec*4)*(1-tail)-hook-3*coil
        val hit = incoming(263.0,119.0,.438)
        val dt = max(0.0,sec-.492*13)
        val bx = when (b) {
            0 -> hit+32*dt-dt*dt
            1 -> blend(hit,tx,phase(.53,.539))
            2 -> blend(hit,x+10,phase(.472,.509))
            else -> hit-146*linear(.493,.847)
        }
        val by = when (b) {
            0 -> 149-27*jump(.492,.597)-13*jump(.597,.67)-5*jump(.67,.715)-2*jump(.715,.744)
            1 -> blend(149.0,ty+4,phase(.536,.54))
            2 -> blend(149.0,y-3,carry)
            else -> 149.0
        }
        // A franja fica onde caiu, não no referencial do gato. O último
        // ponto puxa a esteira de volta para a esquerda e a enrola na bola.
        val rug = if (b==3) phase(.493,.552) else 0.0
        val end = if (rug>0) 134-156*go(.638,.944) else bx+15-7*carry
        val edge = min(bx,end)
        if (rug>0) {
            val w = (end-edge).roundToInt()
            val h = (3*rug).roundToInt()
            rect(edge,150-h,w,h+1,'a'); line(edge,150-h,end,150-h,'r')
            for (i in 0 until w) if ((edge.roundToInt()+i)%5==0) dot(edge+i,149,'y')
            if (t>.642) sprite(end,150,".iii/iryri/iaroi/.iii")
        } else {
            val loose = min(149.0,by-1+7*carry+3*arc(.492,.597))
            cord(bx,by-3,end,loose,1.5+carry,'r')
        }
        shadow(bx,150,(9-(149-by)*.25).roundToInt().coerceAtLeast(3))
        cat(x,y,tx,ty,paw=paw,crouch=crouch)
        if (b==1 && t>.64) breuLooksBack(x,y-3+2*crouch,1)
        val squash = b==0 && (t in .597.. .605 || t in .67.. .678 || t in .715.. .722)
        sprite(bx,by,when { squash -> "...iiiii/.iirryrrii/iryryryraai/iyryraaryai/.iraaarrai/..iiiiiii"
            sin((if (carry>0 || coil>0) hit else bx)*.38)>0 -> A.ball; else -> A.roll })
        if (b==1 && t>.538) line(tx-1,ty-1,tx+2,ty,'l')
    }

    private fun Stage.mouse(b: Int) {
        val flee = when (b) { 0 -> .558; 1 -> .666; 2 -> .676; else -> .723 }
        val x = incoming(-34.0,105.0,.311)+172*go(flee)
        val first = jump(.439,.515)
        val back = if (b==1) jump(.558,.631) else 0.0
        val reach = if (b==0) jump(.716,.777) else 0.0
        val y = 149-14*first-13*back-9*reach
        val crouch = arc(.404,.439)+arc(.515,.558)+when (b) {
            0 -> arc(.682,.716)+arc(.777,.807)
            1 -> arc(.631,.666)
            2 -> arc(.63,.676)
            else -> .7*arc(.59,.643)
        }
        val body = y-3+2*crouch
        val scoop = if (b==3) hold(.548,.619,.638,.764) else 0.0
        val curl = if (b==3) arc(.548,.619)+arc(.638,.764) else 0.0
        val tx = x-18+35*scoop
        val ty = y-9+4*scoop-19*curl+2*sin(sec*4)*(1-phase(.27,.345)+phase(.783,.854))-
            if (b==1) 7*hold(.646,.69,.77,.867) else 0.0
        cat(x,y,tx,ty,paw=reach,crouch=crouch)
        if (t in .259.. .432 || b==1 && t in .621.. .818 || b==2 && t in .61.. .733)
            breuLooksBack(x,body,1)

        val size = phase(.219,.318)-if (b==3) phase(.718,.781) else 0.0
        if (size<=0) return
        val leap = linear(.345,.409)
        val dash = linear(.415,.552)
        var u = if (t<.345) tx else 87+4*leap+37*dash
        var v = if (t<.345) ty else 140+9*leap-10*parabola(leap)-1.6*bounce(4*dash)
        var dir = 1
        if (t>=.552) when (b) {
            0 -> {
                val distance = 172*go(.552)
                u += distance; v -= 1.6*bounce(distance/11)
            }
            1 -> {
                // Na volta, é Breu quem precisa sair da frente uma segunda vez.
                val turn = linear(.554,.666)
                dir = if (t<.666) -1 else 1
                u = x+23-48*turn
                v -= 1.6*bounce(4*turn+(x-105)/11)
            }
            2 -> {
                val ride = linear(.56,.63)
                dir = if (t<.632) -1 else 1
                u = blend(128.0,x-3,ride)
                v = blend(149.0,body-7,ride)-12*parabola(ride)
            }
            else -> {
                val catch = phase(.556,.619)
                dir = if (t<.734) -1 else 1
                u = if (t<.619) 128-6*catch else tx
                v = if (t<.638) 149.0 else ty+5*(1-phase(.679,.759))
            }
        }
        if (v>142) shadow(u,150,(v-141).roundToInt())
        val tail = phase(.285,.335)-if (b==3) phase(.669,.734) else 0.0
        if (tail>0) cord(u-3*dir,v-1,u-(3+6*tail)*dir,v-2,-2*tail,'c')
        sprite(u,v+6*(1-size),A.mouse,dir,v.roundToInt())
        if (b==3 && t in .619.. .715) line(tx-2,ty,tx+2,ty,'l')
    }

    private fun chaseBank(at: Double) = 133-168*ramp(((at-.478)/.522).coerceIn(0.0,1.0))

    private fun Stage.breuSkip(start: Double, end: Double, height: Double): Double {
        ripple(chaseBank(start)+24,162,(t-start)/.045)
        ripple(chaseBank(end)+24,162,(t-end)/.064)
        val dip = phase(end,end+.014)-phase(end+.014,end+.03)
        return 6*dip-height*jump(start,end)
    }

    private fun Stage.fishing(b: Int) {
        var x = incoming(270.0,133.0,.366)
        var y = 149.0
        var dir = -1
        val cast = phase(.221,.34)
        var tx = x+15+4*cast
        var ty = y-10+23*cast-4*phase(.34,.425)
        var fx = 218-61*phase(.206,.425)
        var fy = 174-12*phase(.224,.425)
        var facing = -1
        var crouch = .65*hold(.296,.348,.42,.468)
        var diving = false
        var look = t in .237.. .45
        ripple(153,162,(t-.34)/.078)
        if (t>=.45) when (b) {
            0 -> {
                val drag = phase(.45,.54)
                val dt = (sec-8.1).coerceIn(0.0,.78)
                val sink = linear(.592,.626)
                val swim = phase(.633,.697)
                x += 10*drag+18*linear(.54,.592)+109*go(.592)
                y += 13*dt/.78-58*dt*(.78-dt)+16*sink*(2-sink)-(9+wave())*swim
                crouch += hold(.485,.525,.526,.54)
                diving = t>=.54
                look = t<.528
                fx = x+24+7*drag
                fy += 6*phase(.45,.522)+8*sink-(12+wave())*swim
                tx = fx-5; ty = fy-4
                if (t>=.629) {
                    dir = 1; facing = 1
                    tx = x-16; ty = y-3
                }
                impact(161,(sec-8.88)/1.38)
                ripple(162,162,(t-.655)/.079)
            }
            1 -> {
                // A ponta acelera a boca por 0,87 s. O peixe sai a 30 px/s
                // na horizontal e a -53 px/s na vertical; volta em 1,2 s.
                val wind = linear(.507,.565)
                val dt = max(0.0,sec-8.475)
                x += 7*hold(.487,.561,.579,.647)-165*go(.655)
                crouch += arc(.465,.532)+.8*arc(.565,.636)
                look = t<.662
                fx += 13.05*wind*wind+30*dt
                fy += 3*phase(.45,.507)-23*wind*wind+20*dt/1.2-58*dt*(1.2-dt)
                val snap = phase(.565,.642)
                tx = blend(152+13.05*wind*wind,x+15,snap)
                ty = blend(158+3*phase(.45,.507)-23*wind*wind,y-11+wave(),snap)-7*arc(.565,.612)
                impact(206,(sec-9.675)/1.34)
            }
            2 -> {
                x = chaseBank(t)
                look = t<.559 || t in .667.. .741
                val raise = phase(.45,.529)
                val tease = jump(.551,.633)+jump(.664,.738)+jump(.772,.835)+jump(.864,.917)
                tx = x+19-4*raise-3*tease
                ty = 158-14*raise-5*tease
                // Só a primeira arrancada ainda tem aceleração na pista.
                fx = if (t in .551.. .633) blend(chaseBank(.551),chaseBank(.633),linear(.551,.633))+24 else x+24
                fy += 5*arc(.461,.551)+breuSkip(.551,.633,22.0)+breuSkip(.664,.738,18.0)+
                    breuSkip(.772,.835,13.0)+breuSkip(.864,.917,9.0)
            }
            else -> {
                // Troca de lado por baixo da lâmina, não um giro visível do peixe.
                val vault = linear(.541,.64)
                x -= 47*vault+119*linear(.64,1.0)
                y -= 32*parabola(vault)
                crouch += arc(.503,.541)+arc(.64,.68)
                tx = x+19; ty = y+9-20*phase(.45,.507)+5*parabola(vault)
                look = t<.483 || t in .658.. .73
                fx += -50*phase(.48,.559)+43*linear(.559,.622)+124*linear(.622,1.0)
                fy += 12*hold(.45,.483,.518,.559)-13*jump(.559,.622)+
                    6*arc(.622,.659)+(2+wave())*phase(.662,.706)
                if (t>.504) facing = 1
                ripple(107,162,(t-.559)/.053); impact(150,(sec-9.33)/1.31)
            }
        }
        breach(fx,fy,facing)
        cat(x,y,tx,ty,dir,wet=diving,crouch=crouch)
        if (look) breuLooksBack(x,y-3+2*crouch,dir)
    }

    // Uma espinha só, inclusive para os passageiros. Em s=0 fica a cabeça,
    // em s=1 a ponta fria. A crista quente e o seu reflexo percorrem o corpo.
    private fun boneX(x: Double, s: Double, loop: Double) =
        x+blend(-46*s, -15*(1-cos(2*PI*s))+14*s*s*s*s*s*s,loop)
    private fun boitaWave(s: Double, time: Double) = -3.1*(1+sin(10*s-time*4.2))*sin(PI*s)
    private fun Stage.boneY(y: Double, s: Double, loop: Double, arch: Double, tail: Double) =
        y+blend(boitaWave(s,sec)-arch*sin(PI*s),10*sin(2*PI*s)-2*s,loop)+tail*s*s*s

    private fun Stage.serpent(x: Double, y: Double, loop: Double = 0.0, arch: Double = 0.0,
                              cold: Double = 0.0, tail: Double = 0.0, ember: Boolean = true,
                              relight: Double = 0.0, water: Boolean = false) {
        focus(x,y-5)
        // O reflexo fica atrás de TODAS as voltas. A brasa só aquece a escama
        // alcançada pela frente de fogo e não ilumina o chão debaixo do lago.
        for (j in 36 downTo 0 step 4) {
            val s = j/36.0
            val xx = boneX(x,s,loop)
            val yy = boneY(y,s,loop,arch,tail)
            val dark = s>1-cold && s<=1-relight
            if (water || yy>151) {
                wake(xx,yy,9,if (dark) 'b' else if (sin(sec*7-15*s)>0) 'y' else 'o')
            } else {
                shadow(xx,150,if (yy<141) 4 else 6)
                if (!dark && yy>141) {
                    line(xx-2,150,xx+1,150,if (sin(sec*7-15*s)>0) 'o' else 'a')
                    dot(xx,151,'r')
                }
            }
        }
        for (j in 36 downTo 1) {
            val s = j/36.0
            val xx = boneX(x,s,loop)
            val yy = boneY(y,s,loop,arch,tail)
            val dark = s>1-cold && s<=1-relight
            val heat = .5+.5*sin(sec*7-15*s)
            if (j%6==3 && !dark && j>=6 && yy<165) sprite(xx,yy-2-heat*2,A.hot,clip=162)
            sprite(xx,yy,when { dark -> A.scaleCool; heat>.72 -> A.coalGlow; else -> A.scale },clip=162)
            if (j==36 && ember) sprite(xx,yy-3,if (dark) A.coal else A.flame,clip=162)
        }
        sprite(x-3,y-7+sin(sec*9),A.crest,clip=162)
        sprite(x,y,A.snake,clip=162)
        if (sin(sec*5)>.45 && y<=162 && loop<.75) {
            line(x+5,y-3,x+8,y-3,'o'); dot(x+9,y-4,'r'); dot(x+9,y-2,'r')
        }
    }
    private fun Stage.embers(b: Int) {
        val curl = if (b==0) hold(.458,.592,.66,.805) else 0.0
        val sink = if (b==3) phase(.558,.854) else 0.0
        val x = incoming(-36.0,134.0,.375) + if (b==3) -20*phase(.558,.712) else 164*go(.66)
        val blow = if (b==0) arc(.58,.643) else 0.0
        val y = 149-9*curl+32*sink+1.5*blow
        val dip = 19*hold(.223,.347,.362,.452)+if (b==3) 21*phase(.465,.577) else 0.0
        val extinguish = .69*phase(.301,.448)
        val cold = when (b) {
            0 -> extinguish*(1-phase(.738,.782))
            1 -> extinguish*(1-phase(.49,.73))
            2 -> extinguish*(1-phase(.585,.759))
            else -> extinguish+.31*sink
        }
        val relight = if (b==0) phase(.62,.77) else 0.0
        impact(75,(t-.301)/.10)
        if (b==2) {
            // A testa rompe a lâmina sob a ponta. O peixe cede ao peso e
            // torna a subir; a brasa viaja presa a ele, inclusive no mergulho.
            val fishX = 88-122*go(.61)
            val fishY = 176-15*phase(.463,.553)+2*arc(.559,.588)-3*arc(.588,.695)+21*phase(.737,.891)
            breach(fishX,fishY,-1)
            ripple(88,162,(t-.506)/.102)
            if (t>=.531) {
                val q = linear(.531,.559)
                sprite(fishX,if (q<1) 146+8*q*q else fishY-7,A.coal,clip=162)
            }
        }
        serpent(x,y,curl,3.0,cold,dip,b!=2 || t<.531,relight)
        if (blow>0) {
            val tip = x+6+8*phase(.58,.62)
            line(x+5,y-3,tip,y-5,'o'); line(x+6,y-3,tip,y-4,'f')
            if (blow>.55) sprite(tip,y-3,A.amber)
        }
        if (b==1 && t>=.49 && t<.73) {
            val s = 1-cold
            sprite(boneX(x,s,0.0),boneY(y,s,0.0,3.0,dip)-4,A.flame)
        }
        if (b==3) {
            impact(88,(t-.53)/.10)
            impact(115,(t-.6874)/.10)
            ripple(111,162,(t-.766)/.175)
        }
    }

    // Fora do contato não somar o sobe-e-desce da escama: a ave conserva
    // o impulso entre dois pontos do dorso, amostrados na partida e chegada.
    private fun Stage.boitaHop(x: Double, y: Double, from: Double, to: Double,
                               a: Double, end: Double, height: Double) {
        val q = linear(a,end)
        val s = blend(from,to,q)
        val base = if (q<=0 || q>=1) x else 131+167*blend(
            ramp(((a-.663)/.337).coerceAtLeast(0.0)),ramp((end-.663)/.337),q)
        val perch = if (q<=0 || q>=1) boitaWave(s,sec) else
            blend(boitaWave(from,a*16),boitaWave(to,end*16),q)-height*parabola(q)
        chick(base-46*s,y+perch-6,q>.04 && q<.86)
    }
    private fun Stage.hatch(b: Int) {
        val x = pass(131.0,.344,.663)+17*go(.663)
        val curl = hold(.344,.45,.595,.662)
        val nod = if (b==1) 2*arc(.658,.694) else 0.0
        val y = 149-9*curl+nod
        val ex = incoming(260.0,116.0,.344)
        val raft = b==2
        val fall = linear(.584,.619)
        val slide = 16*(t-.574).coerceAtLeast(0.0)
        val u = ex+(if (raft) 23 else -22)*slide
        val v = 149-5*phase(.344,.45)+18*fall*fall+2*arc(.619,.654)+
            wave()*phase(.619,.666)+if (raft) 0.0 else 10*phase(.66,.767)
        if (t<.601) shadow(u,150,7) else wake(u,v,10)
        serpent(x,y,curl)
        ripple(if (raft) 133 else 100,162,(t-.619)/.113)
        val crack = phase(.43,.508)
        val rise = phase(.471,.551)
        if (rise>0) {
            val start = 144.0-3*rise
            val flight = linear(.563,.658)
            val roof = if (t<.551) (v-3).roundToInt() else 162
            when {
                raft -> chick(u,v-3*rise,t in .584.. .64,clip=roof)
                b==0 -> {
                    val flap = linear(.563,.703)
                    chick(ex+151*go(.563),start-35*flap*(2-flap)+3*sin(sec*5)*flap,rise>.85,clip=roof)
                }
                b==1 -> chick(blend(ex,x+2,flight),blend(start,y-11,flight)-19*parabola(flight),
                    flight>0 && flight<.95,clip=roof)
                t<.658 -> chick(blend(ex,x-46*.62,flight),
                    blend(start,143+boitaWave(.62,.658*16),flight)-20*parabola(flight),
                    flight>0 && flight<.94,clip=roof)
                t<.726 -> boitaHop(x,y,.62,.42,.675,.715,6.0)
                t<.794 -> boitaHop(x,y,.42,.25,.736,.784,8.5)
                else -> boitaHop(x,y,.25,.15,.803,.857,10.75)
            }
        }
        sprite(u,v,when { crack<.12 -> A.egg; crack<.82 -> A.crack; else -> A.shell },clip=162)
        if (crack<.12) {
            val angle = (ex-116)/4
            dot(ex+2*sin(angle),v-4+2*cos(angle),'h')
        }
    }

    private fun Stage.bridge(b: Int) {
        val coast = incoming(-26.0,150.0,.419)+24*(t-.419)
        val x = coast+146*go(if (b==3) .672 else .743)
        val sea = 162+wave()
        val y = sea+if (b==1) 24*hold(.478,.582,.694,.841) else 0.0
        val arch = when (b) {
            0 -> 25*hold(.451,.568,.758,.899)
            2 -> 9*arc(.452,.541)
            else -> 0.0
        }
        // A ponta vai por baixo da proa antes de erguer o casco.
        val scoop = phase(.453,.501)
        val load = linear(.522375,.538)
        val tail = when (b) {
            1 -> 8*hold(.451,.523,.685,.785)
            2 -> (6*scoop-8*load*load)*(1-phase(.538,.616))
            3 -> 6*(scoop-phase(.51,.564))
            else -> 0.0
        }
        val nose = coast-55-55*ramp(1-linear(.0,.419))
        val deck = phase(.501,.714)
        val board = phase(.46,.522375)
        val land = .6376995
        val air = 16*(t-.538).coerceAtLeast(0.0)
        val drift = 16*(t-land).coerceAtLeast(0.0)
        val u = when (b) {
            3 -> blend(nose,x-46,board)+46*deck
            2 -> nose+9*board+40*air-18*drift
            else -> nose+187*go(.48,.991)
        }
        val v = when (b) {
            2 -> {
                // Impulso de 64 px/s. O papel abre na descida: arrasto
                // proporcional à velocidade, constante de tempo de 0,30 s.
                val rise = min(air,64/115.0)
                val down = air-rise
                if (t<land) sea-8*load*load-64*rise+57.5*rise*rise+
                    34.5*(down-.30*(1-exp(-down/.30)))
                else sea+2*arc(land,land+.037)-arc(land+.037,land+.078)
            }
            3 -> blend(sea,boneY(y,1-deck,0.0,0.0,tail)-6-5*phase(.639,.714),board)
            else -> sea
        }+1.5*arc(.419,.46)
        wake(u,v,15)
        val behind = b==0 && u<x-22
        if (behind) sprite(u,v,A.boat,clip=163)
        serpent(x,y,arch=arch,tail=tail,water=true)
        if (!behind) sprite(u,v,A.boat,clip=163)
        ripple(101,162,(t-.419)/.095)
        if (b==1) {
            ripple(129,162,(t-.504)/.123)
            ripple(157,162,(t-.765)/.126)
        }
        if (b==2) impact(173,(t-land)/.0875)
    }

    // Os pés são virados, não a marcha. O olhar muda independentemente dos
    // calcanhares; mão e carga atravessam o tronco juntas quando ele se vira.
    private fun Stage.curupira(x: Double, y: Double, look: Int, hx: Double, hy: Double,
                               ride: Double = 0.0, kick: Double = 0.0, run: Double = x, squat: Double = 0.0) {
        val hip = y-6+2*squat
        val bob = abs(sin(run*PI/7))*(1-ride)
        focus(x,hip-6-bob)
        if (ride<.9) shadow(x,150,(11-(149-y)*.28).roundToInt().coerceAtLeast(4))
        val swing = sin(run*PI/7)*(1-ride)
        arm(x+look,hip-4-bob,x-4*look+2*swing,hip-1+ride-abs(swing),'j')
        val seated = ((ride-.8)*5).coerceAtLeast(0.0)
        for (i in 0..1) {
            val s = stride(run+i*7)
            val step = if (i==1) kick else 0.0
            val u = x+blend(plant(s),i*5-2.0,ride)*(1-step)+step*6+3*seated
            val v = y-lift(s)*(1-ride)-abs(step)*3
            if (seated>0) {
                val knee = blend(x+i*2-1,u+1,seated)
                arm(x+i*2-1,hip,knee,hip+1,'j')
                arm(knee,hip+1,u,v-1,'j')
            } else arm(x+i*2-1,hip,u,v-1,'j')
            sprite(u-1,v,if (step>.3) A.heel else A.backFoot)
        }
        sprite(x,hip+1-bob,A.ranger,look)
        arm(x-look,hip-4-bob,hx,hy,'j')
    }

    private fun Stage.tracks(b: Int) {
        val approach = incoming(-36.0,133.0,.401)
        val retrace = if (b==2) 56*phase(.459,.667) else 0.0
        val x = approach-retrace+when (b) {
            1 -> 176*go(.474)
            2 -> 190*go(.707)
            else -> 148*go(.664)
        }
        val turn = phase(.343,.394)-when (b) {
            1 -> phase(.565,.643)
            2 -> phase(.674,.742)
            else -> phase(.653,.732)
        }
        val stoop = when (b) {
            2 -> hold(.46,.502,.638,.696)
            3 -> arc(.535,.627)
            else -> 0.0
        }
        val gesture = when (b) {
            0 -> 7*arc(.539,.684)
            1 -> 5*arc(.47,.571)
            2 -> 2*phase(.729,.782)
            else -> 4*arc(.482,.561)
        }
        val reach = if (b==2) 7+3*phase(.636,.671) else 7.0
        val hx = x+reach*(1-2*turn)
        val cross = if (b==2) arc(.673,.744) else 0.0
        val hy = 141+5*stoop-4*arc(.352,.456)-gesture+6*cross
        curupira(x,149.0,if (turn>.5) -1 else 1,hx,hy,squat=stoop)
        for (i in 0..3) {
            // 3,5 + 14k é o tornozelo de apoio. A marca nasce sob a sola;
            // o caule só sai depois de a ponta dos dedos deixar a pegada.
            val ox = 73.5+14*i
            val passed = approach-ox
            if (passed< -3.5) continue
            val grow = ((passed-4)/12).coerceIn(0.0,1.0)
            if (grow<1) {
                line(ox-2,149,ox+1,149,'k'); dot(ox-4,149,'j')
                dot(ox-2,148,'h')
            }
            if (grow<=0) continue
            val gust = .53+i*.024
            val fly = if (b==0) go(gust,.887+i*.033) else 0.0
            val bow = if (b==3) arc(.588+(3-i)*.016,.768+(3-i)*.016) else 0.0
            val tall = if (b==3) 15*phase(.462,.568+i*.014) else 0.0
            val shrink = when (b) {
                0 -> phase(gust+.048,gust+.195)
                3 -> phase(.793+i*.012,.92+i*.012)
                else -> 0.0
            }
            // Na colheita não há atração à distância: a mão chega primeiro.
            val held = b==2 && 126-retrace<=ox
            val pick = if (held) ((ox-126+retrace)/3.5).coerceIn(0.0,1.0) else 0.0
            // Uma fila, não quatro molas atadas ao herói. Entre dois saltos
            // cada raiz fica plantada; o caule cede e recupera a altura.
            val n = if (b==1) ((t-.551-(3-i)*.005)/.047).coerceAtLeast(0.0) else 0.0
            val hop = ((pitch(n)-.105)/.79).coerceIn(0.0,1.0)
            val fold = if (n==0.0) 0.0 else max(0.0,1-abs(pitch(n)-.948)*17)
            val u = if (held) hx else ox+19*(floor(n)+hop)
            val v = if (held) blend(149.0,hy,pick) else 149-5.5*parabola(hop)
            val fan = (i-1.5)*3.0
            val h = (8+tall-10*bow-2*fold-5*cross+(if (i==1 || i==2) 3 else 0)*pick)*grow*(1-shrink)
            val lean = 1.35*sin(sec*3+i)*grow
            val bend = when (b) {
                0 -> blend(lean,4.0,phase(gust-.052,gust))-6*arc(gust,gust+.069)-4*phase(gust,gust+.108)
                1 -> lean-2*parabola(hop)
                2 -> blend(lean,fan,pick)
                else -> lean+(15-i)*bow
            }
            if (h>.4) {
                val mid = u+bend*(.5-.29*bow)
                val joint = v-h*(.5+.23*bow)
                line(u,v,mid,joint,'m'); line(u+1,v,mid+1,joint,'g')
                line(mid,joint,u+bend,v-h,'m'); line(mid+1,joint,u+bend+1,v-h,'g')
                sprite(u+bend,v-h+5+7*(1-grow+shrink),A.twig,clip=v.roundToInt())
                if (n>0) {
                    shadow(u,150,5); line(u-2,v,u+1,v,'k'); dot(u+2,v-1,'j')
                }
            }
            val bloom = phase(.369+i*.022,.443+i*.022)
            if (bloom>0 && (b==0 || h>.4)) {
                val free = b==0 && t>=gust
                val px = if (free) ox+4+186*fly else u+bend
                val py = if (free) 141-fly*(51-i*6)+4*fly*sin(sec*5+i)-8*phase(gust,gust+.086)
                    else v-h+5*(1-bloom)+7*shrink
                sprite(px,py,if (bloom<.55) A.bud else A.yellow,clip=v.roundToInt())
            }
        }
    }

    private fun Stage.acorn(b: Int) {
        val climb = if (b==3) linear(.505,.582) else 0.0
        val pick = if (b==1) phase(.48,.605) else 0.0
        val germ = if (b==1) phase(.587,.755) else 0.0
        val set = if (b==0 || b==2) arc(.411,.49) else 0.0
        val kick = if (b==0 || b==2) hold(.49,.516,.528,.582)-.74*set else 0.0
        val palm = if (b==1 || b==3) arc(.398,.483) else 0.0
        val tuck = when (b) {
            1 -> hold(.451,.48,.485,.56)
            3 -> arc(.45,.505)+arc(.582,.62)
            else -> arc(.45,.51)
        }
        val bend = hold(.342,.424,.45,.539)+.6*tuck
        val drive = if (b==3) 151*go(.582) else 176*go(.605)
        val x = incoming(-36.0,105.0,.399)+13*climb+drive
        // O desenho de lado tem uma linha a menos entre a pista e a sola.
        val roll = if (b==3) .5-.5*cos(drive*PI/7) else 0.0
        val y = 149-10*climb-14.4*parabola(climb)+roll
        val hx = x+6+2*bend+2*pick-5*kick-7*set-3*parabola(climb)
        val hy = y-8+min(4.0,4*bend)-3*pick+2*germ-4*parabola(climb)-5*set-4*palm
        val ox = incoming(267.0,118.0,.444)
        val elapsed = 13*(t-.516).coerceAtLeast(0.0)
        val drift = 13*(t-.587).coerceAtLeast(0.0)
        val drop = linear(.516,.587)
        val u = when (b) {
            0 -> ox+33*elapsed-7*13*max(0.0,t-.615)-4*13*max(0.0,t-.711)
            1 -> blend(ox,hx+4,pick)
            2 -> ox+36*elapsed-15*drift
            else -> ox+drive
        }
        val v = when (b) {
            0 -> 149-24*jump(.516,.615)-9*jump(.615,.676)-3*jump(.676,.711)-.8*jump(.711,.729)
            1 -> blend(149.0,hy+3,pick)
            2 -> 149+13*drop-12.25*parabola(drop)+wave()*phase(.587,.63)+
                3*arc(.587,.624)-arc(.624,.67)
            else -> 149.0
        }
        if (b==2) {
            shadow(u,150,(8*(1-drop)).roundToInt())
            if (v>=154) wake(u,v,min(10,((v-154)*1.25).roundToInt()),'y')
            impact(151,(t-.587)/.108)
        } else shadow(u,150,(8-(149-v)*.2).roundToInt().coerceAtLeast(3))
        // Um quarto de volta por ~7 px. Após o salto, a superfície superior
        // passa para a frente sob o pé, ao contrário da pista na caminhada.
        val spin = if (b==1 && t>=.444 || b==2 && drop>=1) 0 else ((u-118)/7).roundToInt().mod(4)
        curupira(x,y,1,hx,hy,ride=.78*parabola(climb),kick=kick,
            run=if (b==3) x-13*climb-2*drive else x,squat=bend)
        if (germ>0) {
            stem(u,v-8,12*germ,2.0,A.twig)
            if (germ>.83) sprite(u+2,v-20,A.bud,clip=(v-25+5*germ).roundToInt())
        }
        sprite(u,v,when (spin) { 0 -> A.nut; 2 -> A.nutDown; else -> A.nutSide },
            if (spin==1) -1 else 1,if (b==2) 162 else 233)
        if (pick>0) line(hx,hy,hx+2,hy+1,'h')
    }

    // Vela de folhas costurada ao tronco. O bordo convexo e a nervura
    // saem do mesmo nó; a retícula viaja com o pano, nunca com o fundo.
    private fun Stage.ipeSail(x: Double, y: Double, top: Double, height: Double, wind: Double) {
        val rows = (height-5).roundToInt()
        if (rows<3 || wind<=0) return
        for (j in 0..rows) {
            val d = j.toDouble()/rows
            val mast = blend(top,x,d)
            val edge = (wind*(11*parabola(d)+6*d)).roundToInt()
            val yy = y-height+j
            for (i in 0..edge) {
                val dye = when {
                    i==0 || i==edge || j==rows -> 'i'
                    i==edge-1 || i==edge/2 -> 'f'
                    i*2>edge && (i+j)%3==0 -> 'm'
                    else -> 'g'
                }
                dot(mast+i,yy,dye)
            }
        }
    }
    private fun ipeGrowth(at: Double): Double {
        val q = ((at-.452)/(.616-.452)).coerceIn(0.0,1.0)
        return q*q*(3-2*q)
    }
    private fun Stage.walkingTree(b: Int) {
        val touch = .561
        val leap = if (b==0) linear(.515,.588) else 0.0
        val mount = if (b==1) linear(.501,touch) else 0.0
        val sail = if (b==2) phase(.559,.677) else 0.0
        val bow = if (b==3) arc(.577,.757) else 0.0
        val grow = if (b==0) phase(.567,.71) else ipeGrowth(t)
        val carried = if (b==1) hold(.327,.377,.478,.501) else hold(.327,.377,.499,.515)
        val raised = hold(.379,.435,.461,.513)
        val sprig = hold(.407,.465,.505,.582)
        val travel = when (b) {
            0 -> 157*go(.626)
            1 -> 158*go(.611)
            2 -> 18*18*(t-.517).coerceAtLeast(0.0)
            else -> 156*go(.747)
        }
        val x = incoming(-36.0,98.0,.36)+when (b) {
            0 -> 42*leap+travel
            1 -> travel
            2 -> 163*go(.647)
            else -> -14*phase(.543,.629)+179*go(.791)
        }
        val u = incoming(261.0,111.0,.355)+travel
        val drop = if (b==2) linear(.529,.5554) else 0.0
        val afloat = if (b==2) phase(.5554,.593) else 0.0
        val v = 149-8*raised+13*drop*drop+wave()*afloat+if (b==2) 2*arc(.5554,.593) else 0.0
        val h = 7+20*grow+3*sprig-11*bow
        val top = u+(1.6*sin(sec*3)-7*sail)*grow-8*bow-2*sprig
        val seat = v-14*grow+if (b==1) 2*arc(touch,.602) else 0.0
        // Até o quadril encostar não acompanhar o galho em crescimento.
        val landing = if (mount<1) 149-14*ipeGrowth(touch) else seat
        val y = blend(149.0,landing+5,mount)-16.8*parabola(mount)-24.8*parabola(leap)
        val squat = arc(.333,.388)+when (b) {
            0 -> arc(.48,.515)+arc(.588,.629)
            1 -> arc(.469,.501)
            else -> 0.0
        }
        val waveBack = if (b==0) hold(.586,.623,.714,.768) else 0.0
        val welcome = if (b==3) hold(.577,.66,.791,.853) else 0.0
        val waveOff = if (b==2) arc(.541,.663) else 0.0
        val hx = blend(x+6-13*waveBack+2*welcome,u-3,carried)
        val hy = blend(y-8-4*waveBack-5*welcome-7*waveOff,v-3,carried)
        shadow(u,150,((14-4*raised)*(1-drop)).roundToInt())
        if (v>=154) wake(u,v,min(16,((v-154)*2).roundToInt()),'g')
        if (b==2) ripple(123,162,(t-.5554)/.091)
        val strideWeight = (1-raised)*(1-drop)
        for (i in -1..1) {
            val s = stride(u+1+7*i)
            val foot = u+i*(5+3*afloat)+plant(s)*strideWeight
            val fy = min(162.0,v-lift(s)*strideWeight-abs(i)*(2*raised+afloat))
            line(u,min(162.0,v-6),foot,fy,'k'); line(foot,fy,foot+2,fy,'j')
            if (afloat>0) line(u,162,foot,fy,'k')
        }
        if (b==1 && grow>0) {
            val reach = 16*phase(.452,.527)
            line(u,seat-2,u-reach,seat,'k'); line(u,seat-1,u-reach,seat+1,'j')
        }
        ipeSail(u,v,top,h,sail)
        line(u,v-3,top,v-h,'j'); line(u-1,v-3,top-1,v-h,'k')
        if (b==3 && t>=.593 && t<.657) chick(top,v-h+1-7*phase(.593,.657),false,-1)
        for (i in -1..1) {
            val branch = top+i*9*grow*(1-.4*sail)+i*(2*bow+3*sprig)
            val end = v-h+abs(i)*5*grow-i*3*bow
            line(u,v-h*.55,branch,end,'k'); line(u+1,v-h*.55,branch+1,end,'j')
            sprite(branch,end+2,A.leaves,clip=v.roundToInt())
            if (grow>.11) sprite(branch,end,A.yellow,clip=(end-6+7*grow).roundToInt())
        }
        val look = if (waveBack>.5 || b==3 && t>.814 && t<.865) -1 else 1
        curupira(x,y,look,hx,hy,ride=if (b==1) phase(.501,.549) else .73*parabola(leap),
            run=x-42*leap,squat=squat)
        if (b==3 && t>=.657) {
            // O galho se abre em primeiro plano; a ave sai de trás das folhas,
            // pousa no pulso e só depois parte. Os pés e a mão dividem o apoio.
            val land = linear(.663,.733)
            val away = linear(.791,.995)
            val bx = if (t<.791) blend(top,hx,land) else 92-122*away
            val by = if (t<.791) blend(v-h-6,hy-2,land)-10*parabola(land)
                else 134-34*away*(2-away)+3*away*sin(sec*5)
            chick(bx,by,(land>0 && land<.93) || away>0,-1)
        }
    }

    // Faixas de luz na água, não um halo no céu. A janela, a ponta da
    // antena e o patamar da casa são pontos de montagem da própria concha.
    // Vidro, água e mariposa usam a mesma intensidade. A retícula viaja com a luz.
    private fun Stage.beacon(x: Double, power: Double) {
        val beam = (power*15).roundToInt()
        for (j in 0..3) {
            val w = beam*(4-j)/6
            val u = x+1.6*sin(sec*3+j*1.4)
            for (i in -w until w) if ((i+j) and 3 != 1) dot(u+i,164+2*j,if (j<2) 'f' else 'y')
        }
    }
    private fun Stage.antenna(y: Double) = y-12+1.2*sin(sec*3+1)
    private fun Stage.snail(x: Double, y: Double, dim: Double = 0.0, watch: Double = 0.0,
                            bend: Double = 0.0) {
        focus(x,y-10)
        wake(x,y,19)
        beacon(x-2,(1-dim)*(1-phaseDepth(y)))
        for (i in 0..1) {
            val tip = x+5+i*6+watch*2
            val h = if (i==1) antenna(y)+bend else y-11+1.2*sin(sec*3)+bend*.35
            if (h<162) {
                val wet = ((162-h)/(y-4-h)).coerceIn(0.0,1.0)
                val root = blend(tip,x+6,wet)
                line(root,min(162.0,y-4),tip,h,'i')
                line(root+1,min(162.0,y-4),tip+1,h,'m')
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
        // Fora da coluna de luar, dá para ler a troca de dono do reflexo.
        val x = incoming(-26.0,117.0,.415)+50*(t-.415)+134*go(.689)
        val launch = phase(.471,.631)
        val dive = if (b==2) 23*hold(.492,.574,.617,.715)-2*arc(.461,.492)-2*arc(.715,.761) else 0.0
        val y = 162+wave()+dive
        val dark = phase(.388,.442)-when (b) {
            1 -> 0.0; 2 -> phase(.678,.727); else -> phase(.482,.546)
        }
        val look = -1.4*hold(.276,.366,.472,.566)+when (b) {
            0 -> -.8*hold(.504,.577,.66,.758); 2 -> 0.0; else -> launch
        }
        val bend = -2*arc(.275,.407)+when (b) {
            3 -> -3*arc(.54,.631)+3*arc(.631,.668)+launch
            1 -> -3*launch
            else -> 1.8*arc(.422,.49)
        }
        val land = phase(.294,.388)
        val mx = blend(incoming(262.0,115.0,.393),x-2,land)
        val my = blend(103+5*sin(sec*4)+39*phase(.16,.365),y-12,land)
        val u = when (b) {
            0 -> mx-315*go(.473)
            1 -> mx+(30+4*sin(sec*3))*launch
            2 -> mx+10*cos(sec*2.6)*hold(.473,.568,.675,.793)
            else -> blend(mx,x+11+2*look,launch)
        }
        val v = when (b) {
            0 -> my-42*launch+4*sin(sec*4)*launch
            1 -> my-14*launch+3*sin(sec*4)*launch
            2 -> my-dive-16*arc(.47,.793)-8*phase(.68,.793)
            else -> blend(my,antenna(y)+bend-1,launch)-15*arc(.471,.631)
        }
        if (b==2) {
            ripple(117+50*(.50-.415),162,(t-.50)/.115)
            ripple(117+50*(.634-.415)-2,162,(t-.634)/.113)
        }
        snail(x,y,dark,look,bend)
        if (b==1) beacon(u,.72*phase(.473,.55))
        butterfly(u,v,b==1 && t>.473,t in .388.. .471 || b==3 && t>=.631 || b==2 && t>=.793)
    }
    // Distância em pixels, tempo em segundos: g = 114 px/s². O relógio de
    // cada gota sobrevive ao telhado móvel e ao desaparecimento da nuvem.
    private fun dropTime(distance: Double) = (sqrt(25+228*distance)-5)/114
    private fun Stage.drip(x: Double, y: Double, age: Double, surface: Double) {
        val contact = dropTime(surface-y)
        if (age<contact) {
            val h = y+age*(5+57*age)
            line(x,max(y,h-3),x,h,'l'); dot(x,h,'w')
        } else {
            val ring = (age-contact)*18
            if (ring<5) {
                dot(x-ring,surface,'l'); dot(x+ring,surface,'l')
                if (ring<2) dot(x,surface-1,'w')
            }
        }
    }
    private fun Stage.leak(b: Int) {
        val duration = tales[19].seconds
        fun at(q: Double, a: Double, end: Double) = ((q-a)/(end-a)).coerceIn(.0,1.0)
        fun ease(q: Double, a: Double, end: Double): Double {
            val u = at(q,a,end)
            return u*u*(3-2*u)
        }
        fun house(q: Double) = 106-137*ramp(1-at(q,.0,.39))+46*(q-.39)+147*ramp(at(q,.60,1.0))
        fun cloud(q: Double): Double {
            val before = 104+168*ramp(1-at(q,.0,.391))
            val roof = blend(before,house(q)-2,ease(q,.28,.38))
            return when (b) {
                0 -> roof-327*ramp(at(q,.463,1.0))
                1 -> roof-332*ramp(at(q,.52,1.0))
                2 -> roof+6*sin((q-.569)*duration*6)* (ease(q,.557,.59)-ease(q,.72,.779))
                else -> roof+15*ease(q,.458,.52)+15*ease(q,.587,.752)
            }
        }
        fun height(q: Double) = 121+.8*sin(q*duration*3.2)+when (b) {
            2 -> 30*(ease(q,.48,.584)-ease(q,.747,.86))
            3 -> -7*ease(q,.59,.762)
            else -> 0.0
        }
        val x = house(t)
        val y = 162+wave()
        val u = cloud(t)
        val v = height(t)
        val end = when (b) { 0 -> .89; 1 -> .49; 2 -> .472; else -> .486 }
        // A primeira interseção com uma das águas do telhado fica guardada
        // na trajetória, não no frame. A telha recebe uma pequena coroa de água.
        for (i in -2..2) {
            val age = pitch(sec/1.2+i*.2)*1.2
            val birth = (sec-age)/duration
            if (birth<0 || birth>end) continue
            val px = cloud(birth)+3*i
            val py = height(birth)
            var hit = dropTime(142-py)
            repeat(3) {
                val time = birth*duration+hit
                val slope = abs(px-house(time/duration)+2).coerceAtMost(5.0)
                hit = dropTime(142+.8*sin(time*3.2)+.8*slope-py)
            }
            val offset = px-house(birth+hit/duration)+2
            if (abs(offset)<=5 && age>=hit) {
                val a = (age-hit)/.35
                if (a<1) {
                    val ledge = x-2+offset
                    val roof = y-20+.8*abs(offset)
                    for (side in -1..1 step 2) dot(ledge+side*3*a,roof-1.75*parabola(a),'w')
                }
            } else drip(px,py,age,162.0)
        }
        val tug = if (b==3) 2.5*arc(.571,.603)-4*phase(.603,.734) else 0.0
        val watch = -hold(.392,.474,.474,.52)+when (b) {
            3 -> phase(.46,.52); 0 -> -phase(.46,.61); else -> -1.3*phase(.47,.562)
        }
        val wet = .74*phase(.344,.436)-.74*when (b) {
            2 -> phase(.597,.733); else -> phase(.537,.691)
        }
        snail(x,y,wet,watch,tug)
        if (b==1) {
            val h = 13*phase(.51,.691)
            val sway = 2+1.6*sin(sec*3)
            stem(x-2,y-20,h,sway,A.bulb)
            if (h>5) {
                val a = x-2+sway*.45
                line(a,y-20-h*.45,a-(h-5)*.55,y-20-h*.68,'m')
                line(a,y-21-h*.45,a-(h-5)*.55,y-21-h*.68,'g')
            }
        } else if (b==3 && t>=.52) {
            val tip = x+11+2*watch
            val depth = antenna(y)+tug
            val age = (t-.52)*duration
            val drop = min(depth,v+age*(5+57*age))
            val tension = phase(.57,.63)
            cord(u,v,tip,drop,3*arc(.582,.667),'l')
            line(u,v,u, min(drop,v+3),'w')
            if (tension<1) dot(tip,drop,'w')
        }
        sprite(u,v,A.cloud)
    }
    // A porta corre para cima; a casinha cruza o batente da direita, coluna
    // por coluna. Depois que o beiral passa, volta a valer o sprite inteiro.
    private fun Stage.hatchCabin(x: Double, y: Double, jamb: Double) {
        if (x+4<=jamb) { sprite(x,y,A.cabin,clip=162); return }
        var i = -4
        var j = -7
        for (c in A.cabin) {
            if (c=='/') { j++; i=-4; continue }
            if (c!='.' && x+i<=jamb) dot(x+i,y+j,c)
            i++
        }
    }
    private fun Stage.backDoor(b: Int) {
        val x = incoming(-34.0,119.0,.378)+53*(t-.378)+157*go(.702)
        val y = 162+wave()
        val retrieve = b==2
        val out = phase(.371,.55)-if (retrieve) phase(.62,.795) else 0.0
        val door = phase(.269,.349)-if (retrieve) phase(.798,.852) else phase(.589,.678)
        val plank = if (retrieve) hold(.302,.37,.786,.843) else hold(.302,.37,.553,.622)
        val launch = if (b==0) phase(.583,.763) else 0.0
        val tow = if (b==1) phase(.558,.684) else 0.0
        val sail = if (b==3) phase(.551,.647) else 0.0
        val away = b==0 || b==3
        val slip = if (away) 166*go(if (b==0) .571 else .609) else 0.0
        val u = x+6-35*out-8*tow-slip-(if (away) 157*go(.702) else 0.0)
        val slope = ((x-5-u)/24).coerceIn(.0,1.0)
        val bob = .8*sin(sec*3.5)*tow+.65*sin(sec*4.2)*sail
        val v = blend(y-4,162.0,slope)+arc(.55,.583)-arc(.583,.61)*.6+bob-
            43*launch+launch*2*sin(sec*5)
        val wet = phase(.523,.55)*(1-3.4*launch).coerceAtLeast(0.0)*(if (retrieve) 1-phase(.62,.661) else 1.0)
        val contact = 119+53*(.55-.378)-29
        ripple(contact,162,(t-.55)/.063)
        if (wet>0) wake(u,149+13*wet,10,'y')
        snail(x,y,watch=-1.6*hold(.249,.349,.647,.824),bend=2*arc(.55,.61)-1.8*tow)
        val h = (door*9).roundToInt()
        if (h>0) {
            rect(x-7,y-2-h,9,h,'k'); line(x-7,y-2-h,x+1,y-2-h,'h')
            line(x-7,y-2-h,x-7,y-2,'o')
        }
        if (plank>0) {
            val a = x-5
            val end = blend(y-3,162.0,plank)
            line(a,y-2,a-24*plank,min(162.0,end+1),'i')
            line(a,y-3,a-24*plank,end,'h')
            for (i in 1..5) if (i*4<24*plank) dot(a-4*i,blend(y-3,162.0,i/6.0),'k')
        }
        if (out<=0) return
        if ((b==1 || retrieve) && u+4<x-6) {
            val slack = (if (retrieve) 1-phase(.577,.62) else 1-tow)*out
            cord(x-6,y-5,u+4,v-3,1.9*slack,'f',162)
            dot(x-6,y-5,'o')
        }
        if (b==0 && t>.538) for (i in -1..1 step 2) {
            val spread = phase(.538,.592)
            val beat = sin((t-.556)*18*12)
            val tip = u+i*8*spread
            line(u,v-3,tip,v-3-2*beat*spread,'o')
            sprite(tip,v-2-2*beat*spread,if (beat>.1) A.wing else A.wingLow,-i)
        }
        if (sail>0) {
            val hSail = 10*sail
            val lean = -3*phase(.591,.692)
            stem(u,v-6,hSail,lean,A.sproutSail)
            line(u,v-7,u+lean-4*sail,v-6-hSail,'m')
        }
        hatchCabin(u,v,x+1)
    }

    // Bruma. A ponta de cada asa fica atrasada em relação ao ombro. O corpo
    // sobe depois da batida; em planeio as pontas fletidas ainda cedem ao ar.
    private fun Stage.beat() = sec*8.3+.53*sin(sec*2.41)
    private fun Stage.heave() = 1.35*sin(beat()-1.13)+2.1*sin(sec*2.27)
    private fun Stage.wing(x: Double, y: Double, strength: Double, far: Boolean, mist: Double) {
        val a = beat()+if (far) .34 else 0.0
        val hinge = x+if (far) 1.0 else -1.0
        val up = sin(a-.4)
        val span = blend(8.0,11+4*(1-abs(up)),strength).roundToInt()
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
        wing(x+2+5*mist,body-7-4*mist,flap,true,mist)
        for (i in 0..3) {
            val s = stride(x+(if (i==1 || i==2) 7.0 else 0.0))
            val a = x+(if (i%2==0) -4 else 5)+(if (i<2) -2 else 0)
            val u = a+plant(s)*ground-tuck*(2+.55*sin(beat()-.3*i))
            val step = if (boots>0 && i>1) 1.0+sin(sec*7+(i-2)*PI) else 0.0
            val v = y-lift(s)*ground-1.5*tuck-step*boots*1.25
            line(a-1,body-2,u-1,v,'i'); line(a,body-2,u,v,'s'); line(a+1,body-2,u+1,v,'i')
            line(u-1,v,u+2,v,'i')
            if (boots>0 && i>1) sprite(u,v+2+5*(1-boots),
                "..iii/.iwlwi/iwwwwli/illlcci/.iiiii",clip=(v+2).roundToInt())
        }
        sprite(x,body,A.tapir)
        val nose = body-4
        cord(x+7,nose-1,tx,ty-1,1.4,'i'); cord(x+7,nose+1,tx,ty+1,1.4,'i')
        cord(x+7,nose,tx,ty,1.4,'c'); dot(tx,ty,'i')
        wing(x-1,body-5,flap,false,mist)
        if (mist>0) {
            val tip = x-3-12*mist
            val h = body-1-(3+6*sin(beat()-.94))*mist
            cord(x-2,body-3,tip,h,1.0,'i')
            cord(x-2,body-4,tip,h-1,1.0,'l')
            sprite(tip,h+1+6*(1-mist),A.puff,clip=(h+1).roundToInt())
        }
    }
    private fun Stage.glide() = incoming(-32.0,94.0,.368)+109*(t-.394)+112*go(.684)
    private fun Stage.pinwheel(b: Int) {
        val brake = arc(.37,.473)
        val blow = arc(.469,.591)
        val pull = if (b==2) phase(.535,.705) else 0.0
        val glance = if (b==1) hold(.542,.625,.716,.823) else 0.0
        val x = glide()-3*brake+31*pull
        val y = 119+heave()*(1-pull)+4*brake-4*blow-17*pull+3*pull*sin(sec*2.5)+6*glance
        val settle = phase(.276,.391)
        val cast = hold(.474,.535,.535,if (b==2) .59 else .56)
        val d = (t-.535)*tales[21].seconds
        // Nos dois lados da soltura o galho passa em (130,106) a (27,-6) px/s.
        val tx = blend(x+12-2*brake+4*pull,122+27*d,cast)
        val ty = blend(y-7-4*blow+4*glance-2*pull,106-6*d,cast)
        val stem = blend(254-354*t,tx,settle)
        val h = blend(96+37*t+5*sin(sec*4),ty,settle)
        bruma(x,y,1-pull,tx,ty)
        val air = (6+sqrt(36+228*49.0))/114
        val after = (d-air).coerceAtLeast(0.0)
        val caught = phase(.682,.841)
        val dive = 15*phase(.746,.858)
        val surfaceX = 130+27*air
        val flying = d>0 && b==0
        val dropped = d>0 && b==1
        val rx = when {
            flying -> 130+27*d
            dropped -> 130+27*min(d,air)+3*(1-exp(-9*after))+39*caught
            else -> stem+8
        }
        val ry = when {
            flying -> 106-17*(1-exp(-d*6/17))-3*arc(.62,.85)
            dropped && d<air -> 106-6*d+57*d*d
            dropped -> 155+3*(1-exp(-23*after))+3*sin(14*after)*exp(-4*after)+dive
            else -> h
        }
        if (dropped && d>=air) {
            ripple(surfaceX,162,after/1.18)
            val rise = phase(.618,.678)
            // A boca do dourado alcança a ponta do ramo antes de levá-lo.
            val fy = blend(174.0,ry+3,rise)
            breach(rx-13-14*(1-rise),fy)
        }
        // O sopro acelera a flor. O raio inferior toca a água em cheio;
        // o arrasto freia o giro. No leque, em vez de girarem em torno de um
        // centro invisível, as flores perdem aos poucos a velocidade tangencial.
        val wind = (tales[21].seconds*(.535-.427))
        val run = (d+wind).coerceIn(0.0,wind)
        val loose = d.coerceAtLeast(0.0)
        val angleTime = when (b) {
            1 -> min(loose,air)+.13*(1-exp(-after/.13))
            3 -> .17*(1-exp(-loose/.17))
            else -> loose
        }
        val spin = .8*min(d+wind,0.0)+.8*run+5*run*run/wind-5.8*wind+10.8*(angleTime-air)
        val split = if (b==3) phase(.535,.576) else 0.0
        val drift = if (b==3) loose else 0.0
        val fan = if (b==3) phase(.535,.797) else 0.0
        if (ry<=162) {
            line(rx-8,ry,rx,ry,'i')
            line(rx-8,ry-1,rx,ry-1,'g')
        }
        for (i in 0..3) {
            val angle = spin+i*PI/2
            val dx = 5*cos(angle)
            val dy = 5*sin(angle)
            val px = if (drift>0) 130+dx+(28+i*3)*drift else rx+dx
            val py = if (drift>0) 106+dy-1.5*(1-exp(-4*drift))+fan*((i-1.5)*15+3*sin(sec*3+i)) else ry+dy
            if (split<1) {
                val tip = ry+dy*(1-split)
                if (ry<=162) line(rx,ry,rx+dx*(1-split),min(162.0,tip),'m')
                else if (tip<162) line(rx+dx*(162-ry)/dy,162,rx+dx,tip,'m')
            }
            sprite(px,py+2,if (i==0) A.amber else A.petal,clip=162)
        }
        if (ry<162 && split<1) {
            val half = (1-split).roundToInt()
            rect(rx-half,ry-half,2*half+1,2*half+1,'o')
        }
    }
    // Arrasto da pena: a velocidade tende a 16,6 px/s com constante de
    // tempo de 350 ms. O golpe do focinho só muda a velocidade inicial.
    private fun plumeFall(age: Double, impulse: Double = .35) =
        16.6*(age-impulse*(1-exp(-age/.35)))

    private fun Stage.plumage(b: Int) {
        val rest = if (b==2) hold(.46,.58,.699,.825) else 0.0
        val x = blend(glide(),115.0,rest)
        val squash = if (b==2) arc(.58,.608)+.65*arc(.677,.707) else 0.0
        val y = blend(124+heave(),150.0,rest)
        val duration = tales[22].seconds
        val tickle = if (b==2) arc(.582,.628)+arc(.63,.676) else 0.0
        val flick = if (b==0) hold(.477,.506,.506,.527) else 0.0
        val lean = if (b==3 || b==1) hold(.434,.46,.46,.505) else 0.0
        val toss = (t-.506)*duration
        val tx = blend(blend(x+12-5*rest+3*tickle,114+41*(t-.46)/.192,lean),118+15.48*toss,flick)
        val ty = blend(blend(y-6+3*rest+1.8*tickle,120.0,lean),112-27.2*toss,flick)
        val glide = incoming(263.0,136.0,.423)
        val glideY = 103+3*sin(sec*4)
        val bird = when (b) {
            0 -> glide+7*phase(.468,.555)-181*go(.594)
            1 -> glide-169*go(.459)
            2 -> glide+phase(.483,.572)-168*go(.766)
            else -> glide+31*phase(.461,.684)-199*go(.773)
        }
        val hop = if (b==2) 3.28*(jump(.607,.639)+jump(.655,.687)) else 0.0
        val by = when (b) {
            0 -> blend(glideY,109.0,hold(.472,.555,.57,.677))+2*arc(.562,.617)
            2 -> blend(glideY,149.0,hold(.457,.569,.687,.754))-hop
            3 -> blend(glideY,159.0,hold(.523,.692,.71,.777))
            else -> glideY-8*arc(.474,.731)
        }
        bruma(x,y,1-rest,tx,ty,tuck=1-rest,squash=squash)
        if (rest>0) shadow(bird,150,(9*rest).roundToInt())
        if (b==3) {
            wake(bird,by,8,'y')
            ripple(155,162,(t-.652)/.088)
        }
        chick(bird,by,b!=2 || t !in .569.. .687,-1)
        if (hop>1.5) line(bird-3,by-5,bird-1,by-5,'i')
        val take = phase(.285,.41)
        val px = blend(glide+4,tx+4,take)+8*arc(.285,.41)*sin(sec*5)
        val py = blend(glideY-1,ty,take)
        when {
            b==0 && t>=.506 -> {
                val flight = .056*duration
                if (t<.562) sprite(122+13*toss/flight,112+plumeFall(toss,flight/(1-exp(-flight/.35))),A.feather)
                else sprite(bird-8,by+3,A.feather)
            }
            b==1 && t>=.507 -> {
                // O cabo fica no focinho enquanto a pluma se abre de lado.
                val curl = arc(.507,.603)
                sprite(tx+5,ty+1+curl,"......iiii/...iiiwwvvi/iiiwwwwvpi/..iivvpi/....iii")
            }
            b==2 && rest>.88 -> sprite(tx+5,ty,"........ii/.....iiiwwi/..iiiwwvvi/iiwwvvpi/ii.iiii")
            b==3 && t>=.46 -> {
                val fall = linear(.46,.652)
                val grip = phase(.692,.71)
                val u = 118+41*fall+6*sin(fall*PI*3)*sin(fall*PI)
                val v = 120+plumeFall(fall*.192*duration)+wave()*arc(.652,.692)
                sprite(blend(u,bird-8,grip),blend(v,by+3,grip),A.feather,clip=162)
            }
            else -> sprite(px,py,A.feather)
        }
    }
    // A nuvem cede de baixo para cima; o topo continua sendo o apoio dos pés.
    private fun Stage.fogStep(x: Double, top: Double, crush: Double, span: Double, spent: Double) {
        val thick = (5-2*crush-6*spent).roundToInt()
        if (thick<0) return
        val edge = top+thick
        if (span==0.0) {
            sprite(x,top+5,A.puff,clip=edge.roundToInt())
            line(x-4,edge,x+4,edge,'i')
            return
        }
        // Só as duas cristas sustentam as patas; a barriga recupera o volume.
        val rim = (edge+2*span).roundToInt()
        val spread = 5*span
        for (side in -1..1 step 2) {
            val cx = x+side*spread
            sprite(cx,top+5,A.puff,clip=rim)
            line(cx-3,rim,cx+3,rim,'i')
        }
        sprite(x,top+5+span,A.puff,clip=rim+span.roundToInt())
    }
    private fun Stage.tired(b: Int) {
        val duration = tales[23].seconds
        val touch = phase(.226,.365)
        val press = phase(.365,.449)
        val start = incoming(-29.0,102.0,.401)+76*(t-.4)+134*go(.667)
        val cloud = blend(incoming(267.0,102.0,.393),start,phase(.309,.365))
        val top = 111+wave()*(1-press)+13*press
        val split = if (b==3) phase(.463,.535) else 0.0
        val spring = if (b==3) arc(.492,.54) else 0.0
        val jump = if (b==3) linear(.54,.604) else 0.0
        val cushion = if (b==3) arc(.604,.646) else 0.0
        val x = start+18*jump
        val shoe = if (b==1) phase(.476,.587) else 0.0
        val wing = if (b==0) phase(.467,.617) else 0.0
        val squeeze = if (b==2) phase(.473,.622) else 0.0
        val fall = if (b==2) max(0.0,(t-.622)*duration) else 0.0
        val land = .622+sqrt(13.0/57)/duration
        val push = arc(.365,.436)+spring+cushion+if (b==2) arc(land,land+.041) else 0.0
        val fly = 1-phase(.313,.393)+when (b) {
            0 -> phase(.47,.581); 1 -> phase(.503,.63); 2 -> 0.0; else -> phase(.673,.739)
        }
        val ascent = when (b) {
            0 -> -23*phase(.487,.724)
            1 -> -19*phase(.556,.827)
            2 -> 13*squeeze+min(13.0,57*fall*fall)
            // A parábola liga apoios separados por 13 px em 0,96 s.
            else -> -13*jump-57*(.064*duration).pow(2)*jump*(1-jump)+2*cushion-15*phase(.673,.848)
        }
        val walk = if (b==2) phase(land+.012,land+.052) else 0.0
        val y = blend(99+heave(),top,touch)+ascent+heave()*phase(.501,.646)*fly
        for (i in -1..1 step 2) {
            val cx = when (b) {
                0 -> cloud+i*5-6*wing
                3 -> if (i==1) cloud+5+13*split-355*go(.679) else cloud-5+5*split-327*go(.54)
                else -> cloud+i*5
            }
            val cy = when (b) {
                0 -> top-10*wing
                1 -> top-2*shoe
                2 -> top+13*squeeze
                else -> if (i==1) top-13*split+2*cushion else top
            }
            val spent = when (b) {
                0 -> wing; 1 -> shoe; 2 -> phase(.57,.663); else -> 0.0
            }
            fogStep(cx,cy,press,split,spent)
        }
        if (b==2 && t in .478.. .705) for (i in -3..3) {
            val age = pitch(sec/1.16+i*.29)*1.16
            val birth = (sec-age)/duration
            if (birth !in .478.. .622) continue
            val q = ((birth-.473)/.149).coerceIn(0.0,1.0)
            val py = 124+13*q*q*(3-2*q)
            drip(102+76*(birth-.4)+i*3,py+2,age,162.0)
        }
        val tuck = (1-touch)+fly*phase(.531,.687)+.85*parabola(jump)
        bruma(x,y,fly,x+12,y-6+2*push-3*arc(.461,.557),walk,tuck,push,wing,shoe)
    }
}
