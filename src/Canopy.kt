package com.tchellosimis.entretempo

import kotlin.math.*

/** On the bank y is the soles of the feet; in flight it is the bottom of the belly.
 * The feet key off distance, not the clock: a pause never turns into a treadmill. */
object Canopy : Book {
    private const val S = "Caxinguelê"
    private const val Q = "Quati"
    private const val M = "Mico-estrela"
    private const val G = "Gambá"
    private const val P = "Preá"
    private const val T = "Teiú"
    private const val B = "Morcego-frugívoro"
    private const val L = "Bicho-preguiça"
    private const val BANK = 149.0
    private val Stage.route get() = if (invited) variant else variant % 2
    private fun mix(a: Double, b: Double, u: Double) = a + (b - a) * u
    private fun Stage.hold(a: Double, b: Double, c: Double, d: Double) = phase(a,b) - phase(c,d)
    // Decelerate into the encounter; leave at a run instead of easing off at the bezel.
    private fun Stage.enter(stop: Double, end: Double = .37, start: Double = 0.0, from: Double = -23.0): Double {
        val q = linear(start,end)
        return mix(from,stop,q*(2-q))
    }
    private fun Stage.out(start: Double = .69, distance: Double = 174.0, end: Double = 1.0): Double {
        val q = linear(start,end)
        return distance*q*q
    }
    private fun Stage.skips(x: Double, height: Double = 3.0) =
        height*abs(sin(x*.175))*(1-phase(.24,.36)+phase(.7,.8))

    private const val PLUME = "...iiiii/..ihffhhi/.ihhooohhi/ihhoooojji/ihhoojjiij/ihhoojii.i/ijhooji/ijhooji/.ijhooji/.ijjhooji/..ijjhooji/...ijjjooji/....iijjjji/......iiii"
    private const val CURL = "..ii/..ihii/.ijhhi/.ijjhi/..ijhii/...ijjhi/....ijjhi/.....ijjhi/......iiii"
    private const val SQ = "...iiii/...ihhoi/..ihfowi/.ijhoowwi/ijjhoowwi/ijjjoowwi/ijohhjffi/ijhoojfi/.ijjjii/..iii"
    private const val SQH = ".ii..i/.ihiihi/.iooohi/iooofhhi/ijohwiii/ijohiifi/ijofwwwi/..ifffi/...iii"
    private const val CO = "....iiiiiiii/..iihhhhhhjjii/.ihhhhjjjjjhjji/ihhhjjjjjjjjfhhi/ihjjjjjjjjjhffji/ijjjjjjjjjhhfjji/ikjjjjjjjhffjki/.ikkjjjjjhhjki/..iiiiiiiiiii"
    private const val COH = ".iii/.ifhiiii/ijjhhfhhi/ijjffkkkii/ijkkiikwwwii/ihhkkkffhwwii/.ijhffffjjkii/..ikkjjiii/....iii"
    private const val MON = ".iiii/.icchi/iscjjji/ishkjhi/ikkkkhi/isskjhi/ijhjjji/ikjhjki/.ikkii/..ii"
    private const val MONH = "...iii.ii/.iiwwciccwi/iwwwwskswwi/.iwwskfkswi/iwwskkkkkii/.iwskiwiiki/iwwskfiiiki/.icskffffi/..iiskhhi/....iiii"
    private const val OP = ".....iiiiiii/...iiccccccsii/..icccswccsccsi/.iccccscccsccssi/icccssccssssssci/isscssssssscccci/issssssssscccsi/.iisssssccccsi/...iissssiii/.....iiii"
    private const val OPH = "..ii...ii/.irvi.iivi/.iilsicssi/.iswwwwwwi/iscsswwsssi/iswsiiiswwii/icwwiiswwwwri/.icwwwwwwfri/..iiccccii/....iiii"
    private const val CAVY = "...iiiiiiii/..ihffhhhhhi/.ihhhhjjhhfhi/ihhhjjjjjhffi/ihhjhhjjjhffi/ijjhhjjjhhffi/ijjjjjjhfffi/.ikjjjffffi/..iiiiiiii"
    private const val CAVYH = ".iii/.ifji/ijjhhhhii/ijhhffhhhi/ihhfwiiwhi/ihhffiiffi/ijjffwwwwi/.ihfffwhi/..iiiiii"
    private const val LIZ = ".....iiiiiiiiiiii/...iittssfgstsstsii/.iissfsttsfssftsfti/itsffssffssffssftti/isssssgsssgsssgfffi/.iscclccclccclccci/..iiiiiiiiiiiiiii"
    private const val LIZH = "..iiiiiii/.itgggfttii/itgfiiiygtti/isgfiitsgggti/iscttfffssssi/.icllwwwwfii/..iiiiiiii"
    private const val BABY = ".ii....ii/.iri..iri/.isiiicci/.icsswwsi/issswiiwwri/issccwwwii/.iciiici/..i...i"
    private const val SLOTH = "....iiiiii/..iihhffhhii/.ihhhhjhhhjji/ihhhjhhjjjhhi/ijjjjhhhjhhji/ijhjhjjjjjjki/.ijjjjjjjjki/..ikkjjjkki/....iiiiii"
    private const val MASK = "...iiiiiii/..ihhfffhhi/.ihfffffffhi/ihfkjfffjjfhi/ihkkikfkiikhi/ijkkiifkiikji/ijfwwkkkwwfji/.ihwfffffwhi/..ijfiifiij/..ijjfffjji/....iiiii"
    private const val BAT = "ii.....ii/iri...iri/irsi.iisi/issjjjssi/.ijhfhji/ikwiwiwki/ikiiwiiki/.ijfrfji/..ijhji/.iskhksi/.issksi/..iiii"
    private const val HIGH = "ii/iisi/.ivsi/.ippsi/.iippvi/..isppsi/..iippssi/...isppssi/....issppi/....i.issi/......iisi/........ii"
    private const val OPEN = ".....ii/...iissii/.iispppsii/isvpppssssi/iippssiippsii/.ipsii..ispki/.isi.....iski/..i........ii"
    private const val LOW = "........ii/......iissi/....iisppsi/...isspppsi/..issppsii/.isspssi/.ispssi/ispsii/issi/isi/ii"
    private const val NUT = "...i/.iihi/ifhhji/ihhoji/.ijji/..ii"
    private const val LEAF = "..........ii/.......iiggmi/....iiigggmi/..iggggmmmi/iigmmmggmi/..iiiiiii"
    private const val DRY = ".......i...i/...i..iyiii/..iyiiiyoi/..ioyyyooi/iiiooojji/..ijjjoi/...iiii"
    private const val BLOOM = "...ii..ii/..irriifri/.irrrrfrri/.ifrrryrri/..iryyyrri/.irfryrrari/.irrrirrai/..iai.iii/...i"
    private const val BERRY = "...mm/..mgi/.iiiii/ipvwppi/ipvppni/.ipnni/..iii"
    private const val ORANGE = "....imm/..iiigi/.iyyyoi/iywyyyoi/iyyyoooi/ioooojji/.ijjjji/..iiii"
    private const val STAR = "....i/...iyi/...iyi/iiiyyyiii/ioywwyyoi/.ioyyyoi/..iyyyi/..ioioi/.ii...ii"
    private const val BALL = "...iiiii/..iwwrrri/.iwwwrrrri/iwwwwwrrrri/iwwwwwwrrri/ibbbwwwccci/ibbbbbwccci/.ibbbbbcci/..ibbbsii/...iiiii"
    private const val PEEL = "....ii/....iyi/...iyyi/...iiyi/..iyiyii/.iyoiiyyi/iyoi..ioyi/iii....iii"
    private const val CUP = "iiiiiiiiii/irwwwwwrri/.irrrrrri/.iwwwwwwi/.icwwwwci/..irrrri/..iiiiii"
    private const val POD = "....ii/..iimhi/.ijffjji/ijhhjjjji/ihhjjkhji/ijjjkhjki/ijhkhjkki/.ijkjkki/..ikkki/...iii"
    private const val CLOUD = "........iiiiii/......iiwwwwwwii/.....iwwwwwwwwwi/..iiiwwwwwwwwwwiiiii/.iwwwwwwwwwwwwwwwwwii/iwwwwwwwwwwwwwwwwwwwli/ilwwwwwllwwwwwwwwwllli/.illllllcllllllllllci/..iccccsiicccccccsii/...iiii...iiiiiiii"

