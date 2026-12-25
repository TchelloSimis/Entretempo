package com.tchellosimis.entretempo

import kotlin.math.*

/** BANK is the contact line. For passengers the moving deck, never the shadow,
 * supplies ground. Sprites use bottom-centre anchors throughout. */
object Canopy : Book {
    private const val S = "Caxinguelê"
    private const val Q = "Quati"
    private const val M = "Mico-estrela"
    private const val G = "Gambá"
    private const val P = "Preá"
    private const val T = "Teiú"
    private const val B = "Morcego-frugívoro"
    private const val L = "Bicho-preguiça"
    private const val BANK = 150.0
    private val Stage.route get() = if (invited) variant else variant % 2
    private fun mix(a: Double, b: Double, u: Double) = a + (b - a) * u
    private fun Stage.hold(a: Double, b: Double, c: Double, d: Double) = phase(a,b) - phase(c,d)
    // Finite run-up into cruise, reversed for the last few strides on approach.
    private fun run(q: Double) = (if (q < .36) q*q/.72 else q-.18)/.82
    private fun Stage.enter(stop: Double, end: Double = .37, start: Double = 0.0, from: Double = -26.0) =
        mix(stop,from,run(1-linear(start,end)))
    private fun Stage.out(start: Double = .69, distance: Double = 178.0, end: Double = 1.0) =
        distance*run(linear(start,end))
    // Unlike gestures, unsupported bodies keep horizontal momentum through the apex.
    private fun Stage.flight(a: Double, b: Double, height: Double): Double {
        val q=linear(a,b)
        return height*4*q*(1-q)
    }
    private fun Stage.throwY(a: Double, b: Double, from: Double, to: Double, height: Double) =
        mix(from,to,linear(a,b))-flight(a,b,height)
    private fun Stage.stride(stop: Double, go: Double) = 1-hold(stop-.055,stop,go,go+.055)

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
    private const val ROOST = "ii.....ii/iri...iri/irsi.iisi/issjjjssi/.ijhfhji/ikwiwiwki/ikiiwiiki/.ijfrfji/.ispvpsi/.ispppsi/..isssi/...iii"
    private const val NUT = "...i/.iihi/ifhhji/ihhoji/.ijji/..ii"
    private const val LEAF = "..........ii/.......iiggmi/....iiigggmi/..iggggmmmi/iigmmmggmi/..iiiiiii"
    private val leafRows=LEAF.split('/')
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
        line(x,y-1,xx,yy-1,'i'); line(x,y+1,xx,yy+1,'i')
        line(x,y,xx,yy,fur); dot(xx,yy,toe); line(xx-1,yy+1,xx+1,yy+1,'i')
    }

    // A turn projects the tail into depth before it opens on the opposite side.
    private fun Stage.tail(who: String, x: Double, y: Double, d: Int, beat: Double,
                           lift: Double, side: Double) {
        val length=when(who) { Q -> 16; M -> 19; T -> 25; else -> 17 }
        var ax=x; var ay=y
        for (n in 0..length) {
            val u=n.toDouble()/length
            val sway=sin(sec*3-4*u+beat)*u
            val tx=x-d*side*when(who) {
                Q -> 6*u+3*sin(PI*u)+2*sway
                G -> n-max(0,n-13)*1.8
                T -> n*(1-.31*(lift/21).pow(2)*u)
                else -> n.toDouble()
            }
            val ty=y+when(who) {
                Q -> -n+1.3*sway
                M -> 3*sin(u*PI*1.6)-6*u+2*sway-3*beat*u
                G -> 3*sin(u*PI)-3*u+1.6*sway-lift*u
                else -> 4.6*u+1.7*sin(u*PI)+sway*.6-lift*u*(1.5-.5*u)
            }
            val c=when(who) {
                Q -> if (n/3%2==1) 'k' else 'h'
                M -> if (n/3%2==1) 's' else 'w'
                G -> if (n<5) 's' else 'h'
                else -> if (n/3%2==1) 's' else 'f'
            }
            val r=if(who==G || (who==T && n>10)) 1 else 2
            if(who==Q) {
                line(ax-r,ay,tx-r,ty,'i'); line(ax+r,ay,tx+r,ty,'i')
                line(tx-1,ty,tx+1,ty,c)
            } else {
                line(ax,ay-r,tx,ty-r,'i'); line(ax,ay+r,tx,ty+r,'i')
                line(tx,ty-r+1,tx,ty+r-1,c)
            }
            line(ax,ay,tx,ty,c); ax=tx; ay=ty
        }
        dot(ax-d*side,ay,'i')
    }

    private const val BELLY = "....iiiiiiii/..iiccccccccii/.icwwwffwwwwcci/iscwwwffwwwwccsi/isccwwwwwwwwccsi/issccwwwwwwccssi/.issccccccccssi/..iissssssssii/....iiiiiiii"
    private const val FLOP = ".iiiiii/ihffwwhii/iffwwwwfhi/ijhhfffhji/.ijjjjjji/..iiiiii"
    private const val FRONT = ".ii.....ii/irvi...ivri/iiiscccsiii/.icwwwwwci/isiskwksisi/iciiwwwiici/.iwwrrrwwi/..icwwwci/...iiiii"
    private const val CAVY_FACE = "ii.....ii/ihijjjihi/ijhhhhhji/ihffhffhi/ifiifiifi/ihfwwwfhi/.ihfifi/..iiiii"

    // The stance half of a stride subtracts exactly the distance the hip travels.
    // The return stroke is cycloidal: the paw lands at zero ground speed.
    private fun Stage.beast(who: String, x: Double, up: Double=0.0, d: Int=1,
                            chin: Double=0.0, paw: Double=0.0, eyes: Boolean=false,
                            lead: Boolean=true, ground: Double=BANK, tailLift: Double=0.0,
                            walk: Double=stride(.37,.66), squat: Double=0.0,
                            turn: Double=0.0, roll: Double=0.0, arm: Boolean=true): Double {
        val y=ground-up
        val tall=who==M || who==S
        val long=who==Q || who==G || who==T
        val hip=if(long) 5 else 3
        val side=1-2*turn
        val dir=if(side<0) -d else d
        val airborne=(up/5).coerceIn(0.0,1.0)
        val pace=walk*(1-airborne)*(1-roll)
        val stride=when(who) { T -> 15.0; P -> 10.0; G,Q -> 13.0; else -> 12.0 }
        val cycle=x*d/stride
        val beat=sin(cycle*2*PI)*pace
        val bob=(if(who==T) .55 else 1.15)*abs(beat)
        val back=y-3-bob+squat+2.7*roll
        val neck=when(who) { S,M -> 7; T -> 3; else -> 4 }
        val dx=when(who) { S -> 3; M -> 2; Q -> 9; T -> 11; G -> 8; else -> 5 }
        val face=back-(neck+chin)*(1-roll)-roll
        val hx=x+d*side*(dx+(if(tall) -8 else 1)*roll)
        if(lead) focus(x+d*side*2,y-(if(tall) 9 else 6)+squat+2*roll)
        if(y>116) {
            val width=(if(long) 20 else 15)*(1-(BANK-y)/34).coerceIn(0.0,1.0)
            shadow(x,BANK,(width*(1-(BANK-ground)/9).coerceIn(0.0,1.0)).roundToInt())
        }
        if(who==S) {
            sprite(x-8*d,back-1+sin(sec*3)-1.55*beat-2*airborne,PLUME,d)
            sprite(x-4*d,back,CURL,d)
        } else if(who!=P) tail(who,x-hip*d*side,back-4-roll*2,d,beat*.55,tailLift,side)
        val fur=when(who) { G -> 's'; T -> 't'; S -> 'o'; else -> 'j' }
        val toe=when(who) { G -> 'h'; T -> 'f'; else -> 'k' }
        for (leg in -1..1 step 2) {
            val q=cycle+(if(leg==1) .5 else 0.0)
            val u=q-floor(q)
            val loft=max(0.0,(u-.5)*2)
            val swing=loft-sin(loft*2*PI)/(2*PI)
            val offset=(.25-u+swing)*stride*pace
            val knee=x+leg*(if(tall) 2 else hip)*d
            val tuck=airborne*(if(leg<0) -2.0 else 1.0)
            val lift=if(!tall && leg==1) paw else 0.0
            val foot=knee+d*(offset+tuck+lift*.55+leg*roll*2)
            val sole=y-1-pace*1.95*sin(PI*loft)-1.65*airborne-lift
            if(roll<.62) {
                if(!tall && roll<.18) {
                    val far=knee-2*leg*d
                    val opposite=(u+.5)%1
                    val returning=max(0.0,2*opposite-1)
                    val step=.25-opposite+returning-sin(returning*2*PI)/(2*PI)
                    val tip=far+d*(step*stride*pace+tuck)
                    val heel=y-1-2*airborne-2*pace*sin(PI*returning)
                    line(far,back-3,tip,heel,'i'); dot(tip+dir,heel,'k')
                }
                limb(knee,back-3,foot,sole-9*roll,fur,toe)
                dot(foot+dir,sole-9*roll,toe)
                dot(foot+2*dir,sole+1-9*roll,'i')
            }
        }
        val body=when { roll>.55 -> if(who==G) BELLY else FLOP
            who==S -> SQ; who==Q -> CO; who==M -> MON; who==G -> OP; who==T -> LIZ; else -> CAVY }
        sprite(x,back,body,dir)
        if(roll>.27) for (leg in -1..1 step 2) {
            val heel=x+leg*(if(long) 4 else 3)
            limb(heel,back-4,heel+leg*roll,back-4-6*roll+sin(sec*6+leg)*roll,fur,toe)
        }
        if(chin>0 || long) {
            val base=x+d*side*(dx-3)
            line(base-2,back-5,base-2,face-1,'i'); line(base+2,back-5,base+2,face-1,'i')
            for (i in -1..1) line(base+i,back-5,base+i,face-1,if(i==dir) 'f' else fur)
        }
        val front=abs(side)<.54
        sprite(hx,face,when { front -> if(who==G) FRONT else CAVY_FACE
            who==S -> SQH; who==Q -> COH; who==M -> MONH; who==G -> OPH; who==T -> LIZH; else -> CAVYH },dir)
        if(!front && (eyes || (sec+dx*.07)%3.23 < .115)) {
            val ex=hx+when(who) { S,P -> 1; M -> 2; else -> -1 }*dir
            val ey=face-4
            rect(ex-1,ey-1,3,2,if(who==G || who==P) 'w' else 'h')
            line(ex-1,ey,ex+1,ey,'i')
        }
        if(arm && tall && roll<.52) {
            limb(x+d,back-5,x+d*(3+paw*.7-beat),back-2-paw*.6-airborne*2,fur,'h')
        }
        return back
    }

    // Shoulder, wrist and scalloped membrane share a stroke, including the fold.
    // A slight lag at the wing tip keeps the downbeat from flipping a whole sprite.
    private fun Stage.beat() = sin(sec*11.4)
    private fun span(stroke: Double, fold: Double) = mix(16-3*stroke*stroke,5.0,fold)
    private val furRows=BAT.split('/')
    private val capeRows=ROOST.split('/')
    private fun Stage.bat(x: Double, y: Double, lead: Boolean=true, fold: Double=0.0,
                          asleep: Boolean=false, stroke: Double=beat(), bank: Double=0.0,
                          dip: Double=0.0, roll: Double=0.0) {
        val cx=x.roundToInt(); val cy=y.roundToInt()-6
        if(lead) focus(x,y-6)
        val cosine=cos(roll); val sine=sin(roll)
        val delay=1.25*cos(sec*11.4)*abs(stroke)
        for (d in -1..1 step 2) {
            val span=(span(stroke,fold)-1.5*d*bank).roundToInt()
            val tip= -9*stroke+bank*d*4+delay
            var px=cx+d*2*cosine; var py=cy+d*2*sine
            for (i in 2..span) {
                val u=(i-2.0)/(span-2)
                val ridge=mix(tip*u-4*sin(PI*u),5*u-2*sin(PI*u),fold)
                val w=(1-u)*4+1.8*abs(sin(PI*u*3))
                val xx=cx+i*d*cosine-ridge*sine
                val yy=cy+i*d*sine+ridge*cosine
                line(xx,yy,xx-w*sine,yy+w*cosine,'i')
                if(w>1.4) line(xx-sine,yy+cosine,xx-(w-1)*sine,yy+(w-1)*cosine,if(i%5==0) 's' else 'p')
                line(px,py,xx,yy,if(i<span && u>.18) 'v' else 'i')
                px=xx; py=yy
            }
        }
        if(abs(sine)>.015 || cosine<0) {
            // Inverse sampling keeps the face solid between successive angles.
            val rows=if(fold>.74) capeRows else furRows
            for(j in -7..7) for(i in -7..7) {
                val r=(j*cosine-i*sine).roundToInt()+5
                val c=(i*cosine+j*sine).roundToInt()+4
                if(r in rows.indices && c in rows[r].indices && rows[r][c]!='.') dot(cx+i,cy+j,rows[r][c])
            }
            return
        }
        val head=y+2*dip
        sprite(x,head,if(fold>.74) ROOST else BAT,1,y.roundToInt())
        if(dip>.24) {
            line(x-1,head-4,x+1,head-4,'f'); dot(x,y-3+3*dip,'r')
        }
        if(asleep || sec%3.7<.115) for(d in -1..1 step 2) {
            line(x+d,head-6,x+d*2,head-6,'j'); line(x+d,head-5,x+d*2,head-5,'i')
        }
    }

    private fun Stage.cub(x: Double, y: Double, d: Int=1, steps: Double=0.0,
                          asleep: Boolean=false, carried: Boolean=false, stand: Double=0.0) {
        if(!carried && y>133) shadow(x,BANK,(9*(y-133)/17).roundToInt())
        val bottom=y-1-abs(sin(x*PI/4))*steps-stand
        for (i in -1..1 step 2) {
            val q=x*d/8+if(i==1) .5 else 0.0
            val u=q-floor(q)
            val returning=max(0.0,2*u-1)
            val offset=(.25-u+returning-sin(returning*2*PI)/(2*PI))*8*steps
            val xx=x+i*2
            line(xx,bottom-2,xx+d*offset,y-2*steps*sin(PI*returning),'i')
        }
        line(x-3*d,bottom-3,x-7*d,bottom-1,'h'); dot(x-8*d,bottom-2,'r')
        sprite(x,bottom,BABY,d)
        if(asleep) line(x+d,bottom-3,x+d*2,bottom-3,'s')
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
        Tale("Futebol de focinho", Q, "O quati arma a cauda e baixa o focinho para receber uma bola que vem quicando.",
            listOf("A bola passa por cima da cabeça e bate na cauda antes de voltar.", "Dá duas embaixadinhas e vai atrás da bola.",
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
                   "O pequeno se agarra à cauda para pegar impulso.", "A mãe volta para dar uma fungada e o pequeno salta por cima dela."),
            "any", false, 15.0),
        Tale("Fingindo de morto", G, "Um ouriço de castanha quica alto e o gambá cai de barriga para cima.",
            listOf("O ouriço quica na barriga e o gambá espia antes de levantar.", "Levanta a tempo de chutar o ouriço de volta.",
                   "Rola para a frente enquanto o ouriço passa por cima.", "Dá um pulo ao ouvir o ouriço cair no lago."),
            "night", false, 14.0),
        Tale("Luz de cabeceira", G, "Uma estrela baixa demais vem parar junto do filhote do gambá.",
            listOf("O pequeno dorme nas costas da mãe, com a estrela de cobertor.", "A mãe devolve a estrela ao céu com o focinho.",
                   "O filhote ganha uma estrela na ponta da cauda.", "O pequeno decola agarrado à estrela e a mãe vai atrás."),
            "any", true, 16.0),
        Tale("Enroladinho de couve", P, "Dois preás desenrolam uma folha de couve, cada um com uma ponta na boca.",
            listOf("A couve se enrola de novo e passa por baixo de um salto.", "Comem a folha até os focinhos se encostarem.",
                   "A folha se enrola e o preá da frente a equilibra na cabeça.", "Erguem a couve como um toldo e saem em fila."),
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
        Tale("Peteca de ipê", B, "O morcego entra de lado para rebater com a asa uma flor que vem caindo.",
            listOf("Uma cortada manda a flor de volta por cima das árvores.", "Passa a flor de uma asa para a outra e a leva nos pés.",
                   "Amortece a queda e deixa a flor boiar no lago.", "Dá duas rebatidas e mergulha por baixo da flor."),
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
        val bound=linear(.343,.435)
        val x=enter(83.0,.335)+21*bound+out(.677)
        val jump=flight(.343,.435,10.0)+if(k==1) flight(.491,.577,7.0) else 0.0
        val chin= -3*arc(.393,.49)+if(k==1) 2*arc(.491,.61) else 0.0
        val back=beast(S,x,jump,chin=chin,arm=false,eyes=k==0 && t in .56.. .65,
            squat=arc(.307,.343)+arc(.435,.475),walk=stride(.334,.677))
        val grip=1-phase(.19,.27)+if(k==0) phase(.45,.538) else 0.0
        val reach=hold(.348,.445,.475,.556)
        val hx=x+4+3*grip+5*reach
        val hy=back-3-3*grip+4*reach
        limb(x+1,back-5,hx,hy,'o','h')
        if(t<.196) sprite(hx+1,hy+1,NUT)
        else if(t<.45) {
            val q=linear(.196,.45)
            val roll=mix(x+8,113.0,min(1.0,q*1.32))
            val high=throwY(.196,.278,back-5,BANK,4.0)-flight(.278,.362,6.0)-flight(.362,.429,3.0)
            sprite(roll,high,NUT)
        } else when(k) {
            0 -> gulp(hx+1,hy+1+sin(sec*23)*arc(.546,.672),NUT,phase(.55,.675))
            1 -> {
                // One tap with the paw, one with the forehead; settle on the ears.
                val q=linear(.45,.535)
                val crown=back-15-chin
                sprite(x+9-5*q-2*phase(.535,.652),mix(BANK,crown,q)-flight(.45,.535,12.0)-
                    flight(.535,.652,16.0),NUT)
            }
            2 -> {
                val nx=113+44*linear(.45,.62)
                if(t<.62) sprite(nx,throwY(.45,.62,BANK,156.0,19.0),NUT)
                else fallIn(nx,NUT,.62)
            }
            else -> {
                val q=linear(.45,.645)
                sprite(mix(113.0,x-10,q),mix(BANK,back-9+sin(sec*3),q)-flight(.45,.645,26.0),NUT)
            }
        }
    }

    private fun Stage.outono() {
        val k=route
        val sail=if(k==2) flight(.543,.685,10.0)+30*phase(.546,.758)+5*arc(.685,.944) else 0.0
        val jump=when(k) {
            0 -> flight(.462,.594,17.0)
            3 -> flight(.588,.691,8.0)+flight(.713,.837,12.0)
            else -> sail
        }
        val x=enter(98.0,.393)+when(k) {
            0 -> 10*linear(.462,.594)+out(.554,176.0)
            2 -> out(.498,189.0)
            else -> out(.597,187.0)
        }
        val q=phase(.45,if(k==2) .542 else .592)
        val platform=if(k==0) 4*q else 0.0
        val chin=2*arc(.27,.43)-2*arc(.425,.48)
        val back=beast(S,x,jump,chin=chin,ground=BANK-platform,arm=k!=2,
            squat=arc(.427,.462)+if(k==0) 1.4*arc(.594,.639) else 0.0,
            walk=stride(.38,if(k==0 || k==2) 1.0 else .598))
        val fx=enter(106.0,.45,.02,256.0)+7*sin(sec*3.7)*arc(.12,.45)
        val fy=move(100.0,138.0,.07,.45)+7*sin(sec*3.3)*arc(.06,.45)
        val tx=when(k) { 0 -> x; 3 -> x-10; else -> x+4 }
        val ty=when(k) { 0 -> BANK; 3 -> back-8+sin(sec*3); 2 -> back-16; else -> back-15 }
        if(k==2) {
            val h=phase(.459,.542)
            val spread=phase(.519,.603)
            for(d in -1..1 step 2) {
                val px=x+4+4*d
                val tip=back-4-12*h
                limb(x+d,back-5,px,tip,'o','h')
                val end=x+4+d*(4+8*spread)
                line(px,tip,end,tip+spread,'i')
                if(spread>0) {
                    line(px,tip-2,end,tip+spread-1,'o')
                    line(px,tip-3,end,tip+spread-2,'y')
                }
            }
        }
        sprite(mix(fx,tx,q),mix(fy,ty,q)-when(k) {
            1 -> flight(.45,.592,10.0); 3 -> flight(.45,.592,15.0); else -> 0.0
        },DRY)
    }

    private fun Stage.ipe() {
        val k=route
        val seed=enter(101.0,.303)
        val spring=k==3
        val bend=if(spring) hold(.555,.64,.642,.704) else 0.0
        val carry=if(k==1) out(.668,182.0) else 0.0
        val root=seed+9+carry
        val height=32*phase(.355,.543)
        val base=BANK-if(k==1) 7*phase(.575,.658) else 0.0
        val retract=if(k==1) 0.0 else phase(.727,.886)
        val tip=root-16*bend
        val bud=base-(height-17*bend)*(1-retract)
        val wind=if(k==2) 43*linear(.575,.774)+out(.716,118.0) else 0.0
        val leaf=if(k==2) flight(.575,.794,16.0)+5*arc(.794,.95) else 0.0
        if(t>.355 && retract<1) {
            val knee=tip-6*bend
            val mid=(bud+base)*.5
            for(i in -1..1) {
                val c=if(i==0) 'g' else 'm'
                line(root+i,base,knee+i,mid,c); line(knee+i,mid,tip+i,bud,c)
            }
            sprite(knee+4,mid+6+5*retract,LEAF,1,base.toInt())
            sprite(knee-5,mid+4+6*retract,LEAF,-1,base.toInt())
            if(k==1 && t>.575) for(i in -1..1) line(root,base,root+i*3,min(BANK,base+3),'j')
        }
        val bloom=base-height+17*bend+9-7*min(1.0,height/10)
        if(k==2 || retract<1) sprite(tip+wind,
            if(k==2) bloom-leaf else mix(bloom,base+9,retract),BLOOM,1,base.toInt())
        val launch=if(spring) .695 else .591
        val land=if(spring) .875 else .76
        val climb=if(k==0 || spring) linear(.45,.555) else 0.0
        val lift=climb*(1-linear(launch,land))
        val x=when(k) {
            0 -> seed+9*climb+49*linear(launch,land)+out(.728,132.0)
            3 -> seed+9*climb-16*bend+96*linear(launch,land)+out(.84,91.0)
            1 -> seed+carry
            else -> seed-8*arc(.441,.612)+out(.657)
        }
        val jump=if(k==0 || spring) flight(.45,.555,10.0)+flight(launch,land,if(spring) 27.0 else 18.0) else 0.0
        val back=beast(S,x,jump,ground=BANK-lift*(height+5-17*bend),
            chin=-3*arc(.26,.355)+2*arc(.39,.514),arm=false,
            squat=arc(.414,.45)+if(k==0 || spring) arc(.555,.589)+arc(land,land+.04) else 0.0,
            walk=stride(.31,if(k==0 || spring) land else .655))
        val grip=1-phase(.34,.414)+if(k==1) phase(.495,.57) else 0.0
        val handY=back-4+6*arc(.234,.355)-if(k==1) 2*phase(.568,.653) else 0.0
        limb(x+1,back-4,x+4+5*grip,handY,'o','h')
        sprite(seed+9,mix(handY+1,BANK+7,phase(.283,.359)),NUT,1,BANK.toInt())
    }

    private fun Stage.bola() {
        val k=route
        val jump=if(k==2) flight(.45,.61,20.0) else 0.0
        val volley=if(k==1) arc(.57,.654) else 0.0
        val strike=arc(.401,.449)-1.3*arc(.449,.516)
        val x=enter(96.0,.387)+out(.656,184.0)+if(k==1) 16*phase(.471,.607) else 0.0
        // The ringed tail becomes a backstop. Hit it on the way down.
        val back=beast(Q,x,jump,chin=-2.5*strike+3*volley,
            squat=arc(.412,.45)+if(k==2) arc(.61,.663) else 0.0,
            walk=stride(.387,.656)+if(k==1) arc(.471,.607) else 0.0)
        val bx: Double
        val by: Double
        if(t<.45) {
            bx=116+322*(.45-t)
            by=BANK-flight(.0,.184,27.0)-flight(.184,.328,18.0)-flight(.328,.45,10.0)-4*linear(.328,.45)
        } else when(k) {
            0 -> {
                val tip=back-20+1.3*sin(sec*3-4)
                val q=linear(.45,.636)
                bx=mix(116.0,x-11-2*sin(sec*3-4),q)+177*linear(.636,.994)
                by=mix(146.0,tip,q)-flight(.45,.636,27.0)+
                    (BANK-tip)*linear(.636,.881)-flight(.636,.881,25.0)-flight(.881,.985,10.0)
            }
            1 -> {
                bx=116+11*linear(.45,.611)+152*linear(.611,.995)
                by=throwY(.45,.611,146.0,137.0,18.0)+13*linear(.611,.821)-
                    flight(.611,.821,26.0)-flight(.821,.94,11.0)
            }
            2 -> {
                bx=116-139*linear(.45,.919)
                by=throwY(.45,.528,146.0,BANK,2.0)-flight(.528,.623,4.0)
            }
            else -> {
                bx=116+38*linear(.45,.625)
                by=throwY(.45,.625,146.0,156.0,17.0)
            }
        }
        if(k==3 && t>=.625) fallIn(bx,BALL,.625) else {
            shadow(bx,BANK,(9-(BANK-by)*.2).roundToInt().coerceIn(0,9))
            sprite(bx,by,BALL)
            val r=bx*.19
            dot(bx+3*cos(r),by-4+3*sin(r),'o'); dot(bx+2*cos(r),by-4+2*sin(r),'r')
        }
    }

    private fun Stage.cheiro() {
        val k=route
        val x=enter(103.0,.399)+out(if(k==3) .51 else .658,178.0)
        val meet=enter(127.0,.4,.0,260.0)
        val px=when(k) {
            0 -> meet-61*linear(.465,.696)-out(.666,105.0)
            1 -> meet+12*linear(.505,.605)+out(.575,136.0)
            2 -> mix(meet,x-1,linear(.485,.65))
            else -> meet-out(.645,152.0)
        }
        val sneeze=if(k==1) 4*arc(.45,.498)-3*arc(.498,.552) else 0.0
        val jump=if(k==3) flight(.54,.74,25.0) else 0.0
        val back=beast(Q,x,jump,chin=sneeze-2*arc(.31,.413)-2*arc(.462,.54),eyes=abs(sneeze)>2,
            squat=if(k==3) 1.65*arc(.456,.54)+arc(.74,.79) else 0.0,
            walk=stride(.399,if(k==3) .54 else .658))
        if(k==1 && t in .498.. .554) for(i in -1..1) {
            val q=linear(.498,.554)
            val w=5*sin(PI*q)
            line(x+15+7*q,143+3*i*q,x+15+7*q+w,143+3*i*q+i*w*.5,'w')
        }
        val turn=when(k) { 1 -> phase(.507,.595); 2 -> phase(.54,.638); else -> 0.0 }
        val ride=if(k==2) linear(.485,.65) else 0.0
        val hop=when(k) {
            0 -> flight(.465,.696,36.0)
            1 -> flight(.505,.605,12.0)
            2 -> flight(.485,.65,19.0)
            else -> 0.0
        }
        val land=when(k) { 0 -> .696; 1 -> .605; 2 -> 1.0; else -> .645 }
        beast(P,px,hop,-1,turn=turn,chin=arc(.3,.4),lead=false,ground=mix(BANK,back-8,ride),
            squat=arc(.427,.465)+arc(land,land+.04),walk=stride(.4,land))
    }

    private const val SIDE_CUP = "ii/iwiiii/irwrwrii/irwrwri/irwrwri/irwrwri/irwrwrii/iwiiii/ii"
    private const val HAT = "..iiiiii/.irrrwrri/.iwwwwwwi/.irrrwrri/iwwwwwwwwi/iiiiiiiiii"
    private fun Stage.copo() {
        val k=route
        val x=enter(103.0,.384)+out(.634)
        val shake=2.6*sin((t-.393)*85)*arc(.393,.516)
        val push=if(k==2) phase(.511,.623) else 0.0
        val chin=-3*hold(.317,.398,.469,.523)+3*arc(.495,.563)+shake-4*push
        val back=beast(Q,x,chin=chin,eyes=t in .4.. .481,walk=stride(.384,.634))
        val nose=back-3-chin
        val cx: Double
        val cy: Double
        val rows: String
        if(t<=.511) {
            cx=enter(119.0,.39,.0,259.0)
            cy=mix(BANK,nose,phase(.38,.415))
            rows=if(t<.362 && sin(cx*.3)<0) CUP else SIDE_CUP
        } else when(k) {
            0 -> {
                cx=119+146*linear(.511,.952)
                cy=throwY(.511,.699,143.0,BANK,19.0)-flight(.699,.816,7.0)-flight(.816,.886,3.0)
                rows=if(sin(cx*.28)>0) CUP else SIDE_CUP
            }
            2 -> {
                cx=x+16+2*push
                cy=mix(nose,BANK,push)
                rows=SIDE_CUP
            }
            else -> {
                val q=linear(.511,.7)
                val tip=sin(sec*3-4+.55*sin(x/13*2*PI)*stride(.384,.634))
                cx=mix(119.0,if(k==1) x+8 else x-11-2*tip,q)
                cy=mix(143.0,if(k==1) back-12 else back-20+1.3*tip,q)-flight(.511,.7,23.0)
                rows=when { q<.23 -> SIDE_CUP; q<.67 -> CUP; else -> HAT }
            }
        }
        sprite(cx,cy,rows)
    }

    private fun Stage.casca() {
        val k=route
        val slip=if(k==1) hold(.455,.547,.573,.645) else 0.0
        val x=enter(101.0,.439)+when(k) {
            0 -> 42*linear(.466,.645)+out(.61,150.0)
            1 -> 16*linear(.45,.572)+14*linear(.587,.718)+out(.7,161.0)
            2 -> 7*linear(.46,.552)+out(.521,186.0)
            else -> out(.646)
        }
        val ride=if(k==2) phase(.46,.552) else 0.0
        val jump=when(k) {
            0 -> flight(.466,.645,23.0)
            1 -> flight(.587,.718,16.0)
            2 -> flight(.46,.552,10.0)
            else -> 0.0
        }
        val take=if(k==3) phase(.514,.626) else 0.0
        val bend=if(k==3) arc(.45,.572) else 0.0
        val back=beast(M,x,jump,chin=-4*bend-2*arc(.34,.449),roll=slip,arm=k!=3,
            ground=BANK-6*ride,walk=stride(.418,when(k) { 1 -> .709; 2 -> 1.0; else -> .645 }),
            squat=arc(.416,.458)+bend+if(k==0) arc(.645,.685) else 0.0)
        val peel=108+max(0.0,.46-t)*317
        val px=when(k) {
            0 -> peel-143*linear(.46,.877)
            1 -> peel+155*linear(.46,.872)
            2 -> mix(peel,x,ride)
            else -> mix(peel,x+8,take)
        }
        val py=mix(BANK,back-2,take)
        if(k==3) {
            val grip=phase(.45,.513)
            limb(x+1,back-6,mix(x+3,px-1,grip),mix(back-3,py-5,grip),'j','h')
        }
        sprite(px,py,PEEL)
    }

    private fun Stage.laranja() {
        val k=route
        val bound=if(k==3) linear(.535,.712) else 0.0
        val x=enter(96.0,.36)+out(.70,179.0)+33*bound
        val jump=if(k==3) flight(.535,.712,19.0) else 0.0
        val raise=hold(.305,.39,.65,.724)
        val back=beast(M,x,jump,chin=2*arc(.33,.61),arm=false,walk=stride(.36,.70),
            squat=if(k==3) arc(.5,.535)+arc(.712,.752) else 0.0)
        val mx=x+8
        val my=back-4-6*raise
        limb(x+1,back-5,mx-1,my-1,'j','h')
        // The catch and the second throw use the same two hind claws.
        val bx=enter(133.0,.47,.0,265.0)-5*arc(.46,.59)+out(.581,154.0)
        val by=103+22*hold(.135,.47,.51,.792)+1.6*cos(sec*5)-if(k==3) 21*arc(.494,.735) else 0.0
        bat(bx,by,false,bank=.55*arc(.318,.515))
        for(i in -1..1 step 2) line(bx+i,by-1,bx+2*i,by+1,'h')
        if(t<.39) sprite(mx,my,ORANGE)
        else if(t<.493) {
            val q=linear(.39,.493)
            sprite(mix(mx,bx,q),mix(my,by+7,q)-flight(.39,.493,16.0),ORANGE)
        } else when(k) {
            0 -> sprite(bx,by+7,ORANGE)
            2 -> {
                val q=linear(.525,.653)
                sprite(bx+2,by+6,"ii/iyoi/iyyoi/iffoi/ifyoi/iyoi/.ii")
                sprite(mix(bx-2,mx,q),mix(by+6,my,q)-flight(.525,.653,12.0),".ii/.iyi/iyyi/iofi/iyfi/.iyi/..ii")
            }
            1 -> {
                val q=linear(.54,.667)
                sprite(mix(bx,mx,q),mix(by+7,my,q)-flight(.54,.667,20.0),ORANGE)
            }
            else -> {
                // A missed grip: the bat must climb above the receiving palm first.
                val q=linear(.597,.654)
                sprite(mix(bx,mx,q),mix(by+7,my,q)-flight(.597,.654,2.0),ORANGE)
            }
        }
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
        val x=enter(97.0,.422)+when(k) {
            0 -> 13*phase(.45,.54)+out(.53)
            1 -> 51*linear(.461,.677)+out(.625,140.0)
            3 -> out(.52)
            else -> out(.647)
        }
        val fly=if(k==3) 29*phase(.542,.753)+6*arc(.711,.934) else 0.0
        val shrink=if(k==2) phase(.45,.65) else 0.0
        val wheel=enter(110.0,.437,.0,265.0)
        val hook=if(k==3) phase(.45,.547) else 0.0
        val rx=when(k) {
            0 -> wheel+out(.53)
            1 -> wheel-138*linear(.46,.878)
            2 -> mix(wheel,x+2,shrink)
            else -> mix(wheel,x+4,hook)
        }
        val jump=if(k==1) flight(.461,.677,33.0) else 0.0
        val back=beast(M,x,fly+jump,chin=arc(.29,.44),paw=3*arc(.36,.52),
            arm=k!=3,ground=BANK-if(k==0) 2*phase(.45,.546) else 0.0,
            squat=arc(.42,.46)+if(k==1) arc(.677,.724) else 0.0,
            walk=stride(.423,if(k==0) .454 else .647)*(1-hook))
        val ry=mix(136.0,back-18,shrink)-18*arc(.45,.65)*(if(k==2) 1 else 0)-fly-18*hook
        if(k==3) for(d in -1..1 step 2) {
            val grip=phase(.45,.538)
            limb(x+d,back-5,mix(x+4,rx+d*4,grip),mix(back-4,ry+13,grip),'j','h')
        }
        ring(rx,ry,13-9*shrink,rx/13)
    }

    private fun Stage.filhote() {
        val k=route
        val nuzzle=if(k==3) hold(.45,.55,.60,.715) else 0.0
        val turn=hold(.285,.39,if(k==3) .6 else .45,if(k==3) .707 else .535)
        val x=enter(109.0,.33)+out(.675,177.0)-12*nuzzle
        val hop=if(k==1) flight(.485,.565,10.0)+flight(.605,.69,7.0) else 0.0
        val pull=if(k==2) hold(.57,.63,.637,.72) else 0.0
        val back=beast(G,x,hop,turn=turn,chin=-2*arc(.36,.45)-3*nuzzle,eyes=nuzzle>.72,
            walk=stride(.33,.675)+if(k==3) .7*arc(.45,.56) else 0.0,
            squat=if(k==1) arc(.45,.485)+arc(.565,.605)+arc(.69,.725) else 0.0,tailLift=7*pull)
        val kid=enter(77.0,.45,.125,-14.0)
        val steps=stride(.45,.675)
        when(k) {
            0 -> {
                val ride=phase(.545,.625)
                val cx=kid+26*linear(.495,.625)+4*phase(.62,.66)+out(.675,177.0)
                cub(cx,mix(BANK,back-9,linear(.495,.625))-flight(.495,.625,18.0),
                    steps=steps*(1-ride),carried=t>.59)
            }
            1 -> {
                // Tiny feet answer the two thumps a beat late.
                val u=flight(.555,.635,10.0)+flight(.675,.76,7.0)
                cub(kid+10*linear(.555,.635)+out(.675,194.0),BANK-u,steps=steps*(1-phase(.47,.55)+phase(.76,.79)))
            }
            2 -> {
                // Forepaws latch on to the actual pink tip, not a point behind the hip.
                val grip=phase(.465,.56)
                val gripY=back-7+1.6*sin(sec*3-4)-7*pull
                val cx=mix(kid,90.0,grip)+44*linear(.635,.785)+out(.776,149.0)
                val cy=mix(BANK,gripY+4,grip*(1-phase(.635,.7)))-flight(.635,.785,15.0)
                cub(cx,cy,steps=stride(.55,.785))
                if(t in .525.. .635) line(cx+3,cy-3,cx+4,gripY,'h')
            }
            else -> {
                val cx=kid+51*linear(.59,.765)+out(.735,163.0)
                cub(cx,BANK-flight(.59,.765,23.0),steps=stride(.45,.765))
            }
        }
    }

    private fun Stage.susto() {
        val k=route
        val rise=when(k) { 0 -> .655; 1 -> .465; 2 -> .51; else -> .56 }
        val roll=hold(.339,.413,rise,rise+.07)
        val dash=if(k==2) 44*phase(.465,.615) else 0.0
        val x=enter(101.0,.34)+dash+out(if(k==0) .725 else .66,178.0)
        val jump=flight(.318,.391,6.0)+if(k==3) flight(.575,.70,20.0) else 0.0
        val kick=if(k==1) arc(.532,.595) else 0.0
        val peek=k==0 && t in .598.. .65
        beast(G,x,jump,chin=2*arc(.235,.345)+2*kick,roll=roll,eyes=roll>.4 && !peek,
            walk=stride(.32,if(k==0) .725 else .66),squat=arc(.289,.318)+if(k==3) arc(.70,.74) else 0.0)
        if(peek) dot(x+8,144,'w')
        if(kick>0) limb(x+5,144.0,x+6+9*kick,149-4*kick,'s','h')
        // A common impact on the path. Each rebound starts with nonzero velocity.
        val px: Double
        val py: Double
        if(t<.45) {
            px=124+300*(.45-t)
            py=BANK-flight(.0,.194,19.0)-flight(.194,.45,34.0)
        } else when(k) {
            0 -> {
                px=124-23*linear(.45,.555)-124*linear(.555,.99)
                py=throwY(.45,.555,BANK,141.0,12.0)+9*linear(.555,.726)-flight(.555,.726,21.0)-
                    flight(.726,.84,8.0)-flight(.84,.91,3.0)
            }
            1 -> {
                px=124-6*linear(.45,.563)+149*linear(.563,.97)
                py=BANK-flight(.45,.563,10.0)-4*hold(.51,.563,.563,.728)-
                    flight(.563,.728,20.0)-flight(.728,.83,7.0)-flight(.83,.89,2.0)
            }
            2 -> {
                px=124-143*linear(.45,.95)
                py=BANK-flight(.45,.62,27.0)-flight(.62,.735,10.0)-flight(.735,.81,4.0)
            }
            else -> {
                px=124-10*linear(.45,.557)
                py=throwY(.45,.557,BANK,156.0,9.0)
            }
        }
        if(k==3 && t>=.557) fallIn(px,POD,.557) else {
            if(py<=BANK) shadow(px,BANK,((py-125)*.28).roundToInt().coerceIn(0,7))
            sprite(px,py,POD)
        }
    }

    private fun Stage.estrela() {
        val k=route
        val ride=if(k==0) phase(.475,.615) else 0.0
        val fly=if(k==3) 42*phase(.515,.805)+5*arc(.746,.94) else 0.0
        val toss=if(k==1) hold(.465,.532,.555,.62) else 0.0
        val x=enter(101.0,.385)+out(.66)+8*toss
        val child=enter(125.0,.35,.0,-15.0)-26*ride+out(if(k==3) .545 else .66)
        val chin=2*arc(.20,.38)-2*toss+if(k==1) 4*arc(.535,.631) else 0.0
        val back=beast(G,x,chin=chin,walk=stride(.385,.66)+.65*arc(.465,.53)*toss)
        val cy=mix(BANK,back-9,ride)-flight(.475,.615,17.0)*(if(k==0) 1 else 0)-fly
        val steps=stride(.35,.66)*(1-ride)*(1-min(1.0,fly))
        cub(child,cy,steps=steps,asleep=k==0 && t>.625,carried=ride>.5)
        val steer=phase(.45,.545)
        val sx=when(k) {
            0 -> child-4*steer
            1 -> 125-4*steer+151*linear(.56,.97)
            2 -> child-8*steer
            else -> child+4*steer
        }
        val sy=when(k) {
            0 -> cy-2-3*hold(.475,.545,.56,.636)
            1 -> 146-9*phase(.53,.57)-39*phase(.56,.815)+3*arc(.84,1.0)
            2 -> cy-2-abs(sin(child*PI/4))*steps
            else -> cy-7
        }
        sprite(mix(enter(125.0,.437,.0,261.0),sx,phase(.405,.45)),
            mix(97+47*phase(.18,.45)+5*arc(.18,.32),sy,if(k==0) phase(.45,.475) else steer)-if(k==2) flight(.45,.545,8.0) else 0.0,STAR)
    }

    private const val KALE = "..iiiii/.iggmgmi/igmggmgmi/igmgmgmmi/itmgmmggi/imgggggmi/.immmmmi/..iiiii"

    private fun Stage.couve() {
        val k=route
        val spread=phase(.321,.441)
        val eat=if(k==1) phase(.468,.642) else 0.0
        val tent=if(k==3) phase(.451,.663) else 0.0
        val curl=if(k==0 || k==2) phase(.459,.568) else 0.0
        val exit=out(.679,173.0)
        val left=if(k==1) phase(.643,.725) else 0.0
        val right=when(k) { 0 -> phase(.522,.635); 3 -> tent; else -> phase(.637,.718) }
        val ax=enter(105.0,.301)-8*spread+11*eat+if(k==1) -exit else exit
        val bx=enter(131.0,.301,.0,260.0)+8*spread-11*eat-17*tent+exit+
            if(k==0) 18*linear(.519,.676) else 0.0
        val chew=1.55*abs(sin(sec*11))*arc(.471,.65)*(if(k==1) 1 else 0)
        val tilt=3*arc(.334,.457)+chew
        val leap=if(k==0) flight(.512,.666,21.0) else 0.0
        val gait=stride(.296,.679)+arc(.32,.442)+if(k==1) .64*arc(.468,.642) else 0.0
        val a=beast(P,ax,turn=left,chin=tilt+2*tent,eyes=chew>1,walk=gait)
        val b=beast(P,bx,leap,-1,turn=right,chin=tilt+2*tent,lead=false,
            walk=gait+if(k==3) arc(.454,.663) else 0.0)
        // A shortening lamina, with every rib fixed in leaf coordinates. When
        // the animals turn, their incisors pass the awning up onto their ears.
        val start=mix(ax+9,ax+3,tent)
        val end=if(k==0 && t>=.512) 130.0 else mix(bx-9,bx+4,tent)
        val y1=a-6-tilt-9*tent
        val y2=if(k==0 && t>=.512) 141.0 else b-6-tilt-9*tent
        val roll=mix(start,end,curl)
        if(eat<1 && curl<1 && t>.266) {
            val take=phase(.266,.315)
            val anchor=mix(start,roll,take)
            val reach=mix(start,end,take)
            val n=max(1,(reach-anchor).roundToInt())
            for(i in 0..n) {
                val q=i.toDouble()/n
                val xx=mix(anchor,reach,q)
                val yy=mix(y1,y2,q)-sin(q*PI)*(3+tent*5)
                val h=(sin(PI*q)*(2.8+sin(i*1.4))*(1-eat)).roundToInt()
                line(xx,yy-h,xx,yy+h,'m')
                if(h>0) line(xx,yy-h+1,xx,yy,'g')
                dot(xx,yy+1,'t')
            }
        }
        if(t<.421) {
            val cy=if(t<.318) y1+3 else y1+3+9*spread
            sprite(start+3+5*spread,cy,KALE,1,(y1+3).roundToInt())
        } else if(k==0 || k==2) {
            val q=linear(.568,.698)
            val cx=if(k==0) roll+144*linear(.568,.97) else mix(roll,bx+4*(2*right-1),q)
            val cy=if(k==0) throwY(.568,.641,144.0,BANK,3.0) else mix(144.0,b-12,q)-flight(.568,.698,20.0)
            sprite(cx,cy+8*(1-curl),KALE,1,cy.roundToInt())
        }
    }

    private const val REEL = "...iiiii/..ihfffhi/.ifrrrrrhi/ifrrarrrrhi/ihrrihirrji/ihrriwirrji/ijrraaarhji/.ijhrrrhji/..ijhhhji/...iiiii"
    private const val BOW = "ii.....ii/irii.iiri/ifrrirfri/iarrirrri/.iiiriii/..ia.ri"
    private fun Stage.roda() {
        val k=route
        val pull=if(k==1) 7*arc(.45,.546) else 0.0
        val ride=if(k==2) linear(.462,.647) else 0.0
        val bow=if(k==3) phase(.462,.621) else 0.0
        val x=enter(94.0,.403)-pull+34*ride+out(when(k) { 0 -> .68; 1 -> .581; else -> .64 },191.0)
        val reel=128+max(.0,.45-t)*296+24*(1-phase(.0,.284))+when(k) {
            0,3 -> -149*linear(.45,.99)
            1 -> -58*phase(.45,.641)+out(.641,220.0)
            else -> out(.64,191.0)
        }
        val leap=when(k) {
            0 -> flight(.456,.53,7.0)+flight(.538,.668,18.0)
            1 -> flight(.482,.632,17.0)
            2 -> flight(.462,.647,20.0)
            else -> flight(.482,.635,18.0)
        }
        val chin=-3*arc(.347,.463)+pull*.45
        val back=beast(P,x,leap,chin=chin,ground=BANK-10*ride,
            walk=stride(.403,if(k==1) .59 else .643),squat=arc(.418,.455))
        val mouth=back-6-chin
        val tug=if(k==1) hold(.45,.465,.539,.608) else 0.0
        val string=1-bow
        val fx=mix(mix(reel-26,x+9,tug),x+3,bow)
        val fy=mix(mix(BANK-2,mouth,tug),back-11,bow)
        val anchor=mix(fx,reel,string)
        val high=mix(fy,145.0,string)
        if(string>0) {
            val middle=(anchor+fx)/2
            val sag=min(BANK-1,(high+fy)*.5+3*(1-tug))
            for (r in 0..1) {
                val color=if(r==1) 'r' else 'a'
                line(anchor,high-r,middle,sag-r,color); line(middle,sag-r,fx,fy-r,color)
            }
        }
        sprite(reel,BANK,REEL)
        val angle=reel/5
        for(i in -1..1 step 2) dot(reel+3*i*cos(angle),145+3*i*sin(angle),'f')
        if(bow>0) gulp(fx,fy,BOW,1-bow)
    }

    // The seed hangs from the incisors until the animal opens its mouth.
    private fun Stage.parachute(x: Double, y: Double, tilt: Double, spread: Double) {
        val top=x+tilt
        line(x,y,top,y-11,'j');line(x+1,y,top+1,y-11,'f')
        for(i in -5..5){
            val xx=top+i*2*spread
            val yy=y-19+i*i*.22
            line(top,y-11,xx,yy,'s'); line(top,y-12,xx,yy-1,'c')
            line(xx-1,yy+1,xx+1,yy-1,'w')
            dot(xx+1,yy+1,'f')
        }
        rect(x-1,y-1,3,3,'o');dot(x,y-1,'y')
    }
    private fun Stage.paraquedas() {
        val k=route
        val lift=when(k) {
            0 -> 28*phase(.45,.607)-28*linear(.607,.74).pow(2)
            1 -> flight(.458,.561,8.0)+flight(.578,.697,13.0)+flight(.707,.797,7.0)
            2 -> flight(.455,.592,12.0)
            else -> 33*phase(.45,.713)+7*arc(.646,.902)+6*phase(.742,1.0)
        }
        val x=enter(104.0,.36)+when(k) {
            0 -> 36*linear(.45,.74)+out(.71,135.0)
            1 -> 77*linear(.456,.797)+out(.767,99.0)
            2 -> 13*linear(.455,.592)+out(.568)
            else -> out(.45,178.0)
        }
        val release=when(k) { 0 -> .607; 1 -> .791; 2 -> .522; else -> 1.0 }
        val chin=2*hold(.32,.405,release,release+.065)
        val back=beast(P,x,lift,chin=chin,paw=min(1.4,lift*.36),eyes=k==0 && t in .705.. .792,
            walk=stride(.36,when(k) { 0 -> .74; 1 -> .797; 2 -> .592; else -> 1.0 }),
            squat=arc(.42,.45)+if(k==0) 2*arc(.74,.782) else 0.0)
        val fly=linear(release,release+if(k==1) .189 else .39)
        val take=phase(.365,.427)
        val sx: Double
        val sy: Double
        if(t<release) {
            sx=mix(enter(113.0,.428,.015,265.0),x+9,take)
            sy=mix(103+34*phase(.09,.43)+8*arc(.17,.31),back-6-chin,take)
        } else {
            sx=when(k) { 0 -> 132.5+147*fly; 1 -> 188.6+95*fly; 2 -> 119.4-156*fly; else -> x+9 }
            sy=when(k) { 0 -> 111-19*fly; 1 -> 137-39*fly; 2 -> 127-34*fly; else -> back-6-chin }
        }
        val tilt=2.8*sin(sec*2.6)+if(k==2) -7*phase(.455,.54) else 5*phase(.427,.557)
        parachute(sx,sy,tilt,.59+.49*phase(.365,.487)+.065*sin(sec*5))
    }

    private fun Stage.tongue(x: Double,y: Double,xx: Double,yy: Double) {
        line(x,y,xx,yy,'a'); line(x,y-1,xx,yy-1,'r')
        line(xx,yy-1,xx+2,yy-2,'r'); dot(xx+1,yy+1,'r')
    }
    private fun Stage.jabuticaba() {
        val k=route
        val leave=when(k) { 2 -> .539; 3 -> .763; else -> .699 }
        val x=enter(86.0,.345)+out(leave,204.0)
        val flick=arc(.268,.311)*.26+arc(.316,.35)*.42
        val lick=hold(.364,.449,.462,.571)
        val chin=-3.6*arc(.372,.494)+2*arc(.513,.596)
        val back=beast(T,x,chin=chin,walk=stride(.345,leave))
        val y=back-5-chin
        val tx=x+16+22*(lick+flick)
        if(lick+flick>0) tongue(x+16,y,tx,y+2*lick)
        val berry=enter(125.0,.445,.0,259.0)
        if(t<.45) sprite(berry,BANK-flight(.06,.21,10.0)-flight(.21,.335,5.0),BERRY)
        else when(k) {
            0 -> gulp(tx+1,y+3+1.5*lick,BERRY,phase(.566,.636))
            1 -> {
                val q=linear(.571,.738)
                val fx=tx+1+51*q
                if(t<.738) sprite(fx,mix(y+3+1.5*lick,156.0,q)-flight(.571,.738,23.0),BERRY)
                else fallIn(fx,BERRY,.738)
            }
            2 -> sprite(berry+152*linear(.45,.947),BANK-flight(.45,.579,11.0)-flight(.579,.666,4.0),BERRY)
            else -> {
                // Forehead, scales, taper, path: four distinct levels of support.
                val bx=125-28*linear(.45,.595)-16*linear(.595,.681)-27*linear(.681,.781)-
                    88*linear(.781,.991)
                val by=throwY(.45,.595,BANK,136.0,23.0)+4*linear(.595,.681)-flight(.595,.681,6.0)+
                    10*linear(.681,.781)-flight(.781,.857,4.0)
                sprite(bx,by,BERRY)
            }
        }
    }

    private fun Stage.corda() {
        val k=route
        val start=if(k==1) .47 else .727
        val x=enter(138.0,.351)+out(start,165.0)
        // The tip crosses *under* the tucked toes, not through the jumper.
        val lift=8*arc(.337,.447)+when(k) {
            0 -> 7*arc(.462,.539)+8*arc(.553,.629)+9*arc(.644,.726)
            1 -> 6*arc(.453,.546)
            2 -> 17*arc(.459,.57)
            else -> 21*hold(.45,.525,.594,.67)
        }
        val mount=if(k==2) linear(.504,.675) else 0.0
        val trip=if(k==1) hold(.486,.567,.601,.681) else 0.0
        val mx=enter(103.0,.429,.115)+when(k) {
            0 -> 12*linear(.455,.536)+out(.737,188.0)
            1 -> 22*linear(.461,.562)+out(.686,162.0)
            2 -> 9*phase(.45,.496)+(x-112)*mount
            else -> 20*phase(.474,.599)+48*linear(.591,.77)+out(.736,139.0)
        }
        val hop=when(k) {
            0 -> flight(.456,.544,16.0)+flight(.55,.635,18.0)+flight(.64,.734,19.0)
            1 -> flight(.485,.57,6.0)+flight(.625,.711,10.0)
            2 -> flight(.504,.675,22.0)
            else -> flight(.591,.77,26.0)
        }
        val back=beast(T,x,chin=2*arc(.319,.458)+1.5*arc(.607,.698),tailLift=lift,
            walk=stride(.351,start),squat=if(k==2) 1.3*arc(.669,.713) else 0.0)
        val duck=if(k==3) hold(.467,.525,.571,.612) else 0.0
        val spring=if(k==2) (3+lift)*hold(.456,.475,.504,.607) else 0.0
        val squash=arc(.421,.456)+when(k) {
            0 -> arc(.537,.556)+arc(.631,.646)+arc(.734,.777)
            2 -> arc(.675,.709)
            3 -> 2*duck+arc(.77,.806)
            else -> 0.0
        }
        beast(M,mx,hop,chin=-5*duck,lead=false,ground=mix(BANK,back-6,mount)-spring,
            walk=stride(.424,if(k==2) 1.0 else .728)+if(k==3) duck else 0.0,roll=trip,squat=squash)
    }

    private fun Stage.sopro() {
        val k=route
        val grab=if(k==1) hold(.549,.628,.656,.715) else 0.0
        val x=enter(85.0,.345)+out(.671,208.0)+if(k==1) 12*phase(.549,.628) else 0.0
        val sniff=3*arc(.304,.394)-3*arc(.397,.458)-3*grab
        val back=beast(T,x,chin=sniff,eyes=t in .393.. .459,walk=stride(.345,.671)+.8*arc(.55,.625)*grab)
        val seed=enter(113.0,.411,.0,255.0)
        sprite(seed,BANK+7*phase(.452,.515),NUT,1,BANK.toInt())
        if(t in .406.. .476) {
            val q=linear(.406,.476)
            for(i in -1..1) {
                val a=101+14*q
                line(a,145+i*4*q,a+6*sin(PI*q),145+i*6*q,'l')
            }
        }
        if(t<=.458) return
        when(k) {
            0 -> for(i in 0..3) {
                val q=hold(.466+i*.043,.565+i*.043,.692+i*.028,.773+i*.028)
                if(q>0) {
                    val h=q*(17+8*(i%2)); val stem=113+i*15
                    line(stem,BANK,stem,BANK-h*.73,'m'); line(stem+1,BANK,stem+1,BANK-h*.73,'g')
                    sprite(stem+4,BANK+5-9*q,LEAF,1,150)
                    sprite(stem,BANK+9-h,BLOOM,1,150)
                }
            }
            1 -> {
                val q=phase(.46,.612)
                val bite=phase(.617,.657)
                val base=mix(seed,x+16,bite)
                val y=mix(BANK,back-5-sniff,bite)
                val top=base+10*q
                line(base,y,top,y-18*q,'m'); line(base+1,y,top+1,y-18*q,'g')
                sprite(base+6,y+6-10*q,LEAF,1,150)
                for(d in -1..1) sprite(top+5*d*q,y+9-26*q+abs(d)*4,BLOOM,1,150)
            }
            2 -> {
                val q=phase(.463,.714)
                val fx=seed+out(.531,161.0,.953)
                val fy=159-48*q+3*sin(sec*4)*q
                val open=phase(.494,.581)
                for(d in -1..1 step 2) {
                    val wing=fy+4-open*(7-4*sin(sec*10))
                    sprite(fx+d*7*open,wing,LEAF,d,150)
                }
                sprite(fx,fy,BLOOM,1,150)
            }
            else -> for(i in 0..2) {
                val a=.461+i*.04
                val b=.601+i*.04
                val q=linear(a,b)
                sprite(mix(seed,x+10-7*i,q),mix(159.0,back-if(i==0) 8 else 6,q)-flight(a,b,21.0),BLOOM,1,150)
            }
        }
    }

    // A shuttlecock match. Suppress the free wingbeat only while the wrist
    // controls the shuttle: pinning the flower to a sinusoid would shake the lob.
    private fun Stage.flor() {
        val k=route
        val rally=k==1 || k==3
        val turn=hold(.32,.427,.48,.54)
        val second=if(rally) hold(.551,.595,.621,.673) else 0.0
        val x=enter(108.0,.455)+out(.64,171.0)+if(rally) 17*phase(.47,.609) else 0.0
        val drop=if(k==3) 24*arc(.62,.805) else 0.0
        val y=100+21*hold(.125,.442,.62,.916)+drop+1.5*sin(sec*4)*(1-turn-second)
        val stroke=mix(beat(),0.0,turn+second)+.5*(arc(.45,.53)+if(rally) arc(.608,.68) else 0.0)
        val bank=turn*.74-second*.74
        bat(x,y,stroke=stroke,bank=bank)
        val fx: Double
        val fy: Double
        if(t<=.45) {
            fx=123+308*(.45-t)+7*sin(sec*3)*arc(.09,.44)
            fy=90+28*linear(.08,.45)+6*arc(.115,.25)-4*arc(.26,.38)
        } else if(rally && t<=.608) {
            fx=123-13*linear(.45,.608)
            fy=118-flight(.45,.608,30.0)
        } else when(k) {
            0 -> {
                fx=123+143*linear(.45,.969)
                fy=throwY(.45,.8,118.0,108.0,30.0)+8*arc(.81,.99)
            }
            1 -> {
                val q=linear(.608,.753)
                fx=mix(110.0,x,q)
                fy=mix(118.0,y+8,q)-flight(.608,.753,16.0)
                if(q>.85) for(i in -1..1 step 2) line(x+i,y-1,x+2*i,y+1,'h')
            }
            2 -> {
                fx=123+31*linear(.45,.693)+108*linear(.693,1.0)
                fy=throwY(.45,.693,118.0,158.0,6.0)+sin(sec*5)*phase(.693,.742)
                if(t>.693) { reflect(fx,157,9); ripple(154,157,(t-.693)/.18) }
            }
            else -> {
                fx=110+164*linear(.608,.984)
                fy=throwY(.608,.91,118.0,138.0,36.0)+6*arc(.91,1.0)
            }
        }
        sprite(fx,fy,BLOOM)
    }

    private fun Stage.espelho() {
        val k=route
        val q=linear(.45,.733)
        val a=2*PI*q-.58*sin(2*PI*q)
        val orbit=k==3
        val skim=k==2
        // Cross the first contact at speed; a tangent to the lake, not a stop.
        val approach=111+174*(t-.45)-58*(1-phase(.0,.45))
        val x=when(k) {
            1 -> approach-44*phase(.455,.641)+out(.598,105.0)
            3 -> 111+174*(min(t,.45)-.45)-58*(1-phase(.0,.45))+21*sin(a)+
                174*max(t-.733,0.0)+out(.744,110.0)
            else -> approach+out(.677,79.0)
        }
        val y=106+49*phase(.11,.45)+when(k) {
            0 -> -52*phase(.487,.733)+4*arc(.736,.927)
            1 -> -48*phase(.45,.615)+11*arc(.615,.88)
            2 -> -17*arc(.45,.58).pow(2)-14*arc(.58,.71).pow(2)-49*phase(.71,.897)
            else -> 22*(cos(a)-1)-50*phase(.733,.925)
        }
        val dip=phase(.35,.448)-when(k) {
            0 -> phase(.51,.568)
            1 -> phase(.45,.495)
            2 -> phase(.718,.78)
            else -> phase(.45,.5)-hold(.675,.725,.74,.8)
        }
        val tuck=if(orbit) hold(.477,.54,.64,.712) else 0.0
        val fold=if(k==1) hold(.493,.536,.563,.639) else .47*tuck
        val near=((y-131)/24).coerceIn(0.0,1.0)
        val stroke=mix(mix(beat(),.44+.29*beat(),near),.12,tuck)
        val bank=if(orbit) sin(a) else if(k==1) arc(.47,.616) else 0.0
        if(near>.015) {
            val edge=(span(stroke,fold)*near).roundToInt()
            // Inverted face, broken into strips of water, and both moving wings.
            for (d in -1..1 step 2) for(i in 0..edge) {
                val h=160+4*(1-near)+sin(sec*3+i*.5)
                if(i<4) {
                    line(x+d*i,h,x+d*i,h+4*near,'n')
                    if(i==2) dot(x+d*i,h+2*near,'c')
                    if(i==3) dot(x+d*i,h+6*near,'p')
                } else if(i%4!=0) {
                    val wing=h+stroke*i*.52+3*sin(i*.21)*near
                    line(x+d*i,wing,x+d*i,wing+1,'p'); dot(x+d*i,wing+2,'n')
                }
            }
        }
        if(k!=1) ripple(111,156,(t-.45)/.18)
        if(skim) { ripple(134,156,(t-.58)/.15); ripple(156,156,(t-.71)/.16) }
        if(orbit) ripple(111,156,(t-.733)/.17)
        if(k==0) for(i in 0..2) {
            val release=.55+.033*i
            val u=linear(release,release+.115)
            if(t>.477 && u<1) {
                val dx=x+2*i-2-u*7
                val dy=y+1+u*u*49
                if(dy<=156) { dot(dx,dy,'w'); dot(dx,dy+1,'l') }
            }
        }
        bat(x,y,fold=fold,stroke=stroke,bank=bank,dip=dip,
            roll=if(orbit) -2*PI*phase(.494,.689) else 0.0)
    }

    private const val MOON = "i.............i/iy...........yi/iwy.........ywi/iywi.......iwyi/.iwwii...iiwwi/.iywwwiiiwwwyi/..iywwwwwwwyi/...iyyyyyyyi/....ioooooi/.....iiiii"
    private fun Stage.lua() {
        val k=route
        val rock=3*sin(sec*2.6)
        val x=enter(112.0,.43)+out(.594,181.0)
        val y=102+22*hold(.17,.43,.647,.928)+rock
        val q=if(k==1) phase(.473,.65) else 0.0
        val toss=if(k==2) phase(.49,.715) else 0.0
        val open=if(k==3) phase(.472,.64) else 0.0
        val angle=if(k==2) 2*PI*phase(.45,.715) else 0.0
        val mx=enter(112.0,.43,.0,263.0)+out(.594,181.0)-18*q+61*toss
        val my=131+rock-22*phase(.647,.928)-26*q-33*toss+2*sin(sec*4)*q
        val fold=when(k) { 0 -> phase(.459,.57); 2 -> .8*arc(.47,.696); else -> 0.0 }
        val stroke=beat()*(1-.75*hold(.36,.42,.48,.59))
        if(q>0) line(mx+6,my-7,x-4,y-2,'y')
        if(open>0) {
            for(d in -1..1 step 2) sprite(x+d*(4+(span(stroke,0.0)-4)*open),
                my-(9+8*stroke)*open,"......i/.....yi/....ywi/...iwyi/.iiwwi/iwwwyi/yyyyi/iooi/iii",d)
        } else sprite(mx,my,MOON)
        bat(x+17*sin(angle),y+14*(cos(angle)-1),fold=fold,asleep=k==0 && t>.58,
            stroke=stroke,bank=.88*sin(angle),roll=-angle)
    }

    // The vine sweeps out from behind the left crown. A rigid last span
    // keeps both pairs of claws hooked over the two braided strands.
    private fun Stage.branch(x: Double, y: Double) {
        val end=x-10
        val sag=7+2*sin(sec*1.75)
        var ax=-8.0; var ay=86.0
        for(i in 1..14) {
            val q=i/14.0
            val bx=mix(-8.0,end,q)
            val by=mix(86.0,y,q)+sag*sin(PI*q)
            line(ax,ay+2,bx,by+2,'i'); line(ax,ay,bx,by,'h')
            line(ax,ay+1,bx,by+1,if(i%3==0) 'm' else 'j')
            if(i==6 || i==10) sprite(bx-2,by,LEAF,if(i==6) -1 else 1)
            ax=bx; ay=by
        }
        line(end,y,x+7,y,'h'); line(end,y+1,x+7,y+1,'j'); line(end,y+2,x+7,y+2,'i')
        sprite(x+8,y,LEAF)
    }

    // Two-bone arm; the elbow folds to the outside as the wrist comes home.
    private fun Stage.hook(ax: Double, ay: Double, bx: Double, by: Double, d: Int, fur: Char) {
        val length=hypot(bx-ax,by-ay)
        val bend=min(4.0,max(0.0,(16-length)*.55))*d
        val ex=(ax+bx)*.5-(by-ay)*bend/max(length,1.0)
        val ey=(ay+by)*.5+(bx-ax)*bend/max(length,1.0)
        limb(ax,ay,ex,ey,fur); limb(ex,ey,bx,by,fur,'f')
        line(bx-1,by,bx+1,by,'f'); dot(bx+d,by+1,'h')
    }

    private fun Stage.sloth(x: Double, y: Double, handX: Double, handY: Double,
                            shut: Boolean=false, chin: Double=0.0, lift: Double=0.0,
                            loose: Double=0.0, rest: Double=0.0, drift: Double=0.0) {
        val vine=y-16
        branch(x-drift,vine-drift*.22)
        val hip=y-lift
        val face=hip-1-chin
        focus(x+2,hip-6)
        for(d in -1..1 step 2) {
            val ankle=x-3+4*d
            val grip=mix(vine-1,hip-5,loose)
            hook(x-2+d*3,hip-5,ankle+d*5*loose,grip,d,if(d<0) 'j' else 'h')
            if(loose<.15) {
                line(ankle-1,vine-1,ankle+1,vine-1,'f')
                line(ankle+1,vine-1,ankle+1,vine+1,'f')
            }
        }
        sprite(x,hip,SLOTH)
        if(rest>.1) {
            val w=(rest*4).roundToInt()
            line(x-w,hip-3,x+w,hip-3,'h'); line(x-w+1,hip-4,x+w,hip-4,'f')
        }
        hook(x+2,hip-4,handX,handY,1,'j')
        sprite(x+7,face,MASK)
        if(shut || sec%4.9<.18) for(d in -1..1 step 2) {
            rect(x+7+d*3-1,face-6,3,2,'j'); line(x+7+d*3-1,face-5,x+7+d*3+1,face-5,'i')
        }
    }

    private fun Stage.swing(reach: Double) = reach-(reach+39)*(1-sin(PI*.5*linear(.0,.455))) -
        (reach+39)*(1-cos(PI*.5*linear(.663,1.0)))+2.5*sin(sec*1.64)*arc(.31,.8)

    private fun Stage.folha() {
        val k=route
        val x=swing(91.0)
        val y=112+12*phase(.06,.414)-12*phase(.7,.977)+1.7*sin(sec*2.5)
        val grab=hold(.296,.45,.496,.64)
        val fan=if(k==2) sin(sec*6.8)*hold(.455,.54,.74,.84) else 0.0
        val chew=if(k==0) phase(.49,.612) else 0.0
        val tickle=if(k==3) sin(sec*14)*arc(.57,.702) else 0.0
        val chin=1.6*arc(.32,.47)+1.9*tickle
        val hx=x+10+7*grab+3*abs(fan)+2*chew
        val hy=y+3-8*grab+6*fan-6*chew
        sloth(x,y,hx,hy,shut=(k==1 && t>.56) || abs(tickle)>.38,chin=chin)
        if(t<.45) {
            val q=linear(.285,.45)
            sprite(mix(enter(113.0,.45,.0,259.0),hx+5,q*q),
                mix(95+7*sin(sec*3.1)+12*phase(.13,.355),hy+1,q),LEAF)
        } else when(k) {
            0 -> gulp(hx+5-4*chew,hy+1+sin(sec*14)*arc(.605,.722),LEAF,phase(.602,.74))
            1 -> {
                val q=linear(.45,.61)
                sprite(x+22-15*q,y-4-flight(.45,.61,13.0),LEAF)
            }
            2 -> {
                // Pivot the blade about its stalk, not the centre of the sprite.
                for(r in leafRows.indices) for(c in leafRows[r].indices) {
                    val ink=leafRows[r][c]
                    if(ink!='.') dot(hx-1+c,hy-4+r+fan*c*.43,ink)
                }
            }
            else -> sprite(x+22-9*phase(.468,.62)+13*arc(.45,.605)+out(.69,345.0),
                y-4-10*arc(.45,.602)-2*tickle-20*phase(.69,.935),LEAF)
        }
    }

    private fun Stage.ponte() {
        val k=route
        val x=swing(92.0)
        val reach=hold(.316,.45,.577,.733)
        val y=112+20*phase(.21,.448)-18*phase(.695,.943)+2*arc(.46,.57)
        val kid=enter(107.0,.43,.016,254.0)
        val toe=hold(.358,.45,.455,.51)
        val baseX=x+6+6*reach
        val baseY=y+2+9*reach
        val cx: Double
        val cy: Double
        val grip: Double
        val release: Double
        when(k) {
            0 -> {
                val swing=sin(2*PI*linear(.45,.687))
                cx=kid+4*swing+out(.687,174.0)
                cy=BANK-13*arc(.45,.687)-4*swing*swing
                grip=hold(.382,.45,.679,.731)
                release=.687
            }
            1 -> {
                cx=kid+out(.52,172.0)
                cy=BANK-flight(.541,.65,12.0)-flight(.662,.754,8.0)
                grip=hold(.382,.45,.475,.515)
                release=.524
            }
            2 -> {
                val climb=phase(.458,.65)
                cx=mix(kid,x-4,climb)
                cy=mix(BANK,y-9,climb)-3*arc(.465,.55)-2*arc(.55,.65)
                grip=hold(.382,.45,.55,.627)
                release=1.0
            }
            else -> {
                val load=phase(.45,.51)
                val kick=phase(.51,.561)
                cx=kid-5*load+7*kick+55*linear(.561,.756)+out(.717,115.0)
                cy=BANK-4*load-8*kick+12*linear(.561,.756)-flight(.561,.756,23.0)
                grip=hold(.382,.45,.56,.586)
                release=.756
            }
        }
        val hx=mix(baseX,cx-4,grip)
        val hy=mix(baseY,cy-8-toe,grip)
        sloth(x,y,hx,hy,chin=-2*reach,shut=k==1 && t in .445.. .488)
        val dir=if(t<release-.016 || k==2) -1 else 1
        cub(cx,cy,dir,steps=stride(.42,release),carried=k==2 && t>.53,stand=toe)
        if(grip>.08) limb(cx-2,cy-3,cx-4,cy-4-4*grip-toe,'s','h')
    }

    private fun Stage.rede() {
        val k=route
        val drift=if(k==0) 24*arc(.68,.972).pow(2) else 0.0
        val x=swing(95.0)+drift
        val y=114+8*arc(.16,.483)+3*phase(.42,.64)+1.5*sin(sec*1.9)+drift*.22
        val pull=phase(.45,.56)
        val rain=if(k==1) phase(.53,.675) else 0.0
        val cover=if(k==2) phase(.556,.664) else 0.0
        val bed=if(k==0) phase(.54,.674) else 0.0
        val spring=k==3
        val release=if(spring) hold(.548,.582,.74,.787) else bed
        val sit=if(spring) 4*arc(.542,.596)+3*arc(.712,.765) else 0.0
        val bounce=if(spring) flight(.596,.712,14.0) else 0.0
        val cx=mix(enter(116.0,.439,.0,263.0),x+7-10*bed-10*cover+7*rain,pull)
        val cy=mix(127+2*sin(sec*3),y+9-27*rain-7*cover+sit,pull)
        val hx=mix(x+14,cx-6,pull)+4*release
        val hy=mix(y,cy-7+7*rain,phase(.301,.45))-6*bed-bounce
        if(k!=2) sprite(cx,cy,CLOUD)
        sloth(x,y,hx,hy,shut=k!=3 && t>.61,lift=bounce-sit,loose=release,rest=bed,drift=drift)
        if(k==2) sprite(cx,cy,CLOUD)
        if(k==1) for(n in 0..10) {
            val z=(t-.664-.014*n)/.075
            if(z !in .0..1.0) continue
            val drop=cx-9+(n*7)%17+4*z
            val tip=cy+2+z*z*37
            if(drop in x+1..x+13 && tip>y-12) continue
            line(drop,tip,drop-1,tip+2,'l'); dot(drop-1,tip+3,'w')
        }
    }
}
