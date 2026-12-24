package com.tchellosimis.entretempo

import kotlin.math.*

/** Brinquedos da alameda. All joints and props are sampled in lake space, even on rewind. */
object Breeze : Book {
    private const val KITE = "Cauê, o menino da pipa"
    private const val SAIL = "Seu Ari, o modelista naval"
    private const val SOAP = "Lia, a menina das bolhas"
    private const val MILL = "Bia, a inventora de cataventos"
    private const val FOLD = "Tom, o dobrador de papel"
    private const val SHOW = "Caju, o malabarista"
    private const val RAIN = "Dona Cora, a sombrinheira"
    private const val AIR = "Zeca, o baloeiro"

    override val tales: List<Tale> = listOf(
        Tale("Barriga na linha", KITE, "O vento morre e Cauê dá um puxão para salvar a pipa.",
            listOf("Arrisca uma volta completa", "Enrola até pegar na vareta", "A rabiola risca a água antes de subir", "A rajada tira os pés de Cauê do chão"), "dry"),
        Tale("Correio de barbante", KITE, "Cauê solta um peixinho de papel que sobe pela linha da pipa.",
            listOf("O recado desliza de volta", "O peixe vira enfeite na rabiola", "O peixe se solta e mergulha", "O peso do recado derruba a pipa nos braços dele"), seconds = 15.0),
        Tale("O dragão de varetas", KITE, "Uma pipa de gomos acorda, abre a boca e estica o pescoço.",
            listOf("Morde a própria cauda", "Bebe água do lago", "Leva o menino a tiracolo", "Escapa com o carretel"), secret = true, seconds = 16.0),
        Tale("Vento de través", SAIL, "Ari põe a escuna de madeira na água e iça a vela listrada.",
            listOf("Dá meia-volta para buscar a escuna", "Disputa uma corrida com a escuna", "Baixa a vela e leva o casco no braço", "Faz o reboque a pé"), "day", seconds = 15.0),
        Tale("Boia à deriva", SAIL, "Uma boia vem na direção da proa e Ari mexe no leme pelo controle.",
            listOf("Empurra a boia de volta", "Contorna a boia por fora", "A boia quica e cai no mastro", "Recua e deixa a boia passar pela frente"), seconds = 14.0),
        Tale("Estaleiro de baleia", SAIL, "Uma baleia em miniatura sobe sob a quilha do veleiro.",
            listOf("Um esguicho lança o barco", "A baleia vira um berço para o casco", "O mergulho puxa o barco para dentro de uma bolha", "A baleia joga o barco de volta para Ari"), secret = true, seconds = 16.0),
        Tale("Fôlego de Lia", SOAP, "Lia assopra o aro até a película de sabão se soltar.",
            listOf("A bolha estala no alto", "Sopra uma fila de bolhinhas atrás dela", "A bolha quica no lago", "Pesca a bolha de volta com o aro"), "summer"),
        Tale("Pouso delicado", SOAP, "Uma borboleta desce para investigar a bolha de Lia.",
            listOf("Viaja em cima da bolha", "Fura a bolha e foge do respingo", "Afunda a bolha até a água", "Troca a bolha pelo cabelo de Lia"), "spring", seconds = 14.0),
        Tale("Elevador de sabão", SOAP, "Uma bolha cresce em volta de Lia e a leva consigo.",
            listOf("Estoura e deixa Lia cair sentada", "Rola com Lia dentro", "Pula como bola de borracha", "Vai embora pelo céu com a passageira"), secret = true, seconds = 15.0),
        Tale("Freio de outono", MILL, "Uma folha se enfia entre as pás do catavento de Bia.",
            listOf("Bia tira a folha com a mão", "Sopra e devolve a folha ao vento", "Usa a hélice para arremessar a folha", "Sacode a folha no chão e salta por cima"), "autumn"),
        Tale("Hélice de elástico", MILL, "Bia puxa o cordão e lança uma hélice com haste de bambu.",
            listOf("Apara a haste na mão", "A hélice salta na água", "A hélice atravessa o parque", "O brinquedo pousa feito chapéu"), "dry"),
        Tale("Girassol de lata", MILL, "Bia encosta a haste no chão e brotam pétalas entre as pás.",
            listOf("As sementes voam ao vento", "A flor fecha e vira botão de novo", "A flor sai voando com raiz e tudo", "Nascem dois girassóis menores na haste"), secret = true, seconds = 15.0),
        Tale("Dobra na ponta", FOLD, "Tom lança um avião de papel que empina ao pegar vento.",
            listOf("Volta para a mão de Tom", "Faz um pouso na água", "Plana até sair de vista", "Faz um laço antes de descer na mão"), "day"),
        Tale("O alvo móvel", FOLD, "Tom ergue um aro no caminho de um avião que vem de longe.",
            listOf("O avião atravessa o aro", "Tom intercepta o avião com a mão livre", "A ponta bate no aro e cai", "O avião rebate no alto e passa de volta"), seconds = 12.0),
        Tale("O vinco que bate asas", FOLD, "O avião de Tom desdobra o pescoço e ganha asas de garça.",
            listOf("Pousa no boné de Tom", "Pesca no lago", "Uma dobra se solta e vira filhote", "Recolhe as asas e volta a ser avião"), secret = true, seconds = 15.0),
        Tale("Três laranjas", SHOW, "Caju começa uma cascata de laranjas e arrisca um último truque.",
            listOf("Empilha as três na palma", "Faz as frutas quicarem no chão", "Manda a última bem alto", "Troca a cascata por três colunas"), seconds = 14.0),
        Tale("Carretel de cintura", SHOW, "Caju estica o cordão entre as varetas e lança o diabolô.",
            listOf("Amortece a queda no fio", "O carretel rola e Caju corre atrás", "Pousa na cartola", "Caju apara o eixo na ponta da vareta")),
        Tale("Fundo falso", SHOW, "Caju tira a cartola e uma bola vermelha salta lá de dentro.",
            listOf("A bola cai de volta na cartola", "Dá uma embaixadinha", "Equilibra a bola no nariz", "Lança a cartola para buscar a bola"), "dusk"),
        Tale("Varetas do avesso", RAIN, "Uma rajada vira a sombrinha de Cora pelo avesso.",
            listOf("Cora dá um tranco e desvira a copa", "Fecha a sombrinha e leva debaixo do braço", "É arrastada de volta pela alameda", "Dá um salto de paraquedas"), "rain"),
        Tale("Goteira particular", RAIN, "Cora usa a sombrinha invertida para recolher água de uma nuvenzinha.",
            listOf("Despeja a água no lago", "Acaba tomando um banho", "Devolve a água à nuvem num jato", "Leva a água de um lado para o outro sem derramar"), seconds = 15.0),
        Tale("Água-viva de renda", RAIN, "A barra da sombrinha ganha tentáculos e começa a nadar no ar.",
            listOf("Escapa para dentro do lago", "Puxa Cora para um passeio aéreo", "Solta duas filhotes", "Encolhe e volta a proteger Cora"), secret = true, seconds = 16.0),
        Tale("Bomba de pedal", AIR, "Zeca bombeia ar até a bexiga ficar redonda.",
            listOf("Solta o bico e a bexiga sai em zigue-zague", "Enche mais duas e monta um buquê", "Faz a bexiga quicar com a palma", "Equilibra a bexiga na cabeça")),
        Tale("Por um fio", AIR, "Zeca fisga com o gancho o barbante de um balão perdido.",
            listOf("Enrola o fio no gancho", "A linha escapa e ele corre atrás", "Prende o fio no próprio chapéu", "Usa o balão para levantar o gancho"), "dawn"),
        Tale("Primeiro voo", AIR, "Zeca acende o queimador de um balão de brinquedo com um passarinho no cesto.",
            listOf("A ave pula fora e o cesto dispara", "O pássaro pilota até a outra margem", "O balão pousa na mão de Zeca", "A ave sai e reboca o balão pelo cordame"), secret = true, seconds = 16.0)
    )