    private fun Stage.limb(x: Double, y: Double, xx: Double, yy: Double, fur: Char, toe: Char = fur) {
        line(x-1,y,xx-1,yy,'i'); line(x+1,y,xx+1,yy,'i')
        line(x,y,xx,yy,fur); dot(xx,yy,toe); line(xx-1,yy+1,xx+1,yy+1,'i')
    }

    // Linked stripes follow the tip with a delay. Quati keeps the tail upright,
    // mico carries his in a low S and the teiú drags a taper over the path.
    private fun Stage.tail(who: String, x: Double, y: Double, d: Int, beat: Double, lift: Double = 0.0) {
        val length = when (who) { Q -> 16; M -> 19; T -> 21; else -> 17 }
        var ax = x; var ay = y
        for (n in 0..length) {
            val u = n.toDouble()/length
            val sway = sin(sec*3 - 4*u + beat)*u
            val tx = x-d*when (who) {
                Q -> 6*u + 3*sin(PI*u) + 2*sway
                G -> n - max(0,n-13)*1.8
                else -> n.toDouble()
            }
            val ty = y + when (who) {
                Q -> -n + 1.3*sway
                M -> 4*sin(u*PI*1.6)-5*u+2*sway
                G -> 4*sin(u*PI)-5*u + 1.6*sway
                else -> 3.5*u+2*sin(u*PI)+sway-lift*u
            }
            val c = when (who) {
                Q -> if (n/3%2 == 1) 'k' else 'h'
                M -> if (n/3%2 == 1) 's' else 'w'
                G -> if (n < 5) 's' else 'h'
                else -> if (n/3%2 == 1) 's' else 'f'
            }
            val r = if (who==G || (who==T && n>10)) 1 else 2
            if (who==Q) {
                line(ax-r,ay,tx-r,ty,'i'); line(ax+r,ay,tx+r,ty,'i')
                line(tx-1,ty,tx+1,ty,c)
            } else {
                line(ax,ay-r,tx,ty-r,'i'); line(ax,ay+r,tx,ty+r,'i')
                line(tx,ty-r+1,tx,ty+r-1,c)
            }
            line(ax,ay,tx,ty,c); ax=tx; ay=ty
        }
        dot(ax-d,ay,'i')
    }

    private fun Stage.beast(who: String, x: Double, up: Double = 0.0, d: Int = 1,
                            chin: Double = 0.0, paw: Double = 0.0, eyes: Boolean = false,
                            lead: Boolean = true, ground: Double = BANK, tailLift: Double = 0.0) {
        val y = ground-up
        val tall = who==M || who==S
        val long = who==Q || who==G || who==T
        val hip = if (long) 5 else 3
        val beat = x*d*(if (who==T) .295 else .35)
        val step = sin(beat)
        val bob = if (up>2) 0.0 else abs(step)*1.12
        val back = y-2.75-bob + min(.75, max(0.0,-chin*.32))
        val neck = when(who) { S,M -> 7; Q,G -> 4; T -> 3; else -> 4 }
        val dx = when(who) { S -> 3; M -> 2; Q -> 9; T -> 11; G -> 8; else -> 5 }
        val face = back-neck-chin
        val hx = x+d*dx
        if (lead) focus(x+d*2,y-if (tall) 9 else 6)
        if (up < 34) shadow(x,ground+1,((if (long) 19 else 14)*(1-up/34)).roundToInt())
        if (who==S) {
            sprite(x-8*d,back-1+sin(sec*3)*1.2-2*step,PLUME,d)
            sprite(x-4*d,back,CURL,d)
        } else if (who!=P) tail(who,x-hip*d,back-4,d,step*.4,tailLift)
        val fur = when(who) { G -> 's'; T -> 't'; S -> 'o'; else -> 'j' }
        val tuck = min(2.0,up*.45)
        for (side in -1..1 step 2) {
            val xx=x+side*hip*d
            val reach=if (side==1) paw else 0.0
            val foot=xx+d*(side*step*2+reach*.65-tuck) + (if (tall && side<0) d else 0)
            val sole=y-1-max(0.0,side*cos(beat))*1.5-tuck-reach
            limb(xx,back-3,foot,sole,fur,if (who==G) 'r' else 'k')
            dot(foot+d,sole,if (who==T) 'f' else 'i')
            dot(foot+2*d,sole+1,'i')
        }
        sprite(x,back,when (who) { S -> SQ; Q -> CO; M -> MON; G -> OP; T -> LIZ; else -> CAVY },d)
        if (tall || paw>0) limb(x+d,back-5,x+d*(3+paw*.7),back-2-paw*.6,fur,'h')
        if (chin>0 || long) {
            val base=x+d*(dx-3)
            line(base-2,back-5,base-2,face-1,'i'); line(base+2,back-5,base+2,face-1,'i')
            for (i in -1..1) line(base+i,back-5,base+i,face-1,if (i==d) 'f' else fur)
        }
        sprite(hx,face,when (who) { S -> SQH; Q -> COH; M -> MONH; G -> OPH; T -> LIZH; else -> CAVYH },d)
        if (eyes || (sec+dx*.07)%3.23 < .115) {
            val ex=hx+when(who) { S,P -> 2; M -> 1; Q -> -2; else -> -1 }*d
            rect(ex-1,face-4,3,2,if (who==G || who==P) 'w' else 'h')
            line(ex-1,face-3,ex+1,face-3,'i')
        }
    }

    private fun Stage.bat(x: Double, y: Double, lead: Boolean = true, fold: Double = 0.0, asleep: Boolean = false) {
        if (lead) focus(x,y-6)
        val flap=sin(sec*17)*(1-fold)-fold
        for (d in -1..1 step 2) {
            val wing=when { flap>.45 -> HIGH; flap<-.45 -> LOW; else -> OPEN }
            val offset=when(wing) { HIGH -> 7; LOW -> 7; else -> 9 }
            sprite(x+(offset-3*fold)*d,y-4-6*flap,wing,-d)
        }
        sprite(x,y,BAT)
        if (asleep || sec%3.7<.115) for (d in -1..1 step 2) {
            line(x+d,y-6,x+d*2,y-6,'j'); line(x+d,y-5,x+d*2,y-5,'i')
        }
    }

    private fun Stage.cub(x: Double, y: Double, d: Int = 1) {
        if (y>145) shadow(x,150,9)
        line(x-3*d,y-3,x-7*d,y-1,'r'); dot(x-8*d,y-2,'r')
        sprite(x,y,BABY,d)
    }
    private fun Stage.gulp(x: Double,y: Double, rows: String, q: Double, d: Int=1) {
        sprite(x,y+q*8,rows,d,y.roundToInt())
    }
    private fun Stage.fallIn(x: Double, rows: String, at: Double) {
        val q=(t-at)/.18
        sprite(x,156+q*26,rows,1,156)
        splash(x,156,q)
    }

