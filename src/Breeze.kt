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
            listOf("A pipa desenha uma volta no ar", "Cauê enrola a linha e agarra a vareta", "A rabiola risca a água antes de subir", "A rajada tira os pés de Cauê do chão"), "dry"),
        Tale("Correio de barbante", KITE, "Cauê solta um peixinho de papel que sobe pela linha da pipa.",
            listOf("O recado volta pela linha e Cauê o mostra na mão", "O peixe vira enfeite na rabiola", "O peixe se solta, mergulha e volta a boiar", "O peso do recado faz Cauê recolher a pipa"), seconds = 15.0),
        Tale("O dragão de varetas", KITE, "Uma pipa de gomos acorda, abre a boca e estica o pescoço.",
            listOf("Morde a própria cauda", "Molha o focinho no lago", "Dá um puxão e faz Cauê saltar", "Escapa com o carretel e Cauê sai atrás"), secret = true, seconds = 16.0),
        Tale("Vento de través", SAIL, "Ari põe a escuna de madeira na água e iça a vela listrada.",
            listOf("Recupera a escuna e volta por onde veio", "Ari solta a linha e ganha a corrida contra a escuna", "Baixa a vela e leva o casco no braço", "Ari passa à frente e reboca a escuna pela proa"), "day", seconds = 15.0),
        Tale("Boia à deriva", SAIL, "Uma boia vem na direção da proa e Ari mexe no leme pelo controle.",
            listOf("Empurra a boia de volta", "Contorna a boia por fora", "A boia quica na proa e se encaixa no alto do mastro", "Recua e deixa a boia passar pela frente"), seconds = 14.0),
        Tale("Estaleiro de baleia", SAIL, "Uma baleia em miniatura sobe sob a quilha do veleiro.",
            listOf("Um esguicho lança o barco e ele volta a navegar", "A baleia embala o casco no dorso antes de mergulhar", "Uma bolha de espuma leva a escuna pelos ares", "A baleia joga o barco de volta para Ari"), secret = true, seconds = 16.0),
        Tale("Fôlego de Lia", SOAP, "Lia assopra o aro até a película de sabão se soltar.",
            listOf("A bolha estala e Lia se encolhe", "Sopra uma fila de bolhinhas atrás dela", "A bolha quica no lago", "Apara a bolha e leva uma pérola de sabão no aro"), "summer"),
        Tale("Pouso delicado", SOAP, "Uma borboleta desce para investigar a bolha de Lia.",
            listOf("Viaja em cima da bolha", "Fura a bolha e foge do respingo", "Faz da bolha um barquinho", "Troca a bolha pelo laço de Lia"), "spring", seconds = 14.0),
        Tale("Elevador de sabão", SOAP, "Uma bolha cresce em volta de Lia e a leva consigo.",
            listOf("Estoura e deixa Lia cair sentada", "Lia corre por dentro da bolha", "Pula como bola de borracha", "Vai embora pelo céu com a passageira"), secret = true, seconds = 15.0),
        Tale("Freio de outono", MILL, "Uma folha se enfia entre as pás do catavento de Bia.",
            listOf("Bia tira a folha com a mão", "Sopra e devolve a folha ao vento", "Usa a hélice para arremessar a folha", "Sacode a folha no chão e salta por cima"), "autumn"),
        Tale("Hélice de elástico", MILL, "Bia puxa o cordão e lança uma hélice com haste de bambu.",
            listOf("Apara a haste na mão", "A hélice salta na água", "A hélice atravessa o parque", "O brinquedo pousa feito chapéu"), "dry"),
        Tale("Girassol de lata", MILL, "Bia encosta a haste no chão e brotam pétalas entre as pás.",
            listOf("As sementes voam ao vento", "Recolhe as pétalas e volta a girar", "A flor sai voando com raiz e tudo", "Nascem dois girassóis menores na haste"), secret = true, seconds = 15.0),
        Tale("Dobra na ponta", FOLD, "Tom lança um avião de papel que empina ao pegar vento.",
            listOf("Volta para a mão de Tom", "Pousa e desliza na água", "Plana até sair de vista", "Faz um laço antes de descer na mão"), "day"),
        Tale("O alvo móvel", FOLD, "Tom ergue um aro no caminho de um avião que vem de longe.",
            listOf("O avião atravessa o aro", "Tom intercepta o avião com a mão livre", "Bate no aro e quica na pista", "O avião rebate no alto e passa de volta"), seconds = 12.0),
        Tale("Arraia de papel", FOLD, "As dobras do avião de Tom se abrem numa arraia com cauda de fita.",
            listOf("Volta para o boné de Tom", "Risca o lago com a ponta da cauda", "Uma dobra se solta e vira outra arraia", "As dobras se fecham e a arraia volta a ser avião"), secret = true, seconds = 15.0),
        Tale("Laranjas na bandeja", SHOW, "Caju tropeça com uma bandeja na palma da mão. As três laranjas começam a rolar.",
            listOf("Duas laranjas pousam e a terceira fecha a pirâmide", "Uma laranja salta por cima da cartola e cai na mão livre", "A bandeja dá uma volta no ar por baixo das frutas", "Derruba a fileira e sai atrás das laranjas"), seconds = 14.0),
        Tale("Carretel de cintura", SHOW, "Caju estica o cordão entre as varetas e lança o diabolô.",
            listOf("Amortece a queda no fio", "O carretel rola e Caju corre atrás", "O diabolô se equilibra na cartola", "Caju apara o eixo na ponta da vareta")),
        Tale("Fundo falso", SHOW, "Caju tira a cartola e uma bola vermelha salta lá de dentro.",
            listOf("Caju pega a bola na cartola e volta a usá-la", "Devolve a bola à cartola com uma embaixadinha", "Equilibra a bola na testa", "Lança a cartola para buscar a bola"), "dusk"),
        Tale("Varetas do avesso", RAIN, "Uma rajada vira a sombrinha de Cora pelo avesso.",
            listOf("Cora dá um tranco e desvira a copa", "Fecha a sombrinha e leva debaixo do braço", "É arrastada de volta pela alameda", "Salta e usa a copa como paraquedas"), "rain"),
        Tale("Goteira particular", RAIN, "Cora usa a sombrinha invertida para recolher água de uma nuvenzinha.",
            listOf("Despeja a água no lago", "Toma um banho e enxuga os olhos", "Devolve a água à nuvem num jato", "Equilibra a sombrinha cheia sem derramar uma gota"), seconds = 15.0),
        Tale("Água-viva de renda", RAIN, "A barra da sombrinha ganha tentáculos e começa a nadar no ar.",
            listOf("Escapa para dentro do lago", "Puxa Cora para um passeio aéreo", "Duas filhotes se soltam da barra", "Encolhe e volta a proteger Cora"), secret = true, seconds = 16.0),
        Tale("Bomba de pedal", AIR, "Zeca bombeia ar até a bexiga ficar redonda.",
            listOf("Solta o bico e a bexiga sai em zigue-zague", "Enche mais duas e monta um buquê", "Rebate a bexiga três vezes e apara na palma", "Equilibra a bexiga na cabeça")),
        Tale("Por um fio", AIR, "Zeca fisga com o gancho o barbante de um balão perdido.",
            listOf("Enrola o fio no gancho", "A linha escapa e Zeca corre atrás com o gancho", "Prende o fio no próprio chapéu", "Usa o balão para levantar o gancho"), "dawn"),
        Tale("Primeiro voo", AIR, "Zeca acende o queimador de um balão de brinquedo preso por uma âncora.",
            listOf("Recolhe a âncora e ganha altura", "A âncora vai riscando a água", "O fogo se apaga e Zeca corre para aparar o cesto", "A âncora prende na margem e o balão oscila até se soltar"), secret = true, seconds = 16.0)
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
        line(x-6,y,x+6,y,'r')
        line(x-6*bank,y-6,x+6*bank,y+6,'k')
        dot(x-2,y-2,'y'); dot(x-3,y-1,'y'); dot(x,y,'w')
    }
    private const val FISH = ".....iii..../i...ilyyii../iy.ilwwllii./ioiitlwwilii/iy.imttttii./i...immyii../.....iii...."
    private const val DRAGON = "..ii...i....../..iyi.iyi...../..igggggiii.../.itggwwiiggi../ittggwiiggggii/immttgggyyyiyi/.immmmiwwiwwi./...iiii..i...."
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

    // Two short crests travel out from the contact, not with the moving toy.
    private fun Stage.pondTrace(x: Double,y: Double,q: Double) {
        if(q<0 || q>=1) return
        for(d in -1..1 step 2) {
            val crest=x+d*(2+16*q)
            val n=(5*(1-q)).roundToInt()
            if(n>0) line(crest,max(154.0,y-2*q),crest-d*n,max(154.0,y-2*q),'l')
            if(q<.88) line(crest-d*2,y+2*q,crest-d*(2+n),y+2*q,'w')
            if(q>.08 && q<.61) dot(crest-3*d,y+3*q,'b')
        }
    }

    private fun Stage.kite(id: Int) {
        val b=fork
        val stall=id==0; val mail=id==1; val dragon=id==2
        val stop=if(dragon) 84.0 else 94.0
        val hop=dragon && b==2 || stall && b==3
        val escape=dragon && b==3
        // Take the slack out BEFORE lifting the child. 15 px / 1.04 s and
        // 26 px / 1.344 s. The new footprint is a whole number of strides away.
        val take=if(dragon) .534 else .56
        val land=if(dragon) .618 else .64
        val flight=if(hop) jump(take,land) else 0.0
        val lift=(if(dragon) 26 else 15)*flight
        val tension=if(hop) hold(take-.068,take-.005,land,land+.062) else 0.0
        val brace=if(hop) arc(take-.044,take)+arc(land,land+.043) else 0.0
        val tow=if(hop) (if(dragon) 18 else 12)*phase(take,land) else 0.0
        val x=path(stop,.34,when { hop -> .694; escape -> .562; else -> .655 },261.0)+tow
        val y=149-lift
        val pull=if(stall) hold(.433,.478,.49,.539) else arc(.248,.365)
        val reel=when {
            stall && b==1 -> phase(.488,.653)
            mail && b==3 -> phase(.534,.701)
            else -> 0.0
        }
        val wind=if(reel>0 && reel<1) sin(3*TAU*reel)*bow(reel) else 0.0
        val reach=if(escape) hold(.465,.51,.573,.663) else 0.0
        val letGo=if(escape) phase(.509,.577) else 0.0
        val out=phase(.14,.36)
        val lull=if(stall) hold(.344,.479,.479,.568) else 0.0
        val dip=if(stall && b==2) hold(.46,.524,.565,.637) else 0.0
        val drink=if(dragon && b==1) hold(.457,.559,.608,.708) else 0.0
        val curl=if(dragon && b==0) hold(.459,.593,.651,.782) else 0.0
        val loop=if(stall && b==0) TAU*phase(.548,.728) else 0.0
        val orbit=if(stall && b==0) hold(.483,.548,.728,.8) else 0.0
        val ballast=if(mail && b==3) arc(.464,.664) else 0.0
        val coax=when {
            dragon && b==0 -> arc(.57,.647)-arc(.65,.739)
            mail && b==1 -> arc(.49,.608)
            mail && b==2 -> -arc(.55,.679)
            else -> 0.0
        }
        val hx=x+7-4*pull-reel+wind+2*reach+2*drink-2*dip+sin(loop)-2*coax
        val hy=y-12-4*pull-5*tension+2*brace-4*reach-2*wind+3*(drink+ballast)-3*dip+
            1.4*(1-cos(loop))-3*coax
        val drift=out*(5*sin(sec*1.84)+2.5*sin(sec*3.1))
        var kx=x+13+out*49+drift-14*lull+12*curl-8*ballast
        var ky=123-out*27+out*(4*cos(sec*2.27)+2*sin(sec*3.3))+28*lull+17*ballast
        kx=mix(kx,x+60.0,orbit)+16*sin(loop)
        ky=mix(ky,94.0,orbit)+16*(1-cos(loop))
        // Tip = centre + 7 + 4 * 4.25 + one pixel of ribbon. The wet
        // ribbon trails along the water for half a second before lifting free.
        kx=mix(kx,150+17*linear(.504,.585),dip)
        ky=mix(ky,131.0,dip)
        kx=mix(kx,146.0,drink); ky=mix(ky-8*bow(curl),152.0,drink)
        ky=mix(ky,hy-36+.48*lift,tension)
        kx=mix(kx,hx+sqrt(max(0.0,60*60-(hy-ky)*(hy-ky))),tension)
        kx=mix(kx,hx+9,reel); ky=mix(ky,hy-6,reel)
        if(escape) { kx+=316*throttle(.462,.536); ky-=8*phase(.467,.621) }
        val sx=mix(hx,kx-48+6*sin(sec*3),letGo)
        val sy=mix(hy,ky+39+5*cos(sec*3),letGo)
        val sag=(1.7+12*lull*(1-pull)+5*ballast+3*drink+2*(1-cos(loop)))*
            (1-reel)*(1-tension)*(1-reach)
        thread(sx,sy,kx,ky,sag)
        val feed=if(mail) hold(.206,.274,.316,.383) else 0.0
        val receive=if(mail && b==0) hold(.581,.668,.696,.773) else 0.0
        val grip=max(max(reel,tension),max(feed,receive))
        val bx=mix(x-5+swing(x,stop)-2*flight,hx+2+2*wind+reel,grip)
        val show=if(mail && b==0) arc(.761,.852) else 0.0
        val by=mix(y-9-5*reach,hy-1-4*reel+3*receive,grip)-5*show
        person(Local.CAUE,x,stop,hx,hy,bx,by,-2*pull+brace-2*tension+2*reach+drink+ballast,
            y,kick=flight*(if(dragon) .7 else .34),bend=1.9*brace+drink)
        sprite(sx,sy+1,SPOOL)
        dot(sx+sin(TAU*(out+3*reel+letGo)),sy-1,'w')
        if(dragon) {
            kiteBeast(b,kx,ky,out,curl,drink,tension)
            return
        }
        // The bows lag the bank. When the spar is caught the free hand
        // gathers the ribbon instead of letting it drag through the path.
        val bank=(.23*sin(sec*2.9)+.26*pull+.5*sin(loop))*(1-reel)*(1-dip)
        var tx=kx+7*bank; var ty=ky+7
        for(i in 1..4) {
            val a=(.42+.32*sin(sec*3-i*.79)+.7*sin(loop-.31*i)*sin(loop*.5))*(1-dip)
            val len=4.25-2.25*reel
            val nx=tx-len*sin(a); val ny=ty+len*cos(a)
            line(tx,ty,nx,ny,'n'); sprite(nx,ny+1,"r.r/.y./a.a")
            tx=nx; ty=ny
        }
        diamond(kx,ky,bank)
        if(stall && b==2) {
            pondTrace(150+17*(.524-.504)/.081,156.0,life(.524,.606))
            if(t in .524.. .565) line(tx-1,156,tx-1-5*linear(.524,.565),156,'w')
            pondTrace(150+17*(.565-.504)/.081,156.0,life(.565,.639))
        }
        if(mail) kiteLetter(b,kx,ky,hx,hy,bx,by,tx,ty,feed,receive,reel,sag)
    }

    private fun Stage.kiteLetter(b: Int,kx: Double,ky: Double,hx: Double,hy: Double,
                                 bx: Double,by: Double,tx: Double,ty: Double,
                                 feed: Double,receive: Double,reel: Double,sag: Double) {
        // A little loop hangs BELOW the line, clear of both red panels.
        val climb=.8*phase(.295,.487)-if(b==0) .8*phase(.514,.668) else 0.0
        var fx=mix(hx,kx,climb); var fy=mix(hy,ky,climb)+bow(climb)*sag+3
        if(t<.295) { fx=mix(bx-3,hx,feed); fy=mix(by,hy+3,feed) }
        if(b==0 && t>=.668) { fx=bx-2-3*(1-receive); fy=by+1 }
        if(b==1) {
            val tie=phase(.497,.608)
            fx=mix(fx,tx,tie)-4*bow(tie); fy=mix(fy,ty+3,tie)
        }
        if(b==3) { fx+=5*reel; fy+=9*reel }
        if(b==2 && t>=.50) {
            // Match the eyelet's position AND velocity at 7.5 s. Folded paper
            // catches air: build to terminal speed over .36 s, then coast.
            val start=7.5
            val x0=mix(101.0,156+5*sin(start*1.84)+2.5*sin(start*3.1),.8)
            val y0=mix(137.0,96+4*cos(start*2.27)+2*sin(start*3.3),.8)+bow(.8)*1.7+3
            val vx=.8*(9.2*cos(start*1.84)+7.75*cos(start*3.1))
            val vy=.8*(-9.08*sin(start*2.27)+6.6*cos(start*3.3))
            val u=linear(.5,.626); val seconds=1.89*u
            val ramp=min(.36,seconds)
            val terminal=(158-y0-.18*vy)/(1.89-.18)
            fx=x0+vx*seconds+(24-1.89*vx)*u*u+4*bow(u)*sin(TAU*u)
            fy=y0+vy*ramp+(terminal-vy)*ramp*ramp/.72+terminal*(seconds-ramp)
            if(t>=.626) {
                val wet=after(.626)
                fx+= (48/1.89-vx)*15*(wet-throttle(.626,.66))+249*throttle(.626,.66)
                fy+=4*spring(.626,157.0)+sin(wet*43)
                pondTrace(x0+24,161.0,life(.626,.709))
                keelLight(fx,161.0,4,phase(.626,.666))
            }
        }
        if(t>=.274 && (b==1 || b==0 && t<=.668 || b==2 && t<.5 || b==3 && reel==0.0))
            line(fx,fy-4,fx,fy-2,'y')
        if(b==3 && reel>0) line(fx-5*reel,fy-3-9*reel,fx,fy-3,'n')
        sprite(fx,fy+3,FISH,clip=if(b==2 && t>=.626) 161 else 233)
    }

    private fun Stage.kiteBeast(b: Int,kx: Double,ky: Double,out: Double,curl: Double,
                                drink: Double,tension: Double) {
        // Leave the twelfth side of the polygon open for the jaw. The last
        // scale now ends at (+5.6,+1.5), not in the middle of the skull.
        var tx=kx; var ty=ky
        for(i in 1..11) {
            val wave=.36-.92*drink-.32*tension+.38*sin(3*sec-i*.75)
            val a=mix(wave,(i-.5)*TAU/12,curl)
            val nx=tx-(2.8+3*out)*cos(a); val ny=ty+(2.8+3*out)*sin(a)
            line(tx,ty,nx,ny,'y')
            if(i==11) sprite(nx,ny+2,".iii./iryyi/.iorr/..ia.")
            else sprite(nx,ny+3,SCALE)
            if(i%2==0) line(nx-1,ny-2,nx-2,ny-5,'o')
            tx=nx; ty=ny
        }
        val bite=if(b==0) hold(.587,.61,.652,.69) else 0.0
        val gape=(3*arc(.326,.495)+2*arc(.495,.614)+2*curl)*(1-bite)*(1-drink)
        val jaw=ky+3+gape+drink-bite
        line(kx-2,ky+2,kx+5,jaw,'i'); line(kx-1,ky+1,kx+5,jaw-1,'r')
        dot(kx+4,jaw-2,'w'); sprite(kx,ky+1,DRAGON)
        if(bite>.5) dot(kx+6,ky+1,'o')
        if(b==1) {
            pondTrace(151.0,156.0,life(.559,.643))
            if(t in .559.. .608) line(148,156,153,156,'l')
            // Water clings to the rising jaw; one drop breaks loose at y=149.
            if(t in .608.. .63) line(kx+5,jaw,151,156-6*phase(.615,.63),'l')
            if(t in .63.. .652) {
                val dt=16*(t-.63)
                dot(151,149+57.5*dt*dt,'w')
            }
            pondTrace(151.0,156.0,life(.608,.684))
        }
    }

    private const val KEEL = "iiiiiiiiiiiiiiiiiiiii/.irrrrwywrrrwyyyrrai./..iaaaaaaaaaaaaaai.../...iiiiiiiiiiiiii...."
    private const val BUOY = "..iiiii../.irwwyri./iriiiiiwi/iwi...iri/iriiiiiwi/.iwyrrwi./..iiiii.."
    private const val WHALE = "...................iii...../......iiiiiiiii...ilbi..ii./....iilllllllbbi..ilbiilbi./...illwwlllllbbbi..ibbbbi../..illlllllbbbbbbbi..ibbi.../.illllllbbbbbbbbbbiiibbi.../illlwibbbbbbbbbbbbbbbbi..../ibbbwibbbbbbnnbbbbbnni...../ibbbbbbbbbbbbnnbnnnii....../.iwwwwcccccccbbciii......../..iiccccccccccii.........../....iiiiiiiiii............."
    // Short broken bands grow from the waterline. Never draw a reflection
    // through the bank or paste the farthest row on before touchdown.
    private fun Stage.keelLight(x: Double,y: Double,half: Int,amount: Double) {
        val w=(half*amount).roundToInt()
        if(w<=0) return
        val ripple=sin(sec*3+x*.08)
        line(x-w,y+1,x+w,y+1,'n')
        line(x-w*.6+ripple,y+1,x+w*.2+ripple,y+1,'l')
        if(w>=3) {
            line(x-w*.7+ripple,y+2,x-w*.23+ripple,y+2,'b')
            line(x+w*.22,y+2,x+w*.68,y+2,'c')
        }
        if(w>=5) line(x-1-2*ripple,y+4,x+w*.35-2*ripple,y+4,'b')
    }

    private fun Stage.sloop(x: Double,y: Double,d: Int,sail: Double,heel: Double) {
        val top=x+heel
        line(x,y-3,top,y-20,'i')
        line(top,y-20,top-5*d,y-19+sin(sec*6),'r')
        line(top,y-18,top-3*d,y-19,'y')
        for(i in 0..13) {
            val u=i/13.0
            val yy=y-5-(13-i)*sail
            val xx=x+heel*(y-3-yy)/17
            val left=xx-d*8*u; val right=xx+d*6*u
            line(left,yy,xx,yy,when(i) { 0,13->'n'; in 7..9->'r'; else->'w' })
            line(xx,yy,right,yy,if(i<13) 'y' else 'o')
            dot(left,yy,'n'); dot(right,yy,'k'); dot(xx,yy,'i')
        }
        line(x-8*d,y-4,x+6*d,y-4,'k')
        sprite(x,y,KEEL,d)
        dot(x+8*d,y-3,'w')
    }

    private fun Stage.shipyard(id: Int) {
        when(id) {
            3 -> painterLine(fork)
            4 -> buoyCourse(fork)
            5 -> blowhole(fork)
        }
    }

    private fun Stage.painterLine(b: Int) {
        val fetch=b==0 || b==2; val race=b==1; val tow=b==3
        val left=b==0 && t>=.726
        val leave=when { race -> .46; tow -> .479; else -> .722 }
        val x=path(91.0,.303,leave,when(b) { 0 -> -42.0; 1 -> 282.0; 3 -> 296.0; else -> 265.0 })
        val bend=hold(.239,.31,.35,.422)+if(fetch) hold(.562,.635,.655,.719) else 0.0
        val tug=if(fetch) arc(.47,.551)+.65*arc(.553,.612) else 0.0
        val run=if(race) phase(.486,.558) else 0.0
        val behind=if(tow) phase(.588,.692) else 0.0
        val strain=if(tow) hold(.664,.727,.78,.887) else 0.0
        val stride=swing(x,91.0)
        val hx=x+7+2*bend-3*tug+1.6*run*stride-13*behind
        val hy=137+14*bend-3*tug+2*behind-2*run-2*strain+
            if(fetch) 2*phase(.584,.635) else 0.0
        val bx=x-5-stride+behind*(11+stride*2)
        val by=140-4*behind-2*run+2*bend
        val lineOut=phase(.3165,.373)-if(fetch) phase(.56,.635) else 0.0
        val sail=phase(.348,.44)-if(b==2) phase(.459,.583) else 0.0
        val heel=lineOut*(sailHeel(sec)-3*tug+2*strain)
        // Two pixels from palm to pond; then the stern glides out into
        // deeper water. On the return the hand is down before it takes weight.
        val held=t<.3165 || fetch && t>=.635
        val sx=when {
            held -> hx+9
            t<.45 -> glide(.329,.45,109.0,136.0,0.0,314.0)
            race -> 136+314*after(.45)-175*throttle(.456,.564)+213*throttle(.757,.864)
            tow -> glide(.45,.544,136.0,148.0,314.0,0.0)+205/.4935*throttle(.676,.752)
            else -> glide(.45,.635,136.0,109.0,314.0,0.0)
        }
        val depth=phase(.329,.417)-if(fetch) phase(.552,.635) else 0.0
        val sy=when {
            held -> hy+1
            t<.329 -> 152+2*linear(.3165,.329).let { it*it }
            else -> 154+(6+sin(sec*3.33))*depth+1.8*spring(.329,157.0)
        }
        val afloat=phase(.329,.367)-if(fetch) phase(.635,.662) else 0.0
        keelLight(sx,max(154.0,sy),8,afloat)
        pondTrace(109.0,154.0,life(.329,.407))
        if(fetch) pondTrace(109.0,154.0,life(.635,.708))
        // The running start reels the painter back into the hand; when
        // towing, Ari passes the hull and takes the line over his rear hip.
        val free=if(race) phase(.457,.516) else 0.0
        if(!held && free<1) {
            val end=sx-9+if(tow) 18*phase(.586,.687) else 0.0
            val slack=2+4*arc(.342,.462)+if(tow) 6*arc(.492,.688)-2*behind else 0.0
            thread(hx,hy,mix(end,hx,free),mix(sy-2,hy,free),lineOut*(1-free)*slack)
        }
        val lean=3*bend-2*tug+2*run+2*strain
        if(left || behind>.5) person(Local.ARI,x,91.0,bx,by,hx,hy,lean,dir=if(left) -1 else 1)
        else person(Local.ARI,x,91.0,hx,hy,bx,by,lean,bend=3*bend)
        sloop(sx,sy,1,sail,heel)
    }

    private fun Stage.helm(x: Double,steer: Double,startle: Double) {
        val radio=x+6+2*steer
        val y=139-3*startle-abs(steer)
        person(Local.ARI,x,91.0,radio+1,y-1,radio-2,y,steer-1.6*startle,bend=startle)
        sprite(radio,y+1,"iiiiii/isnyri/iiiiii")
        line(radio,y-2,radio+3*steer,y-6,'w'); dot(radio+3*steer,y-6,'r')
        dot(radio+1,y-1,'f')
    }

    private fun sailHeel(s: Double) = 1.36*sin(s*2.5)+.55*sin(s*4.3)

    private fun Stage.buoyCourse(b: Int) {
        val at=.508; val seat=.608
        val x=path(91.0,.303,.627,265.0)
        val water=161+sin(sec*3.33)
        var sx=glide(0.0,at,-18.0,137.0,355.0,210.0)
        var ux=glide(.08,at,261.0,151.0,-291.0,-187.0)
        var sy=water; var uy=water
        var heel=sailHeel(sec)
        var canvas=1.0
        var alarm=0.0
        var steer=arc(.39,.497)
        val go=after(at)
        if(b==0 || b==2) {
            // A 10 px half-hull meets a 4 px half-ring. Only now can
            // the rudder kick back or the ring stop riding the surface.
            heel-=5*spring(at,131.0)*(1-phase(.575,seat))
            alarm=arc(at,.57)
            pondTrace(147.0,161+sin(at*14*3.33),life(at,.584))
            if(b==0) {
                sx+=49*go+250*throttle(at,.61)
                if(t>=at) {
                    ux=sx+14-1.5*spring(at,152.0)+83*throttle(.563,.64)
                    uy+=3*spring(at,149.0)
                }
                steer+=arc(.53,.638)
            } else {
                sx+=148*go+110*throttle(at,.578)
                val recoil=spring(seat,151.0)
                heel+=4*recoil
                canvas-=.24*phase(seat,.651)
                alarm+=arc(seat,.668)
                if(t>=seat) {
                    ux=sx+heel; uy=sy-17+3*recoil
                } else if(t>=at) {
                    // End at the moving masthead. Free flight, not a tween
                    // following changes of heel; 115 px/s² for 1.40 s.
                    val q=linear(at,seat)
                    val head=137+148*(seat-at)+110*(seat-(at+.578)*.5)+sailHeel(seat*14)
                    ux=mix(151.0,head,q)
                    uy=mix(161+sin(at*14*3.33),144+sin(seat*14*3.33),q)-28.175*bow(q)
                }
            }
        } else {
            val turn=hold(.45,.521,.574,.682)
            ux-=187*go+185*throttle(at,.574)
            if(b==1) {
                steer+=turn
                sy+=12*turn; sx+=210*go+82*throttle(at,.581)
                heel+=3*turn
            } else {
                steer-=1.2*turn
                sy-=2.5*turn; uy+=10*turn
                sx+=210*go-570*throttle(.452,.514)+770*throttle(.53,.615)
                heel-=4*turn
                canvas-=.44*turn
            }
        }
        keelLight(ux,if(b==0 || b==2) water else uy,4,if(b==2) 1-phase(at,.532) else 1.0)
        keelLight(sx,sy,8,1.0)
        helm(x,steer,alarm)
        val front=b==3 || b==2 && t>=at
        if(!front) sprite(ux,uy,BUOY,clip=if(b==0) water.roundToInt() else 233)
        sloop(sx,sy,1,canvas,heel)
        if(front) sprite(ux,uy,BUOY)
    }

    private fun whaleBack(q: Double): Double {
        val u=max(0.0,q-.623)
        return 135+128*(q-.5)+225*(if(q<.746) u*u/.246 else q-.6845)
    }

    private fun Stage.blowhole(b: Int) {
        val jet=b==0 || b==3; val home=b==3
        val x=path(91.0,.303,if(home) .688 else .625,264.0)
        val wx=whaleBack(t)-4
        val surface=if(b==1) hold(.337,.473,.666,.771) else hold(.337,.473,.559,.664)
        val rock=if(b==1) hold(.455,.536,.663,.736)*sin(5.6*sec) else 0.0
        // The white belly stays in the water. A flat strip of back at
        // wx+4 supports the keel; no hand-off until the two paths meet.
        val wy=173-(10+1.35*rock)*surface
        val water=161+.8*sin(sec*3.33)*(1-phase(.27,.355)+phase(.77,.841))
        var sx=if(t<.358) glide(0.0,.358,-22.0,whaleBack(.358),351.0,128.0) else wx+4
        var sy=min(water,wy-11)
        var heel=sailHeel(sec)+3.6*rock
        var wet=(sy-157).coerceIn(0.0,4.0)/4
        val carry=if(home) phase(.475,.552) else 0.0
        val ready=if(home) hold(.515,.591,.612,.689) else 0.0
        val load=if(home) spring(.605,148.0) else 0.0
        val palmX=x+9-load; val palmY=137-5*ready+5*load
        val alarm=when(b) {
            0 -> arc(.487,.571)+arc(.608,.679)
            1 -> arc(.487,.571)+arc(.665,.739)
            2 -> arc(.511,.635)
            else -> 0.0
        }
        val steer=arc(.353,.45)
        if(home && t>=.475) {
            val radio=x+6-12*carry
            person(Local.ARI,x,91.0,mix(radio+1,palmX,carry),mix(138.0,palmY,carry),
                radio-2,139.0,2*ready-2*load,bend=max(0.0,2.6*load))
            sprite(radio,140,"iiiiii/isnyri/iiiiii")
            line(radio,137,radio-3*carry,133,'w'); dot(radio-3*carry,133,'r')
        } else helm(x,steer,alarm)
        keelLight(wx+4,161.0,10,surface)
        sprite(wx,wy,WHALE,-1,161)
        pondTrace(whaleBack(.364),161.0,life(.364,.449))
        if(b==1) pondTrace(whaleBack(.75),161.0,life(.75,.825))
        else pondTrace(whaleBack(.643),161.0,life(.643,.718))
        if(jet) {
            val start=.508; val end=if(home) .605 else .608
            val seconds=16*(end-start)
            val toY=if(home) 133.0 else 161.0
            val speed=57.5*seconds-(toY-145)/seconds
            // Seven pixels of powered stroke. Its last velocity equals the
            // initial free velocity; only gravity acts after separation.
            val stroke=14/speed
            val push=(1+(t-start)*16/stroke).coerceIn(0.0,1.0)
            val toX=if(home) 108.0 else whaleBack(start)+44.8
            val cant=(toX-whaleBack(start)-8*seconds)*stroke/(2*seconds+stroke)
            val origin=whaleBack(start)+cant
            val vx=(toX-origin)/seconds
            if(push>0) {
                wet=0.0
                sx+=cant*push*push
                sy=152-7*push*push
                val dt=16*after(start)
                for(i in -1..1) {
                    val tipX=if(dt>0) origin+(vx+13*i)*dt else sx
                    val tipY=if(dt>0) 145-42*dt+57.5*dt*dt else sy
                    val split=phase(start,.548)
                    if(tipY<=161) line(mix(wx+4+i,tipX,split),mix(wy-11,tipY,split),
                        tipX,tipY,if(i==0) 'w' else 'l')
                }
            }
            if(t>=start) {
                val q=linear(start,end)
                sx=mix(origin,toX,q)
                sy=mix(145.0,toY,q)-57.5*seconds*seconds*q*(1-q)
                heel+=(if(home) 4 else -4)*bow(q)
                if(t>=end) {
                    if(home) {
                        sx=palmX+8; sy=palmY+1; heel=heel*(1-phase(end,.657))+4*load
                    } else {
                        val dt=16*after(end)
                        sx+=vx*dt-(16*vx-243)*throttle(end,.69)
                        sy=161+4.8*spring(end,188.0)+sin(53*after(end))
                        heel+=5*spring(end,141.0)
                        wet=phase(end,.625)
                        pondTrace(toX,161.0,life(end,.7))
                        for(i in -2..2) if(i!=0) {
                            val dy=(33+5*abs(i))*dt-57.5*dt*dt
                            if(dy>0) dot(toX+i*(4+10*dt),161-dy,'w')
                        }
                    }
                }
            }
        } else if(b==2) {
            // Foam starts at the blowhole, wraps the sail, then drifts
            // independently. The buoyant film bows under the wooden keel.
            val foam=phase(.463,.556)
            val float=phase(.54,.797)
            if(t>.54) {
                wet=0.0
                sx=135+128*(t-.5)+213*throttle(.547,.731)
                sy=152-36*float+3*float*sin(sec*2.8)
            }
            orb(sx,sy-12*foam,16*foam,.11*arc(.512,.607))
        }
        sloop(sx,sy,1,1.0,heel)
        keelLight(sx,if(jet && t>=.508) 161.0 else max(160.0,sy),8,wet)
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
    // A second, dark lip keeps the soap film legible even over the pale skyline.
    // The original orb (also used by the boat) supplies the iridescence and drops.
    private fun Stage.liaFilm(x: Double,y: Double,r: Double,flat: Double=0.0,pop: Double=0.0) {
        if(r>=1.5 && pop==0.0) {
            val cx=x.roundToInt(); val cy=y.roundToInt()
            val w=r*(1+flat)+.8; val h=r*(1-flat)+.8
            val n=if(r<6) 12 else 32
            var u=cx+w; var v=cy.toDouble()
            for(i in 1..n) {
                val a=i*TAU/n
                val xx=cx+w*cos(a); val yy=cy+h*sin(a)
                line(u,v,xx,yy,if(i<=n/2) 'p' else 'n')
                u=xx; v=yy
            }
        }
        orb(x,y,r,flat,pop)
    }

    private fun Stage.liaWand(hx: Double,hy: Double,bottle: Double,by: Double) {
        line(hx,hy,hx+2,hy-3,'y'); sprite(hx+2,hy-3,".iii./iy.yi/iy.yi/iy.yi/.iii.")
        sprite(bottle,by+3,".ii./illi/ibbi/iiii")
    }

    private fun Stage.soap(id: Int) {
        val b=fork
        if(id==8) { liaLift(b); return }
        val fly=id==7; val train=!fly && b==1
        val scoop=!fly && b==3
        val blow=when {
            train -> hold(.208,.282,.615,.66)
            scoop -> hold(.208,.282,.45,.525)
            else -> hold(.208,.282,.391,.478)
        }
        val sip=if(train) sin(TAU*after(.45)/.041)*hold(.45,.463,.598,.615) else 0.0
        val net=if(scoop) hold(.49,.615,.702,.791) else 0.0
        val perch=if(fly && b==3) hold(.597,.678,.73,.81) else 0.0
        val duck=when {
            fly && b==1 -> arc(.565,.65)
            !fly && b==0 -> arc(.596,.668)
            else -> 0.0
        }
        val peer=when {
            fly && b==2 -> arc(.577,.756)
            !fly && b==2 -> arc(.52,.7)
            else -> 0.0
        }
        val follow=hold(.395,.51,.605,.719)*(1-blow)*(1-net)
        val stop=86.0
        val x=path(stop,.301,if(scoop || fly && b==3) .694 else .654)
        val bob=.88*gait(x,stop)
        val bend=1.9*duck+1.6*peer+perch
        val lean=1.7*blow+.5*sip+follow+1.6*peer-1.9*duck-1.3*perch
        val hx=x+6+2*net+peer
        val hy=140-2*blow-8*net-3*follow+2*peer+3*duck-bob+if(scoop) spring(.652) else 0.0
        val wx=hx+2; val wy=hy-5
        val bottle=x-5+swing(x,stop)-duck+perch
        val by=140-3*blow+2*duck+2*peer+perch-bob
        person(Local.LIA,x,stop,hx,hy,bottle,by,lean,bend=bend)
        liaWand(hx,hy,bottle,by)
        if(blow>.8) dot(x+lean+4,138,'j')

        // One radius from the wire until pinch-off. Only the gust, not the
        // departing hand, moves a free bubble. All impacts below use this same x.
        val grow=phase(.282,.38)
        var cx=if(t<.38) wx+9*grow else soapDrift(t)
        var cy=if(t<.38) wy else soapHeight(t)
        var r=9*grow
        var flat=0.0; var pop=0.0
        if(fly) {
            val load=arc(.515,.595)
            cy+=3*load; flat=.17*load
            when(b) {
                0 -> cy-=6*arc(.595,.883)
                1 -> {
                    pop=linear(.555,.591)
                    if(t>=.555) { cy=soapHeight(.555)+3; flat=.17 }
                }
                2 -> {
                    // Unlike the empty bubble, this one stays on the water.
                    // Keep the lower rim planted through the settling of the load.
                    val sink=linear(.53,.675)
                    flat+=.12*sink+.21*spring(.675)
                    cy=mix(cy,150+9*flat,sink*sink)
                    soapWake(cx,cy+9*(1-flat),.675,1.0)
                    if(t>=.675) {
                        val w=(7*phase(.675,.714)).roundToInt()
                        if(w>0) line(cx-w,159,cx-2,159,'l')
                    }
                }
                3 -> cy-=11*phase(.56,.79)
            }
            liaFilm(cx,cy,r,flat,pop)
            val settle=phase(.368,.515)
            var u=mix(257-311*after(.19),cx,settle)
            var v=mix(92+4*sin(sec*3),cy-9*(1-flat),settle)-6*bow(settle)
            var flight=1-settle
            if(b==1 && t>=.555) {
                val flee=phase(.555,.634)
                flight=flee
                u-=831*throttle(.555,.604)
                v-=flee*(17-4*sin(sec*4))+9*arc(.555,.624)
            } else if(b==3) {
                val q=phase(.554,.692)
                flight+=bow(q)
                u=mix(u,x+lean-3,q); v=mix(v,132-bob+bend,q)-21*bow(q)
            }
            liaWings(u,v,flight)
            return
        }
        when(b) {
            0 -> {
                cy-=14*phase(.465,.584)
                flat=-.13*arc(.546,.588)
                pop=linear(.588,.6265)
                if(t>=.588) cy=soapHeight(.588)-14
            }
            1 -> for(i in 0..3) {
                val start=.45+i*.041
                val age=after(start+.037); val size=phase(start,start+.037)*(5.1-i*.57)
                liaFilm(94+size+(398-5*i)*age,133-(30-5*i)*(1-exp(-age*8))+2*sin(age*28),size)
            }
            2 -> {
                val q=linear(.46,.602)
                // Compression occupies real time between arcs. The lower rim
                // remains at 159, not the centre of the ellipse.
                flat=.23*arc(.602,.62)+.16*arc(.714,.728)+.1*arc(.786,.798)+.08*phase(.829,.849)
                cy=mix(cy,150+9*flat,q*q)-10.45*jump(.62,.714)-3.98*jump(.728,.786)-1.14*jump(.798,.829)
                soapWake(cx,cy+9*(1-flat),.602,.714)
                ripple(soapDrift(.714),159,life(.714,.799))
                ripple(soapDrift(.786),159,life(.786,.851))
                ripple(soapDrift(.829),159,life(.829,.883))
            }
            3 -> if(t>=.47) {
                // The gust turns first. Present the ring under the film; never
                // pull its centre through the wire. Carry a pearl out on the rim.
                if(t<.652) {
                    cx=glide(.47,.652,soapDrift(.47),96.0,275.5,0.0)
                    cy=glide(.47,.652,soapHeight(.47),118.0,-166.9,172.0)
                } else {
                    r-=5.6*phase(.659,.743); flat=.09*spring(.652)
                    cx=wx; cy=wy-r*(1-flat)
                }
            }
        }
        liaFilm(cx,cy,r,flat,pop)
    }

    private fun soapHeight(q: Double): Double {
        val s=q-.38
        return 133-22*(1-exp(-11*s))-16*s+1.7*sin(40*s)
    }
    private fun soapDrift(q: Double): Double {
        val u=q-.38
        return 103+190*u+114*(if(q<.5) u*u/.24 else q-.44)
    }
    private fun Stage.soapWake(x: Double,bottom: Double,hit: Double,end: Double) {
        val w=(5*((bottom-148)/11).coerceIn(0.0,1.0)).roundToInt()
        if(w>0) {
            line(x-w,161,x,161,'b'); line(x+1,162,x+w,162,'l')
        }
        ripple(soapDrift(hit),159,life(hit,min(end,hit+.11)))
    }
    private fun Stage.liaWings(x: Double,y: Double,flight: Double) {
        val opening=(.5+.5*sin(sec*16))*(.33+.67*flight)
        val span=3.5+2*opening
        for(d in -1..1 step 2) {
            val u=x+d*span; val v=y-7+4*opening
            line(x,y-1,u,v,'i'); line(x,y-3,u,v-1,'i')
            line(x+d,y-2,u,v,'o'); line(x+d,y-3,u-d,v,'y')
            line(x+d,y-1,u-d,y-2,'r'); dot(u-d,v-1,'i'); dot(u,v,'i')
        }
        line(x,y-4,x,y,'i'); dot(x,y-3,'w')
    }

    private fun Stage.liaLift(b: Int) {
        val fall=b==0; val roll=b==1; val bounce=b==2
        val stop=100.0
        val x=path(stop,.301,if(fall) .669 else .468)
        val wrap=phase(.302,.421)
        val blow=hold(.215,.302,.355,.426)
        val release=.54
        val land=release+sqrt(46.0/115)/15
        val sit=if(fall) hold(land,land+.017,.628,.677) else 0.0
        val alarm=if(fall) hold(release,.568,land,land+.016) else 0.0
        val rollIn=if(roll) phase(.577,.644) else if(bounce) phase(.764,.821) else 0.0
        val spin=(x-stop)/16
        val step=rollIn*sin((x-stop)*PI/6)
        var h=6*wrap+17*phase(.421,release)
        var flat=0.0
        when(b) {
            0 -> h-=23*linear(release,land).pow(2)
            1 -> {
                flat=.165*arc(.577,.603)+.055*arc(.634,.658)
                h=mix(h,6.0,linear(.479,.577).pow(2))+1.5*jump(.603,.634)
            }
            2 -> {
                // Three free arcs at 115 px/s², separated by the time it
                // takes the membrane to compress and return the impulse.
                flat=.25*arc(.548,.564)+.17*arc(.644,.657)+.12*arc(.712,.723)+.075*arc(.76,.772)
                val lift=glide(.45,.505,8.537,29.921,158.0,0.0)
                h=lift-23.921*linear(.505,.548).pow(2)+20.7*jump(.564,.644)+
                    9.78*jump(.657,.712)+4.43*jump(.723,.76)
            }
            3 -> h+=17*phase(.535,.831)+2.5*sin(after(.55)*38)*phase(.55,.63)
        }
        // During compression, shift the centre by the radius lost. On a
        // roll her feet find the inside of the film and stride with travel.
        val centre=139-h+16*flat
        val y=centre+10+(5-16*flat)*rollIn
        val floating=if(fall) hold(.381,.471,release,land) else phase(.381,.471)*(1-rollIn)
        val kick=if(fall) .78*sit+.26*alarm else floating*(.22+.2*sin(sec*4.3))*phase(.45,.487)
        val lean=blow-2.3*sit-alarm+1.6*rollIn+.7*step+if(b==3) -1.4*phase(.514,.697) else 0.0
        val bend=4.6*sit+5*flat
        val hx=x+6+step+1.5*alarm
        val hy=y-9-2*blow-4*alarm+5*sit+2*step+3*flat-floating
        val bottle=x-5+swing(x,stop)*(1-floating)-2*alarm-2*sit
        val by=y-9-3*blow-5*alarm+5*sit-3*floating-2*step
        person(Local.LIA,x,stop,hx,hy,bottle,by,lean,y,kick=kick,bend=bend)
        liaWand(hx,hy,bottle,by)
        val pop=if(fall) linear(release,release+.033) else 0.0
        val cx=mix(hx+2,x,wrap)
        val cy=if(pop>0) 116.0 else mix(hy-5,centre,wrap)
        liaFilm(cx,cy,16*wrap,flat,pop)
        if(wrap>.45 && pop==0.0) {
            val a=if(roll || bounce) spin else .0
            val xx=cx+14*wrap*cos(a)*(1+flat); val yy=cy+14*wrap*sin(a)*(1-flat)
            sprite(xx,yy+1,if(wrap<.77) "w" else ".w./wlw/.l.")
            if(rollIn>.0) dot(cx-13*sin(a),cy+13*cos(a),'w')
        }
    }

    private const val LEAF="....iii./..iiyoyi/.iyyoari/iyoorai./.irrai../.aiii.../i......."
    private const val LEAF_SIDE="......ii/....ioyi/..irooi./.irai.../ii......"
    private const val LEAF_FLAT=".....iii/..iiyori/iiraaii."
    private fun Stage.rotor(id: Int) {
        when(id) {
            9 -> biaBrake(fork)
            10 -> biaHelix(fork)
            else -> biaBloom(fork)
        }
    }
    private fun Stage.wheel(x: Double,y: Double,a: Double,r: Double, petals: Double=0.0) {
        if(petals>0) for(i in 0..9) {
            val p=i*TAU/10+a*.2
            val length=r*(.3+petals)
            val u=x+cos(p)*length; val v=y+sin(p)*length
            val dx=sin(p)*petals*r*.23; val dy=cos(p)*petals*r*.23
            line(x,y,u+dx,v-dy,'a'); line(x,y,u-dx,v+dy,'a')
            line(x,y,u+dx*.5,v-dy*.5,'o'); line(x,y,u-dx*.5,v+dy*.5,'y')
            line(x,y,u,v,'y')
            if(length>7 && petals>.68) sprite(u,v+2,".aaa./ayfya/ayyya/.aoa.")
            else if(petals>.41) sprite(u,v+1,".o./oyo/.a.")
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
            if(r>6) dot(x+.7*u-.14*v,y+.7*v+.14*u,'w')
        }
        if(r<5) sprite(x,y+1,".i./iyi/.i.")
        else sprite(x,y+2,".iii./iyyyi/iywoi/ioooi/.iii.")
        if(petals>.54 && r>6) sprite(x,y+3,"..iii../.ioooi./iojkoyi/iojkjoi/ioojjoi/.ioooi./..iii..")
    }

    private fun Stage.biaBrake(b: Int) {
        val vault=b==3; val stop=94.0
        val x=path(stop,.288,if(vault) .595 else .618)
        val bob=.88*gait(x,stop)
        val leap=if(vault) jump(.6505,.7175) else 0.0
        val y=149-10.91*leap
        val bend=if(vault) 1.9*(arc(.61,.6505)+arc(.7175,.749)) else 0.0
        val jiggle=if(vault) 3*sin((t-.526)*TAU/.056)*hold(.456,.48,.53,.566) else 0.0
        val reach=if(b==0) hold(.452,.521,.532,.644) else 0.0
        val puff=if(b==1) hold(.456,.496,.553,.618) else 0.0
        val punch=if(b==2) hold(.48,.511,.52,.598)-.6*arc(.451,.48) else 0.0
        val observe=hold(.354,.42,.455,.493)
        val lean=2*reach+1.6*puff+punch+observe+leap
        val hx=x+7+1.5*reach+.8*puff
        val hy=y-11+3*reach+jiggle-3*punch+bend-bob*(1-leap)
        val cx=hx+6; val cy=hy-11+3*reach+2*puff
        val bx=mix(x-5+swing(x,stop),cx-4,reach)
        val by=mix(y-9-bob-3*observe-4*leap,cy-3,reach)-if(b==0) 11*arc(.532,.644) else 0.0
        val stopAngle=86*.392
        val angle=86*(t-throttle(.377,.407))-.47*spring(.407,151.0)*(1-phase(.433,.45))+when(b) {
            0 -> 84*throttle(.561,.63)
            1 -> -114*throttle(.511,.569)+48*throttle(.61,.739)
            2 -> -62*(throttle(.45,.47)-throttle(.474,.494))+130*throttle(.489,.515)-58*throttle(.538,.69)
            else -> 96*throttle(.539,.61)
        }
        line(hx,hy,cx,cy,'k'); line(hx+1,hy,cx+1,cy,'y')
        person(Local.BIA,x,stop,hx,hy,bx,by,lean,y,kick=.66*leap,bend=bend)
        wheel(cx,cy,angle,9.0)
        // The incoming leaf catches the right-hand tip and travels with
        // the wheel through four radians of braking before it jams the hub.
        val clamp=phase(.347,.407)
        val turn=angle-stopAngle
        val d=1.6-.6*clamp
        var u=cx+(-4*cos(turn)+3*sin(turn))*d
        var v=cy+(-3*cos(turn)-4*sin(turn))*d
        var flutter=0.0
        if(t<.347) {
            val age=after(.1)
            u=256-571*age
            v=92+139*age+6*sin((t-.347)*52)
            flutter=sin(sec*7)
        } else when(b) {
            0 -> if(t>=.521) {
                u=bx; v=by
                dot(bx-1,by,'f')
            }
            1 -> if(t>=.503) {
                val age=t-.503
                u=103.8+337*age
                v=126-19*(1-exp(-age*16))+4*sin(age*47)+21*age
                flutter=sin(age*81)
                val blow=arc(.503,.557)
                if(blow>.1) line(x+7,137,x+7+5*blow,137-4*blow,'w')
            }
            2 -> if(t>=.515) {
                // 0.202 rad beyond the jam, omega=130. Continue the actual
                // tangent (−omega*y, omega*x) before wind takes over.
                val dx=-4*cos(.202)+3*sin(.202); val dy=-3*cos(.202)-4*sin(.202)
                u=107+dx-130*dy*after(.515)-105*throttle(.515,.63)
                v=glide(.515,.647,124+dy,88.0,130*dx,0.0)+89*throttle(.647,.765)+
                    4*sin(54*after(.647))*phase(.647,.72)
                flutter=sin(111*after(.515))
            }
            3 -> if(t>=.526) {
                // Let go on the downstroke. Air brakes the broadside; the
                // wake of the trailing shoe gets under it only after clearance.
                u=glide(.526,.617,103.0,122.0,157.0,110.0)+2*phase(.617,.651)+545*throttle(.711,.761)
                v=glide(.526,.617,124.0,149.0,3*TAU/.056,168.0)-1.6*jump(.617,.644)-
                    8*jump(.711,.814)-4*jump(.814,.904)-1.8*jump(.904,.977)
                flutter=sin(83*after(.526))
            }
        }
        val leaf=when {
            vault && t in .603.. .728 -> LEAF_FLAT
            abs(flutter)>.84 -> LEAF_SIDE
            else -> LEAF
        }
        val base=if(leaf==LEAF_FLAT) v else min(149.0,v+if(leaf==LEAF) 3 else 2)
        sprite(u,base,leaf,if(flutter<-.84) -1 else 1)
    }

    // Three horizontal vanes: the far side goes behind the bamboo, the near
    // side over it. Tilt pivots around the hub, including the foot of the shaft.
    private fun Stage.chopper(x: Double,y: Double,a: Double,tilt: Double) {
        for(layer in 0..1) {
            if(layer==1) {
                line(x,y,x+tilt,y+10,'i'); line(x+1,y,x+tilt+1,y+10,'y')
                dot(x+tilt,y+9,'r')
            }
            for(i in 0..2) {
                val p=a+i*TAU/3
                if((sin(p)<0)!=(layer==0)) continue
                val u=11*cos(p); val v=3.8*sin(p)-u*tilt*.09
                for(j in -1..1) line(x,y+j,x+u,y+v+j,if(j==0) "ryl"[i] else 'i')
                line(x+u*.38,y+v*.38-1,x+u,y+v-1,"ryl"[i])
                dot(x+u,y+v,'w')
            }
        }
        sprite(x,y+2,".iii./iyryi/irooi/.iii.")
    }
    private fun shaftDrift(q: Double) = 140+221*(q-.502)+111*max(0.0,q-.5885)
    private fun Stage.biaHelix(b: Int) {
        val stop=94.0; val release=.382; val apex=.502; val land=.68
        val palm=b==0; val hat=b==3
        val x=path(stop,.288,when(b) { 1 -> .621; 2 -> .54; else -> .712 })
        val bob=.88*gait(x,stop)
        val load=hold(.232,.289,.29,.365)
        val pull=hold(.291,.365,.382,.455)
        val serve=arc(.365,.428)
        val shade=hold(.419,.498,.548,.62)
        val snatch=if(palm) hold(.589,.669,.699,.795) else 0.0
        val balance=if(hat) hold(.611,.671,.759,.86) else 0.0
        val recoil=if(palm || hat) spring(land,115.0) else 0.0
        val bend=if(hat) 3*recoil else if(b==1) 1.7*arc(.63,.746) else 0.0
        val lean=serve+1.6*snatch+1.2*bend-2*balance*recoil
        val hx=x+when {
            t<.365 -> 7-2*hold(.244,.289,.392,.451)
            t<release -> glide(.365,release,5.0,8.0,0.0,338.0)
            else -> glide(release,.404,8.0,10.0,338.0,0.0)-3*phase(.404,.471)+
                3*snatch-2*shade+2*balance-(if(palm) 2*recoil else 0.0)
        }
        val hy=when {
            t<.365 -> 138+2*phase(.244,.289)
            t<release -> glide(.365,release,140.0,135.0,0.0,-616.0)
            else -> glide(release,.404,135.0,131.0,-616.0,0.0)+8*phase(.404,.471)-
                5*snatch-9*shade-2*balance+bend+(if(palm) 3*recoil else 0.0)
        }-bob
        val bx=mix(x-5+swing(x,stop)-2*pull-3*balance,hx,load)
        val by=mix(140-2*pull-4*balance-bob,hy,load)
        val brake=when(b) { 0,3 -> land; 1 -> .687; else -> .865 }
        val angle=130*throttle(.29,.373)-70*throttle(.407,.671)-60*throttle(brake,brake+.097)
        var cx=hx+3; var cy=hy-10; var tilt=-3.0
        if(t>=release) {
            cx=glide(release,apex,105.0,140.0,338.0,221.0)
            cy=glide(release,apex,125.0,89.0,-616.0,0.0)
            if(t>=apex) when(b) {
                0,3 -> {
                    tilt+=5*phase(apex,.584)-2*phase(.606,land)
                    cx=glide(apex,land,140.0,if(palm) 104.0 else 93.0,221.0,-229.0)
                    cy=glide(apex,land,89.0,if(palm) 124.0 else 120.0,0.0,343.0)
                    if(t>=land) {
                        tilt=if(hat) 1.6*recoil else -2*phase(.717,.806)
                        cx=(if(palm) hx else x+lean-1)-tilt
                        cy=if(palm) hy-10 else 120-bob+bend
                    }
                }
                1 -> {
                    cx=140+221*after(apex)+111*throttle(.524,.653)
                    tilt+=3*phase(.578,.68)
                    // Each entry submerges just the end of the cane. A short
                    // wet interval separates successive, lower ballistic skips.
                    cy=glide(apex,.687,89.0,149.0,0.0,584.0)+1.8*arc(.687,.697)+1.2*arc(.776,.786)-
                        10.4*jump(.697,.776)-4.4*jump(.786,.836)-1.7*jump(.836,.867)
                    val w=(8*((cy-136)/13).coerceIn(0.0,1.0)).roundToInt()
                    if(w>0) line(cx-w,161,cx+w,161,'b')
                    splash(shaftDrift(.687),159,life(.687,.78))
                    ripple(shaftDrift(.776),159,life(.776,.865))
                    ripple(shaftDrift(.836),159,life(.836,.903))
                }
                2 -> {
                    cx=140+221*after(apex)+192*throttle(.51,.618)
                    cy=89-5*phase(.502,.597)+152*throttle(.597,.679)
                    tilt-=1.2*arc(.514,.682)
                }
            }
        }
        person(Local.BIA,x,stop,hx,hy,bx,by,lean,bend=bend)
        chopper(cx,cy,angle,tilt)
        if(t in .289.. .382) {
            val snap=phase(.365,release)
            val ex=mix(bx,hx,snap); val ey=mix(by,hy,snap)+2*arc(.365,release)
            line(ex,ey,hx,hy,'w'); dot(ex,ey,'r')
        }
        if(t<=release || palm && t>=land) rect(hx,hy-1,2,2,'f')
    }

    private fun Stage.biaBloom(b: Int) {
        val stop=104.0; val flight=b==2
        val x=path(stop,.288,if(flight) .631 else .689)
        val bob=.88*gait(x,stop)
        val plant=hold(.297,.394,.661,.758)
        val brace=hold(.303,.397,.625,.747)
        val twist=if(b==1) hold(.476,.554,.607,.68) else 0.0
        val give=if(flight) phase(.542,.585) else 0.0
        val rise=if(flight) throttle(.527,.597) else 0.0
        val roots=if(flight) phase(.536,.589) else 0.0
        val bloom=phase(.39,.501)-if(b==1) phase(.533,.649) else 0.0
        val angle=51*(t-throttle(.354,.411))+when(b) {
            1 -> -2.4*twist+83*throttle(.612,.706)
            2 -> 76*throttle(.488,.564)
            else -> 0.0
        }
        // The grip is a point on the shaft. The little brass ferrule at the
        // bottom stays on the paving throughout the unfolding of the petals.
        val foot=if(flight) 112+397*rise else x+8
        val base=if(flight) 149-39*(1-exp(-rise*12))+3*roots*sin(43*rise) else 141+8*plant-bob
        val tipX=if(flight) foot+9+roots*4*sin(sec*2) else foot+5+4*plant+2*twist
        val tipY=base-15-8*(if(flight) 1.0 else plant)
        val grip=.2+.06*plant+.16*twist
        val hx=mix(mix(foot,tipX,grip),x+7+1.5*brace,give)
        val hy=mix(mix(base,tipY,grip),139-7*brace-bob,give)
        val bx=mix(x-5+swing(x,stop),hx-1,brace*(1-give))
        val by=mix(140-bob,hy+3-7*twist,brace*(1-give))
        val lean=(3*plant-1.5*bloom)*(1-give)+2*twist-give*brace+bow(give)
        if(base>141) shadow(foot,150,((base-141)*.75).roundToInt())
        line(tipX,tipY,foot,base,'m'); line(tipX+1,tipY,foot+1,base,'g')
        dot(foot,base,'y')
        if(roots>0) for(i in -1..1) {
            val end=foot+roots*(i*4-2); val low=min(149.0,base+roots*(6-abs(i)*2))
            line(foot,base,end,low,'k'); line(end,low,end-1,low-1,'j')
        }
        if(b==3 && t>.485) for(d in -1..1 step 2) {
            // First the tall shoot, then the other one, still attached when
            // the stem shortens to a toy Bia can carry away.
            val start=if(d<0) .485 else .545
            val q=phase(start,start+.109)
            val open=phase(start+.042,start+.139)
            val ox=mix(foot,tipX,.63); val oy=mix(base,tipY,.63)
            val u=ox+d*17*q; val v=oy-(if(d<0) 22 else 16)*q+1.6*spring(start+.107)
            line(ox,oy,u,v,'m'); line(ox+1,oy,u+1,v,'g')
            if(q>.08) {
                if(open<.42) sprite(u,v+1,".m./mgm/.m.")
                else wheel(u,v,sec*d,4.7*open,open)
            }
        }
        person(Local.BIA,x,stop,hx,hy,bx,by,lean,bend=(2*plant+.8*twist)*(1-give))
        wheel(tipX,tipY,angle,9.0,bloom)
        if(b==0 && t>=.501) for(i in 0..3) {
            val time=.514+i*.03; val age=after(time)
            val ox=stop+17+(if(i<2) -1 else 1); val oy=126+(if(i%2==0) -1 else 1)
            val u=ox+(361+21*i)*age
            val v=oy-(30+3*i)*(1-exp(-13*age))+age*50+4*sin(age*34+i)*phase(time,time+.047)
            if(age==0.0) dot(ox,oy,'k')
            else {
                val q=phase(time,time+.026)
                line(u,v,u-q,v-2*q,'j'); dot(u,v,'i')
                line(u-q,v-2*q,u-2*q,v-4*q,'f'); dot(u+q,v-3*q,'w')
            }
        }
    }

    // Folded delta in its own axes: the nose turns through the loop. A bank
    // foreshortens the fuselage instead of mirroring fifteen pixels in one frame.
    private fun Stage.delta(x: Double,y: Double,a: Double,bank: Double=1.0,fold: Double=0.0) {
        val c=cos(a); val s=sin(a)
        val flap=if(fork==0) 1-phase(.607,.677) else 1.0
        val span=4+fold*(6+1.8*sin(sec*5)*flap)
        if(fold>0) {
            // The last knot shares the waterline with the wake. Pull the ribbon
            // in as the wings close, but turn it with the keel, not the screen.
            var tx=x; var ty=y
            for(i in 1..6) {
                val nx=x-bank*(6+i*2.3)*fold
                val wave=if(i==6) 0.0 else 1.7*sin(sec*5-i*.72)
                val ny=min(159.0,y+(i*1.9+wave-bank*s*(6+i*2.3))*fold)
                line(tx,ty,nx,ny,if(i%2==0) 'o' else 'y')
                tx=nx; ty=ny
            }
        }
        val cx=x.roundToInt(); val cy=y.roundToInt()
        // Inverse sample the paper in its own frame. Rotating a set of narrow
        // world-space stripes instead would leave holes on the diagonal.
        val scale=max(.27,abs(bank))*(if(bank<0) -1 else 1)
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
        if(fold>.64) for(d in -1..1 step 2) dot(cx+3*c*bank-2*d*s,cy+3*s*bank+2*d*c,'n')
    }

    private fun Stage.tomRing() {
        val b=fork
        val stop=118.0
        val x=path(stop,.286,if(b==2) .604 else .692,260.0)
        val raise=hold(.223,.395,if(b==3) .683 else .558,if(b==3) .757 else .666)
        val hit=.52
        val knock=if(b>=2) spring(hit,118.0) else 0.0
        val take=if(b==1) hold(.47,.6,.619,.69) else 0.0
        val give=if(b==1) spring(.604,135.0) else 0.0
        val duck=if(b==0) arc(.505,.61) else 0.0
        val hx=x+7-knock; val hy=138-5*raise+knock-.8*gait(x,stop)
        val bx=x-8+swing(x,stop)-take-3*give; val by=138-8*take+3*give
        val tx=hx+5-2*knock; val ty=hy-9
        person(Local.TOM,x,stop,hx,hy,bx,by,knock-take+duck,bend=1.7*duck)
        line(hx,hy,tx,ty+8,'k')
        for(i in -9..9) {
            val edge=sqrt((81-i*i).toDouble())*.46
            dot(tx-edge-1,ty+i,'i'); dot(tx-edge,ty+i,'o')
        }
        // Nose at (130,115) on the top of the hoop, or through its centre.
        val deflect=if(b>=2) phase(.451,hit) else 0.0
        var px=136-330*(t-hit)
        var py=glide(.19,hit,100.0,124.0,45.0,18.0)-9*deflect
        var yaw=-1.0; var pitch=-.18*(1-phase(.395,hit))
        if(t>=hit) when(b) {
            0 -> {
                py+=18*after(hit)+102*throttle(.6,.746)
                pitch=-.32*phase(.6,.746)
            }
            1 -> {
                px=glide(hit,.604,136.0,109.0,-330.0,-287.0)
                py=glide(hit,.604,124.0,127.0,18.0,79.0)
                pitch=-.24*phase(hit,.604)+.24*phase(.604,.671)
                if(t>=.604) { px=bx; py=by-3 }
            }
            2 -> {
                // A broad wing falls in a flutter; after each tap on the path
                // less energy remains, with no second motor to speed it up.
                val q=linear(hit,.606)
                px=136+313*after(hit)-82*throttle(.606,.666)
                py=115+30*q*q-5*jump(.606,.665)-1.7*jump(.665,.702)
                pitch=-.92*bow(q)-.37*jump(.606,.665)-.16*jump(.665,.702)
                shadow(px,150,(11*q*q).roundToInt())
            }
            3 -> {
                val q=linear(hit,.665)
                px=136-31*bow(q)-6*q+814*after(.665)-506*throttle(.665,.752)
                py=115+9*q-31*bow(q)*(1-.9*q)+148*after(.665)-91*throttle(.665,.722)
                yaw=2*phase(.562,.628)-1
                pitch=.54*bow(q)+.18*phase(.597,.665)-.07*phase(.665,.729)
            }
        }
        delta(px,py,pitch,yaw)
        // The near wire always covers the paper, including the return pass.
        for(i in -9..9) {
            val edge=sqrt((81-i*i).toDouble())*.46
            dot(tx+edge+1,ty+i,'a'); dot(tx+edge,ty+i,'y')
        }
    }

    private fun Stage.runway(id: Int) {
        if(id==13) { tomRing(); return }
        val b=fork; val ray=id==14
        val stop=83.0
        val loop=!ray && b==3; val home=b==0 || loop
        val end=if(loop) .715 else .677
        val x=path(stop,.286,if(home) end+.018 else .626,262.0)
        // The final 7 x 4 px of the throw accelerate into the departure tangent.
        val load=phase(.222,.299); val drive=linear(.299,.331)
        val throwUp=drive*drive-phase(.341,.416)
        val pull=load-phase(.341,.416)
        val reach=if(home) hold(end-.088,end,end+.01,end+.078) else 0.0
        val give=if(home) spring(end,126.0) else 0.0
        val shade=if(!home) hold(.456,.526,.577,.672) else 0.0
        val hx=x+7-5*pull+7*throwUp+2*reach-2*give-2*shade
        val hy=138-2*pull-4*throwUp-4*reach+3*give-7*shade-.88*gait(x,stop)
        val bx=x-7+swing(x,stop)+2*pull-2*throwUp
        val lean=1.6*throwUp-pull+.9*shade+reach-give
        val bend=if(ray && home) 2*give else max(0.0,give)
        person(Local.TOM,x,stop,hx,hy,bx,139-4*reach+3*throwUp,lean,bend=bend)
        if(t<.331) { delta(hx+3,hy-3,-.47*throwUp); return }
        var px=glide(.331,.49,95.0,152.0,437.5,289.0)
        var py=glide(.331,.49,129.0,104.0,-250.0,41.0)
        var pitch=-.47+.58*phase(.331,.49)
        var bank=1.0
        var unfold=if(ray) phase(.398,.501) else 0.0
        if(t>=.49) {
            px+=289*after(.49); py+=41*after(.49)
            if(home) {
                val start=if(loop) .599 else .49
                if(t<start) {
                    val a=TAU*glide(.49,start,0.0,1.0,3.54,3.54)
                    px=152+13*sin(a); py=104-11*(1-cos(a))+glide(.49,start,0.0,0.0,41.0,41.0)
                    pitch=.11-a
                } else {
                    val q=linear(start,end)
                    px=glide(start,end,152.0,if(ray) stop+1 else 95.0,289.0,-270.0)
                    py=glide(start,end,104.0,if(ray) 126.0 else 131.0,41.0,205.0)-10*bow(q)*q
                    bank=1-2*phase(start,start+.062)
                    pitch=.11-.49*phase(start,end)
                    if(ray) unfold-=.26*phase(.605,end)
                    if(t>=end) {
                        px=if(ray) x+lean else hx+3
                        py=if(ray) 126-.88*gait(x,stop)+bend else hy-3
                        pitch=-.38*(1-phase(end,end+.033))
                    }
                }
            } else if(ray) when(b) {
                1 -> {
                    // At skim the trailing knot is exactly 19.8 px behind and
                    // 11.4 px below the crease. The wing itself stays dry.
                    val skim=.635; val lift=.687
                    px=glide(.49,skim,152.0,175.0,289.0,130.0)+130*after(skim)+211*throttle(lift,.792)
                    py=glide(.49,skim,104.0,147.6,41.0,74.0)+.8*jump(skim,lift)-38*phase(lift,.819)
                    pitch=.11*(1-phase(.49,skim))+.34*jump(.49,skim)-.3*jump(.714,.819)
                    if(t>=skim && t<=lift) line(px-22,159,px-19.8,159,'w')
                    ripple(175-19.8,159,life(skim,.744))
                    ripple(175+130*(lift-skim)-19.8,159,life(lift,.798))
                }
                2 -> {
                    px+=109*throttle(.664,.752)-85*throttle(.49,.566)
                    py+=10*jump(.49,.765)
                    val q=phase(.516,.63)
                    if(q>0) {
                        // Peel one corner off the upper wing before it opens.
                        val u=px-3-28*q; val v=py-3-14*q+4*sin(sec*6)*q
                        line(u,v,u-10*q,v+7*q,'y')
                        for(i in -5..5) {
                            val h=(5-abs(i))*q
                            line(u+i*q,v-h,u+i*q,v+h,if(i<0) 'l' else 'w')
                            dot(u+i*q,v-h,'i'); dot(u+i*q,v+h,'n')
                        }
                        dot(u+3*q,v,'o')
                    }
                }
                3 -> { unfold-=phase(.564,.696); py-=17*jump(.49,.821); pitch-=.36*jump(.49,.685) }
            } else if(b==1) {
                val splashAt=.651
                py=glide(.49,splashAt,104.0,156.0,41.0,350.0)+2*spring(splashAt,150.0)+.54*sin(58*after(splashAt))
                px=glide(.49,splashAt,152.0,185.0,289.0,239.0)+239*after(splashAt)-46*throttle(splashAt,.749)
                pitch=.11+.39*jump(.49,splashAt)-.11*phase(.608,splashAt)
                watermark(px,160.0,14,phase(splashAt,.69))
                ripple(185-7,160,life(splashAt,.765))
                if(t>=splashAt) line(px-7,160,px-4,160,'w')
            } else {
                px+=95*throttle(.496,.653); py-=7*jump(.49,.71)
                pitch-=.29*jump(.49,.6)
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
    // 19 px from bare head to heel, about 1.7 m: g = 110 px/s².
    // Interpolate the endpoints, not the velocity. For rebounds the same
    // expression gives the lower peak implied by each shorter airtime.
    private fun Stage.cajuFlight(a: Double, b: Double, seconds: Double, y0: Double, y1: Double): Double {
        val q=linear(a,b); val dt=(b-a)*seconds
        return mix(y0,y1,q)-55*dt*dt*q*(1-q)
    }

    private fun Stage.oranges() {
        val b=fork; val toss=b==0 || b==2; val flip=b==2
        val x=path(103.0,.302,if(b==3) .606 else .682,264.0)
        val trip=arc(.271,.397); val flinch=arc(.291,.351)
        // Duck under the dipping end and get the spare hand underneath it.
        val brace=hold(.337,.409,.419,.486)
        val load=if(toss) hold(.423,.489,.489,.506) else 0.0
        val drive=linear(if(flip) .495 else .492,.506)
        val snap=if(toss) drive*drive-phase(.509,.529) else 0.0
        val wrist=linear(.518,.526)
        val flick=if(b==1) wrist*wrist-phase(.533,.586) else 0.0
        val spill=if(b==3) hold(.458,.497,.555,.656) else 0.0
        val save=if(b==1) hold(.52,.615,.633,.69) else 0.0
        val palm=if(b==1) spring(.625,160.0) else 0.0
        val show=if(b==3) 0.0 else arc(.644,.731)
        val give=when(b) {
            0 -> 1.6*jump(.604,.619)+3*spring(.619,155.0)
            2 -> 2*jump(.612,.635)+3*spring(.635,155.0)
            else -> 0.0
        }
        // First propel the fruit, then flick the empty tray. Its centre no
        // longer follows the glove while it turns, or the fruit while it falls.
        val reload=if(flip) linear(.515,.53) else 0.0
        val second=if(flip) reload*reload-phase(.53,.564) else 0.0
        val lean=.7+2*trip+snap+spill-save-.8*show-1.6*brace
        val hx=x+12.0
        val hy=139-7*snap+2*load-7*second+give-3*flick-3*show+1.5*flinch+1.8*brace-.75*gait(x,103.0)
        val bx=x-7+swing(x,103.0)-2*save+14*brace
        val by=139-6*save+3*palm-5*flinch-4*spill-3*snap+3*brace
        person(Local.CAJU,x,103.0,hx,hy,bx,by,lean,kick=.6*flinch,bend=load+flinch+.5*max(give,palm)+2*brace)
        line(hx-2,hy,hx+3,hy,'w'); line(hx-1,hy+1,hx+2,hy+1,'c')
        val tilt=.21*sin(sec*7)*trip+.04*sin(sec*5)*(1-phase(.239,.32))+
            .32*flick+.4*spill-.12*brace+if(flip) TAU*linear(.53,.612) else 0.0
        val c=cos(tilt); val s=sin(tilt)
        val cx=hx+3.8
        val cy=if(flip && t>=.53 && t<.612) cajuFlight(.53,.612,14.0,130.0,137.0) else hy-2+3.8*s
        for(i in -10..10) {
            val u=cx+i*c; val v=cy+i*s
            line(u-s,v+c,u+s,v-c,'n'); dot(u,v,if(abs(i+5)<2) 'r' else 'l')
            dot(u+s,v-c,if(abs(i)>8) 'y' else 'w')
        }
        for(i in 0..2) {
            val side=i-1
            var along=6.0*side+1.6*sin(sec*7-.8)*trip-1.6*brace
            if(b==1) along-=1.5*hold(.455,.51,.526,.622)
            if(b==3) along+=29*14*throttle(.491,.509)
            var u=cx+along*c+4*s; var v=cy+along*s-4*c
            var spin=(along-6*side)/2.5
            if(toss && t>=.506) {
                val upper=!flip && i==1
                val end=if(flip) .635 else if(upper) .619 else .604
                val dx=if(flip) 6.0 else 2.5
                val height=if(upper) 4.0 else 0.0
                u=if(t<end) 118.8+side*mix(6.0,dx,linear(.506,end)) else cx+side*dx
                v=if(t<end) cajuFlight(.506,end,14.0,126.0,133-height) else cy-4-height
                spin=side*(dx-6)*linear(.506,end)/2.5
            } else if(b==1 && i==0 && t>=.526) {
                // Launch from the upturned lip, not the moving glove below it.
                val lip=118.8-7.5*cos(.32)+4*sin(.32)
                val high=134-3.7*sin(.32)-4*cos(.32)
                u=if(t<.625) mix(lip,94.0,linear(.526,.625)) else bx
                v=if(t<.625) cajuFlight(.526,.625,14.0,high,130.0) else by-3
                spin=-.6-TAU*linear(.526,.625)
            } else if(b==3 && along>=10) {
                // Same abscissa on the tilted tray drives all three departures.
                // Resolve the tangent at the rim and solve y(t)=147 for impact.
                val drop=.5+(10-6*side)/(29*14.0)
                val y0=137+13.8*sin(.4)-4*cos(.4); val vy=29*sin(.4)
                val hit=drop+(sqrt(vy*vy+220*(147-y0))-vy)/(110*14)
                val age=14*after(drop)
                val travel=29*cos(.4)*age-4.5*14*throttle(hit,.84)
                u=118.8+10*cos(.4)+4*sin(.4)+travel
                v=if(t<hit) y0+vy*age+55*age*age else
                    147+cajuFlight(hit,hit+.031,14.0,0.0,0.0)+cajuFlight(hit+.031,hit+.047,14.0,0.0,0.0)
                spin=(10-6*side+travel)/2.5
                shadow(u,150,(5*linear(drop,hit)).roundToInt())
            }
            ball(u,v,if(i==1) 1 else 2)
            dot(u+2*sin(spin),v-2*cos(spin),'g')
        }
    }

    private fun Stage.diabolo() {
        val b=fork
        val x=path(109.0,.315,if(b==1) .589 else .696,264.0)
        val launch=.48
        val land=when(b) { 0 -> .616; 1 -> .625; 2 -> .608; else -> .611 }
        val drive=linear(.458,launch)
        val send=drive*drive-phase(.485,.559)
        val pull=linear(.4686,launch)
        val offset=when(b) { 1 -> 2.0; 3 -> .5; else -> 0.0 }
        val sweep=offset*(pull*pull-phase(.487,.564))
        val saw=sin(sec*9.7)*(1-phase(.398,.458)+if(b==0) phase(.646,.744) else 0.0)
        val dip=if(b==1) 0.0 else spring(land,170.0)
        val balance=if(b==2) arc(land,.738)*sin(59*(t-land)) else 0.0
        val salute=if(b==3) hold(land,.671,.704,.78) else 0.0
        val reach=if(b==1) hold(.495,.602,.664,.763) else 0.0
        val lean=sweep+balance+2*reach-salute
        val give=if(b==0) 4*dip else 0.0
        val step=.88*gait(x,109.0)
        val hy=137-6*send+3*saw+give-step+2*balance+if(b==3) 4*dip-6*salute else 0.0
        val by=137-6*send-3*saw+give-step-2*balance+3*salute
        val hx=x+7+sweep+send+reach; val bx=x-7+sweep-send+reach
        // The two half-cords are 15 px: spreading the cane tips takes the
        // belly out of the string. At release the axle is at 124 + 2 - 1.
        val sag=9-7*send+if(b==0) 2*dip else 0.0
        val half=sqrt(225-sag*sag)
        val a=x+sweep+half+reach; val c=x+sweep-half+reach
        val bend=if(b==2) 2.6*dip else max(0.0,give*.4)
        person(Local.CAJU,x,109.0,hx,hy,bx,by,lean,bend=bend)
        line(hx,hy,a,hy-7,'y'); line(bx,by,c,by-7,'y')
        dot(a,hy-7,'o'); dot(c,by-7,'o')
        val caught=t<launch || b==0 && t>=land
        var u=x+sweep+3*saw
        var v=(hy+by)*.5-8+sag
        if(caught) {
            line(c,by-7,u,v+1,'w'); line(u,v+1,a,hy-7,'w')
        } else {
            thread(c,by-7,a,hy-7,sag)
            val target=when(b) { 1 -> 146.0; 2 -> 125.0; 3 -> 129.0; else -> 138.0 }
            v=cajuFlight(launch,land,13.0,125.0,target)
            when(b) {
                1 -> {
                    u=111+13*(27*after(launch)-5*throttle(land,.729))
                    v+=cajuFlight(land,.678,13.0,0.0,0.0)+cajuFlight(.678,.708,13.0,0.0,0.0)+
                        cajuFlight(.708,.724,13.0,0.0,0.0)
                    shadow(u,150,(8*linear(.597,land)).roundToInt())
                }
                2 -> if(t>=land) { u=x+lean; v=125-step+bend }
                3 -> {
                    u=mix(109.5,121.0,linear(launch,land))
                    if(t>=land) { u=a; v=hy-8 }
                }
            }
        }
        sprite(u,v+3,"ii.....ii/iri...iri/iyriiiryi/iyyyyyyyi/iyriiiryi/iri...iri/ii.....ii")
        val roll=sec*19-(if(b==1) 145 else 212)*throttle(land,land+.127)
        dot(u+3,v+2*sin(roll),'w'); dot(u-3,v-2*sin(roll),'o')
    }

    private const val CUP="iiiiiiiii/.irryrri./.inbbnni./.inbbnni./..iiiii.."
    private fun Stage.topHat() {
        val b=fork; val stop=103.0
        val x=path(stop,.308,.71,264.0)
        val launch=.455
        val first=when(b) { 1 -> .583; 2 -> .575; 3 -> .533; else -> .578 }
        val end=when(b) { 1 -> .682; 3 -> .589; else -> first }
        val off=phase(.229,.367)-when(b) {
            0 -> phase(.617,.73)
            3 -> phase(.669,.774)
            else -> 0.0
        }
        val kick=if(b==1) hold(.55,first,.588,.64) else 0.0
        val dodge=if(b==1) hold(.489,.553,.604,.671) else 0.0
        val balance=if(b==2) hold(first,.619,.72,.803)*sin(67.6*(t-first)) else 0.0
        val tuck=if(b==2) hold(.482,first,.687,.773) else 0.0
        val fall=spring(end,160.0)
        val step=.88*gait(x,stop)
        val peek=arc(.346,.436)
        val lean=1.8*peek+if(b==2) tuck+1.35*balance else 1.6*kick
        val bend=peek+if(b==2) 2.6*fall else 1.5*max(0.0,fall)
        val prep=phase(.389,.443)-phase(launch,.483)
        val push=linear(.443,launch)
        val flick=push*push-phase(launch,.483)
        val send=if(b==3) linear(.485,.494) else 0.0
        val toss=if(b==3) send*send-phase(.494,.533) else 0.0
        val display=if(b==3) arc(.607,.669) else 0.0
        val catch=if(b!=2) 4*fall else 0.0
        val hx=x+10*off+5*dodge-2*balance
        val hy=mix(130-step,137-step,off)-6*bow(off)+3*prep-7*flick-5*toss+catch-2*balance-4*display
        val bx=x-6+swing(x,stop)-2*kick
        val by=139+3*balance-5*kick-4*display-3*toss-3*peek
        // Pinch the side of the brim and let go again once it's on the head.
        val free=1-phase(.144,.229)+when(b) { 0 -> phase(.73,.793); 3 -> phase(.774,.832); else -> 0.0 }
        val handX=mix(hx+3*(1-off),x+6-swing(x,stop),free)
        val handY=mix(hy+1-off,139-step,free)
        person(Local.CAJU,x,stop,handX,handY,bx,by,lean,hat=false,kick=kick,bend=bend)
        // In B+ the lighter hat rises into the descending ball. Position is
        // shared at the meeting, not velocity: the combined load turns down.
        val meet=101.015125
        val cy=if(b!=3 || t<.494 || t>=end) hy else if(t<first)
            cajuFlight(.494,first,13.0,132.0,meet) else cajuFlight(first,end,13.0,meet,137.0)
        if(t>=launch) {
            val aimX=when(b) { 1 -> 111.0; 2 -> 105.0; else -> 113.0 }
            val aimY=when(b) { 1 -> 140.0; 2 -> 129.0; 3 -> meet; else -> 137.0 }
            var u=mix(113.0,aimX,linear(launch,first))
            var v=cajuFlight(launch,first,13.0,133.0,aimY)
            if(t>=first) when(b) {
                1 -> {
                    u=mix(111.0,113.0,linear(first,end))
                    v=cajuFlight(first,end,13.0,140.0,137.0)
                    if(t>=end) { u=hx; v=cy }
                }
                2 -> {
                    u=x+1+lean+.74*balance
                    v=129-step+bend+cajuFlight(first,first+.032,13.0,0.0,0.0)
                }
                else -> { u=hx; v=cy }
            }
            // The brim masks the disappearing ball even as the hat turns over.
            if(b==2 || t<end) ball(u,v,0)
        }
        if(off>.38 && off<.62) {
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
        val scallop=if(curve<0 || width<5) 0.0 else .13
        var lastX=ox-width*c-curve*s; var lastY=oy-width*s+curve*c
        var edgeX=lastX; var edgeY=lastY
        for(i in -width..width) {
            val u=i.toDouble()/width
            val rim=curve*(1-scallop*abs(sin(3*PI*u)))
            val roof=curve*(1-sqrt(1-u*u))
            val fabric=when { abs(u)<.27 -> 'y'; abs(u)<.62 -> 'v'; else -> 'p' }
            val ax=ox+i*c-roof*s; val ay=oy+i*s+roof*c
            val bx=ox+i*c-rim*s; val by=oy+i*s+rim*c
            if(ay<=waterline) {
                if(tilt!=0.0 && i<width) line(ax+c,ay+s,bx,by,fabric)
                line(ax,ay,bx,min(by,waterline),fabric)
                if(lastY<=waterline) line(lastX,lastY,ax,ay,'i') else dot(ax,ay,'i')
                if(i%5==0 && abs(curve)>3 && ay+1<=waterline) dot(ax,ay+sign(curve),'w')
                if(by<=waterline) line(edgeX,edgeY,bx,by,'n')
            }
            lastX=ax; lastY=ay; edgeX=bx; edgeY=by
        }
        // Five scallops, five trailing threads. The middle one feels the lake first.
        if(tassel>0) for(i in -2..2) {
            val at=i*width*.4
            val by=oy+curve*(1-scallop*abs(sin(3*PI*i*.4)))
            if(by>=waterline) continue
            val dx=2*sin(sec*4.6+i*1.4)*tassel
            val mid=by+4*tassel; val end=by+(11-abs(i)*2)*tassel
            line(ox+at,by,ox+at+dx,min(waterline,mid),'l')
            if(mid<=waterline) line(ox+at+dx,mid,ox+at-dx,min(waterline,end),'v')
            if(end<=waterline) dot(ox+at-dx,end,'w')
        }
        if(oy-1<=waterline) dot(ox+s,oy-c,'i')
    }
    private fun Stage.coraGrip(hx: Double,hy: Double,px: Double,py: Double) {
        line(hx,hy,px,py,'i')
        line(hx,hy,hx,hy+3,'y'); line(hx,hy+3,hx-2,hy+2,'y')
        dot(hx-2,hy+1,'o'); dot(hx,hy,'f')
    }
    private fun Stage.umbrella(id: Int) {
        if(id==19) { pocketRain(); return }
        if(id==20) { laceMedusa(); return }
        val b=fork
        val skid=b==2; val chute=b==3
        val x=when {
            skid -> path(108.0,.322,.489,-47.0)
            chute -> path(108.0,.322,.492)
            else -> path(108.0,.322,.606)
        }
        val blow=hold(.251,.331,.355,.451)
        val pull=if(b==0) arc(.474,.551) else 0.0
        val close=if(b==1) phase(.457,.543) else 0.0
        val tuck=if(b==1) phase(.524,.626) else 0.0
        val drag=if(skid) hold(.453,.502,.646,.731) else 0.0
        val turn=if(skid) phase(.663,.742) else 0.0
        val gust=if(skid) arc(.475,.648) else 0.0
        val flip=phase(.288,.354)+.17*spring(.354)-when(b) {
            0 -> phase(.495,.539)+.18*spring(.539)
            1 -> close
            2 -> phase(.621,.677)+.12*spring(.677)
            else -> phase(.466,.508)+.1*spring(.508)
        }
        // 22 px in .65 s. Once the ribs fill, drag caps descent at 13.9 px/s.
        val ascent=linear(.502,.552)
        val fall=(13*after(.552)).coerceAtMost(1.664)
        val sink=if(fall<.16) fall*fall/.32 else fall-.08
        val altitude=if(chute) 22*(ascent*(2-ascent)-sink/1.584) else 0.0
        val held=(altitude/6).coerceIn(0.0,1.0)
        val billow=if(chute) hold(.511,.566,.68,.744) else 0.0
        val bend=when(b) {
            0 -> 1.6*arc(.453,.501)+arc(.536,.593)
            1 -> arc(.481,.562)
            2 -> 1.4*gust
            else -> 2.1*arc(.458,.502)+2*arc(.680,.736)
        }
        val y=149-altitude
        val lean=-2*blow+2*pull+2*drag-1.4*held
        val hx=x+7+lean-8*drag-14*turn-4*tuck
        val hy=y-12+bend-4*blow-5*pull-4*held+4*tuck-2*gust
        val tilt=1.49*tuck-.54*drag+.16*blow-.13*pull
        val px=hx+(-4+7*flip)*(1-close)*(1-2*turn)+19*sin(tilt)
        val py=hy-(19-4*flip)*cos(tilt)
        val brace=if(b==1) hold(.455,.523,.555,.62) else 0.0
        val free=x-6+12*turn+swing(x,108.0)*(1-held)*(1-drag)
        person(Local.CORA,x,108.0,hx,hy,mix(free,hx,brace),
            mix(y-8-8*blow-6*pull-8*gust+3*held,hy-3,brace),lean,y,
            dir=if(turn>.5) -1 else 1,bend=bend,slide=drag)
        coraGrip(hx,hy,px,py)
        if(tuck>0) line(hx+1,hy,hx+8*sin(tilt),hy-8*cos(tilt),'o')
        canopy(px,py,13-11*close+3*billow,8-16*flip+6*close+2*billow,tilt=tilt)
        if(close>.85) {
            val bandX=px-9*sin(tilt); val bandY=py+9*cos(tilt)
            line(bandX-cos(tilt),bandY-sin(tilt),bandX+cos(tilt),bandY+sin(tilt),'y')
        }
    }

    private const val CLOUD="......iiiii....../....iicwwwwii..../..iiwwwwwwwwii../.iwwwwwwwwwwwci./icccwwwwwwwwccci/isscccccccccsssi/.iiiiiiiiiiiiii."
    // Horizontal chords of the rotated bowl, cut at its lower lip. The
    // bright surface moves inside the cloth rather than following its slope.
    private fun Stage.coraWater(x: Double,y: Double,tilt: Double,fill: Double) {
        val s=sin(tilt); val c=cos(tilt)
        val r=sqrt(169*s*s+64*c*c)
        val surface=max(13*abs(s),r-5*fill)
        val rows=(r-surface).roundToInt()
        for(i in 0 until rows) {
            val h=surface+i
            val mid=x+8*s+105*s*c*h/(r*r)
            val half=104/r*sqrt(max(0.0,1-h*h/(r*r)))
            line(mid-half,y-8*c+h,mid+half,y-8*c+h,if(i==0) 'w' else if(i==rows-1) 'b' else 'l')
        }
    }
    private fun Stage.pocketRain() {
        val b=fork
        val x=path(108.0,.322,if(b==3) .574 else .712)
        val bowl=phase(.282,.351)+.1*spring(.351)
        val load=phase(.362,.482)
        val pour=if(b<2) phase(.476,.586)-phase(.616,.691) else 0.0
        val toss=if(b==2) hold(.48,.504,.576,.628) else 0.0
        val braced=if(b==3) phase(.46,.568) else 0.0
        val balance=braced*(.14*sin((x-108)*.25)+.11*arc(.47,.578))
        val wipe=if(b==1) hold(.575,.625,.652,.715) else 0.0
        val duck=if(b==1) arc(.548,.638) else 0.0
        val tilt=if(b==1) -.84*pour else .84*pour+balance
        val release=when(b) {
            2 -> linear(.504,.576)
            3 -> 0.0
            else -> phase(.554,.59)
        }
        val lean=if(b==1) -pour else 1.4*pour-7*balance
        val hx=x+7+lean; val hy=137+2*load-4*toss+2*duck-2*release
        val cx=x+3+7*bowl+2*balance
        val cy=118+4*bowl+2*load-4*toss-2*release*(1-pour)*(1-toss)
        val cloudX=glide(.066,.312,262.0,118.0,-640.0,0.0)-424*throttle(.604,.688)
        val cloudY=90.0-(if(b==2) 4*arc(.532,.668) else 0.0)
        sprite(cloudX,cloudY,CLOUD)
        // The drops leave fixed points of the cloud. The receiving bowl
        // sags as the water rises: y=122..124, surface y=122..119.
        for(i in 0..10) {
            val age=15*(t-.312-i*.012)
            val py=90+55*age*age
            if(age>=0 && py<=122-3*load) {
                val px=118+(i%5-2)*2+age
                line(px,max(90.0,py-3),px,py,'n'); line(px+1,max(90.0,py-1),px+1,py,'l'); dot(px,py,'w')
            }
        }
        val reach=if(b==3) braced else if(b==2) toss else 0.0
        val bx=mix(x-6+swing(x,108.0),hx-1,reach)
        person(Local.CORA,x,108.0,hx,hy,mix(bx,x-5,wipe),
            mix(mix(141.0,hy+2,reach),133.0,wipe),lean,bend=1.8*duck)
        coraGrip(hx,hy,cx,cy)
        canopy(cx,cy,13.0,8-16*bowl,tilt=tilt)
        coraWater(cx,cy,tilt,load*(1-release))
        if(b<2) {
            // Sample the pose AT emission. A falling bead keeps neither the
            // subsequent motion of the lip nor the speed of the wrist.
            val side=if(b==0) 1 else -1
            for(i in 0..10) {
                val start=.5142+i*.0064
                val age=(t-start)*15
                if(age<0) continue
                val q=(start-.476)/.11
                val angle=.84*q*q*(3-2*q)
                val u=118+side*(13*cos(angle)+8*sin(angle))
                val v=124+13*sin(angle)-8*cos(angle)
                val end=if(b==0) 159.0 else 129.0
                val flight=sqrt((end-v)/55)
                val vx=if(b==0) 15.0 else 5.0
                val px=u+vx*min(age,flight); val py=v+55*age*age
                if(age<flight+.073) {
                    val tail=max(0.0,age-.073)
                    line(u+vx*tail,v+55*tail*tail,px,min(py,end),'l')
                    line(u+vx*tail+1,v+55*tail*tail,px+1,min(py,end),'b'); dot(px,min(py,end),'w')
                }
                if(age<flight) continue
                if(b==0) {
                    val dt=age-flight
                    if(i%5==0) ripple(px,end,dt/1.12)
                    if(dt<.36) {
                        val dx=if(i%2==0) 11 else -11
                        dot(px+dx*dt,end-55*dt*(.36-dt),'w')
                    }
                } else if(age-flight<.57) {
                    val drip=(age-flight)/.57
                    val dx=if(i%2==0) -4 else 3
                    val sx=mix(px,x+lean+dx,min(1.0,drip*3))
                    val sy=end+14*drip*drip+1.8*duck
                    line(sx,sy,sx,sy+2,'l'); dot(sx,sy,'w')
                }
            }
        } else if(b==2) {
            // The spring of the ribs fires the water back into the cloud.
            for(i in 0..8) {
                val age=(t-.504-i*.009)*15
                if(age<0 || age>.62) continue
                val from=115+5*i/8.0
                val speed=(from-85)/.55+55*.55
                val tail=max(0.0,age-.07)
                val end=from-tail*(speed-55*tail)
                if(end<cloudY) continue
                val py=max(cloudY,from-age*(speed-55*age))
                val px=118+(i%3-1)*(1+5*age)
                line(px,py,px,end,'n'); line(px+1,py,px+1,end,'l'); dot(px,py,'w')
            }
        }
        if(wipe>0) {
            val sleeve=mix(141.0,133.0,wipe)
            arm(mix(bx,x-5,wipe),sleeve,mix(bx,x+2,wipe),sleeve,'r','f')
        }
    }

    private fun Stage.laceMedusa() {
        val b=fork
        val sail=b==1; val back=b==3
        val x=path(108.0,.322,if(sail) .492 else if(back) .694 else .618)
        val join=if(back) phase(.578,.679) else 0.0
        val pulse=phase(.326,.451)-(if(back) phase(.669,.741) else 0.0)
        val loose=if(sail) 0.0 else phase(.456,.559)-join
        val beat=sin(4.6*sec)
        // Two distinct pulls on the handle. The bell brakes the return,
        // then the last ten pixels load Cora's knees, not a floating hold.
        val descent=linear(.752,.79)
        val lift=if(sail) 12*phase(.486,.554)+13*phase(.566,.639)-
            15*phase(.661,.752)-10*descent*descent else 0.0
        val airborne=(lift/6).coerceIn(0.0,1.0)
        val tug=if(sail) arc(.46,.543)+arc(.544,.626) else 0.0
        val bend=when(b) {
            1 -> 2.1*arc(.79,.846)
            3 -> 1.4*arc(.679,.731)
            else -> arc(.466,.537)
        }
        val y=149-lift
        val snag=if(back) arc(.582,.681) else 0.0
        val retire=if(sail || back) 0.0 else phase(.565,.716)
        val hx=x+7+2*snag+loose-2*retire
        val hy=y-12-3*pulse-2*tug-3*snag+3*retire+bend
        val px=hx-4+15*retire; val py=hy-19+9*retire
        val detached=if(b==0) phase(.563,.625) else 0.0
        val breath=beat*pulse*(1-detached)
        val width=13+2.3*breath-2*tug-3*snag
        val curve=8-1.3*breath+1.8*tug
        val swim=when(b) {
            0 -> 111+270*throttle(.47,.565)
            2 -> 111+392*throttle(.47,.565)
            else -> 111+16*arc(.474,.666)
        }
        val cx=mix(px,swim,loose)
        var cy=mix(py,98.0,loose)+2.4*breath
        val water=159.0
        if(b==0) {
            val dive=min(1.34,16*after(.625))
            cy+=40*dive*dive
            // The tip enters at y=140+8+11. Only then does the wash spread.
            val first=.625+sqrt(42.0/40)/16
            val crown=.625+sqrt(61.0/40)/16
            watermark(cx,water,17,hold(.677,first,crown,.736))
            ripple(111+270*(first-.5175),water,life(first,.771))
            ripple(111+270*(crown-.5175),water,life(crown,.816))
        }
        val reach=if(sail) hold(.442,.513,.746,.837) else if(back) snag else arc(.47,.607)
        val bx=x-6+swing(x,108.0)*(1-airborne)
        person(Local.CORA,x,108.0,hx,hy,mix(bx,hx-1,reach),mix(y-8,hy+2,reach),
            1.6*loose-1.5*airborne,y,bend=bend)
        coraGrip(hx,hy,px,mix(cy,py,loose))
        if(b==2) for(i in -1..1 step 2) {
            // Buds start under the two outer scallops before breaking free.
            val delay=if(i<0) 0.0 else .027
            val grow=phase(.49+delay,.567+delay)
            val drift=phase(.548+delay,.694+delay)
            if(grow>0) canopy(cx+i*(.78*width+19*drift),
                cy+curve-3*grow+drift*(if(i<0) -16 else 8)+2*drift*sin(sec*4+i),
                grow*(6+sin(sec*5+i)),4*grow,.56*grow)
        }
        canopy(cx,cy,width,curve,pulse,if(b==0) water else 233.0)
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
    // Place the actual tie, not the centre, at the nozzle or palm. The
    // raster radius steps by a pixel; keep the neck planted even on that step.
    private fun Stage.zecaBalloon(x: Double,neck: Double,r: Double,dye: Char) {
        val w=r.roundToInt()
        if(w<1) return
        envelope(x,neck-(w*1.33).roundToInt(),w.toDouble(),dye)
        line(x-1,neck,x+1,neck,dye); dot(x,neck-1,'i')
    }
    // Move the pupil up under the brim, using the very same hip as person().
    private fun Stage.zecaLooksUp(x: Double,stop: Double,lean: Double,bend: Double) {
        val eye=135-.88*gait(x,stop)+bend
        dot(x+lean+1,eye,'h'); dot(x+lean+2,eye-1,'i')
    }
    private fun Stage.pump() {
        val b=fork
        val x=path(93.0,.244,if(b==2) .688 else .716)
        val set=phase(.239,.282)-(if(b==2) phase(.618,.687) else phase(.639,.712))
        val strokes=if(b==1) 5 else 3
        var pedal=0.0; var air=0.0; var left=0.0; var right=0.0
        // Inlet on the upstroke; only the downstroke opens the check valve.
        for(i in 0 until strokes) {
            val a=.283+.063*i
            pedal+=phase(a,a+.029)-phase(a+.029,a+.061)
            val stroke=phase(a+.029,a+.061)
            when(i) { 3 -> left=stroke; 4 -> right=stroke; else -> air+=stroke/3 }
        }
        val toss=when(b) {
            2 -> arc(.464,.516)+arc(.588,.64)+arc(.69,.742)+arc(.769,.821)
            3 -> arc(.464,.516)
            else -> 0.0
        }
        val release=if(b==1) phase(.6,.637) else if(b==0) phase(.483,.523) else phase(.49,.53)
        val give=when(b) {
            2 -> arc(.795,.843)
            3 -> arc(.605,.65)
            else -> 0.0
        }
        val lean=1.4*(set-pedal)+when(b) {
            0 -> 1.2*arc(.483,.563)
            3 -> -2*arc(.512,.606)+.66*swing(x,93.0)
            else -> 0.0
        }
        val hx=x+8+pedal+(if(b==0) 2*arc(.483,.561) else 0.0)
        val hy=137+1.5*pedal-3*toss+2*give+(if(b==3) 4*release else 0.0)
        val px=x-13+13*set; val py=140+9*set
        val nozzle=hx+1; val lip=hy-1
        val hoseX=mix(nozzle,px+9,release); val hoseY=mix(lip,py-3,release)
        val knee=1.5*give
        line(px+9,py-1,px+11,py-6,'i'); line(px+11,py-6,hoseX,hoseY,'i')
        // The pressure plate travels with the white toe (kick*5, -kick*6).
        val kick=.76*pedal
        val toe=px+3+5*kick; val sole=py-6*kick
        rect(px+1,py-1,10,2,'n')
        for(i in 0..(kick*5).roundToInt()) line(px+4,py-i,px+9,py-i,if(i%2==0) 'r' else 'a')
        line(px+10,py-1,toe,sole,'i'); line(px+10,py,toe-1,sole+1,'y')
        person(Local.ZECA,x,93.0,hx,hy,mix(px+8,x-6+swing(x,93.0),set),
            mix(py-2,140.0-5*pedal,set),lean,kick=kick,bend=knee)
        if(t>.468 && (b!=0 || t<.764)) zecaLooksUp(x,93.0,lean,knee)
        if(release<1) dot(hoseX,hoseY,'y')
        var u=nozzle; var bottom=lip
        when(b) {
            0 -> {
                // The slack neck lashes opposite the climb. The shrinking
                // envelope departs under its own thrust, not the walking hose.
                val q=linear(.483,.859)
                u=102+174*(q+.018*sin(6*PI*q))
                bottom=136-20*bow(q)-11*sin(6*PI*q)-11*q
                if(t<.483) { u=nozzle; bottom=lip }
                else {
                    air*=1-.89*q
                    line(u,bottom,u-5,bottom+3*cos(6*PI*q),'r')
                }
            }
            1 -> {
                val raise=phase(.469,.548)
                u+=raise*(2.4*sin(sec*3)-2); bottom-=raise*(23+2*pedal)
                if(raise>0) thread(hx,hy,u,bottom,1.3*raise)
                for(i in -1..1 step 2) {
                    val size=if(i<0) left else right
                    val tie=if(i<0) phase(.534,.596) else phase(.597,.663)
                    val tx=nozzle+tie*(i*14+2*sin(sec*3-i))
                    val ty=lip-13*tie
                    if(tie>0) thread(hx,hy,tx,ty,tie)
                    zecaBalloon(tx,ty,6*size,if(i<0) 'y' else 'b')
                }
            }
            2 -> {
                // Each apex is lower; all three flights share g_eff ~68 px/s².
                val a=jump(.49,.614); val c=jump(.614,.716); val d=jump(.716,.795)
                if(t>=.49 && t<.795) {
                    val speed=185/(.9725-.688)
                    val second=102+speed*(.716-.688)*(.716-.688)/.11
                    val third=102+speed*(.795-.688-.0275)
                    u=102+(second-102)*linear(.614,.716)+(third-second)*linear(.716,.795)+4*a-3*c+2*d
                    bottom=133-22*a-15*c-9*d
                }
                if(t>=.49) line(hx-1,hy,hx+2,hy,'h')
            }
            3 -> {
                val q=linear(.49,.605)
                val crown=129-.88*gait(x,93.0)+knee
                if(t>=.49) {
                    u=mix(102.0,x+lean,q)+1.9*spring(.605)
                    bottom=mix(133.0,crown,q)-16*bow(q)-2*jump(.605,.643)
                }
            }
        }
        zecaBalloon(u,bottom,9*air,'r')
    }
    // A dark selvage keeps the string readable over the cloud and the sun.
    private fun Stage.zecaCord(x: Double,y: Double,tx: Double,ty: Double) {
        line(x+1,y,tx+1,ty,'n'); line(x,y,tx,ty,if(night) 'w' else 'c')
    }
    private fun Stage.hook() {
        val b=fork
        val x=path(99.0,.338,if(b==1) .512 else .652)
        val reach=hold(.324,.414,.434,.512)
        val wind=if(b==0) phase(.486,.661) else 0.0
        val crank=sin(8*PI*wind)*arc(.486,.661)
        val slip=if(b==1) phase(.494,.552) else 0.0
        val grab=if(b==1) arc(.587,.731) else 0.0
        val tie=if(b==2) phase(.491,.62) else 0.0
        val clear=if(b==2) phase(.634,.704) else 0.0
        val free=if(b==3) phase(.489,.546) else 0.0
        val recoil=spring(.434,72.0)
        val lean=reach+1.7*grab-.9*recoil
        val hatX=x+lean+3; val hatY=130-.88*gait(x,99.0)
        // Rotate a rigid 16 px crook through the knot, then out from the brim.
        val angle=PI/6-.14*reach*(1-phase(.37,.414))+.12*crank+.13*recoil+
            .28*slip-.32*grab-.92*(tie-clear)+.18*free
        val hx=mix(x+7+reach+2*grab+crank,hatX-16*sin(angle),tie-clear)
        val hy=mix(137-3*reach+crank+4*slip-8*grab+4*free,hatY+16*cos(angle),tie-clear)
        val tx=mix(hx+16*sin(angle),115+373*throttle(.489,.569),free)
        val ty=mix(hy-16*cos(angle),122-10*phase(.494,.638)+2*sin(sec*2),free)
        val dx=if(tie==1.0) hatX else tx
        val dy=if(tie==1.0) hatY else ty
        val contact=134-16*cos(PI/6)
        val arriving=t<.434
        val lineLength=20-15*wind
        val pendulum=asin(.3)-.375*exp(-12*after(.434))*sin(43*after(.434))+
            .16*sin(sec*2.8)*phase(.456,.565)-.55*tie+.24*free
        val looseX=121+366*throttle(.494,.563)
        val u=if(arriving) glide(.07,.434,259.0,121.0,-433.0,-311.0) else
            mix(dx+lineLength*sin(pendulum),looseX,slip)
        val neck=if(arriving) contact-sqrt(364.0)+3*sin((t-.434)*22) else
            mix(dy-lineLength*cos(pendulum),94+2*sin(sec*2),slip)
        val trail=6+1.7*sin((t-.434)*32)
        val endX=if(arriving) u-trail else mix(dx,u-8-2*sin(sec*3),slip)
        val endY=if(arriving) neck+sqrt(400-trail*trail) else mix(dy,neck+18,slip)
        zecaCord(u,neck,endX,endY)
        zecaBalloon(u,neck,8.0,'r')
        val brace=if(b==0) arc(.477,.685) else if(b==2) arc(.51,.666) else 0.0
        person(Local.ZECA,x,99.0,hx,hy,mix(x-5+swing(x,99.0),hx-1,brace),
            mix(141.0-6*grab,hy+2,brace),lean,bend=1.2*abs(recoil)+slip*(1-grab))
        if(t>.171 && (b!=3 || t<.843)) zecaLooksUp(x,99.0,lean,1.2*abs(recoil)+slip*(1-grab))
        val shaft=mix(angle,.26*sin(sec*3.8)+.25,free)
        val gripX=tx-16*sin(shaft); val gripY=ty+16*cos(shaft)
        line(gripX+1,gripY,tx+1,ty,'k'); line(gripX,gripY,tx,ty,'y')
        sprite(tx,ty+2,".iii./iyyyi/iy..i/.iy../..i..")
        dot(gripX,gripY,'o')
        line(endX-1,endY,endX+1,endY,'r'); dot(endX,endY+1,'y')
        if(tie==1.0) line(endX-2,endY-1,endX+2,endY+1,'r')
        for(i in 1..(wind*4).roundToInt()) line(tx-1,ty+i,tx+3,ty+i+1,'w')
    }
    private const val BASKET="iiiiiiiii/ihhyhhyhi/.ijhjhji./.ihjhjhi./..iiiii.."
    private fun Stage.gondola() {
        val b=fork
        val catch=b==2
        val launch=phase(.355,.49)
        val x=when(b) {
            2 -> path(88.0,.288,.742,218.0)+60*walk(.505,.684)
            3 -> path(88.0,.288,.762)
            else -> path(88.0,.288,.598)
        }
        val light=hold(.26,.337,.355,.442)
        val reach=if(catch) hold(.562,.672,.694,.757) else 0.0
        val give=if(catch) 3.1*spring(.684,87.0) else 0.0
        val wave=arc(.389,.534)
        val hx=x+8-2*wave
        val hy=139-3*light-3*reach+give-6*wave
        val fire=hold(.265,.334,.456,.526)+when(b) {
            0 -> .94*hold(.514,.576,.724,.807)
            1 -> .52*arc(.579,.713)
            3 -> .82*arc(.59,.815)
            else -> 0.0
        }
        val dt=after(.49)
        val radius=sqrt(629.0)
        // Track the basket. At t=.49 the left ring is (129,132), the
        // anchor eye (119,155); the tooth touches the lake at y=158.
        var cx=if(t<.355) hx+3 else glide(.355,.49,99.0,133.0,0.0,253.0)
        var cy=if(t<.355) hy else glide(.355,.49,136.0,133.0,0.0,110.0)
        var cable=phase(.366,.49)
        var ax=cx-5-9*cable
        var ay=mix(cy,158.0,cable)
        var lean=launch*3
        if(t>=.49) when(b) {
            0 -> {
                cable=1-phase(.49,.61)
                cx+=253*dt+90*throttle(.543,.69)
                cy+=110*dt*exp(-32*dt)-16*phase(.533,.751)
                ax=cx-5-9*cable; ay=mix(cy,158.0,cable)
            }
            1 -> {
                cx+=253*dt+86*throttle(.543,.679)
                cy+=3.2*sin(34.375*dt)+2*phase(.49,.593)
                val drop=156-cy
                ax=cx-4-sqrt(radius*radius-drop*drop); ay=158.0
                val wake=10*phase(.49,.545)
                line(ax-wake,158+wake*.2,ax,158,'l'); line(ax-wake*.6,158-wake*.2,ax,158,'w')
            }
            2 -> {
                // No reverse thrust: Zeca has to run under the cooling envelope.
                cable=1-phase(.585,.683)
                cx=glide(.49,.684,133.0,159.0,253.0,0.0)
                cy=glide(.49,.684,133.0,136.0,110.0,270.0)
                if(t>=.684) { cx=hx+3; cy=hy }
                lean*=1-phase(.533,.684)
                ax=cx-5-9*cable
                val trailing=cx-4-ax
                ay=min(mix(cy,158.0,cable),cy+2+sqrt(radius*radius-trailing*trailing))
            }
            3 -> {
                // The line is taut, so the motion is about the tooth, with
                // the same tangent (253,110) as the end of the launch.
                val held=min(dt,.26)
                val a=atan2(10.0,23.0)*cos(19*held)+(11.0/19)*sin(19*held)
                val slip=after(.75)
                cx=123+radius*sin(a)+225*slip+555*throttle(.75,.816)
                cy=156-radius*cos(a)-115*slip+65*throttle(.814,.888)
                val angle=mix(a,.34,phase(.75,.857))+.15*spring(.857)
                ax=cx-4-radius*sin(angle); ay=cy+2+radius*cos(angle)
                lean=3*cos(19*held)+3*phase(.75,.856)
                ripple(119,158,life(.75,.825))
            }
        }
        val u=cx+lean; val v=cy-27
        val assist=max(light,reach)
        person(Local.ZECA,x,88.0,hx,hy,mix(x-5+swing(x,88.0),hx+1,assist),
            mix(141.0,hy-4*light+1,assist),1.3*assist,bend=max(0.0,give*.62))
        if(t>.245 && (catch || cx<242)) zecaLooksUp(x,88.0,1.3*assist,max(0.0,give*.62))
        ripple(119,158,life(.49,.56))
        if(b==1 || catch) {
            // Build the glint one broken row at a time, from the water up
            // the tooth on contact and back into the lake on retrieval.
            val wet=phase(.49,.525)*((ay-153)/5).coerceIn(0.0,1.0)
            for(i in 0..2) {
                val w=((3-i)*(3*wet-i).coerceIn(0.0,1.0)).roundToInt()
                if(w>0) line(ax-w-i,159+2*i,ax+w-i,159+2*i,if(i==1) 'l' else 'b')
            }
        }
        zecaCord(cx-4,cy-1,ax,ay-3)
        sprite(ax,ay,"..y../.ywy./..o../y.k.y/.oyo.")
        for(i in -1..1 step 2) line(cx+i*4,cy-5,u+i*9,v+8,'k')
        sprite(cx,cy,BASKET)
        line(cx-3,cy-4,cx-1,cy-6,'o'); dot(cx-3,cy-4,'y')
        if(fire>0) {
            val hot=v+21-(7+sin(21*sec))*fire
            for(d in -1..1) line(cx+d,v+21,u,hot,if(d==0) 'y' else 'r')
            dot(cx,v+20,'w')
        }
        envelope(u,v,10.0+2*phase(.29,.401)-(if(catch) 2*phase(.555,.726) else 0.0),'r',true)
    }
}