    override fun play(f: Stage, index: Int) {
        with(f) {
            when (index) {
                0, 1, 2 -> kite(index)
                3, 4, 5 -> shipyard(index)
                6, 7, 8 -> soap(index)
                9, 10, 11 -> rotor(index)
                12, 13, 14 -> runway(index)
                15 -> oranges()
                16 -> diabolo()
                17 -> topHat()
                18, 19, 20 -> umbrella(index)
                21 -> pump()
                22 -> hook()
                23 -> gondola()
            }
        }
    }

    private const val TAU = 2 * PI
    private fun mix(a: Double, b: Double, q: Double) = a + (b-a)*q
    private fun bow(q: Double) = 4*q*(1-q)
    private fun Stage.life(a: Double, b: Double) = (t-a)/(b-a)
    private fun Stage.jump(a: Double, b: Double) = bow(linear(a,b))
    private fun Stage.hold(a: Double, b: Double, c: Double, d: Double) = phase(a,b)-phase(c,d)
    private val Stage.fork get() = if (invited) variant else variant % 2

    // Short acceleration ramps, constant stride in between. Positions, not clocks, drive feet.
    private fun Stage.walk(a: Double, b: Double) = ramp(linear(a,b))
    private fun ramp(u: Double): Double {
        return when {
            u < .15 -> u*u/.30
            u > .85 -> .85-(1-u)*(1-u)/.30
            else -> u-.075
        } / .85
    }
    private fun Stage.path(stop: Double, arrive: Double, leave: Double) =
        mix(-26.0,stop,walk(0.0,arrive)) + (267-stop)*walk(leave,1.0)

    // Each cut ends at the hip. Shoulder, hand and sole positions are articulated below.
    private enum class Local(val cut: String, val sleeve: Char, val skin: Char, val trouser: Char) {
        CAUE("...iii...../..iyyyii.../.iyoooooi../.ioooyyyyii/.ikkhhhhhii/.ikjhhiihi./..ijhhhhhi./...ijhhi.../..iirryii../.iaarryyri./.iarrrryri./..iarrroi../..innnbbi../..iiiiiii..", 'r','h','n'),
        NILO("...iiiiii../..iwwwwwci./.icwwbbwwi./.innnnnnnii/.iccfhhffi./.isfffiifi./.iccfhfffi./.icwwwwci../..iccwwci../...iccwi.../..ibbrbbi../.inwwyrwbi./.inbbbrbbi./.inwwwwwbi./..innnbbi../..iiiiiii..", 'b','f','n'),
        LIA(".ii...iii../iyriikjjkii/irijjjjjjki/.iijkjkhhhi/ijkkjhhiihi/ikiijhhhhhi/.i..ijhhhi./....ivwvi../...ipvvyvi./...ivvvvpi./..ipvvvvyvi/.ipppyvvvpi/.iiiiiiiiii", 'v','h','p'),
        DORA("..iiii...../..ijjkiii../...ijjooji./..ijjjjjoji/.ijjjkkfffi/.ijjftlltti/.ikihttfffi/..iihffhfi./...itwwti../..itgyygti./..imtggtti./..imttggti./..ikhhyhki./...innnni../...iiiiii..", 't','f','b'),
        TOM("...ii....../..ibbiiii../.inbbllbbi./.innbbbbbii/.ijjffhffi./.ijhffifhi./..ihffhffi./...ihhfi.../..iyywwyi../.ioyyllwi../.iorylbbi../.ioyylbbi../..innbbbi../..iiiiiii..", 'y','f','b'),
        CAJU("..iii..ii../.iroriiroi./iarrarrarai/iaarrfffii./.iarhwiwfi./.iahffhfiri/..ihhrrfi../...iwwwi.../..iryiyri../.ipwwywwpi./.ipvwywvpi./.ipwwywwpi./..innrrni../..iiiiiii..", 'v','f','p'),
        CORA(".iiii....../iccwciiii../iscciwwwci./.iicccccci./.iccfhfffi./.ischhiifi./..ihffffhi./...iihfi.../..iaarrri../.iaorrrri../.iaorwyri../.iaorrrri../.iaorwyri../.iaorrrroi./iaaaaooooi./iiiiiiiiii.", 'r','f','k'),
        BENTO("....iii..../..iiyyyii../..ioyyyoi../iiyoooooyii/iyyyyyyyyyi/.ikkhhjhhi./.ikjhhihhi./..ihkkkkki./..ijkhhki../...ibwwbi../..ibwbbwi../.inbwwwwbi./.inbwywwbi./.inbwwwwbi./..ijjyyji../..iiiiiii..", 'w','h','j')
    }
    private const val HAT = ".iiiii./inbbni./inbbni./iryyri./iiiiiii"
    private fun Stage.arm(x: Double, y: Double, hx: Double, hy: Double, color: Char, skin: Char) {
        val ex = mix(x,hx,.48)-1
        val ey = mix(y,hy,.48)+1
        for (i in -1..1) {
            line(x+i,y,ex+i,ey,'i'); line(ex+i,ey,hx+i,hy,'i')
            line(x,y+i,ex,ey+i,'i'); line(ex,ey+i,hx,hy+i,'i')
        }
        line(x,y,ex,ey,color); line(ex,ey,hx,hy,color)
        rect(hx-1,hy-1,3,3,'i'); rect(hx,hy-1,2,2,skin)
    }
    private fun Stage.person(who: Local, x: Double, y: Double = 149.0, hx: Double = x+6, hy: Double = y-11,
                             bx: Double = x-4, by: Double = y-8, lean: Double = 0.0, dir: Int = 1,
                             hat: Boolean = true, kick: Double = 0.0, step: Double = 1.0) {
        focus(x,y-11)
        val flight = ((149-y)/5).coerceIn(0.0,1.0)
        shadow(x,150, (11-5*flight).roundToInt())
        val gait=step*(1-hold(.28,.38,.58,.70))
        val stride = sin(x*TAU/16)*gait
        val bob = abs(stride)*(1-flight)
        val hip = min(y-5+bob,147.0)
        for (i in -1..1 step 2) {
            val foot = x + i*(1.5+2.7*stride) + (if (i>0) kick*5 else 0.0) - flight*2
            val sole = min(y,149.0) - max(0.0,i*cos(x*TAU/16)*gait)*2 - (if (i>0) kick*6 else flight*2)
            for (k in -1..1) line(x+i+k,hip,foot+k,sole-1,if (k==0) who.trouser else 'i')
            rect(foot+dir*.5-1.5,sole-1,4,2,'i'); rect(foot,sole-1,2,1,if(who==Local.CORA) 'y' else 'w')
        }
        val sx = x + lean
        arm(sx+dir,hip-5,bx,by,who.sleeve,who.skin)
        sprite(sx,hip,who.cut,dir)
        if(who==Local.CAJU && hat) sprite(sx,hip-12,HAT)
        arm(sx-dir,hip-5,hx,hy,who.sleeve,who.skin)
    }