    override val tales: List<Tale> = listOf(
        Tale("O pinhão fujão", S, "Um pinhão escapa das patas do caxinguelê e ele dá um bote para recuperar o lanche.",
            listOf("Rói o pinhão entre as patas.", "Dá uma cabeçada e sai equilibrando o pinhão na testa.",
                   "O bote manda o pinhão para a água.", "Guarda o pinhão na curva da cauda."),
            "winter", false, 11.0),
        Tale("Folha de carona", S, "Uma folha seca vem no embalo do vento e acerta o caxinguelê.",
            listOf("Surfa na folha até a outra ponta.", "Usa a folha de chapéu.",
                   "Um salto vira um voo de asa-delta.", "A folha se enrosca no rabo e ele corre para soltá-la."),
            "autumn", false, 12.0),
        Tale("Um ipê no bolso", S, "O pinhão enterrado pelo caxinguelê brota tão depressa que lhe faz cócegas.",
            listOf("Sobe com o broto e salta da flor.", "Arranca a muda e leva o pé inteiro.",
                   "A flor se solta e o vento a leva sobre o lago.", "O caule se curva e lança o caxinguelê pelos ares."),
            "any", true, 15.0),
        Tale("Futebol de focinho", Q, "O quati põe o focinho no caminho de uma bola que vem quicando.",
            listOf("Devolve a bola com uma cabeçada.", "Dá duas embaixadinhas e vai atrás da bola.",
                   "Deixa a bola passar por baixo de um salto.", "A bola desvia no focinho e mergulha no lago."),
            "any", false, 11.0),
        Tale("Licença, seu preá", Q, "Um preá e um quati chegam de lados opostos e param focinho com focinho.",
            listOf("O preá pula por cima para passar.", "O quati espirra e o preá volta correndo.",
                   "O preá se instala nas costas do quati.", "O quati se abaixa e depois salta sobre o preá."),
            "any", false, 13.0),
        Tale("O fundo do copo", Q, "O quati enfia o focinho num copinho que veio rolando pelo caminho.",
            listOf("Sacode o copo e ele sai rolando de volta.", "A peça cai na cabeça e vira cartola.",
                   "Abaixa o focinho e empurra o copo feito carrinho.", "Lança o copo para trás e o leva na ponta da cauda."),
            "day", false, 12.0),
        Tale("Freio de banana", M, "O mico avista tarde demais uma casca de banana deslizando na sua direção.",
            listOf("Salta por cima e a casca segue sozinha.", "Escorrega de costas e levanta num pulo.",
                   "Transforma a casca em patins.", "Pega a casca pela ponta e sai carregando."),
            "any", false, 10.0),
        Tale("Meia-laranja", M, "O mico oferece a laranja que trouxe a um morcego que vem baixando o voo.",
            listOf("O morcego aceita a fruta e ganha altura.", "O morcego devolve a laranja e o mico sai com ela.",
                   "Cada um leva metade.", "O morcego solta a fruta e o mico apara no salto."),
            "dusk", false, 14.0),
        Tale("O aro do sol", M, "Um arco de luz rola até o mico e ele enfia a cabeça no vão.",
            listOf("Corre dentro do aro como numa roda.", "Salta o aro e deixa a roda passar.",
                   "O aro encolhe até virar uma coroa.", "Agarra a borda e sai voando feito trapezista."),
            "any", true, 13.0),
        Tale("Atrasado de novo", G, "A mãe gambá ouve os passinhos, para e espera o último filhote.",
            listOf("O pequeno sobe nas costas da mãe.", "O filhote imita os pulos dela com atraso.",
                   "O pequeno se agarra à cauda para pegar impulso.", "A mãe volta para dar uma fungada e o pequeno dispara na frente."),
            "any", false, 15.0),
        Tale("Fingindo de morto", G, "Um ouriço de castanha quica alto e o gambá cai de barriga para cima.",
            listOf("O ouriço quica na barriga e o gambá espia antes de levantar.", "O susto passa e ele sai chutando o ouriço.",
                   "Ele rola para fora do caminho e deixa o ouriço passar.", "Dá um pulo ao ouvir o ouriço cair no lago."),
            "night", false, 14.0),
        Tale("Luz de cabeceira", G, "Uma estrela baixa demais vem parar junto do filhote do gambá.",
            listOf("O pequeno dorme nas costas da mãe, com a estrela de cobertor.", "A mãe lança a estrela de volta para o alto.",
                   "O filhote ganha uma estrela na ponta da cauda.", "O pequeno decola agarrado à estrela e a mãe vai atrás."),
            "any", true, 16.0),
        Tale("Cabo de guerra", P, "Dois preás puxam a mesma folha de couve até ficarem na ponta dos pés.",
            listOf("A folha rasga e cada um leva seu pedaço.", "Os dois comem até os focinhos se encostarem.",
                   "Quem puxou mais forte cai para trás com a folha inteira.", "Erguem a folha juntos e seguem em fila."),
            "any", false, 14.0),
        Tale("O carretel", P, "O fio de um carretel de pipa vem se desenrolando na frente do preá.",
            listOf("Pula o fio e depois o carretel.", "Dá um puxão e o carretel corre atrás dele.",
                   "Sobe no carretel e pedala até o outro lado.", "Fica com um laço vermelho entre as orelhas."),
            "dry", false, 12.0),
        Tale("O paraquedas de capim", P, "O preá morde uma semente de dente-de-leão bem quando o vento enche a penugem.",
            listOf("Larga a semente no alto e aterrissa de olhos fechados.", "Pega impulso para três saltos antes de soltar a haste.",
                   "Uma lufada inverte o rumo da semente e os dois seguem em sentidos opostos.", "Ele não solta a haste e vai de carona pelo céu."),
            "any", true, 13.0),
        Tale("Língua de mola", T, "Uma jabuticaba rola até o teiú, que experimenta o ar com a língua bifurcada.",
            listOf("Recolhe a língua com a jabuticaba na ponta.", "Cuspe certeiro: a fruta salta para dentro do lago.",
                   "A fruta escapa e ele vai atrás dela.", "A fruta quica na testa e rola pelo dorso até a cauda."),
            "summer", false, 12.0),
        Tale("Pula-cauda", T, "Um mico confunde a cauda comprida do teiú com uma corda de pular.",
            listOf("O mico acerta três pulos seguidos.", "O teiú sai do lugar e dá uma rasteira sem querer.",
                   "A cauda dá impulso para o mico montar no teiú.", "O mico passa por baixo da cauda erguida e salta o dorso."),
            "any", false, 14.0),
        Tale("O sopro do dragão", T, "Um teiú espirra numa semente e sopra um jardim de outro mundo.",
            listOf("Quatro flores se abrem no caminho e se escondem de novo.", "Nasce uma flor enorme que ele leva entre os dentes.",
                   "O sopro solta uma flor alada.", "Uma coroa florida cresce nas escamas do teiú."),
            "any", true, 15.0),
        Tale("Pó de ipê", B, "O morcego tenta cheirar uma flor que o vento arrancou da árvore.",
            listOf("Espirra e a flor perde as pétalas.", "Leva a flor presa entre as orelhas.",
                   "Deixa a flor boiar no lago.", "Faz malabarismo com a flor nas pontas das asas."),
            "dusk", false, 11.0),
        Tale("O outro morcego", B, "O morcego vê o próprio reflexo e desce até quase tocar a água.",
            listOf("Bebe num voo rasante e sobe com gotas no queixo.", "Recolhe as asas e recua diante do reflexo.",
                   "Risca a água em três mergulhos rasos.", "Faz uma volta completa no ar antes de tentar de novo."),
            "night", false, 12.0),
        Tale("Lua de berço", B, "Uma lua pequenina atravessa o voo do morcego e o acolhe na curva.",
            listOf("Adormece e se deixa levar no berço.", "Puxa a lua pela ponta como um balão.",
                   "Devolve a lua ao céu numa cambalhota.", "A lua vira duas foices que acompanham as asas."),
            "any", true, 13.0),
        Tale("A última folha", L, "Pendurado num cipó, o bicho-preguiça estica o braço atrás de uma folha solta.",
            listOf("Agarra a folha e mastiga sem pressa.", "A folha pousa bem em cima dos olhos.",
                   "Faz da folha um leque.", "Erra o bote e a folha volta para fazer cócegas no nariz."),
            "any", false, 18.0),
        Tale("Ponte de um braço só", L, "Um filhote de gambá se põe na ponta dos pés para alcançar a mão da preguiça.",
            listOf("A preguiça ergue o pequeno e lhe dá um balanço.", "Os dois se cumprimentam e o filhote sai aos pulos.",
                   "O pequeno sobe até o ombro e pega carona.", "A preguiça dá impulso para o filhote saltar longe."),
            "day", false, 17.0),
        Tale("Rede de neblina", L, "A preguiça puxa para junto do cipó uma nuvem do tamanho de um travesseiro.",
            listOf("Dorme de barriga para cima na nuvem.", "Ergue a nuvem e ganha um chuveirinho de chuva.",
                   "Puxa a nuvem como um cobertor e fecha os olhos.", "Usa a nuvem de trampolim e volta ao cipó."),
            "any", true, 19.0),
    )

