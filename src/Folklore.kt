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
        Tale("Vento de lado", SACI, "Uma rajada leva o gorro e o Saci vai atrás aos pulos.",
            listOf("Pula até entrar de novo no gorro", "Corre de gorro na mão", "O gorro o ergue pela aba", "Deixa um passarinho levar o gorro"), "dry"),
        Tale("Faxina do vento", SACI, "As folhas secas se enroscam no pé do Saci e ele ensaia um redemoinho.",
            listOf("Sopra as folhas para as copas", "Vai embora no meio do rodamoinho", "Empilha as folhas na cabeça", "Pula a fileira de folhas que volta contra o vento"), "autumn", seconds = 15.0),
        Tale("A sombra de uma perna só", SACI, "A sombra do Saci se estica na pista, levanta e resolve brincar sozinha.",
            listOf("Vira lebre e ganha a corrida", "Cria asas e vai para as árvores", "Vira peixe e mergulha", "Aprende a pular de um pé só com o dono"), secret = true, seconds = 16.0),

        Tale("O pente no fundo", IARA, "O pente escapa do cabelo de Iara e um dourado vem buscá-lo.",
            listOf("O peixe joga o pente de volta ao cabelo", "Iara pega o pente e penteia o peixe", "O peixe leva o pente como coroa", "Iara mergulha atrás do pente e o peixe salta livre")),
        Tale("Primeira travessia", IARA, "Um filhote ilhado numa folha vê Iara chegar por baixo dela.",
            listOf("O passarinho alça voo com o impulso da folha", "Iara empurra a balsa até a margem", "O filhote cruza no cabelo de Iara", "Uma coluna de água dá altura ao primeiro voo"), "spring", seconds = 15.0),
        Tale("Lua de puxar", IARA, "Iara pesca pelo fio uma lua que ficou presa no fundo.",
            listOf("Prende a lua junto à flor do cabelo", "Embarca na lua deitada", "Solta a lua por cima dos prédios", "Um dourado salta e puxa a lua de volta para o lago"), secret = true, seconds = 17.0),

        Tale("Linha de pesca", LUA, "O carretel de Dona Alva cai da agulha e a linha chega até o lago.",
            listOf("Recolhe o carretel com um peixe de carona", "O peso do carretel faz a agulha pousar", "Usa a linha para rebocar um barco de papel", "O carretel dá uma volta por cima da agulha e volta ao colo"), "dusk", seconds = 16.0),
        Tale("Bainha da lua", LUA, "A cerzideira encontra duas meias-luas soltas e passa a linha pelas pontas.",
            listOf("Fecha a lua e a manda de volta ao céu", "Faz um par de asas para a agulha", "Desce as duas luas como barquinhos", "Costura as luas numa corrente a reboque"), "night", seconds = 16.0),
        Tale("Papel de nuvem", LUA, "Dona Alva enfia a agulha numa nuvem baixa e dobra o tecido branco.",
            listOf("Solta um avião de papel", "Põe um barquinho no lago", "Empina uma pipa de retalhos", "Abre as dobras de uma mariposa"), secret = true, seconds = 15.0),

        Tale("Novelo em fuga", GATO, "Breu persegue um novelo que se desenrola sozinho pela pista.",
            listOf("Dá uma patada e dispara atrás da bola", "Rebobina o fio com a cauda", "Leva o novelo entre os dentes", "Salta corda com o fio esticado")),
        Tale("O ratinho da cauda", GATO, "A pontinha da cauda do gato ganha orelhas e foge pelo chão.",
            listOf("O rato vai na frente e o gato vai atrás", "O rato dá a volta e passa a perseguir o gato", "O rato pula no lombo do gato", "A cauda fisga o rato de volta"), "dusk"),
        Tale("Pesca de sombra", GATO, "Um peixe escuro sai do lago e o gato estende a cauda como vara.",
            listOf("O peixe puxa o gato para um mergulho", "O gato lança o peixe de volta ao lago", "O peixe segue a cauda aos saltos", "O gato salta por cima do peixe e ambos trocam de margem"), secret = true, seconds = 15.0),

        Tale("Brasa molhada", COBRA, "A ponta da cauda do Boitatá bate na água e esfria.",
            listOf("Encosta o focinho na cauda para reacendê-la", "O calor corre da cabeça até a ponta", "A brasa fria cai e um peixe a recolhe", "A cauda molhada puxa o corpo inteiro para o banho"), "rain", seconds = 14.0),
        Tale("Chocadeira de passagem", COBRA, "O Boitatá se enrosca em volta de um ovo que rola na pista.",
            listOf("O filhote voa por conta própria", "O filhote se instala na testa quente", "A meia casca vira barco para o filhote", "A ave aprende a saltar de uma curva à outra"), seconds = 16.0),
        Tale("A ponte respira", COBRA, "Um barco de papel esbarra numa cobra de fogo atravessada no lago.",
            listOf("A cobra se arqueia e deixa o barco passar", "A cobra afunda para dar passagem", "Uma onda do corpo lança o barco aos ares", "A cobra leva o barco na cabeça"), secret = true, seconds = 16.0),

        Tale("Pegadas ao contrário", MATA, "O Curupira olha para trás e vê nascerem plantas onde pisou.",
            listOf("Os brotos dão flores que o vento carrega", "Os brotos andam atrás dele", "Volta e recolhe os brotos num buquê", "Os brotos crescem e se curvam em reverência"), "spring", seconds = 17.0),
        Tale("Bolota teimosa", MATA, "Uma semente grande rola contra os pés virados do Curupira.",
            listOf("Chuta a semente de calcanhar", "Carrega a semente que germina na mão", "A semente flutua até a outra margem", "Sobe na semente e vai rolando")),
        Tale("Ipê de mudança", MATA, "O Curupira arranca uma muda do caminho e as raízes começam a andar.",
            listOf("A árvore florida segue o guardião", "O guardião se senta num galho e pega carona", "A copa vira uma vela e as raízes navegam", "O ipê se abaixa e um passarinho sai dos galhos"), secret = true, seconds = 18.0),

        Tale("Farol de bolso", CASA, "Uma mariposa pousa no farol do caramujo e a janela escurece.",
            listOf("A mariposa levanta voo e a luz volta", "A mariposa acende e segue à frente", "O caramujo mergulha e a mariposa espera a volta da luz", "Uma antena dá carona à mariposa"), "night", seconds = 15.0),
        Tale("Chuva no farol", CASA, "Uma nuvenzinha insiste em chover bem em cima do farol.",
            listOf("O caramujo sai de baixo e a chuva cai no lago", "A chuva faz nascer uma planta no telhado", "A nuvem desce para lavar a janela", "O caramujo leva a nuvem amarrada à antena"), "rain"),
        Tale("A casa dos fundos", CASA, "Uma portinha se abre na concha e uma casa menor desce uma rampa até a água.",
            listOf("A casinha ganha asas e voa", "O caramujo reboca a casa flutuante", "A casa volta pela rampa e a porta se fecha", "A casa navega com uma vela de folha"), secret = true, seconds = 18.0),

        Tale("Espirro de ipê", ANTA, "Bruma cheira uma flor de ipê que vinha voando e espirra.",
            listOf("O sopro devolve a flor à copa", "A flor cai no lago e é recolhida por um peixe", "A flor se prende atrás da orelha", "As pétalas se separam e saem voando")),
        Tale("Pena emprestada", ANTA, "Uma ave deixa cair uma pena e Bruma a apara com o focinho.",
            listOf("Entrega a pena em pleno voo", "Leva a pena como bigode", "Faz cócegas na ave que dormiu no chão", "Pousa a pena na água e o pássaro vai buscá-la"), "dawn", seconds = 15.0),
        Tale("Escada de neblina", ANTA, "Cansada de bater as asas, Bruma pousa numa nuvem que cede sob seu peso.",
            listOf("A nuvem vira trampolim", "A nuvem a leva dormindo", "As patas espremem chuva e a anta vai a pé", "A nuvem se parte em dois degraus para a decolagem"), seconds = 15.0)
    )

    override fun play(f: Stage, index: Int) {
        with(f) {
            // Antes do convite, até os parceiros fora do quadro seguem a mesma trajetória.
            val b = if (invited) variant else variant % 2
            when (index) {
                0 -> gust(b); 1 -> sweep(b); 2 -> longShadow(b)
                3 -> lostComb(b); 4 -> ferry(b); 5 -> moonrise(b)
                6 -> spool(b); 7 -> hem(b); 8 -> fold(b)
                9 -> yarn(b); 10 -> mouse(b); 11 -> fishing(b)
                12 -> embers(b); 13 -> hatch(b); 14 -> bridge(b)
                15 -> tracks(b); 16 -> acorn(b); 17 -> walkingTree(b)
                18 -> light(b); 19 -> leak(b); 20 -> backDoor(b)
                21 -> sneeze(b); 22 -> plumage(b); 23 -> tired(b)
            }
        }
    }

    private fun Stage.pass(stop: Double, enter: Double = .36, leave: Double = .69) =
        move(-32.0, stop, -.04, enter) + (272-stop)*phase(leave, 1.04) + 30*phase(.81,1.0)
    private fun Stage.hold(a:Double, b:Double, c:Double, d:Double) = phase(a,b)-phase(c,d)
    private fun Stage.wave() = .7*sin(sec*3.7)
    private fun Stage.cord(x:Double, y:Double, u:Double, v:Double, sag:Double, dye:Char = 'y') {
        var last = y
        for (i in 1..12) {
            val q = i/12.0
            val h = y+(v-y)*q + sag*4*q*(1-q)
            line(x+(u-x)*(i-1)/12.0,last,x+(u-x)*q,h,dye)
            last = h
        }
    }
    private fun Stage.arm(x:Double, y:Double, u:Double, v:Double, skin:Char = 'h') {
        line(x,y-1,u,v-1,'i'); line(x,y+1,u,v+1,'i'); line(x,y,u,v,skin)
        rect(u-1,v-1,3,3,'i'); rect(u-1,v-1,2,2,skin)
    }
    private fun Stage.chick(x:Double, y:Double, fly:Boolean, dir:Int = 1, clip:Int = 233) {
        sprite(x,y,A.bird,dir,clip)
        if (fly) {
            val up = sin(sec*18)
            sprite(x-2*dir,y-3-up*2,if (up>0) A.wing else A.wingLow,dir,clip)
        } else if (y+1<=clip) { dot(x-1,y+1,'o'); dot(x+1,y+1,'o') }
    }
    private fun Stage.breach(x:Double, y:Double, dir:Int = 1, dark:Boolean = false) {
        sprite(x,y,if (dark) A.fishShade else A.fish,dir,162)
        if (y < 166 && y > 155) reflect(x,162,9)
    }
    private fun Stage.stem(x:Double, y:Double, h:Double, bend:Double, crown:String) {
        if (h < .5) return
        line(x,y,x+bend,y-h,'i'); line(x+1,y,x+bend+1,y-h,'g')
        sprite(x+bend,y-h+1,crown,clip = y.roundToInt())
    }

    // O salto é função da distância, não de um relógio: o pé para quando o Saci para.
    private fun hop(x:Double) = abs(sin((x-99)*PI/17))*5
    private fun Stage.saci(x:Double, y:Double, reach:Double = 0.0, hat:Boolean = true) {
        focus(x,y-11); shadow(x,150,9)
        val bend = ((149-y)*.45).coerceIn(0.0,3.0)
        arm(x,y-6,x+bend,y-4,'j'); arm(x+bend,y-4,x-1,y-2,'j'); sprite(x-1,y,A.foot)
        sprite(x,y-5,A.saci); arm(x-2,y-10,x+7,y-7-reach*9,'j')
        if (hat) sprite(x-1,y-16,A.cap)
    }
    private fun Stage.gust(b:Int) {
        val x = pass(99.0) + 25*phase(.46,.61)
        val pull = if (b==2) hold(.51,.68,.89,1.0) else 0.0
        val y = 149-hop(x)*(1-pull)-pull*39 - if (b==0) 23*arc(.47,.65) else 0.0
        val reach = hold(.24,.4,.65,.77) + pull*(1-hold(.24,.4,.65,.77))
        val loose = phase(.21,.39)
        val catch = phase(.46,if (b==0) .56 else .62)
        val hx = (x-1)*(1-loose) + loose*129
        val hy = (y-16)*(1-loose) + loose*(109+2*sin(sec*3)) - 9*arc(.21,.39)
        saci(x,y,reach,false)
        if (b==3) {
            val bird = move(253.0,129.0,.45,.63) + 128*phase(.65,1.0)
            val high = move(94.0,104.0,.45,.63)-15*phase(.65,1.0)
            chick(bird,high,true,if (t<.64) -1 else 1)
            sprite(hx+(bird-hx)*phase(.61,.65),hy+(high+6-hy)*phase(.61,.65),A.cap)
        } else {
            val tx = if (b==0) x-1 else x+9
            val ty = if (b==0) y-16 else y-6-reach*9
            sprite(hx+(tx-hx)*catch,hy+(ty-hy)*catch,A.cap)
        }
    }
    private fun Stage.sweep(b:Int) {
        val x = pass(99.0,.36,.64)
        val lift = if (b==1) 31*hold(.48,.65,.92,1.03) else 0.0
        val y = 149-hop(x)-lift-if (b==3) 16*arc(.48,.68) else 0.0
        saci(x,y,hold(.36,.48,.63,.7))
        for (i in 0..5) {
            val theta = sec*5+i*2.4
            val swirl = phase(.24+i*.02,.44+i*.015)
            val spin = x+sin(theta)*(9+i)
            val h = y-3-i*4+2*cos(theta)
            val q = phase(.46+i*.013,.66+i*.017)
            val u = (1-swirl)*(x+33-i*4-20*(1-phase(.0,.18))) + spin*swirl
            val v = 149+(h-149)*swirl
            val endX = when (b) { 0 -> 258.0; 1 -> spin; 2 -> x-1+sin(i*2.0)*2; else -> -15.0 }
            val endY = when (b) { 0 -> 88.0+i*6; 1 -> h; 2 -> y-20-i*2; else -> 147.0-abs(sin(theta))*4 }
            sprite(u+(endX-u)*q,v+(endY-v)*q,if (i%2==0) A.dryLeaf else A.leaf)
        }
    }
    private fun Stage.longShadow(b:Int) {
        val x = pass(99.0,.32,.66)
        val stretch = 33*phase(.28,.43)
        val u = x+stretch + when (b) { 0 -> 29*phase(.55,.73); 2 -> -60*phase(.59,.84); else -> 0.0 }
        val y = 149-hop(x)
        val stand = phase(.35,.49)
        val shrink = if (b==3) 0.0 else hold(.49,.53,.53,.57)
        val height = when (b) {
            0 -> 149-abs(sin((u-132)*PI/21))*10
            1 -> 149-52*phase(.52,.77)+3*sin(sec*6)*phase(.52,.59)
            2 -> 149+25*phase(.57,.734)-20*arc(.565,.702)
            else -> 149-hop(u-33)-12*arc(.54,.68)
        }
        val end = x+stretch*(1-phase(.42,.54))
        line(x,149,end,149,'i'); line(x,148,end,148,'n')
        val shape = if (t<.53 || b==3) A.twin else when (b) { 0 -> A.rabbitShade; 1 -> A.birdShade; else -> A.fishShade }
        val floor = if (t<.53) 149 else if (t<.57) height.roundToInt() else 162
        val tuck = if (t<.53) 14.0 else if (b==0) 10.0 else 7.0
        sprite(u,164+(height-164)*stand+shrink*tuck,shape,clip=floor)
        if (b==2) splash(119,162,(t-.697)/.13)
        saci(x,y-if (b==3) 12*arc(.51,.65) else 0.0,arc(.4,.59))
    }

    // Uma mesma linha de corte para o pente, as escamas, os cabelos e a espuma.
    private fun Stage.iara(x:Double, y:Double, reach:Double = 0.0) {
        focus(x,y-10)
        val cut = 162
        val tip = y+3+sin(sec*5)*3
        sprite(x-12,tip,A.fin,clip=cut)
        sprite(x,y,A.iara,clip=cut)
        if (y-5<cut) arm(x+2,y-6,x+8,y-5-reach*8)
        if (y in 151.0..174.0) reflect(x,cut,16)
    }
    private fun Stage.surface() = move(185.0,160.0,.035,.22)+31*phase(.79,.965)+wave()
    private fun Stage.lostComb(b:Int) {
        val x = move(49.0,101.0,.04,.39)+49*phase(.69,.96)+if (b==3) 9*phase(.46,.56) else 0.0
        val y = surface()+if (b==3) 24*phase(.49,.66) else 0.0
        val dive = phase(.24,.41)
        val fish = 117-7*hold(.45,.55,.68,.78)+when (b) {
            2 -> 143*phase(.58,1.01)
            3 -> 58*phase(.5,.82)
            else -> 26*phase(.69,.84)
        }
        val fy = 177-16*phase(.39,.55)+17*phase(.71,.86)-if (b==3) 28*arc(.49,.72) else 0.0
        ripple(65,162,(t-.11)/.15); splash(117,162,(t-.38)/.13)
        iara(x,y,arc(.46,.72)); breach(fish,fy)
        val q = phase(.51,.69)
        val u = (x+2)*(1-dive)+fish*dive
        val v = (y-14)*(1-dive)+(fy-6)*dive-5*arc(.24,.41)
        when (b) {
            0 -> sprite(u+(x+2-u)*q,v+(y-14-v)*q-18*arc(.51,.69),A.comb,clip=162)
            1 -> sprite(u+3*sin(sec*10)*arc(.55,.72),v-2*arc(.54,.72),A.comb,clip=162)
            2 -> sprite(u,v,A.comb,clip=162)
            3 -> {
                val take = phase(.45,.55)
                sprite(u+(x+7-u)*take,v+(y-7-v)*take,A.comb,clip=162)
            }
        }
        splash(fish,162,(t-.74)/.13)
    }
    private fun Stage.ferry(b:Int) {
        val follow = if (b==1) 164*phase(.54,1.02) else 0.0
        val x = move(60.0,105.0,.18,.44)+follow+if (b==2) 165*phase(.66,1.01) else 0.0
        val y = 185-25*phase(.19,.37)+wave()+if (b==1 || b==2) 0.0 else 25*phase(.73,.94)
        val u = move(260.0,123.0,-.03,.33)+follow
        val spring = when (b) { 0 -> 11*arc(.46,.6); 3 -> 31*hold(.46,.61,.67,.8); else -> 0.0 }
        val v = 162+wave()-spring+if (b==1) 0.0 else 12*phase(.78,.95)
        if (b==3 && spring>0) {
            for (i in -2..2) line(u+i*2,162,u+i+sin(sec*7+i),v,if (i%2==0) 'l' else 'b')
            ripple(u,162,(t-.5)/.33)
        }
        iara(x,y,arc(.4,.58)); sprite(u,v,A.pad,clip=162)
        val q = phase(.52,.69)
        when (b) {
            1 -> chick(u,v-5,false)
            2 -> chick(u+(x-u)*q,v-5+(y-18-v+5)*q-12*arc(.52,.69),t in .52.. .69,if (t in .52.. .675) -1 else 1)
            else -> {
                val a = if (b==3) .62 else .52
                val fly = phase(a,.96)
                chick(u+(258-u)*fly,157+wave()-spring-(56-spring)*fly-10*arc(a,.81),t>a)
            }
        }
    }
    private fun Stage.moonrise(b:Int) {
        val x = move(59.0,103.0,.09,.35)+if (b==1) 154*phase(.62,1.0) else 38*phase(.7,.94)
        val y = surface()-if (b==1) 6*hold(.52,.68,.91,1.0) else 0.0
        val draw = hold(.21,.4,.56,.72)
        val mx = move(126.0,121.0,.24,.45)
        val my = 179-43*phase(.25,.48)+wave()
        val q = phase(.46,.67)
        val u = when (b) {
            0 -> mx+(x-4-mx)*q
            1 -> mx+(x-mx)*q
            2 -> mx+142*phase(.49,1.0)
            else -> mx+36*phase(.58,.8)
        }
        val v = when (b) {
            0 -> my+(y-14-my)*q-9*arc(.46,.67)
            1 -> my+(y+6-my)*q
            2 -> my-41*phase(.48,.77)
            else -> my+45*phase(.59,.79)
        }
        if (t>.2 && t<.61) {
            val knot = phase(.21,.29)-phase(.5,.61)
            val hx=x+8; val hy=y-5-draw*8
            cord(hx,hy,hx+(u-hx)*knot,hy+(min(v,162.0)-hy)*knot,3*knot,'w')
        }
        ripple(124,162,(t-.32)/.19)
        iara(x,y,draw)
        if (b==3) {
            breach(138-17*phase(.45,.59)+36*phase(.58,.8),177-36*arc(.47,.715),-1)
            splash(129,162,(t-.505)/.12); splash(140,162,(t-.686)/.16)
        }
        sprite(u,v,if (b==1) turnMoon(.53) else A.moon,clip=162)
    }

    private fun Stage.turnMoon(a:Double) = when {
        t<a -> A.moon
        t<a+.035 -> A.tilt
        else -> A.boatMoon
    }

    private fun Stage.alva(x:Double, y:Double, sew:Double) {
        focus(x,y-11)
        line(x-16,y-4,x+17,y-4,'i'); line(x-15,y-5,x+16,y-5,'w')
        sprite(x-13,y-3,".iiiii/iwllwwi/iwi.ili/.iiiii")
        sprite(x,y,A.tailor); arm(x-2,y-10,x+6,y-8-4*sew)
    }
    private fun Stage.spool(b:Int) {
        val x = pass(103.0,.38,.65)
        val y = 111+wave()+if (b==1) 53*hold(.47,.67,.79,1.01) else 0.0
        val fall = phase(.23,.45)
        val q = phase(.49,.7)
        val tip = x+8
        val u = tip+fall*(123-tip)+when (b) {
            0, 1 -> (tip-123)*q
            2 -> (x-29-123)*q
            else -> (tip-123)*q+23*arc(.49,.68)-16*arc(.68,.79)
        }
        val v = (y-6)*(1-fall)+(161+wave())*fall+when (b) {
            0, 1 -> (y-6-161)*q
            2 -> -4*q
            else -> (y-6-161)*q-39*arc(.49,.735)
        }
        if (b==2) sprite(move(257.0,123.0,.45,.62)+(x-29-123)*q,162+wave(),A.boat,-1)
        if (b==0) {
            val hook = hold(.46,.55,.63,.77)
            breach(u,177+(v+6-177)*hook)
            splash(u,162,(t-.72)/.1)
        }
        ripple(123,162,(t-.42)/.17); cord(x+6,y-9,u,v-3,4*fall,'r')
        alva(x,y,arc(.43,.71)); sprite(u,v,A.bobbin)
        if (b==1) ripple(x,162,(t-.65)/.13)
    }
    private fun Stage.hem(b:Int) {
        val x = pass(95.0,.34,.68)
        val y = 119+wave()
        val q = phase(.46,.7)
        val sew = hold(.25,.42,.71,.83)
        alva(x,y,sew*sin(sec*11))
        for (i in 0..1) {
            val side = 2*i-1
            val start = move(261.0+i*19,129.0+side*10,.0,.37+i*.06)
            val end = when (b) {
                0 -> 129+side*4+144*phase(.65,.99)
                1 -> x+side*11
                2 -> 130+side*13+side*168*phase(.69,1.0)
                else -> x-29-i*17
            }
            val u = start+(end-start)*q
            val h = 116+3*sin(sec*2+i)
            val v = when (b) {
                0 -> h+(97-h)*q
                1 -> h+(y-6-h)*q-abs(sin(sec*6))*7*q
                2 -> h+(161+wave()-h)*q
                else -> h+(y+8+i*6-h)*q
            }
            val a = if (b==3 && i==1) x-29 else x+6
            val thread = if (b==3) phase(.3,.43) else hold(.3,.43,.55,.68)
            if (thread>0) {
                val sx = x+6+(a-x-6)*q
                val sy = y-9+if (b==3 && i==1) 16*q else 0.0
                cord(sx,sy,sx+(u-sx)*thread,sy+(v-4-sy)*thread,5*thread,'f')
            }
            sprite(u,v,if (b==2) turnMoon(.57) else A.moon,-side)
            if (b==2) ripple(u,162,(t-.68)/.16)
        }
    }
    private fun Stage.fold(b:Int) {
        val x = pass(107.0,.42,.65)
        val y = 119+wave()
        val u = move(257.0,120.0,-.02,.39)
        val seam = hold(.36,.46,.55,.62)
        val fold = phase(.42,.56)
        val cx = u-6*fold
        val cy = y-1-4*fold
        alva(x,y,seam*sin(sec*12))
        if (t<.55) {
            sprite(cx,cy+6*fold,A.cloud,clip = cy.roundToInt())
            line(cx-7,cy-4,cx+7,cy-4,'c')
        } else {
            val q = phase(.55,.78)
            val fly = phase(.57,.98)
            when (b) {
                0 -> sprite(cx+149*fly,cy-19*arc(.55,.96)+12*fly,A.plane)
                1 -> {
                    sprite(cx+148*phase(.74,1.0),cy+(162+wave()-cy)*q,A.boat)
                    ripple(cx,162,(t-.775)/.12)
                }
                2 -> {
                    val kx = x+7-35*q; val ky = cy-22*q
                    cord(x+6,y-9,kx,ky,5*q,'k'); sprite(kx,ky,A.kite)
                    if (q>.2) sprite(kx+3*q,ky+4*q,A.bow)
                }
                3 -> butterfly(cx-141*fly,cy-16*q+6*sin(sec*5)*q)
            }
        }
    }

    // O desenho da cauda é também a trajetória da isca e do rato.
    private fun Stage.cat(x:Double, y:Double, tx:Double, ty:Double, dir:Int = 1, clip:Int = 233) {
        focus(x,y-8)
        if (clip==233) shadow(x,150,15)
        val walk = sin(x*.36)*2
        for (i in 0..1) {
            val a = x+(i*9-5)*dir
            val b = a+walk*(i*2-1)
            if (y<=clip) { line(a,y-4,b,y,'i'); line(b,y,b+2*dir,y,'i') }
        }
        if (y-6<=clip) {
            val u = x-6*dir
            val top = min(ty,clip-2.0)
            cord(u,y-6,tx,top,-5.0,'l'); cord(u,y-5,tx,top+1,-5.0,'i'); cord(u,y-4,tx,top+2,-5.0,'n')
        }
        sprite(x,y-3,A.cat,dir,clip)
    }
    private fun Stage.yarn(b:Int) {
        val x = pass(104.0,.41,.6)
        val y = 149-12*arc(.29,.43)-when (b) { 0 -> 6*arc(.45,.55); 3 -> 22*arc(.5,.67); else -> 0.0 }
        val q = phase(.46,.67)
        val tx = x-14+sin(sec*4)*2; val ty = y-11+2*cos(sec*4)
        val u = move(253.0,115.0,-.04,.43)
        val bx = when (b) {
            0 -> u+147*phase(.46,.92)
            1 -> u+(tx-u)*q
            2 -> u+(x+9-u)*q
            else -> u-140*phase(.51,.95)
        }
        val by = when (b) {
            0 -> 149-29*arc(.46,.66)-14*arc(.66,.8)-6*arc(.8,.9)
            1 -> 149+(ty-149)*q-12*arc(.46,.67)
            2 -> 149+(y-5-149)*q
            else -> 149-7*arc(.49,.6)
        }
        val thread = when (b) { 1 -> tx; 3 -> tx+(bx-40-tx)*phase(.46,.57); else -> bx+22 }
        val start = phase(.24,.43)
        val end = when (b) { 1 -> ty; 3 -> ty+(149-ty)*phase(.46,.57); else -> 149.0 }
        cord(bx,by-2,bx+(thread-bx)*start,by-2+(end-by+2)*start,if (b==3) 1-9*arc(.5,.67) else 1.0,'r')
        cat(x,y,tx,ty); sprite(bx,by,A.ball)
    }
    private fun Stage.mouse(b:Int) {
        val x = pass(107.0,.35,.63)
        val y = 149-10*arc(.46,.61)
        val tx = x-15; val ty = y-10+2*sin(sec*4)
        val run = phase(.32,.53)
        val q = phase(.53,.72)
        val u = tx+32*run+when (b) { 0 -> 17*q; 1 -> -40*q; 2 -> -16*q; else -> -32*q }
        val v = ty+(149-ty)*run-when (b) {
            2 -> 11*q+13*arc(.53,.72)
            3 -> (149-ty)*q
            else -> 0.0
        }
        cat(x,y,tx,ty)
        if (t>.24 && !(b==3 && t>.72)) {
            val size = phase(.24,.32)-if (b==3) phase(.66,.72) else 0.0
            sprite(u,v+7*(1-size),A.mouse,if (b==1 && t in .54.. .67) -1 else 1,v.roundToInt())
        }
    }
    private fun Stage.fishing(b:Int) {
        val x = move(273.0,132.0,-.035,.38)+when (b) {
            0 -> -49*phase(.5,.8)
            3 -> -169*phase(.47,1.03)
            else -> -162*phase(.67,1.02)
        }
        val y = 149+when (b) { 0 -> 34*phase(.53,.8)-11*arc(.5,.66); 3 -> -31*arc(.47,.72); else -> 0.0 }
        val angle = hold(.21,.43,.55,.73)
        val curl = if (b==0) phase(.22,.43) else hold(.22,.43,.57,.72)
        val tx = x+15-34*curl; val ty = y-11+angle*21
        val fx = move(71.0,113.0,.16,.43)
        val u = when (b) {
            0 -> fx-49*phase(.5,.8)
            1 -> fx+51*phase(.51,.77)
            2 -> fx+(tx-fx)*phase(.48,.6)
            else -> fx+149*phase(.5,.97)
        }
        val v = move(178.0,161.0,.19,.39)+when (b) {
            0 -> 18*phase(.56,.71)
            1 -> 18*phase(.65,.82)-32*arc(.51,.75)
            2 -> -24*abs(sin(PI*linear(.46,.99)*3))
            else -> -12*arc(.48,.62)
        }
        if (b==0) splash(104,162,(t-.68)/.19)
        if (b==1) splash(163,162,(t-.73)/.18)
        ripple(92,162,(t-.29)/.15)
        cat(x,y,tx,ty,-1,162); breach(u,v,if (b==0 || b==2) -1 else 1,true)
    }

    // Espinha contínua. Cada vértebra descreve um ponto da curva entre a testa e a brasa.
    private fun Stage.serpent(x:Double, y:Double, bend:Double, loop:Double, cold:Double = 0.0,
                               tail:Double = 0.0, ember:Boolean = true, clip:Int = 162) {
        focus(x,y-5)
        for (j in 17 downTo 1) {
            val a = j/17.0
            val angle = 2*PI*a
            val xx = x-40*a*(1-loop) - 14*(1-cos(angle))*loop
            val yy = y-2 + sin(8*a-sec*5)*3*(1-loop) - sin(PI*a)*bend +
                loop*(10*sin(angle)-3*a) + tail*a*a
            sprite(xx,yy,if (1-a<cold) A.scaleCool else A.scale,clip=clip)
            if (j==17 && ember) sprite(xx,yy-2,if (cold>0) A.coal else A.flame,clip=clip)
        }
        sprite(x,y,A.snake,clip=clip)
    }
    private fun Stage.embers(b:Int) {
        val x = pass(130.0,.39,.67)
        val y = 146+wave()+if (b==3) 35*phase(.55,.85) else 0.0
        val dip = 18*hold(.23,.34,.4,.5)
        val loop = if (b==0) hold(.45,.6,.66,.78) else 0.0
        val cold = .52*phase(.34,.45)*(1-when (b) { 0 -> phase(.58,.65); 1 -> phase(.48,.76); 2 -> phase(.55,.66); else -> 0.0 })
        splash(88,162,(t-.34)/.13)
        if (b==2) {
            val u = 90+91*phase(.6,.9)
            val v = 179-18*phase(.47,.6)+18*phase(.72,.9)
            breach(u,v); ripple(90,162,(t-.56)/.15)
            if (t>=.5) sprite(u,140+(v-6-140)*phase(.5,.6),A.coal,clip=162)
        }
        val drag = if (b==3) 20*phase(.47,.66) else 0.0
        serpent(x,y,4.0,loop,cold,dip+drag,b!=2 || t<.5)
        if (b==3) splash(123,162,(t-.68)/.18)
    }
    private fun Stage.hatch(b:Int) {
        val x = pass(129.0,.38,.69)
        val y = 145+wave()
        val curl = hold(.32,.47,.58,.72)
        val ex = move(253.0,115.0,-.03,.33)
        val q = phase(.51,.69)
        val u = if (b==2) ex+145*phase(.56,1.0) else ex-26*phase(.52,.69)
        val v = 149+if (b==2) 13*q else 21*phase(.54,.73)
        shadow(x-18,150,28); serpent(x,y,4.0,curl)
        sprite(u,v,if (t<.51) A.egg else A.shell,clip=162)
        if (b==2) ripple(u,162,(t-.65)/.17)
        if (t>=.48) {
            val f = phase(.48,.58)
            val bx = when (b) { 0 -> ex+141*phase(.55,.97); 1 -> ex+(x-ex)*q; 2 -> u; else -> ex+(x-19-ex)*q+10*q*sin(sec*4) }
            val by = 150-10*f+when (b) {
                0 -> -39*phase(.53,.72)+3*sin(sec*6)*q
                1 -> -6*q-12*arc(.54,.69)
                2 -> v-149+5*f
                else -> -5*q-abs(cos(sec*4))*10*q
            }
            chick(bx,by,b==0 || t in .53.. .66,clip=if (t<.54) 144 else 233)
        }
    }
    private fun Stage.bridge(b:Int) {
        val x = move(294.0,142.0,-.035,.38)+155*phase(.69,1.03)
        val y = 162+wave()+if (b==1) 23*hold(.46,.58,.75,.88) else 0.0
        val arch = when (b) { 0 -> 24*hold(.46,.57,.71,.83); 2 -> 14*arc(.47,.64); else -> 0.0 }
        val u = move(-20.0,101.0,-.04,.39)
        val v = 162+wave()
        val bx = when (b) { 3 -> u+(x-u)*phase(.46,.66); else -> u+165*phase(.5,1.02) }
        val by = when (b) { 2 -> v-38*arc(.47,.77); 3 -> v-10*phase(.46,.66)-15*arc(.46,.66); else -> v }
        reflect(bx,162,12)
        if (b==0 || b==2) sprite(bx,by,A.boat)
        serpent(x,y,arch,0.0)
        if (b==1 || b==3) sprite(bx,by,A.boat)
        if (b==1) ripple(x-19,162,(t-.5)/.17)
        if (b==2) splash(bx,162,(t-.77)/.14)
    }

    private fun Stage.curupira(x:Double, y:Double, look:Int, reach:Double, ride:Boolean = false) {
        focus(x,y-12)
        if (!ride) shadow(x,150,11)
        val step = if (ride) 0.0 else sin(x*.37)
        for (i in -1..1 step 2) {
            val u = x+i*(2+step*2)
            val v = y-max(0.0,step*i)*3
            arm(x+i,y-6,u,v-1,'j'); sprite(u-look,v,A.backFoot,look)
        }
        sprite(x,y-5-abs(step),A.ranger,look)
        arm(x-look,y-10,x+look*(4+reach*4),y-7-reach*5,'j')
    }
    private fun Stage.tracks(b:Int) {
        val back = if (b==2) 50*hold(.47,.64,.65,.86) else 0.0
        val x = pass(131.0,.4,.69)-back
        val look = if (t in .38.. .65) -1 else 1
        for (i in 0..3) {
            val ox = 74.0+12*i
            val seed = .245+i*.027
            val grow = phase(seed,seed+.13)
            val pickup = phase(.5+.035*(3-i),.63+.035*(3-i))
            val sway = sin(sec*3+i)
            val height = when (b) {
                0 -> 9*grow*(1-phase(.63,.8))
                1 -> 9*grow
                2 -> 9*grow*(1-pickup*.4)
                else -> grow*(9+15*phase(.46,.61)-13*arc(.61,.82))*(1-phase(.8,.94))
            }
            val u = when (b) {
                1 -> ox+(x-12*(4-i)-ox)*phase(.49,.67)+55*phase(.8,.99)
                2 -> ox+(x-7+14*phase(.62,.69)-ox)*pickup
                else -> ox
            }
            val v = when (b) { 1 -> 149-abs(sin(sec*7+i))*4*phase(.49,.64); 2 -> 149-11*pickup; else -> 149.0 }
            val bend = sway+when (b) { 2 -> (i-2)*3*pickup; 3 -> 10*arc(.61,.82); else -> 0.0 }
            val retreat = if (b==3) 8*phase(.86,.93) else 0.0
            if (grow>0 && height>.5) {
                line(u,v,u+bend,v-height,'m')
                val flower = b==0 && t>.495+i*.02
                val fly = if (flower) phase(.58+i*.024,.86+i*.035) else 0.0
                sprite(u+bend+fly*194,v-height+8*(1-grow)+retreat-fly*(49-i*7),if (flower) A.yellow else A.twig,clip=v.roundToInt())
            } else if (b==0 && t>.63) {
                val fly = phase(.58+i*.024,.86+i*.035)
                sprite(u+bend+fly*194,v-fly*(49-i*7),A.yellow)
            }
        }
        val hand = arc(.4,.57)
        curupira(x,149.0,look,if (b==2) hand+(1-hand)*phase(.47,.56) else hand)
    }
    private fun Stage.acorn(b:Int) {
        val x = pass(104.0,.39,.66)
        val y = 149-when (b) { 0 -> 6*arc(.45,.55); 3 -> 10*phase(.48,.63)+13*arc(.48,.63); else -> 0.0 }
        val q = phase(.46,.63)
        val ox = move(258.0,113.0,-.04,.4)
        val u = when (b) { 1 -> ox+(x+8-ox)*q; 3 -> ox+(x-ox)*q; else -> ox+152*phase(.48,.99) }
        val v = 149+when (b) {
            0 -> -34*arc(.48,.7)-17*arc(.7,.85)-7*arc(.85,.95)
            1 -> -10*q
            2 -> 13*q-9*arc(.46,.63)+wave()*q
            else -> 0.0
        }
        if (b==1) stem(u,v-8,10*phase(.61,.76),2.0,A.twig)
        if (b==2) ripple(u,162,(t-.63)/.15)
        if (b!=2 || t<.55) shadow(u,150,7)
        sprite(u,v,A.nut,if (sin(u*.32)>0 || b==1 && t>.49) 1 else -1)
        curupira(x,y,1,q,b==3 && t>.62)
    }
    private fun Stage.walkingTree(b:Int) {
        val x = pass(98.0,.38,.65)
        val q = phase(.47,.67)
        val tree = move(257.0,109.0,-.02,.39)
        val u = tree+when (b) { 0 -> (x-22-tree)*q; 1 -> (x+7-tree)*q; 2 -> 150*phase(.56,.99); else -> 158*phase(.72,1.0) }
        val v = 149-9*arc(.38,.52)+when (b) {
            0 -> -16*arc(.47,.67)
            2 -> 13*phase(.51,.64)
            else -> 0.0
        }
        val h = 6+18*q-if (b==3) 12*arc(.66,.82) else 0.0
        val wind = if (b==2) 7*q else 2*sin(sec*3)*q
        val top = u+wind
        val y = 149-if (b==1) 14*q+19*arc(.47,.67) else 0.0
        if (b==2 && t>.62) reflect(u,162,14) else shadow(u,150,13)
        for (i in -1..1) {
            val foot = u+i*5+sin(u*.5+i*PI)*q*2
            line(u,v-5,foot,v-q*abs(sin(u*.5+i))*3,'k')
            val branch = top+i*8*q
            val end = v-h+abs(i)*5*q
            line(u,v-h*.55,branch,end,'k')
            sprite(branch,end+2,A.leaves,clip=v.roundToInt())
            if (q>.25) sprite(branch,end, A.yellow,clip=(end-6+7*q).roundToInt())
        }
        line(u,v-3,top,v-h,'j'); line(u-1,v-3,top-1,v-h,'k')
        if (b==3 && t>.65) {
            val launch = phase(.65,.98)
            chick(110-142*launch,v-h-1-37*launch,true,-1,(v-h-7+9*phase(.65,.73)).roundToInt())
        }
        curupira(x,y,1,hold(.32,.39,.48,.6),b==1 && t>.56)
    }

    // O farol se move com a concha. As antenas ficam apontadas para a visita.
    private fun Stage.snail(x:Double, y:Double, dim:Double = 0.0, watch:Double = 0.0) {
        focus(x,y-10)
        if (y<174) reflect(x,162,17)
        if (y<166) for (i in 0..1) {
            val tip = x+5+i*6+watch*2
            val h = y-11-i+sin(sec*3+i)
            line(x+6,y-4,tip,h,'i'); rect(tip-1,h-1,3,3,'i'); dot(tip,h,'f')
        }
        sprite(x,y,A.snail,clip=162); sprite(x-2,y-10,A.lantern,clip=162)
        if (dim>0) sprite(x-2,y-13,A.dim,clip=min(162,(y-16+dim*3).roundToInt()))
    }
    private fun Stage.butterfly(x:Double, y:Double, lit:Boolean = false, landed:Boolean = false) {
        val open = landed || sin(sec*13)>-.35
        sprite(x,y,if (open) A.moth else ".ii/ivvi/ivwi/ivpi/.ii")
        if (lit) rect(x-1,y-4,3,3,'y')
    }
    private fun Stage.light(b:Int) {
        val x = pass(112.0,.41,.65)
        val dive = if (b==2) 25*hold(.48,.58,.62,.73) else 0.0
        val y = 162+wave()+dive
        val dark = hold(.36,.44,.5,if (b==2) .68 else .57)
        val q = phase(.47,.65)
        val mx = move(251.0,110.0,.0,.38)
        val my = move(102.0,149.0,.0,.38)+4*sin(sec*4)*(1-phase(.28,.38))
        val u = when (b) { 0 -> mx-134*phase(.47,.93); 1 -> mx+(x+18-mx)*q; 2 -> mx+(x-2-mx)*phase(.69,.85); else -> mx+(x+13-mx)*q }
        val v = when (b) {
            0 -> my-42*q+4*sin(sec*4)*q
            1 -> my-12*q+3*sin(sec*4)*q
            2 -> my-15*arc(.47,.74)-11*phase(.8,.96)
            else -> my+(y-13-my)*q-12*arc(.47,.65)
        }
        if (b==2) { ripple(x,162,(t-.47)/.12); ripple(x,162,(t-.67)/.14) }
        snail(x,y,dark,q); butterfly(u,v,b==1 && t>.5,t in .38.. .49 || b==3 && t>.65)
    }
    private fun Stage.leak(b:Int) {
        val x = pass(111.0,.38,.58)
        val y = 162+wave()
        val q = phase(.48,.66)
        val u = move(256.0,109.0,.0,.36)+when (b) {
            0 -> -136*phase(.7,1.0)
            1 -> 156*phase(.6,.98)
            2 -> (x-2-109)*q
            else -> (x+23-109)*q
        }
        val v = 121+wave()+if (b==2) 28*hold(.46,.62,.72,.9) else 0.0
        val stop = if (b==0 || b==2) 162.0-20*hold(.2,.33,.55,.64) else y-20+22*q
        for (i in 0..2) {
            val a = (sec*1.8+i/3.0)%1.0
            val h = v+4+(stop-v-3).coerceAtLeast(0.0)*a
            if (h<stop && (b==0 || t<.54)) line(u+i*5-5,h-3,u+i*5-5,h,'l')
        }
        snail(x,y,watch=q)
        if (b==0) ripple(u,162,(t-.68)/.15)
        if (b==1) stem(x-2,y-20,12*phase(.47,.67),2.0,A.twig)
        if (b==3) {
            val k = phase(.46,.56)
            if (k>0) cord(x+13,y-12,x+13+(u-x-13)*k,y-12+(v-y+12)*k,4*k,'f')
        }
        sprite(u,v,A.cloud)
    }
    private fun Stage.backDoor(b:Int) {
        val x = pass(127.0,.36,.72)
        val y = 162+wave()
        val out = phase(.35,.54)-if (b==2) phase(.61,.78) else 0.0
        val door = phase(.28,.35)-if (b==2) phase(.77,.84) else phase(.58,.67)
        val u = x-3-24*out+when (b) { 0 -> -184*phase(.58,.96)-130*phase(.72,1.0); 3 -> -297*phase(.6,.99); else -> 0.0 }
        val v = y-3+3*out-if (b==0) 49*phase(.59,.78) else 0.0
        val plank = hold(.32,.39,if (b==2) .76 else .55,if (b==2) .84 else .65)
        snail(x,y)
        if (door>0) {
            val h = (door*8).roundToInt()
            rect(x-6,y-2-h,7,h,'k'); line(x-6,y-2-h,x,y-2-h,'h')
        }
        if (plank>0) {
            line(x-5,y-3,x-5-22*plank,y-3+3*plank,'i')
            line(x-5,y-4,x-5-22*plank,y-4+3*plank,'h')
        }
        if (b==1 && out>0) cord(x-6,y-4,u,v-4,3.0,'f')
        if (out>0) {
            if (b==0 && t>.56) for (i in -1..1 step 2) sprite(u+i*5,v-3,if (sin(sec*12)>0) A.wing else A.wingLow,-i)
            if (b==3) stem(u,v-7,8*phase(.54,.65),0.0,A.leaf)
            sprite(u,v+8*(1-out),A.cabin,clip = v.roundToInt())
        }
    }

    private fun Stage.bruma(x:Double, y:Double, flap:Double, snout:Double = 0.0, sleep:Boolean = false) {
        focus(x,y-8)
        val beat = -.8+flap*(.8+sin(sec*10))
        if (y>=143) shadow(x,150,15)
        for (i in -1..1 step 2) {
            val leg = x+i*5
            val foot = leg-2*flap+sin(x*.42)*i*2*(1-flap)
            line(leg,y-4,foot,y,'i'); line(leg+1,y-4,foot+1,y,'s'); line(foot,y,foot+2,y,'i')
        }
        sprite(x,y-3,A.tapir)
        val tip = x+11+snout*2
        line(x+7,y-7,tip,y-4-snout*4,'i'); line(x+7,y-8,tip,y-5-snout*4,'c')
        dot(tip,y-5-snout*4,'i')
        val wing = when { beat>.5 -> A.high; beat>-.5 -> A.mid; else -> A.low }
        sprite(x-5,y-7-beat*3,wing)
        if (sleep) line(x+4,y-9,x+7,y-9,'i')
    }
    private fun Stage.sneeze(b:Int) {
        val x = pass(99.0,.36,.66)-6*arc(.41,.52)
        val y = 117+2*wave()+4*arc(.42,.54)
        val sniff = hold(.3,.4,.44,.53)
        val catch = phase(.27,.4)
        val u = move(257.0,112.0,-.04,.38)
        val v = move(95.0,110.0,-.04,.38)+sin(sec*5)*3
        val fx = u+(x+12+sniff*2-u)*catch
        val fy = v+(y-3-sniff*4-v)*catch
        val q = phase(.47,.67)
        bruma(x,y,1.0,sniff)
        when (b) {
            0 -> sprite(fx+(261-fx)*phase(.47,.94),fy-22*arc(.47,.96),A.yellow)
            1 -> {
                val px = fx+(150-fx)*q+48*phase(.69,.9)
                val py = fy+(163-fy)*q-13*arc(.47,.67)+17*phase(.74,.91)
                breach(px+7,180-19*hold(.58,.69,.73,.89),-1)
                sprite(px,py,A.yellow,clip=162); splash(px,162,(t-.66)/.11)
            }
            2 -> sprite(fx+(x+3-fx)*q,fy+(y-13-fy)*q-14*arc(.47,.67),A.yellow)
            else -> {
                if (t<.49) sprite(fx,fy,A.yellow) else for (i in 0..4) {
                    val drift = phase(.49,.81+.04*i)
                    val px = fx+(260-fx)*drift
                    val py = fy+(i-2)*13*drift + drift*4*sin(sec*4+i)
                    sprite(px,py,".fy/yyo/.o")
                }
            }
        }
    }
    private fun Stage.plumage(b:Int) {
        val rest = if (b==2) hold(.45,.62,.7,.85) else 0.0
        val x = pass(101.0,.4,.69)+9*rest
        val y = 126+wave()+22*rest
        val u = move(253.0,127.0,-.04,.39)
        val v = 99+sin(sec*5)*2
        val fall = phase(.245,.425)
        val q = phase(.46,.64)
        val px = u+(x+12-u)*fall+9*arc(.245,.425)
        val py = v+(y-3-v)*fall-3*arc(.41,.66)
        val bx = when (b) {
            0 -> u-150*phase(.68,.99)
            1 -> u-150*phase(.46,.9)
            2 -> u+133*phase(.68,.99)
            else -> u+18*phase(.47,.69)+114*phase(.73,.99)
        }
        val by = when (b) {
            2 -> v+(148-v)*hold(.45,.59,.68,.83)
            3 -> v+(159-v)*hold(.56,.71,.73,.93)
            else -> v
        }
        bruma(x,y,1-rest,arc(.41,.66))
        chick(bx,by,b!=2 || t !in .59.. .69,if (b<2 || t<.68) -1 else 1)
        when (b) {
            0 -> sprite(px+(bx-4-px)*q,py+(by-py)*q-11*arc(.46,.64),A.feather)
            1 -> sprite(px,py,A.feather)
            2 -> sprite(px+(127-5-px)*hold(.46,.6,.67,.72),py+2*sin(sec*16)*rest,A.feather)
            else -> {
                val take = phase(.69,.74)
                sprite(px+(145-px)*q+(bx+4-145)*take,py+(162-py)*q+(by-162)*take,A.feather)
                ripple(145,162,(t-.64)/.12)
            }
        }
    }
    private fun Stage.tired(b:Int) {
        val x = pass(112.0,.4,.61)
        val start = move(255.0,112.0,-.01,.38)
        val sink = phase(.35,.46)
        val q = phase(.47,.65)
        val base = 120+wave()+13*sink
        val cx = when (b) {
            0 -> start-137*phase(.54,.94)
            1 -> start+(x-112)*sink
            2 -> start-137*phase(.66,1.0)
            else -> start+31*q+128*phase(.76,1.0)
        }
        val cy = base+when (b) { 0 -> -13*q; 2 -> 17*q; 3 -> -14*q; else -> 0.0 }
        val y = 101+wave()+9*phase(.25,.35)+13*sink+when (b) {
            0 -> -13*q-29*arc(.47,.83)
            1 -> 0.0
            2 -> (149-base+10)*q
            else -> -14*q-17*arc(.48,.71)-20*phase(.73,.98)
        }
        if (b==2 && t in .47.. .77) for (i in 0..4) {
            val drop = (sec*2+i*.24)%1.0
            if (drop>hold(.47,.54,.69,.77)) continue
            val h = cy-2+13*drop
            line(cx+i*3-6,h,cx+i*3-6,h+3,'l')
        }
        if (b==3 && t>.47) sprite(start-142*phase(.47,.86),base,A.cloud)
        val squash = if (b==2) phase(.47,.68) else 0.0
        sprite(cx,cy+9*squash,A.cloud,clip=cy.roundToInt())
        val flying = 1-phase(.3,.36)+when (b) { 0 -> phase(.49,.54); 3 -> phase(.72,.77); else -> 0.0 }
        bruma(x,y,flying,sleep=b==1 && t>.5)
    }
}