    private const val DIAMOND = "......i....../.....iyi...../....iyyyi..../...iooyyyi.../..ioooyyyyi../.iaaaoyyyyri./iarrrrwwrrrai/.irrrwwwwrai./..irrwwwrai../...irwwrai.../....irrri..../.....iai...../......i......"
    private const val FISH = ".....iii../i..iyyyri./iyiryyiiri/.iooyyyri./i..iaaai.."
    private const val DRAGON = "..i...i....../..iyi.iyi..../..igggggii.../.itggwiiigii./igtggwiiggggi/.imttggyyyri./..immmiiwwi../....irraii..."
    private const val SCALE = "..iii../.igygi./iggygti/ittytti/.immmi./..iii.."
    private const val SPOOL = "iiiii/iyoyi/irori/iiiii"
    private fun Stage.thread(x: Double, y: Double, xx: Double, yy: Double, sag: Double) {
        val c = if (night) 'c' else 's'
        var u = x; var v = y
        for (j in 1..8) {
            val q = j/8.0
            val nx = mix(x,xx,q); val ny = mix(y,yy,q)+sag*bow(q)
            line(u,v,nx,ny,c); u=nx; v=ny
        }
    }
    private fun Stage.kite(id: Int) {
        val b = fork
        val stall = id==0
        val dragon = id==2
        val pull = if(stall) arc(.45,.54) else arc(.26,.38)
        val lift = when {
            stall && b==3 -> 18*jump(.52,.71)
            dragon && b==2 -> 28*jump(.48,.82)
            else -> 0.0
        }
        val x = path(if(dragon) 85.0 else 99.0,.38,if(dragon) .65 else .62) - 5*pull + 26*phase(.48,.75)*(lift/28)
        val y = 149-lift
        val hx = x+7-4*pull; val hy = y-12-4*pull-4*min(1.0,lift/5)
        val out = phase(.19,.37)
        val down = if(stall) hold(.36,.46,.46,.60) else 0.0
        var dx = mix(11.0,56.0,out)+out*5*sin(sec*1.9)-13*down
        var ky = mix(126.0,92.0,out)+out*3*cos(sec*2)+33*down
        var sag = 2+8*down
        var reel = 0.0
        var escape = 0.0
        if(stall) when(b) {
            0 -> { val a = TAU*phase(.51,.72); dx += 19*sin(a); ky += 15*(1-cos(a)) }
            1 -> reel = phase(.48,.63)
            2 -> ky = mix(ky,132.0,arc(.45,.62))
            3 -> ky -= lift*.48
        } else if(dragon) when(b) {
            0 -> dx += 20*arc(.46,.75)
            1 -> { ky = mix(ky,155.0,hold(.45,.57,.63,.75)); ripple(x+dx,157,life(.55,.71)) }
            2 -> ky -= lift*.36
            3 -> { escape=phase(.48,.76); dx += 146*escape }
        } else if(b==3) { reel=phase(.51,.69); sag += 7*arc(.52,.67) }
        val kx=mix(x+dx,hx+5,reel)
        ky=mix(ky,hy-5,reel)
        val sx=mix(hx,kx-25,escape); val sy=mix(hy,ky+22,escape)
        thread(sx,sy,kx,ky,sag)
        person(Local.CAUE,x,y,hx,hy,x+4,y-10,-pull)
        sprite(sx,sy+1,SPOOL)
        if(dragon) {
            val drink=if(b==1) hold(.45,.57,.63,.75) else 0.0
            // A hinged chain wraps into a ring, last link meeting the lower jaw.
            val curl = if(b==0) hold(.46,.58,.67,.76) else 0.0
            var tx=kx; var ty=ky
            for(i in 1..10) {
                val a = mix(.38-.94*drink+.52*sin(3*sec-i*.76), (i-.5)*TAU/10,curl)
                tx-= (3+3*out)*cos(a); ty+=(3+3*out)*sin(a)
                sprite(tx,ty+3,SCALE)
            }
            sprite(kx,ky+3,DRAGON)
            val open = 1+3*arc(.34,.48)+2*arc(.50,.64)
            line(kx-1,ky+2,kx+5,ky+2+open,'i'); line(kx,ky+2,kx+5,ky+1+open,'r')
        } else {
            var tip = kx
            for(i in 1..4) {
                val nx = kx-2*i + i*sin(sec*3-i*.75)
                val spacing=4-1.7*reel
                val ny = ky+6+i*spacing
                line(tip,ny-spacing,nx,ny,'k'); sprite(nx,ny+1,"r.r/.y./r.r")
                tip=nx
            }
            sprite(kx,ky+6,DIAMOND)
            if(stall && b==2) splash(tip,155,life(.535,.63))
            if(id==1) {
                val up = phase(.29,.49) - if(b==0) phase(.53,.67) else 0.0
                var fx=mix(hx,kx,up); var fy=mix(hy,ky,up)+bow(up)*sag
                if(b==1) { fx=mix(fx,tip,phase(.50,.62)); fy+=22*phase(.50,.62) }
                if(b==2) {
                    val drop=linear(.50,.68)
                    fx+=12*drop; fy=mix(fy,163.0,drop*drop)
                    if(t>=.68) { fx+=90*walk(.68,.94); fy+=2*sin((t-.68)*48) }
                    splash(fx,161,life(.675,.75)); if(t>.68) reflect(fx,fy+2,10)
                }
                sprite(fx,fy+2,FISH)
            }
        }
    }