    override fun play(f: Stage, index: Int) {
        with(f) {
            when(index) {
                0 -> pinhao()
                1 -> outono()
                2 -> ipe()
                3 -> bola()
                4 -> cheiro()
                5 -> copo()
                6 -> casca()
                7 -> laranja()
                8 -> aro()
                9 -> filhote()
                10 -> susto()
                11 -> estrela()
                12 -> couve()
                13 -> roda()
                14 -> paraquedas()
                15 -> jabuticaba()
                16 -> corda()
                17 -> sopro()
                18 -> flor()
                19 -> espelho()
                20 -> lua()
                21 -> folha()
                22 -> ponte()
                23 -> rede()
            }
        }
    }

    private fun Stage.pinhao() {
        val k=route
        val roll=enter(113.0,.39,.0,-9.0)
        val x=enter(104.0,.44)+out(.69)
        val up=8*arc(.33,.435)+if(k==1) 6*arc(.49,.575) else 0.0
        val chin= -3*arc(.38,.49)+if(k==1) 2*arc(.5,.64) else 0.0
        beast(S,x,up,chin=chin,paw=5*hold(.4,.5,.64,.7),eyes=k==0 && t in .55..0.63)
        if (t<.45) sprite(roll,149-6*arc(.1,.24)-3*arc(.24,.34)-3*phase(.4,.45),NUT)
        else when(k) {
            0 -> gulp(113-3*phase(.45,.52),146-8*phase(.45,.54)+sin(sec*25)*arc(.54,.65),NUT,phase(.54,.65))
            1 -> sprite(x+9-5*phase(.45,.61),146-15*phase(.45,.61)-20*arc(.45,.61),NUT)
            2 -> {
                val nx=113+44*linear(.45,.62)
                if (t<.62) sprite(nx,146+10*linear(.45,.62)-17*arc(.45,.62),NUT)
                else fallIn(nx,NUT, .62)
            }
            else -> sprite(x+9-18*phase(.45,.65),146-10*phase(.45,.65)-23*arc(.45,.65),NUT)
        }
    }

    private fun Stage.outono() {
        val k=route
        val x=enter(95.0,.37)+out(.61,184.0)
        val sail=if (k==2) 29*phase(.51,.73) + 5*arc(.72,.94) else 0.0
        val jump=when(k) { 0 -> 13*arc(.46,.60)+4*phase(.54,.60); 3 -> 6*arc(.62,.71)+9*arc(.73,.83); else -> sail }
        val fx=enter(106.0,.43,0.0,256.0)+8*sin(sec*4)*arc(.12,.44)
        val fy=move(105.0,135.0,.07,.45)+6*sin(sec*3)*arc(.05,.45)
        beast(S,x,jump,chin=2*arc(.27,.44),paw=if (k==2) 9*phase(.45,.55) else 0.0)
        val q=phase(.45,.58)
        val tx=when(k) { 0 -> x; 3 -> x-10; else -> x+4 }
        val ty=when(k) { 0 -> BANK; 3 -> 138-jump; 2 -> 131-sail; else -> 132.0 }
        if (k==2 && t>.485) limb(x+3,139-sail,x+7,139-sail-9*phase(.485,.58),'o','h')
        sprite(mix(fx,tx,q),mix(fy,ty,q)-if(k==3) 13*arc(.45,.58) else 0.0,DRY)
    }

    private fun Stage.ipe() {
        val k=route
        val seed=enter(100.0,.29)
        val height=32*phase(.35,.56)
        val bend=if (k==3) hold(.52,.63,.65,.70) else 0.0
        val carry=if (k==1) out(.63,181.0) else 0.0
        val root=seed+9+carry
        val base=BANK-6*phase(.56,.67)*(if(k==1) 1 else 0)
        val tip=root-14*bend
        val top=base-height+16*bend
        val pounce=when(k) { 0 -> 16*arc(.59,.75); 3 -> 29*arc(.655,.84); else -> 0.0 }
        val lift=if(k==0 || k==3) (BANK-top+4)*hold(.45,.54,.65,if(k==0) .75 else .84) else 0.0
        val x=when(k) {
            0 -> seed+9*phase(.45,.54)+41*phase(.59,.76)+out(.71,142.0)
            3 -> seed+9*phase(.45,.54)-14*bend+81*phase(.655,.85)+out(.81,102.0)
            1 -> seed+carry
            else -> seed-9*arc(.45,.64)+out(.69)
        }
        val wind=if(k==2) phase(.57,.75) else 0.0
        val retract=if(k==1) 0.0 else phase(.71,.84)
        val bud=mix(top,base,retract)
        if(t>.35 && retract<1) {
            val knee=tip-6*bend
            val mid=(bud+base)*.5
            for(i in -1..1) {
                val c=if(i==0) 'g' else 'm'
                line(root+i,base,knee+i,mid,c); line(knee+i,mid,tip+i,bud,c)
            }
            val leafY=mid+6
            sprite(knee+4,leafY,LEAF,1,base.toInt())
            sprite(knee-5,leafY+4,LEAF,-1,base.toInt())
            if (k!=2) sprite(tip,bud+9-7*min(1.0,(base-bud)/10),BLOOM,1,base.toInt())
        }
        if (k==2) sprite(tip+wind*48+out(.73,120.0),top+2-14*arc(.57,.75)-wind*9,BLOOM,1,base.toInt())
        beast(S,x,lift+pounce+7*arc(.45,.54)*(if(k==0 || k==3) 1 else 0),chin=-3*arc(.26,.37)+3*arc(.39,.54),paw=5*arc(.27,.4)+if(k==1) 5*phase(.54,.63) else 0.0)
        sprite(seed+9,140+17*phase(.26,.38),NUT,1,149)
    }

    private fun Stage.bola() {
        val k=route
        val leap=if(k==2) 20*arc(.455,.62) else 0.0
        val knock=if(k==0) 4*arc(.46,.55) else 0.0
        val x=enter(96.0,.4)+out(.65,178.0)+if(k==1) 19*phase(.48,.67) else 0.0
        beast(Q,x,leap+knock,chin=knock*.5-2*arc(.36,.46),paw=if(k==1) 3*arc(.55,.64) else 0.0)
        var bx=move(264.0,116.0,.0,.45)
        var by=BANK-21*arc(.075,.24)-13*arc(.24,.37)-6*arc(.37,.45)
        when(k) {
            0 -> { bx+=out(.45,177.0,.8)+29*phase(.45,.61); by-=31*arc(.45,.67)+12*arc(.67,.79) }
            1 -> { bx+=20*phase(.45,.68)+out(.67,179.0); by-=14*arc(.45,.565)+22*arc(.565,.70)+6*arc(.70,.79) }
            2 -> bx-=out(.45,134.0,.76)
            else -> { bx+=37*linear(.45,.63); by+=7*linear(.45,.63)-14*arc(.45,.63) }
        }
        if(k==3 && t>=.63) fallIn(bx,BALL,.63) else {
            shadow(bx,150,9); sprite(bx,by,BALL,if(sin(bx*.25)>0) 1 else -1)
        }
    }

    private fun Stage.cheiro() {
        val k=route
        val x=enter(102.0,.405)+out(if(k==3) .52 else .655,178.0)
        val meet=enter(126.0,.395,.0,260.0)
        val px=when(k) {
            0 -> meet-46*phase(.46,.64)-out(.63,110.0)
            1 -> meet+14*phase(.49,.55)+out(.56,135.0)
            2 -> mix(meet,x-2,phase(.49,.64))
            else -> meet-out(.65,150.0)
        }
        val sneeze=if(k==1) 3*arc(.45,.49)-4*arc(.49,.545) else 0.0
        beast(Q,x,if(k==3) 23*arc(.56,.755) else 0.0,chin=sneeze-2*arc(.31,.4)-2*arc(.46,.55),eyes=abs(sneeze)>2)
        if(k==1 && t in .50..0.56) for(i in -1..1) {
            val q=linear(.50,.56); line(x+15+5*q,143+3*i*q,x+16+9*q,143+5*i*q,'w')
        }
        val hop=when(k) { 0 -> 27*arc(.46,.64); 1 -> 10*arc(.49,.58); 2 -> 12*phase(.49,.64)+14*arc(.49,.64); else -> 0.0 }
        beast(P,px,hop+skips(px,1.5)*(1-phase(.26,.40)),if((k==1 && t>.54) || (k==2 && t>.57)) 1 else -1,
              chin=arc(.3,.4),lead=false,ground=if(k==2) BANK-1*phase(.5,.64) else BANK)
    }

