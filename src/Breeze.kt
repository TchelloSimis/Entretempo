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
            listOf("A pipa dá uma volta completa", "Enrola até pegar na vareta", "A rabiola risca a água antes de subir", "A rajada tira os pés de Cauê do chão"), "dry"),
        Tale("Correio de barbante", KITE, "Cauê solta um peixinho de papel que sobe pela linha da pipa.",
            listOf("O recado desliza de volta", "O peixe vira enfeite na rabiola", "O peixe se solta e mergulha", "O peso do recado faz Cauê recolher a pipa"), seconds = 15.0),
        Tale("O dragão de varetas", KITE, "Uma pipa de gomos acorda, abre a boca e estica o pescoço.",
            listOf("Morde a própria cauda", "Molha o focinho no lago", "Dá um puxão e faz Cauê saltar", "Escapa com o carretel"), secret = true, seconds = 16.0),
        Tale("Vento de través", SAIL, "Ari põe a escuna de madeira na água e iça a vela listrada.",
            listOf("Recupera a escuna e volta por onde veio", "Disputa uma corrida com a escuna", "Baixa a vela e leva o casco no braço", "Faz o reboque a pé"), "day", seconds = 15.0),
        Tale("Boia à deriva", SAIL, "Uma boia vem na direção da proa e Ari mexe no leme pelo controle.",
            listOf("Empurra a boia de volta", "Contorna a boia por fora", "A boia quica e cai no mastro", "Recua e deixa a boia passar pela frente"), seconds = 14.0),
        Tale("Estaleiro de baleia", SAIL, "Uma baleia em miniatura sobe sob a quilha do veleiro.",
            listOf("Um esguicho lança o barco", "A baleia vira um berço para o casco", "Uma bolha de espuma leva a escuna pelos ares", "A baleia joga o barco de volta para Ari"), secret = true, seconds = 16.0),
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
            listOf("As sementes voam ao vento", "Recolhe as pétalas e volta a girar", "A flor sai voando com raiz e tudo", "Nascem dois girassóis menores na haste"), secret = true, seconds = 15.0),
        Tale("Dobra na ponta", FOLD, "Tom lança um avião de papel que empina ao pegar vento.",
            listOf("Volta para a mão de Tom", "Faz um pouso na água", "Plana até sair de vista", "Faz um laço antes de descer na mão"), "day"),
        Tale("O alvo móvel", FOLD, "Tom ergue um aro no caminho de um avião que vem de longe.",
            listOf("O avião atravessa o aro", "Tom intercepta o avião com a mão livre", "A ponta bate no aro e cai", "O avião rebate no alto e passa de volta"), seconds = 12.0),
        Tale("Arraia de papel", FOLD, "As dobras do avião de Tom se abrem numa arraia com cauda de fita.",
            listOf("Volta para o boné de Tom", "Risca o lago com a ponta da cauda", "Uma dobra se solta e vira outra arraia", "As dobras se fecham e a arraia volta a ser avião"), secret = true, seconds = 15.0),
        Tale("Laranjas na bandeja", SHOW, "Caju tropeça com uma bandeja na palma da mão. As três laranjas começam a rolar.",
            listOf("As frutas saltam e formam uma pirâmide", "Uma laranja salta por cima da cartola e cai na mão livre", "A bandeja dá uma volta no ar por baixo das frutas", "Derruba a fileira e sai atrás das laranjas"), seconds = 14.0),
        Tale("Carretel de cintura", SHOW, "Caju estica o cordão entre as varetas e lança o diabolô.",
            listOf("Amortece a queda no fio", "O carretel rola e Caju corre atrás", "Pousa na cartola", "Caju apara o eixo na ponta da vareta")),
        Tale("Fundo falso", SHOW, "Caju tira a cartola e uma bola vermelha salta lá de dentro.",
            listOf("A bola cai de volta na cartola", "Dá uma embaixadinha", "Equilibra a bola na testa", "Lança a cartola para buscar a bola"), "dusk"),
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
        Tale("Primeiro voo", AIR, "Zeca acende o queimador de um balão de brinquedo preso por uma âncora.",
            listOf("Recolhe a âncora e ganha altura", "A âncora vai riscando a água", "O fogo se apaga e Zeca apara o cesto", "A âncora prende na margem e o balão oscila até se soltar"), secret = true, seconds = 16.0)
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

    // Tangents in pixels per unit of story time, including at the splice. A glider
    // can change altitude without braking, or surrender speed to the palm at contact.
    private fun Stage.glide(a: Double,b: Double,x0: Double,x1: Double,v0: Double,v1: Double): Double {
        val q=linear(a,b)
        return mix(x0,x1,q*q*(3-2*q)) + (b-a)*q*(1-q)*(v0*(1-q)-v1*q)
    }
    private fun Stage.after(a: Double) = max(0.0,t-a)
    private fun Stage.spring(a: Double,rate: Double=95.0): Double {
        val u=after(a)*rate
        return exp(-u*.39)*sin(u)
    }
    // Integral of a linear throttle, for spinning up, braking or paying out line.
    private fun Stage.throttle(a: Double,b: Double): Double {
        val q=after(a)
        return if(t<b) q*q/(2*(b-a)) else q-(b-a)*.5
    }
    private fun Stage.walk(a: Double,b: Double): Double {
        val u=linear(a,b)
        return when {
            u < .15 -> u*u/.30
            u > .85 -> .85-(1-u)*(1-u)/.30
            else -> u-.075
        }/.85
    }
    // No braking at the stage doors. Plant both feet at 'stop'.
    private fun Stage.path(stop: Double,arrive: Double,leave: Double,exit: Double=278.0) =
        -34+(stop+34)*walk(0.0,arrive)+(exit-stop)*throttle(leave,leave+.055)/(.9725-leave)

    // The glint directly below a hull becomes a broken reflection only after
    // contact; a long reflection must not switch on all at once in mid-air.
    private fun Stage.watermark(x: Double,y: Double,w: Int,q: Double) {
        val width=(w*q).roundToInt()
        if(width>=4) reflect(x,y,width)
        else if(width>0) line(x-width,y+1,x+width,y+1,'l')
    }

    // Each cut ends at the hip. Shoulder, hand and sole positions are articulated below.
    private enum class Local(val cut: String, val sleeve: Char, val skin: Char, val trouser: Char) {
        CAUE("...iii...../..iyyyii.../.iyoooooi../.ioooyyyyii/.ikkhhhhhii/.ikjhhiihi./..ijhhhhhi./...ijhhi.../..iirryii../.iaarryyri./.iarrrryri./..iarrroi../..innnbbi../..iiiiiii..", 'r','h','n'),
        ARI("...iiiiii../..iwwwwwci./.icwwbbwwi./.innnnnnnii/.iccfhhffi./.isfffiifi./.iccfhfffi./.icwwwwci../..iccwwci../...iccwi.../..ibbrbbi../.inwwyrwbi./.inbbbrbbi./.inwwwwwbi./..innnbbi../..iiiiiii..", 'b','f','n'),
        LIA(".ii...iii../iyriikjjkii/irijjjjjjki/.iijkjkhhhi/ijkkjhhiihi/ikiijhhhhhi/.i..ijhhhi./....ivwvi../...ipvvyvi./...ivvvvpi./..ipvvvvyvi/.ipppyvvvpi/.iiiiiiiiii", 'v','h','p'),
        BIA("..iiii...../..ijjkiii../...ijjooji./..ijjjjjoji/.ijjjkkfffi/.ijjftlltti/.ikihttfffi/..iihffhfi./...itwwti../..itgyygti./..imtggtti./..imttggti./..ikhhyhki./...innnni../...iiiiii..", 't','f','b'),
        TOM("...ii....../..ibbiiii../.inbbllbbi./.innbbbbbii/.ijjffhffi./.ijhffifhi./..ihffhffi./...ihhfi.../..iyywwyi../.ioyyllwi../.iorylbbi../.ioyylbbi../..innbbbi../..iiiiiii..", 'y','f','b'),
        CAJU("..iii..ii../.iroriiroi./iarrarrarai/iaarrfffii./.iarhwiwfi./.iahffhfiri/..ihhrrfi../...iwwwi.../..iryiyri../.ipwwywwpi./.ipvwywvpi./.ipwwywwpi./..innrrni../..iiiiiii..", 'v','f','p'),
        CORA(".iiii....../iccwciiii../iscciwwwci./.iicccccci./.iccfhfffi./.ischhiifi./..ihffffhi./...iihfi.../..iaarrri../.iaorrrri../.iaorwyri../.iaorrrri../.iaorwyri../.iaorrrroi./iaaaaooooi./iiiiiiiiii.", 'r','f','k'),
        ZECA("....iii..../..iiyyyii../..ioyyyoi../iiyoooooyii/iyyyyyyyyyi/.ikkhhjhhi./.ikjhhihhi./..ihkkkkki./..ijkhhki../...ibwwbi../..ibwbbwi../.inbwwwwbi./.inbwywwbi./.inbwwwwbi./..ijjyyji../..iiiiiii..", 'w','h','j')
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
    // In stance the shoe has a fixed world coordinate. Only the other knee
    // folds. Reverse playback and walking back both use the same footprints.
    private fun gait(x: Double,stop: Double): Double {
        val p=(x-stop)/6
        return bow(p-floor(p))
    }
    // Counter-swing of the unoccupied arm, sampled from the same stride as
    // the feet. Keep it outside person(): a carried prop must use that wrist.
    private fun swing(x: Double,stop: Double) = 2.3*sin((x-stop)*PI/6)
    private fun Stage.person(who: Local, x: Double, stop: Double, hx: Double, hy: Double,
                             bx: Double=x-5, by: Double=140.0, lean: Double=0.0,
                             y: Double=149.0, dir: Int=1, hat: Boolean=true,
                             kick: Double=0.0, bend: Double=0.0, slide: Double=0.0) {
        val air=((149-y)/5).coerceIn(0.0,1.0)
        val still=max(air,slide)
        val k=floor((x-stop)/6)
        val q=(x-stop)/6-k
        val bob=bow(q)*(1-still)
        val hip=y-5-bob*.88+bend
        focus(x,y-11+bend)
        shadow(x,150,(12-5*air).roundToInt())
        for(i in -1..1 step 2) {
            val swinging=if(k.toInt() and 1 == 0) i<0 else i>0
            val planted=stop+k*6+if(swinging) -3+12*q*q*(3-2*q) else 3.0
            val foot=mix(planted,x+2*i-air*2,still)+if(i>0) kick*5 else 0.0
            val sole=y-(if(swinging) bob*2.3 else 0.0)-(if(i>0) kick*6 else air*2)
            val knee=mix(foot,x+i,.5)+dir*(.45+(y-sole)*.43+bend*.53)
            val kneeY=min(sole-1.5,hip+2)
            for(j in -1..1) {
                val ink=if(j==0) who.trouser else 'i'
                line(x+i+j,hip,knee+j,kneeY,ink)
                line(knee+j,kneeY,foot+j,sole-1,ink)
            }
            rect(foot+dir*.5-1.5,sole-1,4,2,'i')
            rect(foot,sole-1,2,1,if(who==Local.CORA) 'y' else 'w')
        }
        val sx=x+lean
        arm(sx+dir,hip-5,bx,by,who.sleeve,who.skin)
        sprite(sx,hip,who.cut,dir)
        if(who==Local.CAJU && hat) sprite(sx,hip-12,HAT)
        arm(sx-dir,hip-5,hx,hy,who.sleeve,who.skin)
    }

    // Bamboo spine carried by the bridle. The trailing point is also the
    // origin of the first ribbon; banking cannot open a gap at the knot.
    private fun Stage.diamond(x: Double,y: Double,bank: Double) {
        val cy=y.roundToInt()
        for(j in -7..7) {
            val w=if(j<0) 7+j else 7-j
            val cx=(x+j*bank).roundToInt()
            line(cx-w,cy+j,cx+w,cy+j,if(j<0) 'y' else 'r')
            if(w>1) {
                line(cx-w+1,cy+j,cx,cy+j,if(j<0) 'o' else 'a')
                if(j>0) line(cx,cy+j,cx+w-1,cy+j,'w')
            }
            dot(cx-w,cy+j,'i'); dot(cx+w,cy+j,'i')
        }
        line(x-6,y,x+6,y,'r'); dot(x,y,'w')
    }
    private const val FISH = ".....iii../i..iyyyri./iyiryyiiri/.iooyyyri./i..iaaai.."
    private const val DRAGON = "..i...i....../..iyi.iyi..../..igggggii.../.itggwiiigii./igtggwiiggggi/.imttggyyyri./..immmiiwwi../....irraii..."
    private const val SCALE = "..iii../.igygi./iggygti/ittytti/.immmi./..iii.."
    private const val SPOOL = "iiiii/iyoyi/irori/iiiii"
    private fun Stage.thread(x: Double, y: Double, xx: Double, yy: Double, sag: Double) {
        val c = if (night) 'w' else 'c'
        var u = x; var v = y
        for (j in 1..8) {
            val q = j/8.0
            val nx = mix(x,xx,q); val ny = mix(y,yy,q)+sag*bow(q)
            line(u,v,nx,ny,c); u=nx; v=ny
        }
    }

    private fun Stage.kite(id: Int) {
        val b=fork
        val stall=id==0; val dragon=id==2
        val stop=if(dragon) 84.0 else 94.0
        val hop=dragon && b==2 || stall && b==3
        val land=if(dragon) .762 else .695
        val tow=if(hop) phase(.498,land+.018) else 0.0
        val lift=if(hop) (if(dragon) 26 else 15)*jump(.515,land) else 0.0
        val brace=if(hop) arc(.475,.515)+arc(land,land+.057) else 0.0
        val x=path(stop,.34,if(hop) .735 else .647)+24*tow
        val y=149-lift
        val pull=if(stall) hold(.451,.491,.497,.565) else arc(.247,.37)
        val reel=when {
            stall && b==1 -> phase(.477,.642)
            id==1 && b==3 -> phase(.516,.679)
            else -> 0.0
        }
        val letGo=if(dragon && b==3) phase(.498,.585) else 0.0
        val hx=x+7-4*pull-reel+letGo
        val hy=y-12-4*pull-5*min(1.0,lift/6)+2*brace+4*letGo
        val out=phase(.14,.36)
        val lull=if(stall) hold(.344,.485,.485,.582) else 0.0
        val dip=if(stall && b==2) arc(.452,.62) else 0.0
        val drink=if(dragon && b==1) hold(.455,.569,.603,.75) else 0.0
        val curl=if(dragon && b==0) hold(.454,.588,.646,.77) else 0.0
        val loop=if(stall && b==0) TAU*phase(.501,.737) else 0.0
        val drift=out*(5*sin(sec*1.84)+2.5*sin(sec*3.1))
        val fall=if(id==1 && b==3) arc(.49,.68) else 0.0
        var kx=x+13+out*49+drift-14*lull+19*sin(loop)+12*curl+12*dip
        var ky=123-out*27+out*(4*cos(sec*2.27)+2*sin(sec*3.3))+29*lull+
            13*(1-cos(loop))+16*fall-.42*lift
        // The sail catches first. The arm and then the feet take the load.
        if(hop) ky-=8*arc(.463,.568)
        kx=mix(kx,hx+6,reel)
        ky=mix(mix(ky,132.0,dip),hy-4,reel)
        ky=mix(ky,151.0+1.1*sin(sec*6),drink)
        if(dragon && b==3) { kx+=393*throttle(.48,.54); ky-=9*phase(.49,.68) }
        val sx=mix(hx,kx-39-6*sin(sec*3),letGo)
        val sy=mix(hy,ky+35+4*cos(sec*3),letGo)
        val sag=(1.7+10*lull*(1-pull)+5*fall+3*drink)*(1-reel)*(1-min(1.0,lift/8))
        thread(sx,sy,kx,ky,sag)
        val feed=if(id==1) hold(.212,.28,.318,.38) else reel
        val bx=mix(x-5+swing(x,stop),hx+3,feed); val by=mix(y-9,hy-2,feed)
        person(Local.CAUE,x,stop,hx,hy,bx,by,-2*pull+brace,y,bend=1.8*brace)
        sprite(sx,sy+1,SPOOL)
        dot(sx+sin(sec*9),sy-1,'w')
        if(dragon) {
            var tx=kx; var ty=ky
            for(i in 1..10) {
                val a=mix(.39-.97*drink+.41*sin(3*sec-i*.75), (i-.5)*TAU/10,curl)
                val nx=tx-(3+3*out)*cos(a); val ny=ty+(3+3*out)*sin(a)
                line(tx,ty,nx,ny,'y'); sprite(nx,ny+3,SCALE)
                if(i%2==0) line(nx-1,ny-2,nx-2,ny-5,'o')
                tx=nx; ty=ny
            }
            sprite(kx,ky+3,DRAGON)
            val open=(1+3*arc(.338,.49)+2*arc(.49,.59))*(1-curl)
            line(kx-1,ky+2,kx+5,ky+2+open,'i'); line(kx,ky+2,kx+5,ky+1+open,'r')
            if(b==1) ripple(148,155,life(.566,.68))
            return
        }
        // Four articulated bows; the tip trails the turn rather than translating
        // as a rigid second sprite. The skimming branch straightens at contact.
        val bank=(.22*sin(sec*2.9)+.26*pull+.38*sin(loop))*(1-reel)*(1-dip)
        var tx=kx+7*bank; var ty=ky+7
        for(i in 1..4) {
            val a=(.42+.32*sin(sec*3-i*.79)+.6*sin(loop-.31*i)*sin(loop*.5))*(1-dip)
            val len=4.3-2.45*reel
            val nx=tx-len*sin(a); val ny=ty+len*cos(a)
            line(tx,ty,nx,ny,'n'); sprite(nx,ny+1,"r.r/.y./r.r")
            tx=nx; ty=ny
        }
        diamond(kx,ky,bank)
        if(stall && b==2) ripple(161,156,life(.523,.643))
        if(id==1) {
            val climb=phase(.295,.489)-if(b==0) phase(.517,.68) else 0.0
            var fx=mix(hx,kx,climb); var fy=mix(hy,ky,climb)+bow(climb)*sag
            if(t<.295) { fx=mix(bx+2,hx,feed); fy=mix(by-2,hy,feed) }
            if(b==1) {
                val tie=phase(.494,.627)
                fx=mix(fx,tx,tie)+4*bow(tie); fy=mix(fy,ty,tie)
            }
            if(b==2 && t>=.50) {
                // Pin the point of release, not the moving hand on the way out.
                val x0=stop+62+5*sin(7.5*1.84)+2.5*sin(7.5*3.1)
                val y0=96+4*cos(7.5*2.27)+2*sin(7.5*3.3)
                val q=linear(.50,.657)
                fx=x0+14*q+90*after(.657)+245*throttle(.657,.698)
                fy=mix(y0,158.0,q*q)-6*bow(q)+2*spring(.657)+sin(after(.657)*52)
                splash(x0+14,160,life(.657,.748))
                watermark(fx,160.0,9,phase(.657,.694))
            }
            sprite(fx,fy+2,FISH)
        }
    }

    private const val KEEL = "iiiiiiiiiiiiiiiiiiiii/.irrrrwywrrrwyyyrrai./..iaaaaaaaaaaaaaai.../...iiiiiiiiiiiiii...."
    private const val BUOY = "..iiiii../.irwwyri./iriiiiiwi/iwi...iri/iriiiiiwi/.iwyrrwi./..iiiii.."
    private const val WHALE = "...................iii...../......iiiiiiiii...ilbi..ii./....iilllllllbbi..ilbiilbi./...illwwlllllbbbi..ibbbbi../..illlllllbbbbbbbi..ibbi.../.illllllbbbbbbbbbbiiibbi.../illlwibbbbbbbbbbbbbbbbi..../ibbbwibbbbbbnnbbbbbnni...../ibbbbbbbbbbbbnnbnnnii....../.iwwwwcccccccbbciii......../..iiccccccccccii.........../....iiiiiiiiii............."
    private fun Stage.sloop(x: Double,y: Double,d: Int,sail: Double,heel: Double) {
        val top=x+heel
        line(x,y-3,top,y-20,'i'); line(top,y-20,top-5*d,y-19+sin(sec*6),'r'); line(top,y-18,top-3*d,y-19,'y')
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
    }

    private fun Stage.shipyard(id: Int) {
        val b=fork
        val launch=id==3; val whale=id==5
        val fetch=launch && (b==0 || b==2)
        val race=launch && b==1; val tow=launch && b==3
        val left=launch && b==0
        val leave=when { fetch -> .705; race -> .473; tow -> .53; whale && b==3 -> .72; else -> .613 }
        val x=path(91.0,.303,leave,if(left) -42.0 else if(tow) 306.0 else 276.0)
        val set=if(launch) hold(.244,.321,.34,.422) else 0.0
        val lift=if(fetch) hold(.551,.636,.639,.707) else 0.0
        val bend=set+lift
        val tug=if(fetch) arc(.48,.589) else if(tow) arc(.537,.65) else 0.0
        val catch=if(whale && b==3) hold(.562,.684,.689,.772) else 0.0
        val controller=if(whale && b==3) phase(.559,.66) else 0.0
        val hx=x+7+4*bend-3*tug+2*catch
        val hy=138+11*bend-3*tug-5*catch+if(whale && b==3) 4*spring(.69) else 0.0
        val heel=1.36*sin(sec*2.5)+.55*sin(sec*4.3)
        var lean=heel
        var sail=1.0
        var sx: Double
        var sy=160+sin(sec*3.33)
        var reflection=1.0
        var ux=0.0; var uy=0.0
        if(launch) {
            val release=phase(.302,.342)
            val take=if(fetch) phase(.612,.657) else 0.0
            // The hull is supported on the palm, then on the water. The painter
            // is a permanent line: it pays out, slackens, and pulls at the bow.
            val loose=release-take
            sail=phase(.348,.44)-if(b==2) phase(.46,.581) else 0.0
            lean=loose*(heel-3*tug)
            val run=if(t<.45) glide(.333,.45,110.0,136.0,38.0,314.0) else when {
                race -> 136+314*after(.45)+57*throttle(.48,.62)
                tow -> {
                    val turn=phase(.49,.695)
                    mix(glide(.45,.695,136.0,152.0,314.0,-73.0),x-31,turn)
                }
                else -> glide(.45,.635,136.0,109.0,314.0,-126.0)
            }
            sx=mix(hx+8,run,loose)
            sy=mix(hy+2,sy+2*spring(.339),loose)
            reflection=phase(.325,.362)-if(fetch) phase(.614,.643) else 0.0
            ripple(110,160,life(.339,.454))
            val releaseLine=if(race) phase(.462,.553) else 0.0
            val end=sx-8+if(tow) 16*phase(.553,.668) else 0.0
            thread(mix(hx,end,releaseLine),mix(hy,sy-2,releaseLine),end,sy-2,
                (1-releaseLine)*loose*(2+5*arc(.348,.486)+if(tow) 7*arc(.488,.604) else 0.0))
        } else if(whale) {
            val wx=glide(.24,.5,118.0,138.0,35.0,128.0)+128*after(.5)+224*throttle(.525,.666)
            val surface=hold(.332,.474,if(b==1) .687 else .54,if(b==1) .803 else .664)
            val wy=175-23*surface+sin(sec*3.33)
            val keel=wy-10
            val lift=phase(.36,.413)
            sx=mix(glide(0.0,.413,-22.0,127.0,359.0,140.0),wx,lift)
            sy=min(sy,keel)
            val jet=b==0 || b==3
            if(jet && t>=.497) {
                val q=linear(.497,.69)
                val home=b==3
                sx=if(home) mix(137.62,108.0,q)+7*bow(q) else 137.62+58*q+281*after(.69)
                sy=mix(142+sin(.497*16*3.33),if(home) 135.0 else 160.0,q)-36*bow(q)
                if(t>=.69) {
                    sy=if(home) hy+2 else 160+3*spring(.69)+sin(53*after(.69))
                    if(home) sx=hx+8+phase(.69,.726)*2
                }
                // The jet breaks away; the boat finishes the parabola on its own.
                val thrust=(1-phase(.53,.603))*bow(q)
                if(thrust>0) for(i in -1..1) {
                    val top=mix(min(161.0,keel),sy,1-phase(.53,.603))
                    line(wx+i,min(161.0,keel),mix(wx,sx,1-phase(.53,.603))+i*thrust*7,top,if(i==0) 'w' else 'l')
                }
                lean+=if(home) 4*bow(q) else -4*bow(q)+3*spring(.69)
                if(!home) splash(195.62,160,life(.69,.802))
            }
            if(b==2) {
                val foam=phase(.46,.568)
                sy=mix(sy,142-31*phase(.519,.78)+3*sin(sec*2.8),phase(.512,.608))
                orb(sx,sy-10*foam,17*foam)
            }
            reflection=1-phase(.362,.409)+when(b) { 0->phase(.681,.712); 1->phase(.733,.778); else->0.0 }
            sprite(wx,wy,WHALE,-1,161)
            ripple(128,161,life(.342,.474))
            if(b==1) ripple(194,161,life(.732,.852)) else ripple(157,161,life(.59,.695))
        } else {
            // Centre separation at impact: half hull + half ring. Both objects
            // retain velocity through a bypass; no stopped pose at the fork.
            val at=.508
            val under=160+sin(sec*3.33)
            sx=glide(0.0,at,-18.0,137.0,355.0,210.0)
            ux=glide(.08,at,261.0,151.0,-291.0,-187.0)
            uy=under+.65*sin(sec*5)
            when(b) {
                0,2 -> {
                    val go=after(at)
                    sx+=if(b==0) 42*go+277*throttle(at,.602) else 165*go+101*throttle(at,.571)
                    lean-=6*spring(at)
                    if(b==0) { if(t>=at) ux=sx+14+3*spring(at); uy-=3*jump(at,.568) }
                    else {
                        val q=linear(at,.65)
                        ux=mix(ux,sx+lean*.6,q*q)
                        uy=mix(uy,sy-12,q)-26*bow(q)+3*spring(.65)
                    }
                }
                1,3 -> {
                    val detour=arc(.456,.687)
                    ux-=187*after(at)+185*throttle(at,.574)
                    if(b==1) { sy+=10*detour; sx+=283*after(at); uy-=3*detour }
                    else { sy-=4*detour; uy+=9*detour; sx+=210*after(at)-580*throttle(.45,.52)+813*throttle(.543,.645) }
                    lean+=if(b==1) 3*detour else -4*detour
                }
            }
            watermark(ux,uy,8,if(b==2) 1-phase(at-.018,at) else 1.0)
            if((b!=2 && b!=3) || t<at) sprite(ux,uy,BUOY)
        }
        watermark(sx,max(158.0,sy),18,reflection)
        person(Local.ARI,x,91.0,hx,hy,x+4-9*controller,138.0,3*bend-2*tug+catch,
            dir=if(left && t>.72) -1 else 1,bend=3*bend)
        if(!launch) {
            val steer=if(whale) arc(.38,.50) else arc(.431,.535)
            val radio=x+5-11*controller
            sprite(radio,140,"iiiii/isryi/iiiii")
            line(radio+1,137,radio+1+3*steer,133,'w'); dot(radio+1+3*steer,133,'r')
        }
        sloop(sx,sy,1,sail,lean)
        if(id==4 && (b==2 || b==3) && t>=.508) sprite(ux,uy,BUOY)
    }

    // Snap the centre, not every point on a moving circle independently. On
    // rupture each sector shrinks into its own droplet before falling.
    private fun Stage.orb(x: Double,y: Double,r: Double,squash: Double=0.0,burst: Double=0.0) {
        if(r<.6 || burst>=1) return
        val cx=x.roundToInt(); val cy=y.roundToInt()
        val w=r*(1+squash); val h=r*(1-squash)
        for(i in 0..7) {
            if(burst>.81+.026*((i*3)%8)) continue
            val a=(i+.5)*TAU/8
            val scale=burst*(7+i%3)
            val dx=cos(a)*scale; val dy=sin(a)*scale+14*burst*burst
            val col=when(i) { 0,1->'v'; 4,5->'w'; else->'l' }
            val n=if(r>6) 6 else 3
            var u=cx+w*cos(a); var v=cy+h*sin(a)
            for(j in 0..n) {
                val angle=a+(j.toDouble()/n-.5)*PI*.25*max(0.0,1-2*burst)
                val xx=cx+w*cos(angle)+dx; val yy=cy+h*sin(angle)+dy
                if(j>0) {
                    if(r>6 && burst<.3) line(u,v+1,xx,yy+1,if(i<4) 'p' else 'b')
                    line(u,v,xx,yy,col)
                }
                u=xx; v=yy
            }
        }
        if(r>3 && burst<.11) {
            line(cx-w*.7,cy-h*.34,cx-w*.42,cy-h*.64,'w'); dot(cx-w*.18,cy-h*.7,'w')
            line(cx+w*.1,cy+h*.86,cx+w*.48,cy+h*.72,'l')
        }
    }
    private fun Stage.soap(id: Int) {
        val b=fork; val ride=id==8; val fly=id==7
        val train=id==6 && b%2==1
        val blow=hold(.215,.31,if(train) .569 else .402,if(train) .641 else .492)
        val fall=ride && b==0
        val sit=if(fall) hold(.632,.663,.687,.735) else 0.0
        val stop=if(ride) 100.0 else 86.0
        val x=path(stop,.301,when { fall -> .724; ride -> .476; else -> .659 })
        var h=0.0
        if(ride) {
            h=6*phase(.314,.417)+17*phase(.391,.542)
            when(b) {
                0 -> { val q=linear(.543,.634); h*=1-q*q }
                1 -> { val q=linear(.47,.585); h=mix(h,6.0,q*q)+3*jump(.585,.641) }
                2 -> { val q=linear(.46,.547); h=mix(h,6.0,q*q)+26*jump(.547,.66)+16*jump(.66,.754)+8*jump(.754,.822) }
                3 -> h+=15*phase(.512,.81)+3*sin(after(.55)*39)*phase(.55,.633)
            }
        }
        val y=149-h
        val net=if(id==6 && b==3) hold(.491,.61,.704,.78) else 0.0
        val hx=x+6+2*net; val hy=y-9-2*blow-6*net+3*sit
        val wx=hx+2; val wy=hy-5
        val lean=blow-2*sit+if(ride && b==1) 1.4*sin((x-stop)/16)*phase(.58,.64) else 0.0
        val by=y-9-3*blow+3*sit
        val bottle=x-5+swing(x,stop)*(1-min(1.0,h/5))
        person(Local.LIA,x,stop,hx,hy,bottle,by,lean,y,kick=.78*sit,bend=4*sit)
        line(hx,hy,wx,wy+2,'y'); sprite(wx,wy+2,".iii./iy.yi/iy.yi/iy.yi/.iii.")
        sprite(bottle,by+3,".ii./illi/ibbi/iiii")
        if(ride) {
            val wrap=phase(.302,.421)
            val spin=if(b==1) (x-stop)/16 else 0.0
            val burst=if(fall) linear(.543,.621) else 0.0
            val squash=when(b) {
                1 -> .15*spring(.585)
                2 -> .24*spring(.547)+.21*spring(.66)+.17*spring(.754)+.1*spring(.822)
                else -> 0.0
            }
            val cx=mix(wx,x,wrap); val cy=mix(wy,y-10,wrap)-if(fall) 23*linear(.543,.634).pow(2) else 0.0
            orb(cx,cy,16*wrap,squash,burst)
            if(wrap>.44 && burst==0.0) sprite(cx+14*wrap*cos(spin),cy+14*wrap*sin(spin),if(wrap<.76) "w" else ".w./wlw/.l.")
            return
        }
        // Pinch-off: centre remains exactly one radius from the wire. From
        // here on it belongs to the wind; Lia moving away cannot drag it.
        val grow=phase(.286,.383)
        val since=after(.383)
        var cx=if(t<.383) wx+9*grow else 103+232*since+82*throttle(.39,.55)
        var cy=if(t<.383) wy else 133-25*(1-exp(-since*12))-24*since+2.5*sin(41*since)
        var r=9*grow
        var pop=0.0; var flat=.035*sin(6*sec)*grow
        if(fly) {
            val press=arc(.511,.591)
            cy+=3*press; flat+=.17*press
            when(b) {
                0 -> cy-=7*arc(.56,.91)
                1 -> pop=linear(.536,.602)
                2 -> {
                    val q=linear(.518,.673)
                    cy=mix(cy,150.0,q*q)-14*jump(.673,.823)-7*jump(.823,.938)
                    flat+=.25*spring(.673)
                    ripple(103+232*.29+82*.203,159,life(.673,.81))
                }
                3 -> cy-=13*phase(.56,.79)
            }
            val settle=phase(.363,.511)
            var u=mix(256-309*after(.189),cx,settle)
            var v=mix(88+5*sin(sec*3),cy-9*(1-flat),settle)
            var airborne=1-settle
            if(b==1) {
                val flee=phase(.536,.6)
                airborne+=flee
                u-=706*throttle(.536,.584)
                v+=flee*(6*sin(sec*4)-16)
            }
            if(b==3) {
                val q=phase(.539,.688); airborne+=bow(q)
                u=mix(u,x+lean,q); v=mix(v,y-17-gait(x,stop)*.88,q)-19*bow(q)
            }
            val wing=2.8+(.7+2.4*airborne)*sin(sec*15)
            for(d in -1..1 step 2) {
                line(u,v-1,u+d*3,v-3-wing,'i'); line(u+d,v-1,u+d*3,v-2-wing,'o')
                dot(u+d*2,v-2-wing,'y'); dot(u+d*2,v-1,'r')
            }
            line(u,v-3,u,v,'i')
        } else when(b) {
            0 -> { cy-=13*phase(.473,.656); pop=linear(.605,.677) }
            1 -> for(i in 0..3) {
                val start=.45+i*.037
                val q=phase(start,start+.032); val age=after(start+.032)
                val size=q*(3.2+i*.57)
                orb(94+size+(365+22*i)*age,133-(31-4*i)*(1-exp(-age*8))+3*sin(age*27),size)
            }
            2 -> {
                val q=linear(.467,.602)
                cy=mix(cy,150.0,q*q)-27*jump(.602,.758)-13*jump(.758,.881)-6*jump(.881,.954)
                flat+=.25*spring(.602)+.19*spring(.758)+.14*spring(.881)
                ripple(103+232*.219+82*.132,159,life(.602,.724))
                ripple(103+232*.375+82*.288,159,life(.758,.864))
            }
            3 -> {
                val q=phase(.472,.64)
                cx=mix(cx,wx,q); cy=mix(cy,wy,q)-10*bow(q)
                r*=1-phase(.638,.715)
            }
        }
        orb(cx,cy,r,flat,pop)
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

    // The bamboo helicopter turns about the shaft, not like the vertical
    // pinwheel. Front and rear blades alternate across a shallow ellipse.
    private fun Stage.chopper(x: Double,y: Double,a: Double,tilt: Double) {
        line(x,y,x+tilt,y+10,'i'); line(x+1,y,x+tilt+1,y+10,'y')
        for(i in 0..2) {
            val p=a+i*TAU/3
            val u=11*cos(p); val v=3.8*sin(p)-u*tilt*.09
            for(j in -1..1) line(x,y+j,x+u,y+v+j,if(j==0) "ryl"[i] else 'i')
            line(x+u*.38,y+v*.38-1,x+u,y+v-1,"ryl"[i])
            dot(x+u,y+v,'w')
        }
        sprite(x,y+2,".iii./iyryi/irooi/.iii.")
    }
    private fun Stage.rotor(id: Int) {
        val b=fork; val jam=id==9; val flower=id==11
        val stop=if(flower) 104.0 else 94.0
        val vault=jam && b==3
        val x=path(stop,.288,when { vault -> .593; flower -> .682; id==10 -> .707; else -> .613 })
        val shake=if(vault) 4*sin((t-.45)*106)*arc(.45,.558) else 0.0
        val y=149.0-if(vault) 11*jump(.639,.736) else 0.0
        val plant=if(flower) hold(.297,.394,.667,.757) else 0.0
        val breath=if(jam && b==1) hold(.458,.502,.556,.628) else 0.0
        val reach=if(jam && b==0) hold(.454,.53,.539,.631) else 0.0
        val tug=if(id==10) hold(.293,.364,.383,.454) else 0.0
        val snatch=if(id==10 && b==0) arc(.609,.75) else 0.0
        val launch=if(id==10) arc(.342,.424) else 0.0
        val punch=if(jam && b==2) arc(.458,.54) else 0.0
        val cede=if(flower && b==2) phase(.53,.639) else 0.0
        val hx=x+8-2*breath+3*snatch+2*punch
        val hy=y-11+5*plant+shake-3*breath-4*snatch-3*launch-3*punch+if(id==10 && b==0) 4*spring(.68) else 0.0
        val bx=x-5+14*reach+8*plant-3*tug+swing(x,stop); val by=y-9-10*reach-2*tug
        var cx=hx+5; var cy=hy-11+2*breath
        var angle: Double
        var bloom=0.0
        if(jam) {
            // Trap the leading edge and wind the paper back a fraction. Resume
            // only after the hand, breath, or shake has freed the axle.
            angle=86*(t-throttle(.366,.396))-.66*spring(.385)+when(b) {
                0 -> 84*throttle(.545,.611)
                1 -> -123*throttle(.488,.538)+54*throttle(.609,.741)
                2 -> 182*throttle(.46,.518)-110*throttle(.539,.725)
                else -> 96*throttle(.513,.598)
            }
            line(hx,hy,cx,cy,'k'); line(hx+1,hy,cx+1,cy,'y')
        } else if(flower) {
            bloom=phase(.39,.501)-if(b==1) phase(.515,.649) else 0.0
            angle=51*(t-throttle(.354,.411))+if(b==1) 83*throttle(.596,.702) else 0.0
            val rise=if(b==2) throttle(.526,.603) else 0.0
            // Stem foot coincides with the paving when planted. Roots leave it
            // before Bia lets go; after that the bloom has its own trajectory.
            val foot=mix(hx,112+397*rise,cede)
            val base=mix(hy+3+3*plant,149-41*(1-exp(-rise*12))+4*sin(43*rise),cede)
            cx=foot+5+4*plant+cede*4*sin(sec*2)
            cy=base-15-8*max(plant,cede)
            line(cx,cy,foot,base,'m'); line(cx+1,cy,foot+1,base,'g')
            if(cede==0.0) line(hx,hy,hx+2,hy,'y')
            if(cede>0) for(i in -1..1) line(foot,base,foot+4*cede*i,base+cede*(4-abs(i)),'j')
            if(b==3) for(d in -1..1 step 2) {
                val q=phase(.488,.641); val u=cx-2+d*16*q; val v=cy+7-15*q
                line(cx-2,cy+7,u,v,'m'); if(q>.14) wheel(u,v,sec,4.8*q,q)
            }
            if(b==0) for(i in 0..4) {
                val age=after(.506+i*.023)
                if(age>0) {
                    val u=121+(312+27*i)*age; val v=126-27*(1-exp(-13*age))+age*41+5*sin(age*31+i)
                    sprite(u,v,"w.w/.y./.k.")
                }
            }
        } else {
            val unwind=hold(.26,.294,.364,.384)
            if(unwind>0) line(mix(hx,bx,unwind),mix(hy,by,unwind),hx,hy,'w')
            val release=.382
            val brake=when(b) { 0,3 -> .674; 1 -> .687; else -> .865 }
            angle=126*throttle(.294,.38)-70*throttle(.401,.671)-56*throttle(brake,brake+.086)
            cx=hx+3; cy=hy-10
            var tilt=-3.0
            if(t>=release) {
                val apex=.502
                cx=glide(release,apex,105.0,140.0,338.0,221.0)
                cy=glide(release,apex,125.0,89.0,-616.0,-4.0)
                if(t>=apex) when(b) {
                    0,3 -> {
                        val palm=b==0
                        val target=if(palm) 105.0 else 94.0
                        cx=glide(apex,.68,140.0,target,221.0,-229.0)
                        cy=glide(apex,.68,89.0,if(palm) 124.0 else 120.0,-4.0,343.0)
                        tilt+=3*phase(.555,.68)
                        if(t>=.68) { cx=if(palm) hx else x; cy=if(palm) hy-10 else 120-.88*gait(x,stop)+spring(.68) }
                    }
                    1 -> {
                        cx=140+221*after(apex)+111*throttle(.524,.653)
                        cy=glide(apex,.687,89.0,149.0,-4.0,584.0)-21*jump(.687,.801)-9*jump(.801,.89)-3*jump(.89,.946)
                        splash(191.8185,159,life(.687,.781))
                        ripple(229.6665,159,life(.801,.908))
                        tilt+=4*spring(.687)
                    }
                    2 -> {
                        cx=140+221*after(apex)+192*throttle(.51,.618)
                        cy=89+121*after(apex)-13*arc(.502,.719)
                    }
                }
            }
            person(Local.BIA,x,stop,hx,hy,bx,by,launch+snatch)
            chopper(cx,cy,angle,tilt)
            return
        }
        person(Local.BIA,x,stop,hx,hy,bx,by,plant*3+breath*2+punch,y,bend=2*plant)
        wheel(cx,cy,angle,9.0,bloom)
        if(jam) {
            val catch=phase(.321,.366)
            var u=mix(254-550*after(.102),cx-4,catch)
            var v=mix(91+7*sin(sec*3.37)+86*after(.142),cy+3,catch)
            when(b) {
                0 -> { val free=phase(.527,.551); u=mix(u,bx,free); v=mix(v,by,free) }
                1 -> {
                    val age=after(.495)
                    u=mix(u,103+378*age,phase(.495,.538)); v=mix(v,103+6*sin(51*age)+38*age,phase(.495,.61))
                }
                2 -> {
                    val q=linear(.506,.778)
                    // Leave the blade tangentially; keep tumbling through the exit.
                    u=mix(u,108+390*after(.506),phase(.506,.533))
                    v=mix(v,126.0,q)-37*bow(q)+5*sin(58*after(.778))
                }
                3 -> {
                    val q=linear(.52,.611)
                    u=mix(u,122.0,q)+526*throttle(.728,.771)
                    v=mix(v,147.0,q*q)-7*jump(.728,.816)-4*jump(.816,.907)-2*jump(.907,.973)
                }
            }
            sprite(u,v+2,LEAF)
        }
    }

    // Folded delta in its own axes: the nose turns through the loop. A bank
    // foreshortens the fuselage instead of mirroring fifteen pixels in one frame.
    private fun Stage.delta(x: Double,y: Double,a: Double,bank: Double=1.0,fold: Double=0.0) {
        val c=cos(a); val s=sin(a)
        val span=4+fold*(6+1.8*sin(sec*5))
        if(fold>0) {
            var tx=x; var ty=y
            for(i in 1..6) {
                val nx=x-bank*(6+i*2.3)*fold; val ny=y+(i*1.9+2*sin(sec*5-i*.72))*fold
                line(tx,ty,nx,ny,if(i%2==0) 'o' else 'y')
                tx=nx; ty=ny
            }
        }
        val cx=x.roundToInt(); val cy=y.roundToInt()
        // Inverse sample the paper in its own frame. Rotating a set of narrow
        // world-space stripes instead would leave holes on the diagonal.
        val scale=max(.19,abs(bank))*(if(bank<0) -1 else 1)
        for(j in -12..12) for(i in -12..12) {
            val u=(i*c+j*s)/scale
            if(abs(u)>7.4) continue
            val v=j*c-i*s
            val plane=(7.6-u)*.33
            val wing=span*(1-abs(u)*.126)
            val high=mix(plane,wing,fold)
            val low=high*.86
            if(v < -high || v>low) continue
            val edge=v<1-high || v>low-1 || u < -6.4
            val ink=when {
                edge -> if(v<0) 'i' else 'n'
                abs(v)<.55 -> 'w'
                v>0 -> if(v>low*.58) 's' else 'c'
                fold>.4 && abs(u)<1.1 -> 'l'
                else -> 'w'
            }
            dot(cx+i,cy+j,ink)
        }
        line(cx-5*c*bank,cy-5*s*bank,cx+6*c*bank,cy+6*s*bank,'w')
        dot(cx+6*c*bank,cy+6*s*bank,'o')
        if(fold>.64) for(d in -1..1 step 2) dot(cx+3*bank,cy+2*d,'n')
    }
    private fun Stage.runway(id: Int) {
        val b=fork; val hoop=id==13; val ray=id==14
        val stop=if(hoop) 118.0 else 83.0
        val home=!hoop && (b==0 || !ray && b==3)
        val x=path(stop,.286,when { home && b==3 -> .74; home -> .698; else -> .625 },264.0)
        val wind=if(hoop) 0.0 else arc(.218,.312)
        val throwUp=if(hoop) 0.0 else hold(.268,.331,.349,.438)
        val receive=if(home && !ray) {
            val end=if(b==3) .741 else .687
            arc(end-.08,end+.068)-.46*spring(end)
        } else 0.0
        val hx=x+7-5*wind+2*throwUp+2*receive
        val hy=138.0-if(hoop) 5*phase(.227,.369) else 6*throwUp+4*receive
        val bx=x-8+swing(x,stop); val by=137.0-if(hoop && b==1) 7*hold(.471,.571,.603,.701) else 0.0
        person(Local.TOM,x,stop,hx,hy,bx,by,throwUp-wind+receive)
        if(hoop) {
            val tx=hx+5; val ty=hy-9
            line(hx,hy,tx,ty+8,'k')
            for(i in -9..9) {
                val edge=sqrt((81-i*i).toDouble())*.46
                dot(tx-edge-1,ty+i,'i'); dot(tx-edge,ty+i,'o')
            }
            val collide=.521
            var px=130-355*(t-.54); var py=124+60*(t-.54)-5*arc(.184,.54)
            var yaw=-1.0; var pitch=-.19
            when(b) {
                0 -> py+=6*arc(.54,.846)
                1 -> {
                    val q=phase(.535,.6); px=mix(px,bx,q); py=mix(py,by-3,q); pitch*=1-q
                }
                2,3 -> {
                    val aim=phase(.452,collide)
                    py=mix(py,115.0,aim); pitch*=1-aim
                    if(t>=collide && b==2) {
                        val q=linear(collide,.637)
                        px=136.75+169*after(collide)+244*throttle(.674,.752)
                        py=115+31*q*q-8*bow(q)-6*jump(.637,.719)-2*jump(.719,.781)
                        pitch=-.77*bow(q)-.36*jump(.637,.719)-.14*jump(.719,.781)
                    } else if(t>=collide) {
                        val q=linear(collide,.675)
                        px=136.75-30*bow(q)-7*q+471*after(.675)
                        py=115+9*q-19*bow(q)+57*after(.675)
                        yaw=2*phase(.566,.628)-1
                        pitch=.51*bow(q)+.12*phase(.63,.684)
                    }
                }
            }
            delta(px,py,pitch,yaw)
            for(i in -9..9) {
                val edge=sqrt((81-i*i).toDouble())*.46
                dot(tx+edge+1,ty+i,'a'); dot(tx+edge,ty+i,'y')
            }
            return
        }
        if(t<.331) { delta(hx+3,hy-3,-.47*throwUp); return }
        var px=glide(.331,.49,95.0,152.0,441.0,289.0)
        var py=glide(.331,.49,129.0,104.0,-251.0,41.0)
        var pitch=-.47+.58*phase(.331,.49)
        var bank=1.0
        var unfold=if(ray) phase(.398,.501) else 0.0
        if(t>=.49) {
            px+=289*after(.49); py+=41*after(.49)
            if(home) {
                val loop=b==3
                val start=if(loop) .624 else .49
                val end=if(loop) .741 else .687
                if(t<start) {
                    val a=TAU*glide(.49,start,0.0,1.0,3.3,3.3)
                    px=152+14*sin(a); py=104-11*(1-cos(a))
                    pitch=.11-a
                } else {
                    val q=linear(start,end)
                    // Turn into the wind before surrendering momentum to the catch.
                    px=glide(start,end,152.0,if(ray) stop else 95.0,289.0,-304.0)
                    py=glide(start,end,104.0,if(ray) 127.0 else 131.0,41.0,230.0)-12*bow(q)*q
                    bank=1-2*phase(start,start+.073)
                    pitch=.11-.42*phase(start,end)
                    if(t>=end) {
                        val settle=phase(end,end+.04)
                        px=if(ray) x else hx+3
                        py=if(ray) 127-.88*gait(x,stop)+1.8*spring(end) else hy-3
                        pitch=-.31*(1-settle)
                    }
                    if(ray) unfold-=.37*phase(.644,.718)
                }
            } else if(ray) when(b) {
                1 -> {
                    py=glide(.49,.651,104.0,147.0,41.0,0.0)-37*phase(.651,.823)
                    pitch+=.23*arc(.49,.651)-.27*arc(.651,.823)
                    ripple(180,159,life(.637,.769))
                }
                2 -> {
                    py+=10*arc(.49,.765)
                    val q=phase(.516,.63)
                    if(q>0) {
                        val u=px-8-26*q; val v=py-15*q+4*sin(sec*6)*q
                        for(i in -5..5) {
                            val h=(5-abs(i))*q
                            line(u+i*q,v-h,u+i*q,v+h,if(i<0) 'c' else 'w')
                            dot(u+i*q,v-h,'n')
                        }
                        line(u,v,u-10*q,v+6*q,'y')
                    }
                }
                3 -> { unfold-=phase(.601,.734); py-=17*arc(.49,.821); pitch-=.36*arc(.49,.685) }
            } else if(b==1) {
                py=glide(.49,.651,104.0,157.0,41.0,391.0)+2*spring(.651)+sin(56*after(.651))
                px-=135*throttle(.651,.683)
                pitch+=.42*arc(.49,.668)-.11*phase(.636,.688)
                watermark(px,160.0,14,phase(.651,.689))
                ripple(198.53,160,life(.651,.775))
            } else {
                px+=95*throttle(.496,.653); py-=5*arc(.49,.676)
            }
        }
        delta(px,py,pitch,bank,unfold)
    }

    private fun Stage.ball(x: Double,y: Double,i: Int) {
        sprite(x,y+2,when(i) {
            0 -> ".iii./irwri/irrai/iarai/.iii."
            1 -> ".iii./iywyi/iyyoi/ioooi/.iii."
            else -> ".iii./iowyi/iooyi/ijjoi/.iii."
        })
    }
    // A waiter, not a second plate spinner. The palm carries the tray; a
    // missed step rolls the fruit. In the toss the tray has a shorter flight
    // than the oranges and comes to rest on the glove before their landing.
    private fun Stage.oranges() {
        val b=fork
        val x=path(103.0,.302,if(b==3) .619 else .703)
        val toss=b==0 || b==2
        val end=if(b==2) .674 else .639
        val load=if(toss) hold(.452,.476,.478,.493) else 0.0
        val snap=if(toss) hold(.476,.506,.511,.564) else 0.0
        val catch=if(toss) spring(end) else 0.0
        val roll=if(toss) 0.0 else hold(.462,.543,.658,.732)
        val flip=b==2
        val flying=if(flip) jump(.51,.629) else 0.0
        val trip=arc(.29,.421)
        val angle=if(flip) TAU*phase(.51,.629) else .39*roll*(if(b==3) 1 else -1)
        val wobble=.14*sin(sec*7)*trip+.045*sin(sec*5)*(1-phase(.239,.32))
        val tilt=angle+wobble
        val lean=1.5+1.2*trip-roll+snap
        val hx=x+11.0
        val hy=138-7*snap+2*load+3*catch-.73*gait(x,103.0)+if(flip) 3*spring(.629) else 0.0
        val cx=hx+3+2*flying
        val cy=hy-2+3*sin(tilt)*(1-flying)-21*flying
        val bx=x-7+swing(x,103.0); val by=139-5*roll+if(b==1) 4*spring(.63) else 0.0
        person(Local.CAJU,x,103.0,hx,hy,bx,by,lean,bend=load+max(.0,catch))
        line(hx-2,hy,hx+3,hy,'w'); line(hx-1,hy+1,hx+2,hy+1,'c')
        val c=cos(tilt); val s=sin(tilt)
        for(i in -10..10) {
            val u=cx+i*c; val v=cy+i*s
            line(u-s,v+c,u+s,v-c,'n'); dot(u,v,if(abs(i+5)<2) 'r' else 'l')
            dot(u+s,v-c,if(abs(i)>8) 'y' else 'w')
        }
        for(i in 0..2) {
            val side=i-1
            var u=cx+6*side*c+3.5*s; var v=cy+6*side*s-3.5*c
            if(toss && t>=.506) {
                val stack=b==0
                val q=linear(.506,end)
                val dx=if(stack) 2.5 else 6.0
                val high=if(stack && i==1) 4.0 else 0.0
                val springAtLanding = exp(-(.674-.629)*95*.39)*sin((.674-.629)*95)
                val peak=(if(stack) 27 else 37)+if(i==1) 6 else 0
                u=mix(117.0+side*6,cx+side*dx,q)
                v=if(t<end) mix(125.5,132.5-high+(if(flip) 3*springAtLanding else .0),q)-peak*bow(q) else cy-3.5-high
            } else if(b==1 && i==0) {
                // The lowest orange arcs over the top hat into the free hand.
                val q=linear(.526,.63)
                u=mix(u,bx,q); v=mix(v,by-3,q)-23*bow(q)
            } else if(b==3) {
                val drop=.536+(2-i)*.029
                val take=phase(drop-.039,drop)
                val age=after(drop)
                u=mix(u,127.0,take)+(383+36*i)*age
                val q=linear(drop,drop+.081)
                v=mix(v,138.0,take)+9*q*q-5*jump(drop+.081,drop+.161)-2*jump(drop+.161,drop+.213)
                if(age>.073) shadow(u,150,5)
            }
            ball(u,v,if(i==1) 1 else 2)
            dot(u+sin(sec*4+i)*trip,v-2,'g')
        }
    }
    private fun Stage.diabolo() {
        val b=fork
        val x=path(109.0,.315,if(b==1) .61 else .702)
        val send=hold(.388,.452,.469,.575)
        val saw=sin(sec*9.7)*(1-phase(.384,.449))
        val give=if(b==0) 4*spring(.647) else if(b==3) 3*spring(.647) else 0.0
        val hx=x+7+send; val hy=137+3*saw-7*send+give
        val bx=x-7-send; val by=137-3*saw-7*send+if(b==0) give else 0.0
        val a=hx+5; val c=bx-5
        val flight=linear(.45,.647)
        val sag=10-7*send-7*arc(.478,.641)
        val low=(hy+by)*.5-7+sag
        val release=126.0
        val top=125-.88*gait(x,109.0)
        var u=x+3*saw
        var v=low
        if(t>=.45) {
            val target=when(b) { 1 -> 146.0; 2 -> 125.0; 3 -> 130.0; else -> 140.0 }
            u=109+when(b) {
                1 -> 312*after(.45)
                3 -> 12*flight
                else -> 0.0
            }
            v=mix(release,target,flight)-40*bow(flight)
            if(t>=.647) when(b) {
                0 -> { u=x; v=low+2*spring(.647) }
                1 -> { v-=8*jump(.647,.737)+3*jump(.737,.798); shadow(u,150,7) }
                2 -> { u=x; v=top+spring(.647) }
                3 -> { u=a; v=hy-7 }
            }
        }
        person(Local.CAJU,x,109.0,hx,hy,bx,by)
        line(hx,hy,a,hy-7,'y'); line(bx,by,c,by-7,'y')
        val caught=t<.45 || b==0 && t>=.647
        if(caught) {
            line(c,by-7,u,v+1,'w'); line(u,v+1,a,hy-7,'w')
        } else thread(c,by-7,a,hy-7,sag)
        sprite(u,v+3,"ii.....ii/iri...iri/iyriiiryi/iyyyyyyyi/iyriiiryi/iri...iri/ii.....ii")
        val roll=sec*19-181*throttle(.65,.821)
        dot(u+3,v+2*sin(roll),'w'); dot(u-3,v-2*sin(roll),'o')
    }
    private const val CUP="iiiiiiiii/.irryrri./.inbbnni./.inbbnni./..iiiii.."
    private fun Stage.topHat() {
        val b=fork
        val stop=103.0
        val x=path(stop,.308,.711)
        val off=phase(.229,.352)
        val kick=if(b==1) arc(.544,.639) else 0.0
        val dodge=if(b==1) hold(.507,.582,.611,.715) else 0.0
        val throwHat=if(b==3) arc(.483,.559) else 0.0
        val end=when(b) { 0 -> .601; 1 -> .724; 2 -> .6; else -> .673 }
        val catch=if(b!=2) spring(end) else 0.0
        val flick=arc(.348,.414)
        // Feet planted, hips under the ball. The free arm and the hat move
        // against the roll, then lead into the first travelling step.
        val balance=if(b==2) hold(.601,.643,.716,.79)*sin(67.6*(t-.601)) else .0
        val hx=x+10*off+4*dodge-2*balance
        val hy=mix(130-.88*gait(x,stop),138.0,off)-6*bow(off)-4*flick-6*throwHat+4*catch-2*balance
        val lean=if(b==2) hold(.525,.608,.66,.766)+1.4*balance else 1.5*kick
        person(Local.CAJU,x,stop,hx,hy,x-6+swing(x,stop),139+3*balance,lean,hat=false,kick=kick)
        val cy=if(b==3 && t>=.517 && t<.673) mix(132.0,138.0,linear(.517,.673))-27*jump(.517,.673) else hy
        // The ball is occluded, not created at launch. It clears the rim on
        // the way up and disappears behind it again when the crown catches it.
        if(t>=.382) {
            val land=when(b) { 1 -> .592; 2 -> .601; 3 -> .563; else -> .601 }
            val aimX=when(b) { 1 -> 110.0; 2 -> 105.0; else -> 113.0 }
            val aimY=when(b) { 1 -> 140.0; 2 -> 128.0; 3 -> 111.3; else -> 138.0 }
            val turn=linear(.45,land)
            var u=mix(113.0,aimX,turn)
            var v=if(t<.45) glide(.382,.45,134.0,104.0,-617.0,-215.0)
                else glide(.45,land,104.0,aimY,-215.0,if(b==3) 321.0 else 593.0)
            if(t>=land) when(b) {
                1 -> { val up=linear(land,end); u=mix(u,hx,up); v=mix(v,cy,up)-23*bow(up) }
                2 -> { u=x+1+lean+.74*balance; v=128-.88*gait(x,stop)+spring(land) }
                else -> { u=hx; v=cy }
            }
            ball(u,v,0)
        }
        if(off in .41.. .58) {
            line(hx-3,cy-3,hx+3,cy+3,'i'); line(hx-2,cy-3,hx+3,cy+2,'r')
            rect(hx-3,cy-1,5,3,'n')
        } else sprite(hx,cy+2,if(off<.5) HAT else CUP)
    }

    // Ribs hinge at the crown. In the pouring shot the whole bowl rotates
    // around that joint; the lip (not a screen coordinate) is the spout.
    private fun Stage.canopy(x: Double,y: Double,w: Double,curve: Double,tassel: Double=0.0,
                             waterline: Double=233.0,tilt: Double=0.0) {
        val width=w.roundToInt().coerceAtLeast(1)
        val c=cos(tilt); val s=sin(tilt)
        val ox=x.roundToInt(); val oy=y.roundToInt()
        for(i in -width..width) {
            val u=abs(i.toDouble()/width)
            val rim=curve*(1-.13*abs(sin(i*PI/5)))
            val roof=curve*(1-sqrt(1-u*u))
            val fabric=when { u<.27 -> 'y'; u<.62 -> 'v'; else -> 'p' }
            val ax=ox+i*c-roof*s; val ay=oy+i*s+roof*c
            val bx=ox+i*c-rim*s; val by=oy+i*s+rim*c
            if(ay>waterline) continue
            if(tilt!=0.0 && i<width) line(ax+c,ay+s,bx,by,fabric)
            line(ax,ay,bx,min(by,waterline),fabric)
            dot(ax,ay,'i'); if(i%5==0 && ay+1<=waterline) dot(ax,ay+1,'w')
            if(by<=waterline) dot(bx,by,'n')
        }
        // The same seven stitches travel with the breathing hem; none pop
        // in and out as the integer width crosses a multiple of four.
        if(tassel>0) for(i in -3..3) {
            val at=i*w*.297
            val bx=ox+at; val by=oy+curve*(1-.13*abs(sin(at*PI/5)))
            if(by>=waterline) continue
            val dx=2*sin(sec*5+i*2.4)*tassel
            line(bx,by,bx+dx,min(waterline,by+6*tassel),'l')
            if(by+6*tassel<waterline) line(bx+dx,by+6*tassel,bx-dx,min(waterline,by+(10+2*cos(i*4.0))*tassel),'v')
        }
        if(y-1<=waterline) dot(x,y-1,'i')
    }
    private const val CLOUD="......iiiii....../....iicwwwwii..../..iiwwwwwwwwii../.iwwwwwwwwwwwci./icccwwwwwwwwccci/isscccccccccsssi/.iiiiiiiiiiiiii."
    private fun Stage.umbrella(id: Int) {
        val b=fork; val wet=id==19; val jelly=id==20
        val skid=id==18 && b==2
        val chute=id==18 && b==3
        val sail=jelly && b==1
        val invert=if(jelly) 0.0 else phase(.284,.36)+.13*spring(.36)
        val open=when {
            skid -> phase(.617,.694)
            chute -> phase(.457,.509)
            id==18 && b==0 -> phase(.488,.55)+.14*spring(.55)
            else -> 0.0
        }
        val close=if(id==18 && b==1) phase(.458,.61) else 0.0
        val drag=if(skid) hold(.455,.548,.646,.753) else 0.0
        val duck=if(wet && b==1) arc(.563,.682) else 0.0
        val jolt=if(id==18) arc(.312,.415)+if(b==0) arc(.452,.563) else 0.0 else 0.0
        val rise=when {
            chute -> glide(.505,.592,0.0,25.0,542.0,0.0)-glide(.592,.756,0.0,25.0,0.0,225.0)
            sail -> 25*jump(.49,.806)+2*arc(.526,.665)
            else -> 0.0
        }
        val bend=when {
            duck>0 -> 2*duck
            chute -> 2*arc(.462,.505)+2*arc(.756,.812)
            sail -> 2*arc(.806,.863)
            else -> 0.0
        }
        val stop=108.0
        val x=when {
            skid -> path(stop,.322,.468,-47.0)
            sail -> path(stop,.322,.529)
            chute -> path(stop,.322,.561)
            wet -> path(stop,.322,.728)
            else -> path(stop,.322,.621)
        }
        val y=149-rise
        val jet=if(wet && b==2) arc(.475,.575) else 0.0
        val pour=if(wet && b<2) hold(.472,.559,.634,.701) else 0.0
        val heavy=if(wet) phase(.379,.495)*(1-if(b==2) phase(.503,.575) else if(b<2) phase(.51,.608) else 0.0) else 0.0
        val hx=x+7+2*jolt-5*drag
        val hy=y-12-4*jolt+4*close-4*jet+2*heavy+bend-3*min(1.0,rise/7)
        val tilt=if(b==1) -.92*pour else .92*pour
        val px=hx-4+8*close+7*(invert-open)-7*drag
        val py=hy-19+4*(invert-open)+4*close
        var cx=px; var cy=py
        var curve=8-16*(invert-open)+20*close
        var width=13-11*close
        val back=if(jelly && b==3) phase(.56,.709) else 0.0
        val pulse=if(jelly) phase(.348,.461)-back else 0.0
        if(jelly) {
            val separate=if(!sail) phase(.455,.565)-back else 0.0
            val wave=sin(sec*5.3)
            cy+=2.7*wave*pulse-21*separate
            width+=2.2*wave*pulse; curve-=1.4*wave*pulse
            if(b==0) {
                val dive=linear(.539,.749)
                cx=mix(cx,110+237*after(.485),separate)
                cy=mix(cy,169.0,dive*dive)
                ripple(161,159,life(.7,.816))
                splash(166,159,life(.72,.826))
            }
            if(b==2) {
                cx=mix(cx,111+348*throttle(.464,.582),separate)
                for(i in -1..1 step 2) {
                    val q=phase(.505,.66)
                    if(q>0) canopy(cx+i*28*q,cy-12*q+4*sin(sec*4+i)*q,6*q,4*q,q*.6)
                }
            }
        }
        if(wet) {
            val cloudX=glide(.088,.34,262.0,124.0,-648.0,-60.0)-60*after(.34)-249*throttle(.514,.641)
            val cloudY=90+2*sin(sec*2.5)
            sprite(cloudX,cloudY,CLOUD)
            for(i in 0..10) {
                val start=.316+i*.012
                val q=life(start,start+.063)
                if(q in 0.0..1.0) {
                    val u=cloudX+(i%4-1.5)*3+4*q
                    val v=mix(cloudY,120.0,q*q)
                    line(u,v,u-1,v+3,'l'); dot(u,v,'w')
                }
            }
            if(b<3) for(i in 0..8) {
                val start=(if(b==2) .51 else .528)+i*.009
                val q=life(start,start+.071)
                if(q in 0.0..1.0) {
                    val side=if(b==0) 1 else -1
                    val edge=if(b==2) 118.0 else 118+side*14.0
                    val u=mix(edge,when(b) { 0->151.0; 1->109.0; else->cloudX },q)+(i%3-1)*2
                    val v=if(b==2) mix(117.0,cloudY-3,2*q-q*q) else mix(126.0,if(b==0)159.0 else 147.0,q*q)
                    line(u,v-3,u+side,v+1,'l'); dot(u,v,'w')
                }
            }
            if(b==0) splash(151,160,life(.599,.728))
        }
        person(Local.CORA,x,stop,hx,hy,x-6+swing(x,stop),y-8-7*jolt,2*jolt-3*drag,y,
            dir=if(skid && t>.716) -1 else 1,bend=bend,slide=drag)
        val detach=if(jelly && !sail) phase(.455,.565)-back else 0.0
        line(hx,hy,px,if(jelly) py+2.7*sin(sec*5.3)*pulse*(1-detach) else py,'k')
        line(hx,hy,hx,hy+3,'y'); line(hx,hy+3,hx-2,hy+2,'y')
        canopy(cx,cy,width,curve,pulse,if(jelly && b==0) 159.0 else 233.0,tilt)
        if(wet) {
            if(b==1) for(i in 0..4) {
                val q=life(.573+.015*i,.635+.015*i)
                if(q in 0.0..1.0) {
                    val u=x+(i-2)*(1+2*q); val v=132+14*q*q
                    line(u,v,u,v+2,'l')
                }
            }
            val drain=if(b==2) phase(.501,.586) else if(b<2) phase(.516,.606) else 0.0
            val fill=phase(.379,.49)*(1-drain)
            val level=(fill*5).roundToInt()
            for(i in 1..level) {
                val shift=tilt*9
                line(cx-i*2+shift,cy-i,cx+i*2+shift,cy-i,if(i==level) 'w' else 'l')
            }
        }
    }

    private fun Stage.envelope(x: Double,y: Double,r: Double,dye: Char,panels: Boolean=false) {
        val cx=x.roundToInt(); val cy=y.roundToInt()
        val w=r.roundToInt()
        if(w<1) return
        var lastTop=cy.toDouble(); var lastLow=lastTop
        for(i in -w..w) {
            val u=i.toDouble()/w
            val v=sqrt(1-u*u)
            val top=cy-w*v; val low=cy+w*v*(1.34-.24*abs(u))
            val color=when {
                abs(i)==w -> 'i'
                panels && abs(u)<.32 -> 'w'
                panels && abs(u)<.68 -> 'o'
                u>.52 -> if(dye=='r') 'a' else 'n'
                else -> dye
            }
            line(cx+i,top,cx+i,low,color)
            if(i>-w) {
                line(cx+i-1,lastTop,cx+i,top,'i'); line(cx+i-1,lastLow,cx+i,low,'i')
            }
            lastTop=top; lastLow=low
            if(w>5 && !panels && i==w/2) for(j in -2..2 step 2) dot(cx+i,cy+j,if(dye=='r') 'a' else 'n')
        }
        if(w>=3) line(x-w*.62,y-w*.34,x-w*.33,y-w*.62,'w')
        line(cx-1,cy+w*1.33,cx+1,cy+w*1.33,dye)
    }
    private fun Stage.pump() {
        val b=fork
        val x=path(93.0,.261,.722)
        val bouquet=b==1
        val set=hold(.244,.291,.638,.714)
        val count=if(bouquet) 5 else 3
        var pedal=0.0; var air=0.0; var left=0.0; var right=0.0
        // The return stroke does not suck the air back out. Each new neck
        // stays at the nozzle until its own last stroke, then takes the string.
        for(i in 0 until count) {
            val a=.283+.063*i
            pedal+=arc(a,a+.062)
            val stroke=phase(a+.024,a+.061)
            when(i) { 3 -> left=stroke; 4 -> right=stroke; else -> air+=stroke/3 }
        }
        val tap=if(b==2) arc(.461,.496)+arc(.589,.641)+arc(.704,.752)+arc(.814,.854) else 0.0
        val hx=x+7; val hy=137-3*tap+2*pedal
        val px=x+7; val py=140+9*set
        val hand=phase(.635,.714)
        person(Local.ZECA,x,93.0,hx,hy,x-5+12*hand,140.0,1.3*(set-pedal),kick=.79*pedal)
        rect(px-3,py-1,8,2,'n'); rect(px,py-3,4,3,'r')
        line(px+4,py-1,px-3,py-1-5*pedal,'i'); line(px+4,py-2,px-3,py-2-5*pedal,'y')
        line(px+3,py-2,hx+3,hy,'k')
        val nozzle=hx+3
        var u=nozzle; var v=hy-12*air
        when(b) {
            0 -> {
                val q=linear(.487,.808)
                u+=155*(q+.022*sin(6*PI*q))
                v+=sin(6*PI*q)*11-21*bow(q); air*=1-.88*q
                if(q>0 && q<1) line(u,v+12*air,u-4,v+12*air+2*sin(q*18),'r')
            }
            1 -> {
                val raise=phase(.465,.55)
                u+=3*sin(sec*3)*raise; v-=22*raise+3*pedal*raise
                if(raise>0) thread(hx,hy,u,v+12,2*raise)
                for(i in -1..1 step 2) {
                    val size=if(i<0) left else right
                    val tie=if(i<0) phase(.533,.598) else phase(.596,.657)
                    val c=nozzle+tie*(i*13+2*sin(sec*3-i)); val d=hy-8*size-11*tie
                    if(size>0) { thread(hx,hy,c,d+8*size,tie); envelope(c,d,6*size,if(i<0) 'y' else 'b') }
                }
            }
            2 -> {
                val q=linear(.48,.616)
                u+=4*bow(q)-3*jump(.616,.73)
                v-=24*bow(q)+16*jump(.616,.73)+10*jump(.73,.834)
            }
            3 -> {
                val q=linear(.48,.641)
                u=mix(u,x,q)+2*spring(.641)
                v=mix(v,117-.88*gait(x,93.0),q)-16*bow(q)+spring(.641)
            }
        }
        envelope(u,v,9*air,'r')
    }
    private fun Stage.hook() {
        val b=fork
        val x=path(99.0,.338,if(b==1) .55 else .663)
        val catch=arc(.353,.473)
        val winch=if(b==0) phase(.493,.661) else 0.0
        val tie=if(b==2) phase(.496,.638) else 0.0
        val slip=if(b==1) phase(.496,.569) else 0.0
        val fly=if(b==3) phase(.487,.55) else 0.0
        val turn=if(b==0) sin(111*after(.486))*arc(.486,.676) else 0.0
        val hx=x+7+2*catch-3*tie+.8*turn
        val hy=137-3*catch+turn+4*max(slip,fly)
        val hookX=hx+9+turn-15*tie
        val hookY=hy-14+1.5*turn+2*tie
        val ax=mix(hookX,115+346*throttle(.49,.558),fly)
        val ay=mix(hookY,123-12*phase(.492,.69)+3*sin(after(.5)*45),fly)
        val top=mix(ay,129-.88*gait(x,99.0),tie)
        val end=mix(ax,x,tie)
        val free=1-slip
        val arriving=t<.434
        val u=if(arriving) glide(.07,.434,259.0,121.6,-433.0,-311.0) else
            mix(end+4*cos(51*after(.434))+.9-9*spring(.434,53.0),112+364*throttle(.488,.566),slip)
        val v=if(arriving) 94+3*sin(sec*2) else 94+3*sin(sec*2)+16*winch-7*tie-10*fly-7*slip
        val rope=phase(.379,.434)*free
        thread(u,v+11,mix(u-4+3*sin(sec*3.3),end,rope),mix(v+31,top,rope),1.5*(1-winch))
        envelope(u,v,8.0,'r')
        person(Local.ZECA,x,99.0,hx,hy,x-5+swing(x,99.0),139.0,catch)
        val unhook=if(b==2) phase(.64,.702) else 0.0
        val tx=mix(ax,hx+8,unhook); val ty=mix(ay,hy-13,unhook)
        line(mix(hx,tx-4+4*sin(sec*4),fly),mix(hy,ty+16,fly),tx,ty,'y')
        sprite(tx,ty+2,".iii./iy.yi/iy..i/.i...")
        for(i in 1..(winch*5).roundToInt()) line(tx-2,ty+i,tx+2,ty+i-1,'w')
    }
    private const val BASKET="iiiiiiiii/ihhyhhyhi/.ijhjhji./.ihjhjhi./..iiiii.."
    private fun Stage.gondola() {
        val b=fork
        val home=b==2
        val x=path(88.0,.288,if(home) .708 else .606)
        val receive=if(home) hold(.546,.683,.697,.76) else 0.0
        val hx=x+8+2*receive
        val hy=139.0-3*arc(.28,.408)-4*receive+if(home) 4*spring(.695) else 0.0
        val fire=hold(.265,.334,.456,.526)+when(b) {
            0 -> .91*hold(.514,.576,.724,.807)
            1 -> .54*arc(.579,.713)
            3 -> .77*arc(.586,.805)
            else -> 0.0
        }
        // Launch from the palm. A tiny anchor initially folded against the
        // wicker pays out, trails and finally limits the basket's travel.
        val up=phase(.348,.485)
        var u=if(t<.348) hx+3 else glide(.348,.485,99.0,132.0,0.0,274.0)
        var v=mix(hy-27,106.0,up)-3*arc(.356,.485)
        var cable=phase(.354,.461)
        var anchorX=u-5-8*up
        var anchorY=v+26+26*cable
        val sail=after(.485)
        if(t>=.485) when(b) {
            0 -> {
                cable-=phase(.488,.603)
                u+=274*sail+86*throttle(.57,.748)
                v-=17*phase(.535,.751)-2*sin(41*sail)
                anchorX=u-5-8*cable; anchorY=v+26+26*cable
            }
            1 -> {
                u+=274*sail+48*throttle(.522,.652)
                v+=5*sin(32*sail)+3*phase(.495,.598)
                anchorX=u-13-6*phase(.493,.568); anchorY=158+1.2*sin(54*sail)
                if(anchorX<244) {
                    line(anchorX-8,160,anchorX,158,'l'); line(anchorX-4,156,anchorX,158,'w')
                }
            }
            2 -> {
                cable-=phase(.49,.626)
                u=glide(.485,.695,132.0,101.0,274.0,-86.0)
                v=glide(.485,.695,106.0,108.0,59.0,157.0)-9*arc(.485,.695)
                if(t>=.695) { u=hx+3; v=hy-27 }
                anchorX=u-5-8*cable; anchorY=v+26+26*cable
            }
            3 -> {
                // Taut mooring: while the hook is fast the *basket*, not the
                // envelope, describes a circle of fixed radius about the ring.
                val back=phase(.655,.746)
                val a=.357*cos(18*sail)+.526*sin(18*sail)
                val held=123+27.75*sin(a)-(3*sin(sec*3.5)-2)
                u=mix(held,112+534*throttle(.643,.716),back)
                v=mix(132-27.75*cos(a),105-13*phase(.692,.845)+3*sin(39*sail),back)
                anchorX=mix(119.0,u-16,back); anchorY=mix(158.0,v+49,back)
            }
        }
        val sway=up*(3*sin(sec*3.5)-2)*(if(home) 1-phase(.546,.683) else 1.0)
        val cx=u+sway; val cy=v+27
        person(Local.ZECA,x,88.0,hx,hy,x+4,hy-4,receive)
        thread(cx-4,cy-1,anchorX,anchorY,1.5*cable)
        sprite(anchorX,anchorY+1,"..y../.ywy./..o../y.k.y/.oyo.")
        if(b==3) ripple(119,159,life(.487,.617))
        for(i in -1..1 step 2) line(cx+i*4,cy-5,u+i*9,v+8,'k')
        sprite(cx,cy,BASKET)
        if(fire>0) {
            val hot=v+21-(6+sin(21*sec))*fire
            for(d in -1..1) line(cx+d,v+21,u,hot,if(d==0) 'y' else 'r')
            dot(cx,v+20,'w')
        }
        envelope(u,v,10.0+2*phase(.29,.401),'r',true)
    }
}