    private const val KEEL = "iiiiiiiiiiiiiiiiiiiii/.irrrrwywrrrwyyyrrai./..iaaaaaaaaaaaaaai.../...iiiiiiiiiiiiii...."
    private const val BUOY = "..iiiii../.irwwyri./iriiiiiwi/iwi...iri/iriiiiiwi/.iwyrrwi./..iiiii.."
    private const val WHALE = "...................iii...../......iiiiiiiii...ilbi..ii./....iilllllllbbi..ilbiilbi./...illwwlllllbbbi..ibbbbi../..illlllllbbbbbbbi..ibbi.../.illllllbbbbbbbbbbiiibbi.../illlwibbbbbbbbbbbbbbbbi..../ibbbwibbbbbbnnbbbbbnni...../ibbbbbbbbbbbbnnbnnnii....../.iwwwwcccccccbbciii......../..iiccccccccccii.........../....iiiiiiiiii............."
    private fun Stage.sloop(x: Double,y: Double,d: Int,sail: Double,heel: Double) {
        val top=x+heel
        line(x,y-3,top,y-20,'i'); line(top,y-20,top-5*d,y-19,'r'); line(top,y-18,top-3*d,y-19,'y')
        for (i in 0..13) {
            val u=i/13.0
            val yy=y-5-(13-i)*sail
            val xx=x+heel*(1-u)
            val left=xx-d*8*u; val right=xx+d*6*u
            line(left,yy,xx,yy,when(i) { 0,13->'n'; in 7..9->'r'; else->'w' })
            line(xx,yy,right,yy,if(i<13) 'y' else 'o')
            dot(left,yy,'n'); dot(right,yy,'k'); dot(xx,yy,'i')
        }
        sprite(x,y,KEEL,d)
        if(y>=155) reflect(x,y,18)
    }
    private fun Stage.towLine(hx: Double,hy: Double,sx: Double,sy: Double) {
        val q=phase(.45,.52)
        if(q>0) thread(hx,hy,mix(hx,sx,q),mix(hy,sy-3,q)-14*bow(q),q*3)
    }
    private fun Stage.shipyard(id: Int) {
        val b=fork
        val launch=id==3; val whale=id==5
        val fetch=launch && (b==0 || b==2) || whale && b==3
        val returnAt = if(whale) .72 else .67
        val away=launch && b==0 && t>.63
        val exit=when {
            away -> -150.0*walk(.69,1.0)
            launch && b==3 -> 210.0*walk(.63,1.0)
            launch && b==1 -> 178.0*walk(.48,1.0)
            else -> 178.0*walk(.65,1.0)
        }
        val x=mix(-33.0,91.0,walk(0.0,.32))+exit
        val lower = if(launch) hold(.23,.31,.34,.42) else 0.0
        val hand=if(fetch) phase(returnAt-.13,returnAt) else 0.0
        val dip=if(fetch && !whale) arc(returnAt-.12,returnAt+.04) else 0.0
        val reach=lower+dip
        val hx=x+7+reach*4; val hy=138+reach*10-4*hand
        val start = if(launch) phase(.25,.33) else 1.0
        val set = if(launch) phase(.34,.43) else 1.0
        var sx=if(launch) mix(x+16,110.0,start)+43*walk(.39,.54) else mix(-16.0,141.0,walk(.0,.49))
        var sy=mix(141.0,160.0,start)+sin(sec*3)*start
        var d=1; var hoist=set; var tilt=1.4*sin(sec*2)
        if(launch) when(b) {
            0,2 -> {
                if(b==0 && t>.55) d=-1
                if(b==2) hoist-=phase(.46,.56)
                val back=phase(.50,.63)
                sx=mix(sx,x+16,back); sy=mix(sy,hy+3,phase(.62,.69))
                if(b==2) towLine(hx,hy,sx,sy)
            }
            1 -> sx+=127*walk(.52,.92)
            3 -> {
                sx=mix(sx,x-37,phase(.52,.70)); towLine(hx,hy,sx,sy)
                if(t>.55 && t<.70) d=-1
            }
        } else if(whale) {
            val emerge=hold(.30,.48,.67,.82)
            val wx=141+142*walk(.60,.96)
            val wy=175-23*emerge+sin(sec*3)
            val jet=when(b){ 0,3 -> jump(.49,.69); else->0.0 }
            val lift=hold(.40,.48,.66,.79)
            sy=mix(sy,wy-10,lift)-jet*39
            if(b==3) { sx=mix(sx,x+16,phase(.51,.71)); sy=mix(sy,hy+3,phase(.63,.71)) }
            else if(t>=.49) sx=wx+if(b==0) 35*phase(.58,.71) else 0.0
            if(b==2) {
                val bubble=hold(.50,.60,.78,.85)
                sy=mix(sy,161.0,phase(.61,.72))-19*arc(.72,.88)
                orb(sx,sy-9,16*bubble)
                if(t>.79) splash(sx,160,life(.85,.93))
            }
            sprite(wx,wy,WHALE,-1,161)
            if(jet>0) for(i in -1..1) line(wx+i,wy-10,mix(wx,sx,1-phase(.59,.65))+jet*i*4,wy-10-jet*39,if(i==0) 'w' else 'l')
            ripple(wx,161,life(.31,.51)); ripple(wx,161,life(.66,.85))
        } else {
            var ux=mix(263.0,155.0,walk(.09,.49)); var uy=160.0
            val go=walk(.51,.91)
            when(b) {
                0 -> { sx+=131*go; ux+=131*go }
                1 -> { sy+=8*arc(.45,.73); sx+=131*go; ux-=177*walk(.50,.95); uy-=3*arc(.45,.69) }
                2 -> { sx+=131*go; val q=linear(.49,.64); ux=mix(ux,sx,q); uy=mix(uy,sy-9,q)-28*bow(q); tilt-=4*arc(.49,.58) }
                3 -> { sx-=29*phase(.45,.58); sy-=5*arc(.51,.72); ux-=175*walk(.48,.94); uy+=6*arc(.48,.73); sx+=162*walk(.64,.97) }
            }
            if(b!=2 || t<.64) sprite(ux,uy,BUOY)
            if(b==2 && t>=.64) { sloop(sx,sy,d,hoist,tilt); sprite(ux,uy,BUOY) }
            if(uy>=155) reflect(ux,uy,8)
        }
        person(Local.NILO,x,149+3*reach,hx,hy,x+3,138.0,3*reach,if(away) -1 else 1)
        if(!launch) {
            val steer=if(whale) arc(.38,.50) else arc(.43,.55)
            sprite(x+5,140,"iiiii/isryi/iiiii")
            line(x+6,137,x+6+3*steer,133,'w'); dot(x+6+3*steer,133,'r')
        }
        if(id!=4 || b!=2 || t<.64) sloop(sx,sy,d,hoist,tilt)
        if(launch) ripple(110,160,life(.325,.45))
    }

    // Thin-film highlights occupy only the two edges facing the light. The middle stays clear.
    private fun Stage.orb(x: Double,y: Double,r: Double) {
        if(r<.6) return
        val n=max(10,(r*3).roundToInt())
        var xx=x+r; var yy=y
        for(i in 1..n) {
            val a=TAU*i/n
            val u=x+r*cos(a); val v=y+r*sin(a)
            if(r>6) line(xx,yy+1,u,v+1,if(i<n*.52) 'p' else 'b')
            line(xx,yy,u,v,when { i<n*.22 -> 'v'; i<n*.48 -> 'l'; i<n*.73 -> 'w'; else -> 'l' })
            xx=u; yy=v
        }
        if(r>3) {
            line(x-r*.69,y-r*.34,x-r*.42,y-r*.64,'w'); dot(x-r*.18,y-r*.7,'w')
            line(x+r*.1,y+r*.86,x+r*.48,y+r*.72,'l')
        }
    }
    private fun Stage.pop(x: Double,y: Double,r: Double,q: Double) {
        if(q<=0 || q>=1) return
        for(i in 0..5) {
            val a=i*TAU/6; val s=r+q*8
            val u=x+s*cos(a); val v=y+s*sin(a)+q*q*9
            line(u,v,u+2*cos(a)*(1-q),v+2*sin(a)*(1-q),'w')
        }
    }
    private fun Stage.soap(id: Int) {
        val b=fork
        val ride=id==8; val fly=id==7
        val blow=hold(.19,.30,.48,.62)+if(id==6 && b==1) .5*arc(.49,.62) else 0.0
        val fall=ride && b==0 && t>=.54
        val x=path(if(ride) 101.0 else 87.0,.32,if(ride) .52 else .63)
        var h=0.0
        if(ride) {
            h=6*phase(.31,.42)+16*phase(.39,.52)
            when(b) {
                0 -> { val q=linear(.54,.63); h*=1-q*q }
                1 -> h=mix(h,6.0,phase(.47,.58))
                2 -> h=mix(h,6.0,phase(.46,.54))+27*jump(.54,.66)+18*jump(.66,.76)+10*jump(.76,.84)
                3 -> h+=14*phase(.50,.74)
            }
        }
        val y=149-h + if(fall) 3*arc(.63,.70) else 0.0
        val catch=if(!ride && !fly && b==3) hold(.48,.61,.71,.78) else 0.0
        val hx=x+6+2*catch; val hy=y-9-2*blow-6*catch
        val wx=hx+2; val wy=hy-5
        person(Local.LIA,x,y,hx,hy,x-5-3*min(1.0,h/7),y-10-3*blow,blow)
        line(hx,hy,wx,wy+2,'y'); sprite(wx,wy+2,".iii./iy.yi/iy.yi/iy.yi/.iii.")
        sprite(x-5,y-6,".ii./illi/ibbi/iiii")
        val grow=phase(.30,.42)
        if(ride) {
            val wrap=phase(.31,.42)
            val spin=if(b==1) (x-101)/16 else 0.0
            val cx=mix(wx,x,wrap); val cy=mix(wy,y-10,wrap)
            if(!fall) {
                orb(cx,cy,16*grow)
                if(grow>.95) sprite(cx+15*cos(spin),cy+15*sin(spin),".w./wlw/.l.")
            } else pop(102.0,117.0,16.0,linear(.54,.61))
            return
        }
        val drift=phase(.37,.49)
        var cx=mix(wx+9*grow,142.0,drift); var cy=mix(wy,106.0,drift)
        var r=9*grow
        val leave=walk(.52,.91)
        if(fly) {
            when(b) {
                0 -> { cx+=127*leave; cy-=8*arc(.52,.86) }
                1 -> if(t>=.52) { r=0.0; pop(142.0,106.0,9.0,linear(.52,.58)) }
                2 -> { cy+=44*phase(.52,.69); cx+=110*walk(.57,.94); ripple(cx,159,life(.68,.83)) }
                3 -> { cx+=133*leave; cy-=18*phase(.55,.79) }
            }
            val land=phase(.25,.52)
            var u=mix(251.0,cx,land); var v=mix(83+6*sin(sec*3),cy-9,land)
            if(b==1) { u-=160*walk(.52,.88); v+=5*sin(sec*4)*phase(.53,.58)-15*phase(.52,.62) }
            if(b==3) { val q=phase(.52,.67); u=mix(u,x,q); v=mix(v,y-17,q)-16*bow(q) }
            sprite(u,v,if(sin(sec*15)>.1) "ii...ii/iyi.iri/iroiori/.iiiii./.iyiyi./..i.i.." else "..i.i../.iyiir./.iriir./..iii..")
        } else when(b) {
            0 -> { cx+=31*phase(.49,.63); cy-=17*phase(.49,.63); if(t>=.63) { r=0.0; pop(cx,cy,9.0,linear(.63,.70)) } }
            1 -> {
                cx+=120*leave; cy-=11*phase(.54,.81)
                for(i in 0..3) {
                    val start=.45+i*.031
                    val q=walk(start,start+.32)
                    orb(mix(wx,252.0,q),mix(wy,108.0+i*5,q)-12*bow(q),phase(start,start+.035)*(3+i*.55))
                }
            }
            2 -> {
                cx+=124*walk(.49,.92); cy+=44*phase(.49,.62)-29*jump(.62,.78)-14*jump(.78,.90)
                // Leave the rings behind at each actual point of impact.
                ripple(142+124*ramp((.62-.49)/.43),159,life(.62,.75))
                ripple(142+124*ramp((.78-.49)/.43),159,life(.78,.89))
            }
            3 -> { val q=phase(.48,.64); cx=mix(cx,wx,q); cy=mix(cy,wy,q)-10*bow(q); r*=1-phase(.64,.76) }
        }
        orb(cx,cy,r)
    }