    private fun Stage.copo() {
        val k=route
        val x=enter(101.0,.4)+out(.68)
        val nod=3*arc(.335,.43)-3*arc(.46,.55)+if(k==2) 3*phase(.56,.65) else 0.0
        beast(Q,x,chin=-nod,eyes=t in .405..0.47)
        val q=phase(.49,.68)
        val tx=when(k) { 0 -> x+17+out(.5,142.0,.8); 1 -> x+7; 2 -> x+17; else -> x-11 }
        val ty=when(k) { 1 -> 135.0; 3 -> 126.0; else -> BANK }
        val fly=when(k) { 0 -> 19*arc(.49,.68)+7*arc(.68,.77); 1 -> 15*arc(.49,.68); 2 -> 0.0; else -> 24*arc(.49,.68) }
        sprite(mix(enter(115.0,.37,.0,258.0),tx,q),mix(149-5*phase(.38,.47)+nod,ty,q)-fly,CUP)
    }

    private fun Stage.casca() {
        val k=route
        val slip=if(k==1) hold(.45,.57,.61,.68) else 0.0
        val x=enter(98.0,.45)+when(k) {
            0 -> 39*phase(.46,.65)+out(.6,149.0)
            1 -> 14*phase(.45,.63)+out(.67)
            2 -> 10*phase(.46,.54)+out(.54)
            else -> out(.67)
        }
        val jump=when(k) { 0 -> 21*arc(.455,.64); 1 -> 14*arc(.59,.71); 2 -> 7*arc(.46,.54)+4*phase(.46,.54); else -> 0.0 }
        val chin=if(k==3) -5*arc(.45,.58) else -2*arc(.33,.45)
        beast(M,x,jump,chin=chin-6*slip,paw=if(k==3) 5*phase(.45,.57) else 5*slip)
        val peel=enter(108.0,.45,.0,253.0)
        val px=when(k) {
            0 -> peel-out(.45,129.0,.77)
            1 -> peel+out(.45,165.0,.78)
            2 -> mix(peel,x,phase(.45,.54))
            else -> mix(peel,x+7,phase(.45,.63))
        }
        sprite(px,149-if(k==3) 8*phase(.52,.62) else 0.0, PEEL)
    }

    private fun Stage.laranja() {
        val k=route
        val x=enter(96.0,.36)+out(.7)+if(k==3) 30*phase(.54,.69) else 0.0
        val jump=if(k==3) 18*arc(.57,.70) else 0.0
        val mx=x+7
        val my=140-6*phase(.31,.42)-jump+6*phase(.64,.72)
        val bx=enter(126.0,.45,.0,265.0)+out(.6,156.0)
        val by=104+23*hold(.16,.46,.5,.76)+2*sin(sec*4)
        val catch=phase(.38,.49)
        val back=when(k) { 1 -> phase(.5,.65); 3 -> phase(.52,.645); else -> 0.0 }
        val altitude=13*arc(.38,.49)+if(k==1) 24*arc(.5,.65) else 0.0
        val fx=mix(mx,bx,catch*(1-back))
        val fy=mix(my,by+6,catch*(1-back))-altitude
        beast(M,x,jump,chin=3*arc(.33,.61),paw=5+4*hold(.31,.42,.64,.72))
        bat(bx,by,false)
        if(k==2 && t>.485) {
            val q=phase(.485,.625)
            sprite(fx+2,fy,"iyoi/iyyoi/iffoi/ifyoi/iyoi/.ii")
            sprite(mix(fx-2,mx,q),mix(fy,my,q)-9*arc(.485,.625),".iyi/iyyi/iofi/iyfi/.iyi/..ii")
        } else sprite(fx,fy,ORANGE)
    }

    private fun Stage.ring(x: Double, y: Double, radius: Double, spin: Double) {
        val r=radius.roundToInt()
        for (i in -r..r) {
            val h=sqrt((r*r-i*i).toDouble()).roundToInt()
            for(d in -1..1 step 2) {
                val c=if(d==1) 'o' else 'y'
                line(x+i,y+d*h,x+i,y+d*(h+1),c)
                line(x+d*h,y+i,x+d*(h+1),y+i,c)
            }
        }
        val sx=x+radius*cos(spin); val sy=y+radius*sin(spin)
        rect(sx-1,sy-1,3,3,'w'); dot(sx,sy,'y')
    }

    private fun Stage.aro() {
        val k=route
        val x=enter(94.0,.43)+when(k) { 0 -> 15*phase(.45,.54)+out(.54); 1 -> 43*phase(.45,.64)+out(.6); else -> out(.67) }
        val fly=if(k==3) 24*phase(.52,.74)+5*arc(.74,.92) else 0.0
        val shrink=if(k==2) phase(.45,.65) else 0.0
        val wheel=enter(110.0,.43,.0,265.0)
        val rx=when(k) { 0 -> wheel+out(.54); 1 -> wheel-out(.45,140.0,.77); 2 -> mix(wheel,x+2,shrink); else -> mix(wheel,x+5,phase(.45,.55)) }
        val ry=135-5*shrink-18*arc(.45,.65)*(if(k==2) 1 else 0)-fly-16*phase(.45,.55)*(if(k==3) 1 else 0)
        val lift=when(k) { 0 -> 4*phase(.45,.54)+2*abs(sin(x*.23))*phase(.56,.7); 1 -> 19*arc(.45,.64); else -> fly }
        ring(rx,ry,13-9*shrink,rx*.08)
        beast(M,x,lift,chin=arc(.29,.44),paw=3*arc(.36,.52)+if(k==3) 11*phase(.45,.55) else 0.0)
    }

    private const val FRONT = ".ii.....ii/irvi...ivri/iiiscccsiii/.icwwwwwci/isiskwksisi/iciiwwwiici/.iwwrrrwwi/..icwwwci/...iiiii"
    private fun Stage.filhote() {
        val k=route
        val nuzzle=if(k==3) hold(.45,.565,.605,.71) else 0.0
        val x=enter(107.0,.32)+out(.66,177.0)-14*nuzzle
        val hop=if(k==1) 10*arc(.46,.55)+7*arc(.595,.69) else 0.0
        val back=if(k==2) hold(.46,.55,.66,.74) else 0.0
        val approach=enter(78.0,.45,.14)
        val child=when(k) {
            0 -> mix(approach,x-2,phase(.45,.61))
            1 -> approach+10*phase(.5,.62)+out(.68,187.0)
            2 -> mix(approach,x-20,back)+43*phase(.66,.79)+out(.72,166.0)
            else -> approach+45*phase(.59,.76)+out(.68,180.0)
        }
        val jump=when(k) {
            0 -> 11*phase(.45,.61)+13*arc(.45,.61)
            1 -> 10*arc(.53,.62)+7*arc(.665,.76)
            2 -> 6*back+17*arc(.66,.79)
            else -> 18*arc(.59,.76)
        }
        val turn=if(k==3) hold(.30,.385,.6,.68) else hold(.30,.385,.45,.535)
        if (turn>.17 && turn<.83) {
            focus(x,143-hop); shadow(x,150,15)
            val side=1-2*turn
            line(x,145-hop,x-18*side,142-hop,'h')
            sprite(x,147-hop,OP); sprite(x+8*side,143-hop,FRONT)
            for (d in -1..1 step 2) limb(x+3*d,146-hop,x+4*d,148-hop,'s','h')
        } else beast(G,x,hop,if(turn>.5) -1 else 1,chin=-2*arc(.36,.45)-2*nuzzle,eyes=nuzzle>.72)
        cub(child,149-jump-2*abs(sin(child*.27))*(1-phase(.34,.45)))
    }

    private const val SUPINE = "...ii.....ii/...iri...iri/..isiiiiisi/..icwwwwwci...ii/..iccwwwcci..ivi/.iscwwwwccsiiscwii/.isscccccscssiiwwri/..issssssssccwwri/...iiiiiiiiiiiii"
    private fun Stage.susto() {
        val k=route
        val end=when(k) { 0 -> .70; 1 -> .52; 2 -> .59; else -> .64 }
        val x=enter(101.0,.35)+out(max(.65,end),182.0)+if(k==2) 26*phase(.46,.615) else 0.0
        val hop=when(k) { 2 -> 14*arc(.46,.615); 3 -> 17*arc(.64,.74); else -> 0.0 }
        if(t in .365..end) {
            focus(x,144-hop); shadow(x,150,20)
            tail(G,x-5,144-hop,1,0.0); sprite(x+3,149-hop,SUPINE)
            if (k==0 && t>.60) dot(x+9,145,'w')
        } else beast(G,x,hop+5*arc(.31,.365),chin=2*arc(.23,.335))
        var px=enter(124.0,.45,.0,258.0)
        var py=149-19*arc(.0,.19)-33*arc(.19,.45)-5*phase(.39,.45)
        when(k) {
            0 -> { px-=20*phase(.45,.54)+out(.54,126.0,.85); py-=6*phase(.45,.54)-11*phase(.54,.69)+11*arc(.45,.54)+21*arc(.54,.69) }
            1 -> { px-=6*phase(.45,.55); px+=out(.55,156.0,.9); py+=5*phase(.45,.55)-12*arc(.55,.66)-5*arc(.66,.75) }
            2 -> { px-=out(.45,143.0,.78); py+=5*phase(.45,.51) }
            else -> { px+=12*phase(.45,.64); py+=12*phase(.45,.64)-9*arc(.45,.64) }
        }
        if(k==3 && t>=.64) fallIn(px,POD,.64) else sprite(px,py,POD)
    }

    private fun Stage.estrela() {
        val k=route
        val x=enter(101.0,.385)+out(.68)+if(k==1) 6*arc(.45,.59) else 0.0
        val ride=if(k==0) phase(.46,.62) else 0.0
        val fly=if(k==3) 36*phase(.46,.75)+5*arc(.75,.91) else 0.0
        val child=enter(122.0,.35,.0,-15.0)-23*ride+out(if(k==3) .595 else .68)
        val cy=149-11*ride-13*arc(.46,.62)*(if(k==0) 1 else 0)-fly
        val steer=phase(.45,.59)
        val sx=when(k) { 0 -> child; 1 -> 122+out(.54,146.0,.87); 2 -> child-8*steer; else -> child+3*steer }
        val sy=when(k) { 0 -> cy-4; 1 -> 145-48*phase(.48,.72); 2 -> cy-2; else -> cy-7 }
        beast(G,x,chin=2*arc(.20,.38)+3*arc(.47,.68),paw=if(k==1) 6*arc(.45,.56) else 0.0)
        cub(child,cy)
        sprite(mix(enter(122.0,.405,.0,261.0),sx,steer),mix(95+50*phase(.16,.42),sy,steer)-if(k==0) 14*arc(.46,.62) else 0.0,STAR)
    }

    private fun Stage.couve() {
        val k=route
        val pull=3*sin(sec*9)*arc(.29,.5)
        val split=if(k==0 || k==2) phase(.48,.56) else 0.0
        val eat=if(k==1) phase(.45,.655) else 0.0
        val join=if(k==3) phase(.45,.62) else 0.0
        val exit=out(.67,157.0)
        val ax=enter(101.0,.32)+pull-14*split+7*eat+if(k==3) exit else -exit
        val bx=enter(135.0,.31,.0,263.0)+pull+12*split-7*eat+exit
        val shake=2*abs(sin(sec*9))*arc(.27,.49)
        val tilt=if(k==2) 8*arc(.465,.58) else 0.0
        val turn=if(t>.65 && k!=3) -1 else 1
        val other=if(t>.65 || join>.8) 1 else -1
        val left=phase(.6,.7)*(1-join)
        val right=phase(.6,.7)
        val mouth=142.0-shake
        beast(P,ax,tilt,d=turn,chin=shake+3*join,eyes=shake>1)
        beast(P,bx,d=other,chin=shake+3*join,eyes=shake>1,lead=false)
        val a=ax+10-20*left; val b=bx-10+20*right*(1-join)
        val y=mouth-tilt-7*arc(.6,.7)*(1-join)-5*join
        if(k==0 || k==1) {
            gulp(a+4-8*left,y,LEAF,eat,turn)
            gulp(b-4+8*right,mouth-7*arc(.6,.7),LEAF,eat,other)
        } else {
            val end=if(k==2) a+14-28*left else b+7*join
            line(a,y,end,y,'m'); line(a,y-1,end,y-1,'g')
            sprite(a+5-10*left,y+1,LEAF,turn); sprite(end-3+6*left,y,LEAF,-turn)
        }
    }

    private const val REEL = ".iiiiiiiii/ihfffffffhi/iihjjjjjhii/..irrrrri/..iarrrai/..irrfrri/..irrrrai/.iihjjjhii/ihfffffffhi/.iiiiiiiii"
    private const val BOW = "ii.....ii/irii.iiri/ifrrirfri/iarrirrri/.iiiriii/..ia.ri"
    private fun Stage.roda() {
        val k=route
        val x=enter(90.0,.41)+out(.65,193.0)+if(k==2 || k==3) 35*phase(.455,.625) else 0.0
        val pull=if(k==1) 16*arc(.45,.58) else 0.0
        val reel=enter(125.0,.42,.0,300.0)+when(k) { 0,3 -> -out(.45,143.0,.87); 1 -> -2*pull-25*phase(.51,.62)+out(.69,170.0); else -> out(.65,193.0) }
        val leap=when(k) { 0 -> 9*arc(.455,.57)+17*arc(.60,.75); 1 -> 14*arc(.5,.64); 2 -> 19*arc(.455,.625)+10*phase(.455,.625); else -> 8*arc(.485,.585) }
        val q=if(k==3) phase(.45,.57) else 0.0
        val spool=if(k==1) 1-phase(.45,.59) else 1.0
        val fx=mix(reel-26*spool,x+5,q)
        val fy=mix(148-5*arc(.45,.58)*(if(k==1) 1 else 0),134-leap,q)
        if(k!=3 || t<.57) {
            val start=mix(reel,fx,q)
            line(start,145-10*q,fx,fy,'a'); line(start,144-10*q,fx,fy-1,'r')
        }
        sprite(reel,149,REEL)
        beast(P,x-pull*.4,leap,chin=-3*arc(.345,.47),paw=2*arc(.405,.48))
        if(k==3 && t>.45) gulp(fx,fy+6*(1-q),BOW,1-q)
    }

    // The seed hangs from the incisors until the animal opens its mouth.
    private fun Stage.parachute(x: Double, y: Double, tilt: Double, spread: Double) {
        val top=x+tilt
        line(x,y,top,y-11,'j');line(x+1,y,top+1,y-11,'f')
        for(i in -5..5){
            val xx=top+i*2*spread
            val yy=y-19+i*i*.22
            line(top,y-11,xx,yy,'c');line(xx-1,yy+1,xx+1,yy-1,'w')
            dot(xx+1,yy+1,'f')
        }
        rect(x-1,y-1,3,3,'o');dot(x,y-1,'y')
    }
    private fun Stage.paraquedas(){
        val k=route
        val lift=when(k){
            0 -> 26*hold(.45,.60,.61,.76)
            1 -> 7*arc(.47,.57)+11*arc(.57,.70)+5*arc(.70,.78)
            2 -> 9*arc(.45,.565)
            else -> 35*phase(.45,.68)+12*phase(.68,1.0)
        }
        val x=enter(104.0,.36)+when(k){
            0 -> 18*phase(.45,.76)+out(.76,153.0)
            1 -> 79*phase(.45,.78)+out(.78,100.0)
            2 -> out(.585)
            else -> 178*phase(.45,1.0)
        }
        val chin=2*hold(.32,.405,.51,.60)
        val release=when(k){0->.6;1->.78;2->.51;else->1.0}
        val rx=when(k){0->104+18*phase(.45,.76);1->183.0;else->104.0}
        val fly=phase(release,release+.215)
        val sx=if(t<.45)enter(113.0,.428,.015,265.0) else if(t<=release)x+9 else if(k==2)113-148*fly else rx+9+167*fly
        val sy=if(t<.45)move(105.0,139.0,.09,.43)+6*arc(.17,.31) else when(k){
            0->139-26*phase(.45,.6)-18*fly
            1->139-lift-45*fly
            2->139-9*arc(.45,.565)-41*fly
            else->139-lift
        }
        parachute(sx,sy,3*sin(sec*2.6)+if(k==2)-9*fly else 6*fly, .95+.09*sin(sec*5))
        beast(P,x,lift+skips(x)*if(t<.4||t>.8)1 else 0,chin=chin,paw=if(lift>2)1.2 else 0.0,eyes=k==0 && t in .72..0.77)
    }