    private const val LEAF="....ii./..iyoi./.iyori./iyori../.rai.../i......"
    private fun Stage.wheel(x: Double,y: Double,a: Double,r: Double, petals: Double=0.0) {
        if(petals>0) for(i in 0..9) {
            val p=i*TAU/10+a*.2
            val u=x+cos(p)*r*(.3+petals); val v=y+sin(p)*r*(.3+petals)
            line(x,y,u,v,'o'); sprite(u,v+2,".oo./oyyo/oyyo/.oo.")
        }
        for(i in 0..3) {
            val angle=a+i*PI*.5
            val u=cos(angle)*r; val v=sin(angle)*r
            val color="rylb"[i]
            for(j in 0..5) {
                val q=j*.09
                line(x,y,x+u*(1-q)-v*q,y+v*(1-q)+u*q,if(j==0 || j==5) 'i' else color)
            }
            line(x+u,y+v,x+.55*u-.45*v,y+.55*v+.45*u,'i')
        }
        sprite(x,y+2,".iii./iyyyi/iywoi/ioooi/.iii.")
    }
    private fun Stage.rotor(id: Int) {
        val b=fork; val jam=id==9; val flower=id==11
        val free=phase(.49,.62)
        val x=path(if(flower) 106.0 else 94.0,.33,if(flower) .69 else .61)
        val shake=if(jam && b==3) 5*sin((t-.45)*102)*arc(.45,.57) else 0.0
        val y=149.0-if(jam && b==3) 10*jump(.64,.73) else 0.0
        val plant=if(flower) hold(.29,.40,.69,.79) else 0.0
        val wind=if(jam && b==1) hold(.46,.52,.56,.64) else 0.0
        val hx=x+7; val hy=y-11+7*plant+shake-3*wind
        val reach=if(jam && b==0) arc(.45,.64) else 0.0
        val tug=if(id==10) arc(.29,.42) else 0.0
        val bx=x+3+reach*6-10*tug; val by=y-9-9*reach
        var cx=hx+5-2*wind; var cy=hy-12+3*wind
        var angle=sec*8
        var bloom=0.0
        if(jam) {
            val stop=max(0.0,t-.37)
            angle-=stop*104
            angle+=when(b) {
                0 -> 82*max(0.0,t-.56)
                1 -> -120*max(0.0,t-.49)
                2 -> 195*max(0.0,t-.46)
                else -> 102*max(0.0,t-.52)
            }
            line(hx,hy,cx,cy,'k')
        } else if(flower) {
            val release=if(b==2) walk(.54,.91) else 0.0
            cx+=release*96+5*plant; cy-=release*37+5*plant
            bloom=phase(.36,.49)-if(b==1) phase(.51,.64) else 0.0
            angle=3*sec-45*max(0.0,t-.39)+if(b==1) 78*max(0.0,t-.64) else 0.0
            val stem=cy+12+8*plant
            line(cx,cy,cx-5,stem,'m'); line(cx-1,cy,cx-6,stem,'g')
            line(hx,hy,mix(cx-5,hx,min(1.0,release*5)),hy,'k')
            if(b==2 && release>0) sprite(cx-5,stem+2,".iji./j.jj/j..j")
            if(b==3) for(d in -1..1 step 2) {
                val q=phase(.49,.64); val u=cx-3+d*15*q; val v=cy+8-13*q
                line(cx-3,cy+8,u,v,'m'); if(q>.1) wheel(u,v,sec,4*q,q)
            }
            if(b==0 && t>.49) for(i in 0..4) {
                val q=walk(.49+i*.025,.77+i*.025)
                val u=mix(cx,249.0,q); val v=mix(cy,116.0-i*7,q)-10*bow(q)
                sprite(u,v,"w.w/.y./.k.")
            }
        } else {
            val windUp=phase(.27,.34)-phase(.37,.42)
            if(windUp>0) line(mix(hx,bx,windUp),mix(hy,by,windUp),hx,hy,'w')
            val rise=linear(.38,.52)
            cx=mix(cx,143.0,rise); cy-=35*(2*rise-rise*rise)
            val q=linear(.52,.69)
            when(b) {
                0 -> { cx=mix(cx,hx+4,q); cy=mix(cy,hy-11,q*q) }
                1 -> { cx+=120*walk(.52,.92); cy=mix(cy,147.0,q*q)-19*jump(.69,.82); splash(cx,159,life(.69,.77)) }
                2 -> { cx+=123*walk(.52,.80); cy+=28*phase(.52,.83) }
                3 -> { cx=mix(cx,x,q); cy=mix(cy,y-31,q*q) }
            }
            line(cx,cy,cx-4,cy+11,'k'); line(cx+1,cy,cx-3,cy+11,'y')
        }
        person(Local.DORA,x,y,hx,hy,bx,by,plant*3+wind*2)
        wheel(cx,cy,angle,9.0,bloom)
        if(jam) {
            val land=phase(.14,.37)
            var u=mix(253.0,cx+2,land); var v=mix(89+7*sin(sec*3),cy-2,land)
            when(b) {
                0 -> { u=mix(u,bx,free); v=mix(v,by,free) }
                1 -> { u+=152*walk(.49,.79); v-=26*phase(.49,.63) }
                2 -> { val q=linear(.51,.76); u+=102*q; v+=17*q-42*bow(q) }
                3 -> { val q=linear(.52,.61); u=mix(u,113.0,q); v=mix(v,148.0,q*q); u+=142*walk(.72,.99); v-=7*jump(.72,.82)+3*jump(.82,.92) }
            }
            sprite(u,v+2,LEAF)
        }
    }