    private fun Stage.tongue(x: Double,y: Double,xx: Double,yy: Double) {
        line(x,y,xx,yy,'a'); line(x,y-1,xx,yy-1,'r')
        line(xx,yy-1,xx+2,yy-2,'r'); dot(xx+1,yy+1,'r')
    }
    private fun Stage.jabuticaba() {
        val k=route
        val x=enter(83.0,.34)+out(if(k==2) .55 else .67,197.0)
        val lick=hold(.365,.45,.46,.57)
        val y=145+2*arc(.36,.5)-3*arc(.5,.59)
        beast(T,x,chin=145-y)
        if(lick>0) tongue(x+16,y,x+16+21*lick,y+lick)
        val berry=enter(121.0,.41,.0,256.0)
        if(t<.45) sprite(berry,149-10*arc(.04,.21)-5*arc(.21,.32),BERRY)
        else when(k) {
            0 -> gulp(x+16+22*lick,y+2, BERRY,phase(.55,.625))
            1 -> {
                val fx=99+22*lick+50*linear(.57,.725)
                if(t<.725) sprite(fx,y+2+9*phase(.57,.725)-24*arc(.57,.725),BERRY)
                else fallIn(149.0,BERRY,.725)
            }
            2 -> sprite(berry+32*phase(.45,.6)+out(.6,135.0),149-9*arc(.45,.58)-4*arc(.58,.675),BERRY)
            else -> sprite(berry-42*phase(.45,.6)-out(.6,151.0,.945),149-9*hold(.45,.55,.68,.745)-19*arc(.45,.6)-3*arc(.6,.66),BERRY)
        }
    }

    private fun Stage.corda() {
        val k=route
        val start=if(k==1) .48 else .705
        val x=enter(133.0,.34)+out(start,151.0)
        val swing=8*arc(.335,.45)+when(k) {
            0 -> 9*arc(.45,.535)+9*arc(.535,.62)+9*arc(.62,.705)
            1 -> 4*arc(.45,.52)
            2 -> 15*arc(.45,.59)
            else -> 19*arc(.45,.64)
        }
        val ride=if(k==2) phase(.465,.63) else 0.0
        val mx=enter(100.0,.435,.105)+when(k) {
            0 -> 11*phase(.45,.53)+out(.715,176.0)
            1 -> 18*phase(.45,.545)+out(.69,163.0)
            2 -> (x-100)*ride
            else -> 23*phase(.455,.58)+38*phase(.58,.745)+out(.73,143.0)
        }
        val hop=when(k) { 0 -> 15*arc(.45,.535)+16*arc(.535,.62)+16*arc(.62,.705); 1 -> 7*arc(.455,.54); 2 -> 22*arc(.465,.63)+9*ride; else -> 23*arc(.58,.745) }
        beast(T,x,chin=2*arc(.315,.45),tailLift=swing)
        beast(M,mx,hop,chin=when(k) { 1 -> -7*arc(.53,.63); 3 -> -5*arc(.45,.57); else -> 0.0 },lead=false)
    }

    private fun Stage.sopro() {
        val k=route
        val x=enter(83.0,.345)+out(.68,197.0)
        val sniff=2*arc(.305,.4)-3*arc(.40,.455)
        beast(T,x,chin=sniff,eyes=t in .398..0.465)
        val seed=enter(113.0,.43,.0,255.0)
        sprite(seed,149+7*phase(.445,.51),NUT,1,149)
        if(t in .405..0.5) {
            val q=linear(.405,.5)
            for (i in -1..1) line(99+q*18,146+i*4*q,99+q*18+6*sin(PI*q),146+i*6*q,'l')
        }
        if(t<=.45) return
        when(k) {
            0 -> for(i in 0..3) {
                val q=hold(.45+i*.042,.55+i*.042,.70+i*.026,.775+i*.026)
                if(q>0) {
                    val h=q*(13+6*(i%2)); val stem=113+i*14
                    line(stem,149,stem,149-h*.72,'g'); sprite(stem,157-h,BLOOM,1,149)
                }
            }
            1 -> {
                val q=phase(.45,.6); val dx=mix(seed,x+17,q)
                line(dx,149-4*q,dx+9*q,149-18*q,'g')
                for(d in -1..1) sprite(dx+9*q+4*d*q,157-26*q+abs(d)*4,BLOOM,1,149)
            }
            2 -> {
                val fx=seed+out(.5,151.0,.945); val fy=157-46*phase(.45,.7)+3*sin(sec*4)
                for(d in -1..1 step 2) sprite(fx+d*7,fy-4+3*sin(sec*13),LEAF,d,149)
                sprite(fx,fy,BLOOM,1,149)
            }
            else -> for(i in 0..2) {
                val q=phase(.45+i*.035,.595+i*.035)
                sprite(mix(seed,x+10-7*i,q),157-17*q-19*sin(q*PI),BLOOM,1,149)
            }
        }
    }

    private fun Stage.flor() {
        val k=route
        val sneeze=if(k==0) 9*arc(.45,.53)-12*arc(.53,.60) else 0.0
        val x=enter(111.0,.44)+out(.67,170.0)
        val y=109+13*phase(.14,.42)-15*phase(.69,.87)+sneeze+2*sin(sec*4)
        val fx=enter(115.0,.45,.0,255.0)
        val fy=93+27*phase(.03,.45)+4*sin(sec*5)*arc(.02,.45)
        bat(x,y)
        if(t<.45) sprite(fx,fy,BLOOM) else when(k) {
            0 -> if(t<.54) sprite(x+4,y-2,BLOOM) else {
                for(i in -2..2) {
                    val q=linear(.54,.95)
                    sprite(x+4+i*21*q+q*22,y-2+(21+11*i)*q-11*arc(.54,.69),if(i==0) ".iy/iyi/ii" else ".ir/irri/.ai")
                }
            }
            1 -> sprite(x+4-4*phase(.45,.6),y-2-8*phase(.45,.6)-14*arc(.45,.6),BLOOM)
            2 -> {
                val drift=fx+27*phase(.45,.7)+out(.7,124.0)
                sprite(drift,fy+36*phase(.45,.7)+sin(sec*6)*phase(.7,.74),BLOOM)
                ripple(142,156,(t-.70)/.2)
            }
            else -> {
                val flip=phase(.45,.54)-2*phase(.54,.68)+2*phase(.68,.8)
                val juggle=11*arc(.45,.54)+24*arc(.54,.68)+19*arc(.68,.8)
                sprite(x+4+flip*12,y-2-juggle-4*phase(.45,.54),BLOOM)
            }
        }
    }

    private fun Stage.espelho() {
        val k=route
        val xx=enter(100.0,.465)
        val base=108+47*phase(.12,.455)
        val a=2*PI*phase(.45,.72)
        val x=xx+when(k) {
            0 -> 52*phase(.45,.7)+out(.63,126.0)
            1 -> -29*arc(.455,.69)+out(.67,168.0)
            2 -> 75*phase(.45,.82)+out(.73,110.0)
            else -> 24*sin(a)+out(.72,176.0)
        }
        val y=base+when(k) {
            0 -> 2*arc(.45,.54)-51*phase(.52,.77)
            1 -> -46*phase(.46,.635)+9*arc(.65,.91)
            2 -> 2*phase(.45,.47)-19*arc(.465,.59)-15*arc(.59,.725)-48*phase(.73,.89)
            else -> 23*(cos(a)-1)-50*phase(.74,.92)
        }
        val near=phase(.28,.43)-phase(.755,.89)
        if(near>.2) reflect(x,156, (near*19).toInt())
        // Thin interrupted bands keep the reflection below the flight, not a second bat.
        val image=((y-126)/29).coerceIn(0.0,1.0)
        if(image>.05) {
            val edge=(13*image).roundToInt()
            for (d in -1..1 step 2) for(i in 1..edge) {
                val py=161+sin(sec*17)*i*.26+sin(sec*3+i*.5)
                if(i%4!=0) dot(x+d*i,py,'n')
                if(i<5) { dot(x+d*i,py+1,'s'); dot(x+d*i,py+3,'n') }
            }
        }
        if(k!=1) ripple(100,156,(t-.45)/.2)
        if(k==2) { ripple(124,156,(t-.59)/.15); ripple(163,156,(t-.725)/.16) }
        if(k==3) ripple(100,156,(t-.72)/.17)
        if(k==0 && t in .52..0.65) {
            val q=linear(.52,.65)
            dot(x-13*q,y+q*28,'l'); dot(x-8*q,y+q*20,'w')
        }
        bat(x,y,fold=if(k==1) hold(.45,.5,.53,.6) else 0.0)
    }