    private const val PLANE = "ii............./.iwwiii......../..icwwwiii...../...isccwwwiii../..iwwwwwwwwwwii/.icccccsiiiii../iii..isi......./......i........"
    private const val PAPER = ".........iii.../........iwiwiii/.......icwi..oo/.......iwi...../ii....iwwi...../.iwwiiwwi....../..icwwwwi....../...iccci......./....iii........"
    private fun Stage.runway(id: Int) {
        val b=fork
        val hoop=id==13; val bird=id==14
        val throwUp=hold(.24,.33,.34,.45)
        val x=path(if(hoop) 118.0 else 83.0,.30,if(hoop) .61 else .60)
        val hx=x+7
        val hy=138.0-if(hoop) 5*phase(.24,.37) else 6*throwUp
        val q=linear(.33,.49)
        var px=mix(hx+4,151.0,q); var py=mix(hy-3,106.0,q)-13*bow(q)
        var dir=1
        var unfold=0.0
        val bx=x-7; val by=137.0-if(hoop && b==1) 7*arc(.48,.66) else 0.0
        person(Local.TOM,x,149.0,hx,hy,bx,by,throwUp)
        if(hoop) {
            val tx=hx+5; val ty=hy-9
            line(hx,hy,tx,ty+8,'k')
            for(i in -9..9) dot(tx-sqrt((81-i*i).toDouble())*.46,ty+i,'o')
            val aim=phase(.45,.54)
            px=mix(260.0,130.0,linear(.18,.54)); py=mix(96.0,124.0,phase(.25,.54))
            dir=-1
            when(b) {
                0 -> { px-=151*linear(.54,.88); py+=13*phase(.54,.88) }
                1 -> { val a=linear(.54,.61); px=mix(px,bx,a); py=mix(py,by-2,a) }
                2 -> {
                    py-=9*aim
                    val a=linear(.54,.66)
                    px=mix(px,151.0,a); py=mix(py,148.0,a*a)
                    px+=109*walk(.70,.95); py-=7*jump(.70,.79)+3*jump(.79,.85)
                }
                3 -> {
                    // The top seam deflects the nose upward. A half-turn lines up the return.
                    val turn=linear(.54,.67)
                    px-=25*bow(turn)
                    py-=9*aim*(1-turn)+16*bow(turn)
                    if(t>.605) dir=1
                    px+=147*linear(.67,.92); py+=12*phase(.67,.90)
                }
            }
            sprite(px,py+3,PLANE,dir)
            for(i in -9..9) dot(tx+sqrt((81-i*i).toDouble())*.46,ty+i,'y')
            return
        }
        if(bird) {
            unfold=phase(.41,.50)
            val a=phase(.50,.68)
            when(b) {
                0 -> { px=mix(px,x,a); py=mix(py,126.0,a)-17*bow(a); if(t>.52 && t<.66) dir=-1 }
                1 -> {
                    px+=113*walk(.51,.91); py+=50*phase(.51,.63)-38*phase(.65,.80)
                    splash(px+6,158,life(.63,.72))
                    val nib=phase(.59,.63)-phase(.63,.68)
                    line(px,py,px+6,py+4*nib,'w')
                    if(t>.63) sprite(px+9,py-1,FISH,-1)
                }
                2 -> {
                    px-=178*walk(.50,.92); py+=14*arc(.54,.74)
                    if(t>.50) dir=-1
                    val split=phase(.53,.65)
                    if(split>0) {
                        val sx=px+21*split; val sy=py-10*split+9*bow(split)
                        if(split<.40) sprite(sx,sy,".i./iwi/.i.")
                        else {
                            sprite(sx,sy+2,".iii.../oiwi..i/..iwwwi/...ici.")
                            line(sx,sy,sx+3,sy-2+3*sin(sec*15),'w')
                        }
                    }
                }
                3 -> { px+=113*walk(.49,.88); py-=12*arc(.49,.65); unfold-=phase(.62,.70); py+=26*phase(.68,.90) }
            }
        } else when(b) {
            0 -> { val a=phase(.49,.68); px=mix(px,hx+3,a); py=mix(py,hy-3,a)-13*bow(a); if(t>.50) dir=-1 }
            1 -> { px+=117*walk(.49,.94); py+=52*phase(.49,.67); if(t>.67) reflect(px,161,14); ripple(px,161,life(.67,.81)) }
            2 -> { px+=118*linear(.49,.78); py+=22*phase(.49,.78) }
            3 -> {
                val a=TAU*linear(.49,.65); val home=phase(.65,.79)
                px+=22*sin(a); py+=16*(1-cos(a))
                px=mix(px,hx+3,home); py=mix(py,hy-3,home)
                if(cos(a)<0) dir=-1
            }
        }
        if(unfold<.5) sprite(px,py+3,PLANE,dir) else sprite(px,py+3,PAPER,dir)
        if(unfold>0) {
            val beat=if(b==0) 1-phase(.63,.69) else 1.0
            val high=unfold*(4+6*sin(sec*10)*beat)
            for(i in 0..5) line(px+dir*(i-4),py,px-dir*6*unfold,py-high,if(i==0) 'n' else if(i<3) 'c' else 'w')
        }
    }

    private fun Stage.ball(x: Double,y: Double,i: Int) {
        sprite(x,y+2,when(i) {
            0 -> ".iii./irwri/irrai/iarai/.iii."
            1 -> ".iii./iywyi/iyyoi/ioooi/.iii."
            else -> ".iii./iowyi/iooyi/ijjoi/.iii."
        })
    }
    private fun Stage.oranges() {
        val b=fork
        val x=path(116.0,.36,.66)
        val act=hold(.16,.25,.72,.81)
        val beat=(t-.16)*6
        val throwUp=sin(beat*TAU*1.5)*act
        val hx=x+7; val hy=138-throwUp*3
        val bx=x-7; val by=138+throwUp*3
        person(Local.CAJU,x,149.0,hx,hy,bx,by)
        for(i in 0..2) {
            val cycle=beat+2*i/3.0
            val q=cycle-floor(cycle)
            val high=bow(q)
            val palm=if(i==0) bx else hx
            val rest=if(i==0) by-3 else hy-3-5*(i-1)
            var dx=(q*2-1)*9*(if(floor(cycle).toInt()%2==0) 1 else -1)
            var yy=135-32*high
            val trick=phase(.46,.53)
            when(b) {
                0 -> { dx=mix(dx,7.0,trick); yy=mix(yy,hy-3-i*5,trick) }
                1 -> yy=mix(yy,146-14*high,trick)
                2 -> if(i==2) yy-=23*jump(.50,.63) else {
                    dx=mix(dx,if(i==0) -7.0 else 7.0,trick)
                    yy=mix(yy,if(i==0) by-3 else hy-3,trick)
                }
                3 -> { dx=mix(dx,(i-1)*10.0,trick); yy=mix(yy,135-31*high,trick) }
            }
            val juggling=if(b==0 && t>.53) 1.0 else act
            ball(mix(palm,x+dx,juggling),mix(rest,yy,juggling),i)
        }
    }
    private fun Stage.diabolo() {
        val b=fork
        val x=path(109.0,.31,if(b==1) .53 else .64)
        val send=hold(.39,.46,.47,.58)
        val saw=sin(sec*11)*(1-phase(.39,.46))
        val hx=x+7+send; val hy=137+3*saw-7*send
        val bx=x-7-send; val by=137-3*saw-7*send
        val a=hx+5; val c=bx-5
        val flight=linear(.45,.64)
        val drop=hold(.38,.45,.62,.68)
        val low=140-13*send-8*drop
        var u=x; var v=low-42*bow(flight)
        val reel=phase(.52,.64)
        when(b) {
            0 -> v+=6*jump(.64,.71)
            1 -> {
                u=mix(u,258.0,walk(.48,.88))
                v=mix(v,145.0,reel)-6*jump(.64,.74)-2*jump(.74,.81)
            }
            2 -> v=mix(v,124.0,reel)
            3 -> { u=mix(u,a,reel); v=mix(v,hy-7,reel) }
        }
        person(Local.CAJU,x,149.0,hx,hy,bx,by)
        line(hx,hy,a,hy-7,'y'); line(bx,by,c,by-7,'y')
        val mid=if(b==0 && t>.64) v else low
        line(c,by-7,x,mid,'w'); line(x,mid,a,hy-7,'w')
        sprite(u,v+3,"ii.....ii/iri...iri/iyriiiryi/iyyyyyyyi/iyriiiryi/iri...iri/ii.....ii")
        dot(u+3,v+2*sin(sec*21),'w')
    }
    private const val CUP="iiiiiiiii/.irryrri./.inbbnni./.inbbnni./..iiiii.."
    private fun Stage.topHat() {
        val b=fork
        val x=path(103.0,.31,.66)
        val off=phase(.22,.36)
        val up=if(b==3) jump(.50,.65) else 0.0
        val hx=mix(x,x+10,off); val hy=mix(129.0,138.0,off)-8*bow(off)-7*up
        val kick=if(b==1) arc(.56,.64) else 0.0
        person(Local.CAJU,x,149.0,hx,hy,x-6,139.0,hat=false,kick=kick)
        val cy=hy-26*up
        val q=linear(.39,.60)
        var u=hx; var v=mix(138.0,cy-3,q)-38*bow(q)
        when(b) {
            0 -> v+=3*phase(.60,.63)
            1 -> { val a=phase(.49,.60); u-=3*a; v+=5*a-28*jump(.60,.72); v=mix(v,cy-2,phase(.69,.73)); u+=3*phase(.62,.72) }
            2 -> { u-=5*phase(.49,.61); v=mix(v,128.0,phase(.51,.61)) }
            3 -> v=mix(v,cy-2,phase(.49,.55))
        }
        if(t>=.39) ball(u,v,0)
        sprite(hx,cy+2,if(off<.5) HAT else CUP)
    }

    // Ribs turn around their crown; the hem remains continuous through inversion.
    private fun Stage.canopy(x: Double,y: Double,w: Double,curve: Double,tassel: Double=0.0,waterline: Double=233.0) {
        val width=w.roundToInt().coerceAtLeast(1)
        for(i in -width..width) {
            val u=abs(i.toDouble()/width)
            val rim=y+curve*(1-.13*abs(sin(i*PI/5)))
            val roof=y+curve*(1-sqrt(1-u*u))
            val fabric=when { abs(i)<=3 -> 'y'; abs(i)<=7 -> 'v'; else -> 'p' }
            if(roof>waterline) continue
            line(x+i,roof,x+i,min(rim,waterline),fabric); dot(x+i,roof,'i')
            if(rim<=waterline) dot(x+i,rim,'n')
            if(tassel>0 && i%4==0 && rim<waterline) {
                val dx=2*sin(sec*5+i*.6)*tassel
                line(x+i,rim,x+i+dx,min(waterline,rim+6*tassel),'l')
                if(rim+6*tassel<waterline) line(x+i+dx,rim+6*tassel,x+i-dx,min(waterline,rim+(10+2*cos(i.toDouble()))*tassel),'v')
            }
        }
        if(y-1<=waterline) dot(x,y-1,'i')
    }
    private const val CLOUD="......iiiii....../....iicwwwwii..../..iiwwwwwwwwii../.iwwwwwwwwwwwci./icccwwwwwwwwccci/isscccccccccsssi/.iiiiiiiiiiiiii."
    private fun Stage.umbrella(id: Int) {
        val b=fork; val wet=id==19; val jelly=id==20
        val launch=if(jelly) phase(.36,.49) else 0.0
        val inverted=if(jelly) 0.0 else phase(.27,.38)
        var close=0.0; var reset=0.0; var lift=0.0
        if(id==18) when(b) {
            0 -> reset=phase(.50,.55)
            1 -> close=phase(.46,.60)
            2 -> reset=phase(.63,.71)
            3 -> { reset=phase(.45,.51); lift=26*jump(.50,.73) }
        }
        if(jelly && b==1) lift=29*jump(.50,.84)
        val skid=id==18 && b==2 && t>.45
        val x=if(skid) 108-149*walk(.47,.97) else path(108.0,.33,.60)
        val y=149-lift
        val jolt=if(id==18) arc(.31,.42)+if(b==0) arc(.46,.56) else 0.0 else 0.0
        val pour=if(wet && b!=3) phase(.50,.61) else 0.0
        val hx=x+6+3*jolt; val hy=y-12-4*jolt+4*close
        var cx=hx-4+8*close+6*inverted
        var cy=hy-18+9*inverted-9*reset+3*close
        if(wet) {
            cx+=if(b==0) 12*pour else if(b==1) -8*pour else 0.0
            cy-=if(b==2) 9*arc(.48,.60) else 0.0
            val cloudX=mix(254.0,116.0,walk(.09,.34))+142*walk(.69,.98)
            sprite(cloudX,92,CLOUD)
            for(i in 0..9) {
                val q=linear(.33+i*.012,.39+i*.012)
                if(q>0 && q<1) {
                    val u=mix(cloudX,cx,q)+(i%4-1.5)*4; val v=92+31*q*q
                    line(u,v,u-1,v+3,'l')
                }
            }
        }
        val back=if(jelly && b==3) phase(.55,.70) else 0.0
        val detach=if(jelly && b!=1) phase(.45,.57)-back else 0.0
        var curve=8-16*(inverted-reset)+20*close
        var width=12-10*close
        if(jelly) {
            cy+=2.5*sin(sec*6)*launch-21*detach
            width+=2*sin(sec*6)*launch
            if(b==0) { cx+=42*phase(.48,.71); cy=mix(cy,166.0,phase(.59,.78)); splash(cx,159,life(.69,.81)) }
            if(b==2) for(i in -1..1 step 2) {
                val q=phase(.51,.64)
                if(q>0) canopy(cx+i*29*q+21*phase(.76,.95),cy-11*q+3*sin(sec*4+i),6*q,4*q,q*.6)
            }
        }
        if(wet) cy-=9*pour
        person(Local.CORA,x,y,hx,hy,x-6,y-8-7*jolt,2*jolt,if(skid && t>.67) -1 else 1)
        line(hx,hy,mix(cx,hx-3,detach),mix(cy,hy-16,detach),'k')
        line(hx,hy,hx,hy+3,'y'); line(hx,hy+3,hx-2,hy+2,'y')
        if(!jelly || b!=0 || cy<163) {
            if(wet) {
                curve+=16*pour
                if(b!=3) {
                    for(i in 0..7) {
                        val q=linear(.51+i*.012,.60+i*.012)
                        if(q>0 && q<1) {
                            val u=when(b) { 0->mix(cx,151.0,q); 1->mix(cx,x,q); else->mix(cx,116.0,q) }
                            val v=when(b) { 0->mix(121.0,159.0,q*q); 1->mix(121.0,149.0,q*q); else->mix(119.0,89.0,q) }
                            line(u+i%4-2,v,u+i%4-2,v+5,'l')
                        }
                    }
                    if(b==0) splash(151,160,life(.60,.75))
                }
            }
            canopy(cx,cy,width,curve,launch-back,if(jelly && b==0) 159.0 else 233.0)
            if(wet) {
                val fill=phase(.36,.49)*(1-pour)
                for(i in 1..(fill*5).roundToInt()) line(cx-i*2,cy-i,cx+i*2,cy-i,if(i==5) 'w' else 'l')
            }
        }
    }