    private const val MOON = "i.............i/iy...........yi/iwy.........ywi/iywi.......iwyi/.iwwii...iiwwi/.iywwwiiiwwwyi/..iywwwwwwwyi/...iyyyyyyyi/....ioooooi/.....iiiii"
    private fun Stage.lua() {
        val k=route
        val x=enter(113.0,.41)+out(.62,171.0)
        val y=104+19*hold(.21,.43,.64,.91)+3*sin(sec*2)
        val angle=2*PI*phase(.45,.715)
        val mx=enter(113.0,.43,.0,256.0)+out(.62,171.0)
        val my=133+3*sin(sec*2)-19*phase(.64,.91)
        val toss=if(k==2) 26*phase(.45,.68) else 0.0
        val q=if(k==1) phase(.45,.645) else 0.0
        val cx=mx-16*q+if(k==2) out(.5,55.0,.945) else 0.0
        val cy=my-30*q-toss
        if(q>0) line(cx,cy-2,x-4,y-4,'y')
        if(k==3 && t>.45) {
            val open=phase(.45,.615)
            for(d in -1..1 step 2) sprite(x+d*(4+10*open),my-7*open+open*5*sin(sec*9),
                "......i/.....yi/....ywi/...iwyi/.iiwwi/iwwwyi/yyyyi/iooi/iii",d)
        } else sprite(cx,cy,MOON)
        val fold=when(k) { 0 -> phase(.45,.55); 2 -> arc(.45,.715); else -> 0.0 }
        bat(x+if(k==2) 14*sin(angle) else 0.0,y+if(k==2) 14*(cos(angle)-1) else 0.0,fold=fold,asleep=k==0 && t>.58)
    }

    // A bowed liana swings out from behind the left tree. Its two hooks stay
    // attached to the hind feet and the leading wrist, even on the return.
    private fun Stage.branch(x: Double, y: Double) {
        val elbow=x*.58-4
        for (i in 0..2) {
            val c=when(i) { 0 -> 'h'; 1 -> 'j'; else -> 'i' }
            line(-4,91+i,elbow,y-9+i,c); line(elbow,y-9+i,x+4,y+i,c)
        }
        sprite(elbow-3,y-10,LEAF); sprite(x,y+1,LEAF)
    }
    private fun Stage.sloth(x: Double, y: Double, handX: Double, handY: Double,
                            shut: Boolean=false, chin: Double=0.0, lift: Double=0.0) {
        branch(x,y-15)
        val hip=y-lift
        focus(x+2,hip-6)
        limb(x-6,hip-3,x-7,y-16,'j','f')
        limb(x,hip-5,x+1,y-16,'h','f')
        sprite(x,hip,SLOTH)
        limb(x+1,hip-4,handX,handY,'j','f')
        line(handX-1,handY+1,handX+1,handY+1,'f')
        val face=hip-1-chin
        sprite(x+7,face,MASK)
        if(shut || sec%4.9<.18) {
            for(d in -1..1 step 2) {
                rect(x+7+d*3-1,face-6,3,2,'j'); line(x+7+d*3-1,face-5,x+7+d*3+1,face-5,'i')
            }
        }
    }
    private fun Stage.swing(reach: Double) = enter(reach,.42,0.0,-35.0)-out(.695,reach+37.0)

    private fun Stage.folha() {
        val k=route
        val x=swing(58.0)
        val y=132-14*phase(.1,.39)+13*phase(.7,.94)+2*sin(sec*2.5)
        val grab=hold(.29,.45,.51,.67)
        val fan=if(k==2) 6*sin(sec*8)*hold(.47,.52,.72,.82) else 0.0
        val hx=x+10+7*grab
        val hy=y+3-8*grab+fan
        sloth(x,y,hx,hy,shut=(k==1 || k==3) && t in .56..0.72,chin=2*arc(.3,.485)+if(k==3) 2*sin(sec*17)*arc(.58,.7) else 0.0)
        val fx=enter(77.0,.45,.0,257.0)
        val fy=100+13*phase(.27,.45)+4*sin(sec*3.6)*arc(.18,.45)
        val q=phase(.45,.615)
        when(k) {
            0 -> gulp(mix(fx,x+13,q),mix(fy,y-1,q),LEAF,phase(.59,.72))
            1 -> sprite(mix(fx,x+8,q),mix(fy,y-4,q)-12*arc(.45,.615),LEAF)
            2 -> sprite(mix(fx,hx+5,q),mix(fy,hy,q),LEAF)
            else -> sprite(mix(fx,x+14,q)+16*arc(.45,.615)+out(.69,281.0),mix(fy,y-4,q)-6*arc(.45,.615)-23*phase(.68,.82),LEAF)
        }
    }

    private fun Stage.ponte() {
        val k=route
        val x=swing(66.0)
        val lift=when(k) { 0 -> 15*arc(.45,.69); 1 -> 6*arc(.45,.53); 2 -> 18*phase(.45,.64); else -> 17*arc(.45,.72) }
        val y=131-10*phase(.20,.38)+11*hold(.38,.45,.46,.62)+2*arc(.64,.82)
        val reach=hold(.335,.45,.62,.76)
        val hx=x+6+6*reach+if(k==0) 9*arc(.45,.69) else 0.0
        val hy=y+9*reach-4*arc(.45,.64)
        val kid=enter(79.0,.425,.025,255.0)
        val cx=when(k) {
            0 -> kid+11*arc(.45,.69)+out(.685,189.0)
            1 -> kid+out(.515,199.0)
            2 -> mix(kid,x-3,phase(.45,.645))
            else -> kid+48*phase(.45,.72)+out(.7,142.0)
        }
        val cy=BANK-lift+when(k) {
            1 -> -10*arc(.54,.635)-8*arc(.635,.72)
            2 -> (y-142)*phase(.45,.645)
            else -> 0.0
        }
        val hand=when(k) { 0 -> hold(.45,.495,.66,.71); 2 -> hold(.45,.5,.565,.645); 3 -> hold(.45,.48,.52,.6); else -> 0.0 }
        sloth(x,y,mix(hx,cx,hand),mix(hy,cy-7,hand),chin=-2*reach)
        cub(cx,cy,if(t<.48 || k==2) -1 else 1)
    }

    private fun Stage.rede() {
        val k=route
        val x=swing(63.0)
        val y=119+6*arc(.17,.43)+3*sin(sec*2.1)
        val cloud=enter(84.0,.44,.0,261.0)
        val bounce=if(k==3) 14*arc(.525,.64)+11*arc(.64,.75) else 0.0
        val q=phase(.45,.61)
        val rain=if(k==1) 24*q else 0.0
        val cover=if(k==2) 6*q else 0.0
        val cx=mix(cloud,x+if(k==1) 12 else 0,q)
        val cy=mix(127.0+3*sin(sec*3),y+9-cover-rain,q)+if(k==3) 4*arc(.49,.55)+3*arc(.61,.67) else 0.0
        if(k!=2) sprite(cx,cy,CLOUD)
        if(k==1 && t in .58..0.81) {
            for (n in 0..6) {
                val z=(linear(.58,.81)*2.0-n*.141)
                if(z<.04 || z>.95) continue
                val drop=cx-9+n*3
                line(drop,cy+2+z*29,drop-1,cy+4+z*29,'l')
            }
        }
        sloth(x,y,x+13-9*q,y-2+4*q-rain*.53,shut=k!=3 && t in .59..0.865,lift=bounce)
        if(k==2) sprite(cx,cy,CLOUD)
    }
}