    private fun Stage.envelope(x: Double,y: Double,r: Double,dye: Char,panels: Boolean=false) {
        val w=r.roundToInt()
        if(w<1) return
        for(i in -w..w) {
            val u=i.toDouble()/w
            val v=sqrt(1-u*u)
            val top=y-r*v; val low=y+r*v*(1.34-.24*abs(u))
            val color=when {
                abs(i)==w -> 'i'
                panels && abs(u)<.32 -> 'w'
                panels && abs(u)<.68 -> 'o'
                u>.52 -> if(dye=='r') 'a' else 'n'
                else -> dye
            }
            line(x+i,top,x+i,low,color)
            dot(x+i,top,'i'); dot(x+i,low,'i')
        }
        if(w>=3) line(x-w*.62,y-w*.34,x-w*.33,y-w*.62,'w')
        line(x-1,y+r*1.33,x+1,y+r*1.33,dye)
    }
    private fun Stage.pump() {
        val b=fork
        val x=path(93.0,.29,.65)
        val pedal=hold(.21,.26,.46,.50)*(.5+.5*sin(sec*12))
        val take=phase(.54,.69)
        val hx=x+7; val hy=137-2*pedal
        val px=x+8; val py=140+9*phase(.14,.24)-9*take
        person(Local.BENTO,x,149.0,hx,hy,x-5,140.0,2*pedal,kick=pedal)
        line(px,py,px+3,py-4*pedal,'i'); rect(px-2,py-1,7,2,'n')
        line(px+3,py,hx+3,hy,'k')
        var air=phase(.22,.48)
        var u=hx+3; var v=hy-16*air
        when(b) {
            0 -> {
                val q=linear(.49,.79)
                u+=151*q; v+=sin(6*PI*q)*12-21*bow(q); air*=1-.88*q
            }
            1 -> {
                v-=18*phase(.47,.60)
                for(i in -1..1 step 2) {
                    val a=if(i<0) phase(.47,.54) else phase(.55,.62)
                    val c=hx+i*a*11; val d=hy-21*a
                    if(a>0) { line(hx,hy,c,d+8*a,'s'); envelope(c,d,6*a,if(i<0) 'y' else 'b') }
                }
                if(t>.47) line(hx,hy,u,v+10,'s')
            }
            2 -> v-=24*jump(.48,.62)+16*jump(.62,.74)+10*jump(.74,.84)
            3 -> { val a=phase(.48,.64); u=mix(u,x,a); v=mix(v,117.0,a)-15*bow(a) }
        }
        envelope(u,v,9*air,'r')
    }
    private fun Stage.hook() {
        val b=fork
        val x=path(99.0,.36,if(b==1) .52 else .62)
        val hx=x+7; val hy=137.0
        val tip=hx+9; val top=hy-14
        val winch=if(b==0) phase(.50,.66) else 0.0
        val tie=if(b==2) phase(.48,.63) else 0.0
        val loose=if(b==1 || b==3) walk(.49,.87) else 0.0
        val ax=tip-15*tie+if(b==3) 142*loose else 0.0
        val ay=top-6*tie-if(b==3) 18*loose else 0.0
        val enter=walk(.06,.46)
        val u=mix(257.0,ax,enter)+4*sin(sec*3)*(1-winch)+if(b==1) 136*loose else 0.0
        val v=94+3*sin(sec*2)+18*winch-6*tie-if(b==3) 11*loose else 0.0
        val release=if(b==1) phase(.48,.59) else 0.0
        thread(u,v+10,mix(u+sin(sec*3)*4,ax,enter-release),mix(v+34,ay,enter-release),2.0)
        envelope(u,v,8.0,'r')
        person(Local.BENTO,x,149.0,hx,hy,x-5,139.0)
        val pass=if(b==3) phase(.49,.59) else 0.0
        line(mix(hx,ax-2,pass),mix(hy,ay+16,pass),ax,ay,'y')
        sprite(ax,ay+2,".iii./iy.yi/iy..i/.i...")
        if(winch>.2) for(i in 1..(winch*5).roundToInt()) line(ax-2,ay+i,ax+2,ay+i-1,'w')
    }
    private const val BIRD="..iii.../.iyyii../iyoyiyo./iooyyi../.iiii..."
    private fun Stage.gondola() {
        val b=fork
        val x=path(88.0,.30,.61)
        val hx=x+8; val hy=139.0-3*arc(.28,.42)
        val flame=hold(.27,.34,.44,.53)+if(b==0) .8*arc(.50,.60) else 0.0
        val rise=phase(.37,.53)
        var u=mix(hx+4,137.0,rise); var v=hy-27-10*rise
        val fly=walk(.51,.91)
        when(b) {
            0 -> { u+=129*fly; v-=14*phase(.50,.61) }
            1 -> { u+=129*fly; v+=30*phase(.58,.79); ripple(u,158,life(.78,.89)) }
            2 -> { val a=phase(.50,.70); u=mix(u,hx+4,a); v=mix(v,hy-27,a) }
            3 -> { u+=129*fly; v-=6*arc(.52,.81) }
        }
        person(Local.BENTO,x,149.0,hx,hy,x+4,hy-4)
        for(i in -1..1 step 2) line(u+i*4,v+22,u+i*9,v+8,'k')
        val flyOut=if(b==0 || b==3) phase(.48,.59) else 0.0
        val birdX=if(b==0) mix(u,-10.0,walk(.49,.81)) else u+25*flyOut
        val birdY=v+22-17*flyOut+flyOut*3*sin(sec*6)
        if(b==3 && flyOut>0) thread(u+4,v+22,birdX,birdY,4.0)
        sprite(birdX,birdY,BIRD,if(b==0 && t>.50) -1 else 1)
        if(flyOut>.1) line(birdX,birdY-2,birdX-4,birdY-3+4*sin(sec*14),'o')
        sprite(u,v+27,"iiiiiiiii/ihhyhhyhi/.ijhjhji./.ihjhjhi./..iiiii..")
        if(flame>0) {
            val hot=v+18-4*flame
            for(d in -1..1) line(u+d,v+18,u,hot,if(d==0) 'y' else 'r')
            dot(u,v+17,'w')
        }
        envelope(u,v,10.0+2*phase(.29,.40),'r',true)
    }
}