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
            listOf("Apanha o pinhão nas duas patas e o rói.", "Dá uma cabeçada e sai equilibrando o pinhão na testa.",
                   "O bote manda o pinhão para a água.", "Joga o pinhão por cima das orelhas e o guarda na cauda."),
            "winter", false, 11.0),
        Tale("Folha de carona", S, "Uma folha seca vem no embalo do vento e acerta o caxinguelê.",
            listOf("Surfa na folha até a outra ponta.", "Ajeita a folha na cabeça como um chapéu.",
                   "Um salto vira um voo de asa-delta.", "A folha se enrosca no rabo. Dois saltos e ela se solta."),
            "autumn", false, 12.0),
        Tale("Um ipê no bolso", S, "O pinhão enterrado pelo caxinguelê brota tão depressa que lhe faz cócegas.",
            listOf("Sobe com o broto e salta da flor.", "Arranca a muda e leva o pé inteiro.",
                   "O caxinguelê sopra a flor e ela vai rente ao lago.", "O caule se curva e lança o caxinguelê pelos ares."),
            "any", true, 15.0),
        Tale("Futebol de focinho", Q, "O quati arma a cauda e baixa o focinho para receber uma bola que vem quicando.",
            listOf("A bola passa por cima da cabeça e bate na cauda antes de voltar.", "Dá duas embaixadinhas e vai atrás da bola.",
                   "Salta por cima da bola, dá meia-volta e sai atrás dela.", "O focinho desvia a bola para o lago. Ela mergulha e volta a boiar."),
            "any", false, 11.0),
        Tale("Licença, seu preá", Q, "Um preá e um quati chegam de lados opostos e param focinho com focinho.",
            listOf("O preá pula por cima para passar.", "O quati espirra e o preá volta correndo.",
                   "O preá dá meia-volta no ar e pega carona no quati.", "O quati se abaixa e depois salta sobre o preá."),
            "any", false, 13.0),
        Tale("O fundo do copo", Q, "O quati enfia o focinho num copinho que veio rolando pelo caminho.",
            listOf("Sacode o copo e ele sai rolando de volta.", "O copo cai de boca para baixo e vira cartola.",
                   "Abaixa o focinho e empurra o copo feito carrinho.", "Lança o copo para trás e o leva na ponta da cauda."),
            "day", false, 12.0),
        Tale("Freio de banana", M, "O mico avista tarde demais uma casca de banana deslizando na sua direção.",
            listOf("Salta por cima e a casca segue sozinha.", "Chuta a casca sem querer, cai de costas e levanta num pulo.",
                   "Achata a casca com os pés e sai patinando.", "Freia a casca com a mão e a leva pela ponta."),
            "any", false, 10.0),
        Tale("Meia-laranja", M, "O mico oferece a laranja que trouxe a um morcego que vem baixando o voo.",
            listOf("O mico acena e o morcego leva a fruta.", "O morcego devolve a laranja e o mico sai com ela.",
                   "O morcego parte a laranja e joga metade de volta.", "A fruta escapa das garras e o mico apara no salto."),
            "dusk", false, 14.0),
        Tale("O aro do sol", M, "Um arco de luz rola até o mico e ele enfia a cabeça no vão.",
            listOf("Corre dentro do aro como numa roda.", "Salta o aro e deixa a roda passar.",
                   "O aro encolhe até virar uma coroa.", "Agarra a borda e sai voando feito trapezista."),
            "any", true, 13.0),
        Tale("Atrasado de novo", G, "A mãe gambá ouve os passinhos, para e espera o último filhote.",
            listOf("O pequeno sobe nas costas da mãe.", "O filhote imita os pulos dela com atraso.",
                   "A mãe dá impulso com a cauda e o pequeno salta na frente.", "A mãe volta para dar uma fungada e o pequeno salta por cima dela."),
            "any", false, 15.0),
        Tale("Fingindo de morto", G, "Um ouriço de castanha quica alto e o gambá cai de barriga para cima.",
            listOf("O ouriço quica na barriga e o gambá espia antes de levantar.", "Levanta a tempo de chutar o ouriço de volta.",
                   "Rola para a frente enquanto o ouriço passa por cima.", "Dá um pulo ao ouvir o ouriço cair no lago."),
            "night", false, 14.0),
        Tale("Luz de cabeceira", G, "Uma estrela baixa demais vem parar junto do filhote do gambá.",
            listOf("A estrela ergue o pequeno e o cobre quando ele se deita nas costas da mãe.", "A mãe devolve a estrela ao céu com o focinho.",
                   "O pequeno testa a nova estrela da cauda com um pulo.", "O pequeno decola agarrado à estrela e a mãe vai atrás."),
            "any", true, 16.0),
        Tale("Enroladinho de couve", P, "Dois preás desenrolam uma folha de couve, cada um com uma ponta na boca.",
            listOf("A couve se enrola de novo e passa por baixo de um salto.", "Dão três mordidas e encostam os focinhos.",
                   "A folha se enrola e o preá da frente a equilibra na cabeça.", "Erguem a couve como um toldo e saem em fila."),
            "any", false, 14.0),
        Tale("O carretel", P, "O fio de um carretel de pipa vem se desenrolando na frente do preá.",
            listOf("Pula o fio e depois o carretel.", "Puxa o fio, salta o carretel e sai rebocando a roda.",
                   "Sobe no carretel e pedala até o outro lado.", "O fio sobe pelo focinho e vira um laço entre as orelhas."),
            "dry", false, 12.0),
        Tale("O paraquedas de capim", P, "O preá morde uma semente de dente-de-leão bem quando o vento enche a penugem.",
            listOf("Solta a semente no alto, cai de olhos fechados e espia para onde ela foi.", "Pega impulso para três saltos antes de soltar a haste.",
                   "Uma lufada inverte o rumo da semente e os dois seguem em sentidos opostos.", "Ele não solta a haste e vai de carona pelo céu."),
            "any", true, 13.0),
        Tale("Língua de mola", T, "Uma jabuticaba rola até o teiú, que experimenta o ar com a língua bifurcada.",
            listOf("Recolhe a língua com a jabuticaba na ponta.", "Cuspe certeiro: a fruta salta para dentro do lago.",
                   "A língua rebate a fruta e o teiú corre atrás dela.", "A fruta quica na testa e rola pelo dorso até a cauda."),
            "summer", false, 12.0),
        Tale("Pula-cauda", T, "Um mico confunde a cauda comprida do teiú com uma corda de pular.",
            listOf("O mico acerta três pulos seguidos.", "Ao sair, o teiú dá uma rasteira no mico, que se levanta de um pulo.",
                   "A cauda dá impulso para o mico montar no teiú.", "O mico passa por baixo da cauda erguida e salta o dorso."),
            "any", false, 14.0),
        Tale("O sopro do dragão", T, "Um teiú espirra numa semente e sopra um jardim de outro mundo.",
            listOf("Um ramo abre quatro flores em fila e se recolhe à passagem do teiú.", "Nasce uma flor enorme que ele leva entre os dentes.",
                   "O sopro solta uma flor alada.", "A semente cai na testa e uma coroa de flores brota nas escamas."),
            "any", true, 15.0),
        Tale("Peteca de ipê", B, "O morcego entra de lado para rebater com a asa uma flor que vem caindo.",
            listOf("Rebate a flor por cima das árvores.", "Passa a flor de uma asa para a outra e a apara com os pés.",
                   "Amortece a queda e deixa a flor boiar no lago.", "Dá duas rebatidas e mergulha por baixo da flor."),
            "dusk", false, 11.0),
        Tale("O outro morcego", B, "O morcego vê o próprio reflexo e desce até quase tocar a água.",
            listOf("Bebe num voo rasante e sobe com gotas no queixo.", "Recua de asas encolhidas sem molhar o queixo.",
                   "Risca a água em três mergulhos rasos.", "Dá uma volta no ar e volta para tocar a água."),
            "night", false, 12.0),
        Tale("Lua de berço", B, "Uma lua pequenina atravessa o voo do morcego e o acolhe na curva.",
            listOf("Adormece e se deixa levar no berço.", "Puxa a lua pela ponta como um balão.",
                   "Devolve a lua ao céu numa cambalhota.", "A lua se divide e cada asa leva uma das pontas."),
            "any", true, 13.0),
        Tale("A última folha", L, "Pendurado num cipó, o bicho-preguiça estica o braço atrás de uma folha solta.",
            listOf("Agarra a folha e mastiga sem pressa.", "A folha pousa bem em cima dos olhos.",
                   "Faz da folha um leque e fecha os olhos com a brisa.", "A folha escapa, faz cócegas no nariz e sai voando com o espirro."),
            "any", false, 18.0),
        Tale("Ponte de um braço só", L, "Um filhote de gambá se põe na ponta dos pés para alcançar a mão da preguiça.",
            listOf("A preguiça ergue o pequeno e lhe dá um balanço.", "A preguiça acena e o pequeno dá dois pulos de despedida.",
                   "O pequeno sobe até o ombro e pega carona.", "A preguiça dá impulso para o filhote saltar longe."),
            "day", false, 17.0),
        Tale("Rede de neblina", L, "A preguiça puxa para junto do cipó uma nuvem do tamanho de um travesseiro.",
            listOf("Solta o cipó e dorme de barriga para cima na nuvem.", "Ergue a nuvem e ganha um chuveirinho de chuva.",
                   "Puxa a nuvem como um cobertor e fecha os olhos.", "Quica na nuvem e, no segundo salto, se agarra ao cipó."),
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

    // At the bank, g ≈ 116 px/s². Heights are offsets from the chord between
    // two *fixed* contacts; a moving support owns the pose only after landing.
    private fun Stage.bankArc(a: Double, b: Double, seconds: Double): Double {
        val dt=(b-a)*seconds
        return flight(a,b,14.5*dt*dt)
    }

    private fun Stage.bankRun(a: Double, distance: Double, speed: Double, seconds: Double): Double {
        val coast=speed*(1-a)*seconds
        return coast*linear(a,1.0)+out(a,distance-coast)
    }

    private fun Stage.bankImpact(x: Double, elapsed: Double) {
        ripple(x,156,elapsed/1.13)
        if(elapsed !in 0.0.. .86) return
        for(i in -2..2) {
            val h=elapsed*(48-6*abs(i)-58*elapsed)
            if(h<0) continue
            val dx=x+(6+12*i)*elapsed
            dot(dx,156-h,'w'); dot(dx,157-h,'l')
        }
    }

    private const val BANK_SEED = ".....ii/...iifi/..iyoi/.ihori/ijjai/.iii"
    private const val BANK_BITE = "..ii/.iyoi/ijai/.ii"
    private fun Stage.pinhao() {
        val k=route
        val dur=tales[0].seconds
        val go=if(k==2) .706 else .664
        val chase=if(k==2) 18*phase(.458,.572) else 0.0
        val x=enter(82.0,.275)+22*linear(.366,.45)+chase+out(go,164.0-chase)
        val walk=stride(.275,go)+if(k==2) hold(.45,.471,.554,.572) else 0.0
        val bite=if(k==0) linear(.536,.636) else 0.0
        val chew=sin(6*PI*bite)
        val flick=if(k==0) 0.0 else arc(.45,.515)
        val chin=1.5*arc(.218,.28)-3*arc(.316,.366)-2*arc(.401,.477)+when(k) {
            0 -> -1.6*arc(.514,.656)+.8*chew
            1 -> arc(.535,.577)-1.6*arc(.63,.674)
            2 -> 2*flick-3.5*arc(.547,.713)
            else -> 2.5*arc(.46,.565)-arc(.587,.635)
        }
        val back=beast(S,x,bankArc(.366,.45,dur),chin=chin,arm=false,walk=walk,
            eyes=bite in .12.. .84 || (k==1 && t in .623.. .65),
            squat=1.5*arc(.327,.366)+1.5*arc(.45,.483))
        val scoop=hold(.371,.45,.45,if(k==0) .53 else .494)
        val grip=1-phase(.28,.35)+if(k==0) hold(.45,.53,.632,.681) else 0.0
        val hx=x+4+3*grip+4*scoop+2*flick
        val hy=back-3-3*grip+5*scoop-6*flick-chew
        limb(x+1,back-5,hx,hy,'o','h')
        if(t<.28 || (k==0 && t>=.45)) {
            if(bite<1) {
                val nx=hx+1; val ny=hy+1
                sprite(nx,ny,if(bite<.38) BANK_SEED else BANK_BITE)
                limb(x+2,back-4,nx+1,ny-1,'j','h')
                dot(hx-1,hy,'f')
            }
            return
        }
        if(t<.45) {
            val q=linear(.28,.45)
            val nx=90+23*q*(1.3-.3*q)
            val ny=142+8*linear(.28,.33)-bankArc(.28,.33,dur)-
                bankArc(.33,.366,dur)-bankArc(.366,.389,dur)
            shadow(nx,BANK,if(ny<146) 3 else 5)
            sprite(nx,ny,BANK_SEED,if(t in .33.. .366) -1 else 1)
        } else when(k) {
            1 -> {
                val crown=back-15-chin
                val q=linear(.45,.556); val r=linear(.556,.63)
                val ny=when {
                    t<.556 -> 150-19*q-bankArc(.45,.556,dur)
                    t<.63 -> 131+r-bankArc(.556,.63,dur)
                    else -> crown
                }
                sprite(x+9-5*q-r,ny,BANK_SEED)
            }
            2 -> {
                val q=linear(.45,.566)
                val elapsed=sec-.566*dur
                val nx=113+43*q
                val ny=150+6*q-bankArc(.45,.566,dur)
                if(elapsed<0) {
                    shadow(nx,150+6*q,(6-(156-ny)*.2).roundToInt())
                    sprite(nx,ny,BANK_SEED)
                } else {
                    // The seed sinks; the ring stays at the point of entry.
                    if(elapsed<.21) sprite(nx+9*elapsed,156+79*elapsed/(1+6*elapsed),BANK_SEED,1,156)
                    bankImpact(nx,elapsed)
                }
            }
            else -> {
                val q=linear(.45,.587)
                val tip=back-10+sin(sec*3)-1.55*sin(x*PI/6)*walk
                val ny=if(t<.587) mix(BANK,137+sin(.587*dur*3),q)-bankArc(.45,.587,dur) else tip
                sprite(x+9-19*q,ny,BANK_SEED)
                if(t>=.587) line(x-13,tip-1,x-9,tip,'h')
            }
        }
    }

    // The curled edges flatten into a deck or unfurl above the two grips.
    private fun Stage.bankBlade(x: Double, bottom: Double, open: Double, tilt: Double) {
        val half=6+(6*open).roundToInt()
        for(i in -half..half) {
            val u=i.toDouble()/half
            val rim=bottom+tilt*u-(4-2*open)*u*u
            val h=when {
                abs(i)==half -> 1
                abs(i)==half-1 -> 3
                i%4==0 -> 7
                i%4==1 -> 6
                else -> 5
            }
            line(x+i,rim,x+i,rim-h,'i')
            if(h>1) line(x+i,rim-1,x+i,rim-h+1,if(i%4==0) 'o' else 'y')
            if(h>=5) {
                dot(x+i,rim-1,'j'); dot(x+i,rim-2,'o')
                if(h==7) dot(x+i,rim-5,'f')
                if(h==6) dot(x+i,rim-3,'j')
            }
        }
        line(x-half-2,bottom-(4-2*open)-tilt+1,x-half,bottom-(4-2*open)-tilt,'i')
    }

    private fun Stage.outono() {
        val k=route
        val dur=tales[1].seconds
        val launch=phase(.457,.532)
        val gust=arc(.532,.761)
        val jump=when(k) {
            0 -> bankArc(.465,.557,dur)
            2 -> 23*phase(.532,.678)+12*gust-8*phase(.76,.95)
            3 -> bankArc(.574,.651,dur)+bankArc(.67,.764,dur)
            else -> 0.0
        }
        val x=enter(98.0,.39)+when(k) {
            0 -> 10*linear(.465,.557)+bankRun(.557,162.0,10/(.092*dur),dur)
            2 -> out(.512,173.0)
            3 -> 9*linear(.527,.574).pow(2)+162*linear(.574,1.0)
            else -> out(.606,173.0)
        }
        val platform=if(k==0) 4*linear(.465,.557) else 0.0
        val chin=2*arc(.264,.422)-2*arc(.422,.48)+when(k) {
            0 -> -2*arc(.545,.64)+1.5*arc(.682,.86)
            1 -> 2*arc(.486,.582)-arc(.586,.625)
            2 -> 2*arc(.479,.571)-2*arc(.616,.789)
            else -> -2*arc(.54,.603)+2*arc(.638,.717)
        }
        val walk=stride(.39,when(k) { 1 -> .606; 3 -> .527; else -> 1.0 })
        val crouch=arc(.43,.465)+when(k) {
            0 -> 1.65*arc(.557,.602)+arc(.627,.734)
            2 -> arc(.49,.532)
            3 -> arc(.54,.574)+arc(.651,.67)+1.5*arc(.764,.797)
            else -> arc(.568,.61)
        }
        val back=beast(S,x,jump,chin=chin,ground=BANK-platform,arm=false,
            eyes=t in .433.. .476,walk=walk,squat=crouch)
        val grab=hold(.385,.448,.45,.508)
        val hand=if(k==1) arc(.545,.627) else 0.0
        val balance=if(k==0) hold(.45,.52,.849,.98) else 0.0
        val reach=x+4+4*grab+5*balance+5*hand
        val high=back-4-4*grab-10*hand-balance*(3+2*sin(sec*4))
        if(k!=2 || t<.45) limb(x+1,back-5,reach,high,'o','h')
        if(t<.45) {
            val u=arc(.06,.45)
            bankBlade(enter(106.0,.45,.02,256.0)+6*sin(sec*3.7)*u,
                move(99.0,138.0,.06,.45)+8*sin(sec*3.3)*u,
                (.6+.35*sin(sec*5))*u,3*sin(sec*3)*u)
            return
        }
        when(k) {
            0 -> {
                val q=linear(.45,.557)
                val tx=if(t<.557) 106+2*q-2.7*sin(PI*q) else x
                shadow(tx,BANK,(17*phase(.45,.538)).roundToInt())
                bankBlade(tx,138+12*phase(.45,.538),phase(.45,.55),-arc(.45,.557))
            }
            1 -> {
                val q=phase(.45,.571)
                bankBlade(mix(106.0,x+3,q),mix(138.0,back-15-chin,q)-12*arc(.45,.571),
                    .22*q,2*arc(.45,.571)-hand)
            }
            2 -> {
                val cx=mix(106.0,x+2,launch)
                val cy=mix(138.0,back-17,launch)
                val spread=phase(.484,.575)
                val tilt=2*arc(.539,.706)-2*arc(.706,.937)
                for(d in -1..1 step 2) {
                    val slot=d*(2+5*spread)
                    val elbow=if(d>0) x+1+8*launch else x-1
                    if(d>0) limb(x+1,back-5,elbow,back-5,'o')
                    limb(elbow,back-5,cx+slot,cy-1+tilt*slot/12,'o','h')
                }
                bankBlade(cx,cy,spread,tilt)
            }
            else -> {
                val caught=phase(.45,.56)
                val beat=sin(x*PI/6)*walk*(1-(jump/5).coerceIn(0.0,1.0))
                val tuft=back-10+sin(sec*3)-1.55*beat-2*min(1.0,jump/5)
                if(t<.764) {
                    bankBlade(mix(106.0,x-10,caught),mix(138.0,tuft,caught)-16*arc(.45,.56),
                        .27*arc(.45,.56),-2*caught)
                } else {
                    val u=linear(.764,1.0)
                    val loose=107+162*(.764-.574)/(1-.574)
                    val bob=sin(loose*PI/6)
                    val sy=137-1.15*abs(bob)+sin(.764*dur*3)-1.55*bob
                    bankBlade(mix(loose-10,-28.0,.35*u+.65*run(u)),sy-33*phase(.764,.903)-6*sin(4*PI*u),
                        .68*abs(sin(3*PI*u)),-2*cos(5*PI*u))
                }
            }
        }
    }

    private fun Stage.ipe() {
        val k=route
        val dur=tales[2].seconds
        val ride=k==0 || k==3
        val seed=enter(101.0,.28)
        val yank=if(k==1) phase(.557,.628) else 0.0
        val carry=if(k==1) out(.676,169.0) else 0.0
        val root=seed+9+carry
        val retract=if(k==1) 0.0 else phase(.696,.858)
        val height=(12*phase(.351,.485)+14*phase(.501,.564))*(1-retract)
        val base=BANK-8*yank
        val blow=if(k==2) hold(.536,.592,.592,.642) else 0.0
        // Let the flower clear the feet before following it along the bank.
        val watch=if(k==2) arc(.592,.8) else 0.0
        // The bow straightens fastest at release. The passenger leaves tangent
        // to its last stroke; only the empty stem recoils afterwards.
        val bend=if(k!=3) 0.0 else when {
            t<.626 -> phase(.557,.626)
            t<.655 -> cos(.5*PI*linear(.626,.655))
            else -> 0.0
        }
        val recoil=when(k) {
            0 -> 2*arc(.6,.666)
            1 -> -3*arc(.578,.67)-2*phase(.676,.772)
            2 -> 5*blow
            else -> 5*arc(.655,.691)-2*arc(.691,.735)
        }
        val tip=root-12*bend+recoil
        val bud=base-height+17.5*bend
        val earth=hold(.293,.343,.56,.666)
        if(earth>0) {
            val r=4*earth
            line(110-r,BANK,110+r,BANK,'k')
            line(110-r*.65,BANK-earth,110+r*.65,BANK-earth,'j')
        }
        if(height>0) {
            val knee=root-17*bend+.22*recoil
            val mid=(bud+base)*.5+2*bend
            for(i in -1..1) {
                val c=when(i) { -1 -> 'm'; 0 -> 'g'; else -> 'i' }
                line(root+i,base,knee+i,mid,c); line(knee+i,mid,tip+i,bud,c)
            }
            val leaf=((height-5)/12).coerceIn(0.0,1.0)
            if(leaf>0) for(d in -1..1 step 2) {
                val node=mid-1+d
                for(i in 1..(8*leaf).roundToInt()) {
                    val ly=node-round(i*i/18.0)
                    line(knee+i*d,ly-1,knee+i*d,ly+1,'i')
                    dot(knee+i*d,ly,if(i%3==0) 'm' else 'g')
                }
            }
            if(yank>0) for(i in -1..1) line(root,base,root+i*3*yank,base+4*yank,'j')
        }
        if(k==2 && t>=.592) {
            // A gust peels off the corolla. Drag, not a second jump, slows its fall.
            val drift=linear(.592,.991)
            val fx=115+90*drift+59*run(linear(.803,.991))+3*sin(6*PI*drift)
            val fy=126-13*arc(.592,.729)+29*phase(.681,.842)-6*arc(.842,.985)
            if(fy>142) reflect(fx,156,(8*min(1.0,(fy-142)/12)).roundToInt())
            sprite(fx,fy,BLOOM,if(drift in .28.. .71) -1 else 1)
        } else if(height>3) {
            val open=((height-3)/8).coerceIn(0.0,1.0)
            sprite(tip,bud+2+8*(1-open),BLOOM,1,(bud+2).roundToInt())
        }
        val leap=if(k==3) .655 else .6
        val land=if(k==3) .752 else .694
        val step=if(ride) linear(.45,.501) else 0.0
        val throwX=if(k==3) 6*PI*(land-leap)/.029 else 41.0
        val air=linear(leap,land)
        val x=when {
            ride -> seed+9*step-12*bend+throwX*air+
                bankRun(land,158-throwX,throwX/((land-leap)*dur),dur)
            k==1 -> seed+carry
            else -> seed-5*arc(.45,.556)+out(.71,165.0)
        }
        val deck=when {
            !ride -> BANK
            t<.501 -> BANK-17*step
            t<leap -> bud-5
            else -> 119+31*air
        }
        val up=if(ride) bankArc(.45,.501,dur)+bankArc(leap,land,dur) else 0.0
        val tickle=arc(.39,.484)
        val crouch=arc(.411,.45)+when {
            ride -> arc(.501,.533)+1.5*arc(leap-.035,leap)+1.8*arc(land,land+.034)
            k==1 -> 1.5*arc(.509,.586)
            else -> blow
        }
        val walk=when {
            ride -> stride(.28,land-.012)
            k==1 -> stride(.28,.676)
            else -> stride(.28,.71)+arc(.45,.556)
        }
        val back=beast(S,x,up,ground=deck,chin=-3*arc(.251,.35)+2*tickle+blow+2*arc(.484,.563)+2.5*watch,
            eyes=tickle>.72 || (k==1 && t in .556.. .615),arm=false,squat=crouch,walk=walk)
        val grip=1-phase(.335,.401)+if(k==1) phase(.476,.54) else 0.0
        val wrist=if(k==1) phase(.505,.547) else 0.0
        val hy=mix(back-4+5*arc(.26,.353),base-6,wrist)-3*tickle
        val hx=x+4+5*grip+3*blow+2*watch
        limb(x+1,back-4,hx,hy,'o','h')
        if(t<.357) sprite(seed+9,mix(hy+1,BANK+7,phase(.288,.357)),BANK_SEED,1,150)
        if(wrist>0) limb(x+1,back-5,x+3+6*wrist,back-4-4*wrist,'j','f')
    }

    // The seams turn with the ball, the highlight stays on the lit side.
    private fun Stage.bankBall(x: Double, bottom: Double, angle: Double, squash: Boolean, clip: Int=233) {
        val cx=x.roundToInt(); val y=bottom.roundToInt()
        val h=5
        val w=if(squash) 6 else 5
        val c=cos(angle); val s=sin(angle)
        for(j in -h..h) {
            // One row yields at the equator. Two would snap the top up
            // five pixels in one 30 Hz frame at the first rebound.
            val row=y-h+j+if(squash && j<0) 1 else 0
            if(row>clip) continue
            val r=when(abs(j)) { h -> 2; h-1 -> w-2; h-2 -> w-1; else -> w }
            for(i in -r..r) {
                val col=when {
                    abs(i)==r || abs(j)==h -> 'i'
                    i*c+j*s>1.3 -> if(j>2) 'a' else 'r'
                    j*c-i*s>1.3 -> if(j>2) 'n' else 'b'
                    j>2 -> 'c'
                    else -> 'w'
                }
                dot(cx+i,row,col)
            }
        }
        if(y-h-2<=clip) dot(cx-2,y-h-2,'w')
    }

    private fun Stage.bola() {
        val k=route
        val dur=tales[3].seconds
        val hop=if(k==2) bankArc(.45,.586,dur) else 0.0
        val turn=if(k==2) phase(.592,.69) else 0.0
        val follow=when(k) { 0 -> .707; 1 -> .669; 2 -> .683; else -> .694 }
        val x=enter(96.0,.381)+when(k) {
            0 -> -3*arc(.597,.673)+out(follow,169.0)
            1 -> 14*phase(.47,.567)+out(follow,155.0)
            2 -> 5*linear(.45,.586)-out(follow,133.0)
            else -> 24*phase(.489,.612)+out(follow,145.0)
        }
        val walk=stride(.381,follow)+when(k) {
            1 -> hold(.47,.485,.55,.567)
            3 -> hold(.489,.508,.594,.612)
            else -> 0.0
        }
        val chin=-2.7*arc(.406,.47)+when(k) {
            0 -> 3*arc(.47,.56)-2*arc(.569,.633)+2*arc(.637,.718)
            1 -> 2.5*arc(.47,.539)+arc(.548,.586)+2*arc(.586,.667)
            2 -> -2*arc(.474,.571)
            else -> 3*arc(.47,.552)-3*arc(.576,.701)
        }
        val squat=arc(.416,.45)+when(k) {
            0 -> 1.65*arc(.597,.643)
            2 -> 1.6*arc(.586,.623)
            else -> 0.0
        }
        val back=beast(Q,x,hop,chin=chin,walk=walk,turn=turn,squat=squat,
            eyes=k==3 && t in .574.. .601,paw=1.5*arc(.407,.45))
        if(abs(1-2*turn)<.54) sprite(x+9*(1-2*turn),back-4-chin,
            ".iii...iii/.ijiiiiiji/ijjjhhjjjii/ijffjjjffji/ijkkiiiikki/.ijhfffhji/..iwwwwii/...ikkii/....ii")
        val bx: Double
        val by: Double
        // The underpass keeps the inbound velocity. The other three paths
        // change direction only when the left panel reaches the muzzle.
        if(t<.47 || k==2) {
            bx=115+314*(.47-t)
            by=if(t<.47) BANK-bankArc(.0,.141,dur)-bankArc(.141,.261,dur)-
                bankArc(.261,.361,dur)-bankArc(.361,.47,dur)-5*linear(.361,.47)
            else 145+5*linear(.47,.4766)-bankArc(.47,.4766,dur)-bankArc(.4766,.539,dur)-
                bankArc(.539,.581,dur)-bankArc(.581,.609,dur)
        } else when(k) {
            0 -> {
                val sway=sin(.597*dur*3-4)
                val tx=87-2*sway; val ty=127+1.3*sway
                bx=mix(115.0,tx,linear(.47,.597))+180*linear(.597,1.0)
                by=mix(145.0,ty,linear(.47,.597))-bankArc(.47,.597,dur)+
                    (BANK-ty)*linear(.597,.72)-bankArc(.597,.72,dur)-bankArc(.72,.809,dur)-
                    bankArc(.809,.869,dur)-bankArc(.869,.91,dur)-bankArc(.91,.937,dur)
            }
            1 -> {
                bx=115+9*linear(.47,.567)+151*linear(.567,1.0)
                by=145-7*linear(.47,.567)-bankArc(.47,.567,dur)+12*linear(.567,.691)-
                    bankArc(.567,.691,dur)-bankArc(.691,.779,dur)-bankArc(.779,.84,dur)-
                    bankArc(.84,.882,dur)-bankArc(.882,.91,dur)
            }
            else -> {
                val u=linear(.47,.58)
                bx=115+40*u
                by=145+11*u-bankArc(.47,.58,dur)
                if(t>=.58) {
                    val dt=sec-.58*dur
                    val drift=linear(.58,1.0)
                    val fx=bx+110*drift*(1.36-.36*drift)
                    val sink=4*(1-exp(-4*dt))+7.9*sin(8*dt)*exp(-2.3*dt)
                    val level=156+4*phase(.58,.754)
                    reflect(fx,level,10)
                    bankBall(fx,level+sink,bx*.2+2.3*(1-exp(-dt)),false,level.roundToInt())
                    bankImpact(bx,dt)
                    return
                }
            }
        }
        val floor=if(k==3) 150+6*linear(.47,.58) else BANK
        shadow(bx,floor,(9-(floor-by)*.21).roundToInt().coerceIn(0,9))
        val flat=when(k) { 0 -> .937; 1 -> .91; 2 -> .609; else -> .47 }
        val press=if(t<.47) t in .141.. .145 || t in .261.. .265 || t in .361.. .365
            else by>=149.3 && t<flat
        if(k==3 && by>144 && t>.55) reflect(bx,156,((by-144)*.83).roundToInt())
        bankBall(bx,by,bx*.2,press)
    }

    private fun Stage.cheiro() {
        val k=route
        val dur=tales[4].seconds
        val shirk=arc(.457,.52)
        val spring=if(k==3) bankArc(.52,.626,dur) else 0.0
        val sneeze=if(k==1) 4*arc(.45,.497)-3.6*arc(.497,.542) else 0.0
        val seat=if(k==2) 1.65*arc(.579,.623) else 0.0
        val x=enter(103.0,.397)+when(k) {
            0 -> out(.627,163.0)
            1 -> -3*arc(.457,.526)+out(.658,163.0)
            2 -> out(.649,163.0)
            else -> -4*shirk+52*linear(.52,.626)+bankRun(.626,111.0,52/(.106*dur),dur)
        }
        val chin=-1.5*arc(.32,.406)+1.2*arc(.406,.45)+sneeze+when(k) {
            0 -> -2*arc(.456,.528)+3*arc(.53,.61)
            1 -> -2*arc(.544,.614)
            2 -> 2*arc(.45,.537)-2*arc(.579,.636)
            else -> -2*shirk+2*arc(.52,.604)
        }
        val strideQ=when(k) {
            0 -> stride(.397,.627)
            1 -> stride(.397,.658)+arc(.457,.526)
            2 -> stride(.397,.649)
            else -> stride(.397,.61)+shirk
        }
        val crouch=seat+when(k) {
            0 -> arc(.473,.542)
            1 -> arc(.497,.552)
            2 -> 1.4*arc(.485,.579)
            else -> 1.5*shirk+1.65*arc(.626,.663)
        }
        val back=beast(Q,x,spring,chin=chin,eyes=abs(sneeze)>2 || seat>1,
            squat=crouch,walk=strideQ,paw=if(k==1) 5*arc(.55,.633) else 0.0)
        if(k==1 && t in .497.. .545) {
            val q=linear(.497,.545)
            val puff=4*sin(PI*q)
            for(i in -1..1) {
                val xx=x+15+10*q
                val yy=back-7-chin+4*i*q
                if(puff>1.5*abs(i)) line(xx,yy,xx+puff,yy+i*puff*.55,'w')
            }
        }
        val other=enter(127.0,.397,.0,260.0)
        val px=when(k) {
            0 -> other+3*phase(.45,.477)-63*linear(.477,.604)-bankRun(.604,87.0,63/(.127*dur),dur)
            1 -> other+21*linear(.505,.581)+bankRun(.581,116.0,21/(.076*dur),dur)
            2 -> if(t<.579) other-24*linear(.49,.579) else x
            else -> other-out(.608,149.0)
        }
        val spin=when(k) { 1 -> phase(.511,.57); 2 -> phase(.503,.568); else -> 0.0 }
        val hop=when(k) {
            0 -> bankArc(.477,.604,dur)
            1 -> bankArc(.505,.581,dur)
            2 -> bankArc(.49,.579,dur)
            else -> 0.0
        }
        val ground=if(k!=2) BANK else if(t<.579) BANK-11*linear(.49,.579) else back-8
        val kneel=when(k) {
            0 -> arc(.45,.477)+1.5*arc(.604,.644)
            1 -> arc(.488,.505)+arc(.581,.622)
            2 -> arc(.45,.49)+1.3*arc(.579,.633)+.65*phase(.633,.667)
            else -> 1.65*arc(.506,.6)
        }
        val strideP=when(k) {
            0 -> stride(.397,.59)+arc(.45,.477)
            1 -> stride(.397,.567)
            2 -> stride(.397,1.0)
            else -> stride(.397,.608)
        }
        val look=arc(.327,.401)-arc(.401,.449)+when(k) {
            0 -> 2*arc(.451,.531)
            1 -> 2*arc(.49,.544)
            2 -> arc(.468,.545)-1.5*arc(.612,.707)
            else -> -2*arc(.503,.561)+2*arc(.561,.637)
        }
        beast(P,px,hop,-1,turn=spin,chin=look,lead=false,ground=ground,
            eyes=(k==3 && t in .525.. .577) || (k==1 && t in .497.. .53),
            squat=kneel,walk=strideP)
    }

    private const val SIDE_CUP = "iii/iwriii/irwrrwiii/iawrwwwri/iawrwccri/iawrwccri/irwrrciii/iwriii/iii"
    private val bankCupRows=SIDE_CUP.split('/')
    private fun Stage.bankCup(x: Double, bottom: Double, angle: Double=0.0) {
        if(angle==0.0) {
            sprite(x,bottom,SIDE_CUP)
            // The dent travels around the rim, not end over end on the path.
            dot(x-3,bottom-4+3*sin((x-119)/4),'w')
            return
        }
        val c=cos(angle); val s=sin(angle)
        val cx=x.roundToInt(); val cy=bottom.roundToInt()-4
        for(i in -6..6) for(j in -6..6) {
            val row=(c*j-s*i).roundToInt()+4
            val col=(c*i+s*j).roundToInt()+4
            if(row in bankCupRows.indices && col in bankCupRows[row].indices)
                dot(cx+i,cy+j,bankCupRows[row][col])
        }
    }

    private fun Stage.copo() {
        val k=route
        val dur=tales[5].seconds
        val go=when(k) { 0 -> .642; 2 -> .589; else -> .68 }
        val x=enter(103.0,.387)+out(go,163.0)
        val walk=stride(.387,go)
        val beat=sin(x/13*2*PI)*walk
        val push=if(k==2) phase(.515,.589) else 0.0
        val shake=2.4*sin((t-.407)*130)*arc(.407,.478)
        val catch=if(k==1 || k==3) arc(.626,.669) else 0.0
        val thrust=-6*phase(.321,.387)+2*phase(.391,.412)+6*phase(.477,.515)+shake
        val chin=mix(thrust,-6-1.15*abs(beat),push)+when(k) {
            0 -> 2*arc(.515,.582)-2*phase(.57,.634)
            1 -> 1.8*arc(.515,.571)-2*phase(.572,.626)-catch+1.5*arc(.666,.769)
            2 -> 0.0
            else -> 2*arc(.515,.58)-2*phase(.559,.629)-arc(.617,.692)
        }
        val back=beast(Q,x,chin=chin,eyes=t in .403.. .481 || catch>.65,walk=walk,
            squat=1.4*catch,paw=4*arc(.403,.503))
        val nose=back-3-chin
        if(t<.515 || k==2) {
            val cx=if(t<.515) enter(119.0,.391,.0,259.0) else x+16+3*push
            val cy=mix(BANK,nose,phase(.387,.401))
            shadow(cx,BANK,(7-(BANK-cy)*.78).roundToInt().coerceIn(0,7))
            bankCup(cx,cy)
        } else if(k==0) {
            val q=linear(.515,.624)
            val cx=119+39*q+bankRun(.624,106.0,39/(.109*dur),dur)
            val cy=142+8*q-bankArc(.515,.624,dur)-bankArc(.624,.684,dur)-bankArc(.684,.717,dur)
            shadow(cx,BANK,(7-(BANK-cy)*.78).roundToInt().coerceIn(0,7))
            bankCup(cx,cy,if(q<1) 2*PI*q else 0.0)
        } else {
            val q=linear(.515,.626)
            val sway=sin(3*sec-4+.55*beat)
            val at=sin(3*dur*.626-4)
            val tx=if(k==1) 110.0 else 92-2*at
            val ty=if(k==1) 135.0 else 127+1.3*at
            val cx=if(q<1) mix(119.0,tx,q) else if(k==1) x+7 else x-11-2*sway
            val cy=if(q<1) mix(142.0,ty,q)-bankArc(.515,.626,dur)
                else if(k==1) back-12-chin else back-20+1.3*sway+catch
            bankCup(cx,cy,-PI*.5*q)
        }
    }

    // Height above the straight chord, not above the higher of the two supports.
    // Keep the endpoints fixed even if the palm or deck moves after the catch.
    private fun Stage.bankLoft(a: Double, b: Double): Double {
        if(t<=a || t>=b) return 0.0
        val duration=sec/t
        return 57.5*((t-a)*duration)*((b-t)*duration)
    }

    private fun Stage.bankLoad(a: Double, b: Double) =
        1.65*hold(a-.038,a-.016,a-.013,a)+1.9*hold(b,b+.011,b+.014,b+.044)

    private fun Stage.casca() {
        val k=route
        val slip=if(k==1) hold(.464,.536,.569,.61) else 0.0
        val grab=if(k==3) phase(.45,.47) else 0.0
        val lift=if(k==3) phase(.491,.594) else 0.0
        val squash=if(k==2) phase(.51,.535) else 0.0
        val x=enter(98.0,.418)+when(k) {
            0 -> 33*linear(.455,.58)+out(.627,150.0)
            1 -> 17*(1-(1-linear(.464,.559)).pow(2))+19*linear(.596,.694)+out(.711,148.0)
            2 -> -7.2*linear(.45,.51)-3*(1-(1-linear(.51,.545)).pow(2))+out(.553,184.0)
            else -> out(.631,177.0)
        }
        val jump=when(k) {
            0 -> bankLoft(.455,.58)
            1 -> bankLoft(.596,.694)
            2 -> bankLoft(.45,.51)
            else -> 0.0
        }
        val peel=110-320*(t-.45)
        val push=if(k==2) arc(.545,.646)-arc(.646,.738) else 0.0
        val dip=arc(.337,.441)+grab*(1-lift)
        val land=when(k) {
            0 -> 1.9*hold(.58,.591,.594,.624)
            1 -> bankLoad(.596,.694)*(1-slip)
            2 -> 1.3*arc(.51,.556)+abs(push)
            else -> 1.5*grab*(1-lift)
        }
        val deck=if(k==2) 6*linear(.45,.51)-3*squash else 0.0
        val go=when(k) { 0 -> .627; 1 -> .711; 2 -> 1.0; else -> .631 }
        val back=beast(M,x,jump,chin=-3*dip+1.6*arc(.473,.56)*(1-grab),roll=slip,
            eyes=slip>.58,ground=BANK-deck,walk=stride(.418,go),arm=false,
            squat=1.65*hold(.403,.428,.43,.45)+land)
        val px=when {
            t<.45 || k==0 -> peel
            k==1 -> {
                val q=linear(.464,.927)
                max(105.52,peel)+158*q*(1.3-.3*q)
            }
            k==2 -> if(t<.51) peel else x
            else -> mix(max(103.6,peel),x+10,lift)
        }
        val py=mix(BANK,back-1-5*arc(.523,.649),lift)
        val spread=when(k) {
            0 -> arc(.456,.592)
            1 -> arc(.464,.535)+arc(.596,.702)
            2 -> hold(.45,.522,.763,.89)
            else -> 0.0
        }
        // Brace against the path, or open both arms to counter the skid.
        if(spread>0) limb(x-1,back-5,x-2-6*spread,back-3-5*spread,'s','h')
        val reach=arc(.406,.494)*(1-grab)
        val wx=mix(x+3+3*reach+5*spread-4*push,x-6,slip)
        val wy=mix(back-2-6*spread+2*push,BANK-1-jump,slip)
        val hx=mix(wx,px,grab); val hy=mix(wy,py-7,grab)
        limb(x+1,back-5,hx,hy,'j','h')
        if(lift<.95) shadow(px,BANK,(9*(1-lift)).roundToInt())
        if(squash<.44) {
            sprite(px,py,PEEL)
            if(grab>.94) line(hx-1,hy+1,hx+1,hy+1,'h')
        } else {
            // The two halves curl up at opposite ends under the planted soles.
            for(d in -1..1 step 2) {
                val tip=x+d*(5+2*squash+push*d)
                val top=147-2*max(0.0,d*push)
                line(x,149,tip,149,'i'); line(x,150,tip-d,150,'i')
                line(tip-d,149,tip+d,top,'i'); line(x,148,tip-d,148,'i')
                line(x,149,tip-d,149,'y'); line(tip-d,148,tip,top,'o')
                dot(tip,top-1,'i')
            }
        }
    }

    private fun Stage.laranja() {
        val k=route
        val dive=k==3
        val receive=when(k) { 1 -> .639; 2 -> .635; 3 -> .63; else -> 1.1 }
        val x=enter(96.0,.352)+if(dive) 44*linear(.59,.67)+out(.692,140.0) else out(.695,184.0)
        val jump=if(dive) bankLoft(.59,.67) else 0.0
        val dip=arc(.337,.39)
        val look=hold(.294,.394,.568,.645)
        val wave=if(k==0) arc(.52,.676)*sin(2*PI*linear(.52,.676)) else 0.0
        val back=beast(M,x,jump,chin=2*look-dip+wave,arm=false,walk=stride(.352,.695),
            squat=1.5*dip+if(dive) bankLoad(.59,.67) else 0.0)
        // At release and at a standing catch the palm is at (106,137).
        val raised=hold(.37,.411,.653,.715)
        val follow=arc(.411,.493)
        val soften=arc(receive,receive+.046)
        val mx=x+10-2*dip+2*follow-2*soften-3*wave
        val my=back-3-7*raised+2*dip-3*follow+3*soften-3*wave
        limb(x+1,back-5,mx-2,my,'j','h')
        line(mx-2,my+1,mx+1,my+1,'i'); line(mx-2,my,mx+1,my,'h')

        // Sweep in from above the arc; give at the ankles, then spread the claws.
        val split=if(k==2) phase(.525,.567) else 0.0
        val sling=if(k==1) hold(.515,.551,.557,.597) else 0.0
        val miss=if(dive) phase(.521,.60) else 0.0
        val away=if(dive) .612 else .576
        val bx=enter(158.0,.394,.0,265.0)-16*phase(.39,.49)-14*miss+out(away,150.0)
        // Meet the fruit while still descending. Brake through the extra 3.7 px
        // rather than stop at the grip and immediately drop again.
        val descent=20/.84375 // phase(.445,.505) == .84375 at contact
        val by=96+descent*phase(.445,.505)-(descent-20)*phase(.505,.525)-17.175*miss-
            (if(dive) 6 else 20)*phase(away,away+.18)+1.6*cos(sec*5)*(1-hold(.37,.43,.614,.708))
        val high=hold(.418,.451,.479,.511)+if(k==1 || k==2) hold(.52,.546,.589,.62) else 0.0
        val stroke=beat()*(.83-.17*hold(.377,.481,.615,.717))
        bat(bx,by,false,stroke=mix(stroke,.86,high),bank=.55*high-.45*arc(.627,.731))
        val grip=bx-5*hold(.429,.49,.49,.519)-8*sling
        val release=when(k) { 1 -> .551; 2 -> .567; 3 -> .60; else -> 1.1 }
        val open=phase(release,release+.027)
        val spread=2+4*split+2*(1-split)*open+2*arc(.431,.49)
        for(d in -1..1 step 2) {
            val tx=grip+d*spread
            val ty=by+3-open*(if(k==2 && d>0) 0 else 2)
            line(bx+d,by-1,tx,ty,'i'); line(bx+d,by,tx,ty+1,'h')
            dot(tx-d,ty+1,'f')
        }
        val half=".iii/iyffi/ioyyi/iofwi/ioyyi/iyffi/.iii"
        if(t<.411) sprite(mx,my,ORANGE)
        else if(t<.49) {
            val q=linear(.411,.49)
            sprite(106+31*q,137-11*q-bankLoft(.411,.49),ORANGE)
        } else if(k==2 && t>=.525) {
            sprite(grip+spread,by+10,half)
            if(t<release) sprite(grip-spread,by+10,half,-1)
            else if(t<receive) {
                val q=linear(release,receive)
                sprite(136-30*q,126+11*q-bankLoft(release,receive),half,-1)
            } else sprite(mx-1,my,half,-1)
        } else if(t<release) sprite(grip,by+10,ORANGE)
        else if(t<receive) {
            if(dive) {
                // Claws open at rest. The fruit drops 10.143 px in .42 s.
                val dt=sec-8.4
                sprite(128,108.825+57.5*dt*dt,ORANGE)
            } else {
                val q=linear(release,receive)
                sprite(134-28*q,126+11*q-bankLoft(release,receive),ORANGE)
            }
        } else sprite(mx,my,ORANGE)
        if(t<.411 || t>=receive) {
            line(mx-3,my-1,mx-1,my,'h'); dot(mx+1,my,'f')
        }
    }

    private fun Stage.sunBand(x: Double, y: Double, r: Int, h: Int, spin: Double, front: Boolean) {
        // Scan columns between nested ellipses. The inner ink stays with the metal.
        for(i in -r-1..r+1) {
            val outer=(h+1)*sqrt(max(0.0,1.0-i.toDouble()*i/((r+1)*(r+1))))
            val inner=(h-1)*sqrt(max(0.0,1.0-i.toDouble()*i/((r-1)*(r-1))))
            if(!front) {
                line(x+i,y-outer,x+i,y-inner,'y')
                if(abs(i)<r-1) dot(x+i,y-inner+1,'i')
            }
            line(x+i,y+inner,x+i,y+outer,'o')
            if(abs(i)<r-1) dot(x+i,y+inner,'y')
        }
        val sx=x+r*cos(spin); val sy=y+h*sin(spin)
        if(!front || sy>=y) {
            rect(sx-1,sy-1,3,3,'w'); dot(sx,sy,'y')
        }
    }

    private fun Stage.ring(x: Double, y: Double, radius: Double, spin: Double) {
        val r=radius.roundToInt()
        sunBand(x,y,r,r,spin,false)
    }

    private fun Stage.aro() {
        val k=route
        val wheel=enter(110.0,.437,.0,265.0)
        val climb=if(k==0) phase(.45,.537) else 0.0
        val shrink=if(k==2) phase(.473,.639) else 0.0
        val crown=if(k==2) phase(.56,.645) else 0.0
        val hook=if(k==3) phase(.472,.578) else 0.0
        val fly=if(k==3) 24*phase(.577,.761)+3*arc(.739,.931) else 0.0
        val jump=if(k==1) bankLoft(.473,.596) else 0.0
        val go=when(k) { 0 -> .542; 1 -> .63; 2 -> .669; else -> .562 }
        val x=enter(97.0,.415)+when(k) {
            0 -> 14*climb+out(go)
            1 -> 44*linear(.473,.596)+out(go,145.0)
            else -> out(go,186.0)
        }
        val rx=when(k) {
            0 -> wheel+out(go)
            1 -> wheel-144*linear(.473,.881)
            2 -> mix(wheel,x+2,shrink)
            else -> mix(wheel,x+2+3*sin((t-.578)*23),hook)
        }
        val gaze=1.5*arc(.29,.433)+if(k==2) 2*arc(.46,.627) else 0.0
        val load=arc(.413,.45)+when(k) {
            0 -> 1.3*arc(.45,.532)
            1 -> bankLoad(.473,.596)
            2 -> 1.6*arc(.643,.678)
            else -> 1.65*hold(.435,.457,.46,.473)+1.5*arc(.52,.577)
        }
        val pace=stride(.415,go)*(1-hook)+if(k==0) arc(.45,.54) else 0.0
        val bob=1.15*abs(sin(x*PI/6))*pace
        val ry=mix(136.0,130.0-bob+load,shrink)-17*arc(.458,.644)*(if(k==2) 1 else 0)-20*hook-fly
        val r=(13-8*shrink).roundToInt(); val h=(r-3*crown).roundToInt()
        val spin=mix((rx-110)/14+2.55,PI*.5,shrink)+2.1*hook
        shadow(rx,BANK,(14*(1-(136-ry)/25).coerceIn(0.0,1.0)).roundToInt())
        if(crown==0.0) ring(rx,ry,r.toDouble(),spin) else sunBand(rx,ry,r,h,spin,false)
        // The head passes in front of the far rim. Draw the near lip only at the feet/crown.
        val back=beast(M,x,fly+jump,chin=gaze,ground=BANK-2*climb,arm=false,
            eyes=k==2 && t in .638.. .66,squat=load,walk=pace)
        if(climb>.86 || crown>.75) sunBand(rx,ry,r,h,spin,true)
        if(crown>.18) for(i in -1..1) {
            val cx=rx+4*i; val top=ry-(5-abs(i))*crown
            line(cx,ry+1,cx+i,top,'o'); dot(cx+i,top,'y'); dot(cx+i,top-1,'w')
        }
        val feel=phase(.36,.431)
        if(k==3 && t>=.45) {
            // Both hands traverse the same rim before its upward pull takes the feet away.
            for(d in -1..1 step 2) {
                val a=mix(2.58,PI*.5-d*.57,phase(.45,.545))
                val hand=rx+13*cos(a); val high=ry+13*sin(a)
                val elbow=x+1+d*(2+5*hook)
                limb(x+d,back-5,elbow,back-4-6*hook,'j')
                limb(elbow,back-4-6*hook,hand,high,'j','h')
                line(hand-1,high-1,hand+1,high-1,'f')
            }
        } else {
            val touch=feel*(1-phase(.45,.484))
            val reach=when(k) { 1 -> arc(.473,.596); 2 -> arc(.476,.634); else -> 0.0 }
            val step=sin(x*PI/6)*pace
            limb(x+1,back-5,mix(x+4+3*reach-step*2,99.0,touch),
                mix(back-3-8*reach-step,143.0,touch),'j','h')
        }
    }

    private fun Stage.filhote() {
        val k=route
        val sniff=if(k==3) hold(.45,.535,.58,.635) else 0.0
        val turn=if(k==3) hold(.291,.398,.588,.655) else hold(.291,.398,.45,.51)
        val go=when(k) { 0 -> .657; 1 -> .718; 2 -> .709; else -> .691 }
        val answer=if(k==1) 14*linear(.485,.541)+9*linear(.605,.65) else 0.0
        val hop=if(k==1) bankLoft(.485,.541)+bankLoft(.605,.65) else 0.0
        val crouch=when(k) {
            0 -> 1.4*arc(.516,.587)+1.4*arc(.598,.634)
            1 -> bankLoad(.485,.541)+bankLoad(.605,.65)
            2 -> 1.3*arc(.568,.602)+1.2*arc(.63,.669)
            else -> 1.7*arc(.588,.658)
        }
        val x=enter(109.0,.332)+answer-13*sniff+out(go,172.0)
        val spring=linear(.602,.622)
        val pull=if(k==2) -5*phase(.463,.537)+10*spring*spring+3*arc(.622,.651)-5*phase(.646,.704) else 0.0
        val pace=stride(.332,go)+if(k==3) arc(.45,.535)+arc(.58,.635) else 0.0
        val back=beast(G,x,hop,turn=turn,chin=-2*arc(.353,.45)-5*sniff+1.6*arc(.65,.712),
            eyes=sniff>.87,walk=pace,squat=crouch,tailLift=pull)
        val kid=enter(78.0,.441,.124,-14.0)
        val steps=stride(.441,go)
        val listen=1.2*arc(.379,.46)
        when(k) {
            0 -> {
                // The mother yields under the landing. Both backs then share one gait.
                val cx=kid+7*phase(.457,.518)+22*linear(.532,.598)+out(go,172.0)
                val cy=if(t<.598) BANK-11*linear(.532,.598)-bankLoft(.532,.598) else back-8
                cub(cx,cy,steps=steps*(1-phase(.45,.46))+arc(.457,.518),carried=t>=.598,
                    stand=listen-.8*arc(.513,.532)-.8*arc(.598,.625))
                if(t>=.598) line(cx+2,cy-3,cx+4,cy,'h')
            }
            1 -> {
                // Copy both bounds three quarters of a second late, including the knee dip.
                val u=bankLoft(.535,.591)+bankLoft(.655,.70)
                val cx=kid+19*linear(.535,.591)+13*linear(.655,.7)+out(go,172.0)
                cub(cx,BANK-u,steps=steps,stand=listen+.9*arc(.478,.514)-
                    .45*(bankLoad(.535,.591)+bankLoad(.655,.70)))
            }
            2 -> {
                // For a planted, forward-facing G, tail() ends at x-15.8, back-7+sway-lift.
                val reach=phase(.476,.554)
                val latch=phase(.539,.564)
                val tipY=back-7+1.6*sin(sec*3-4)-pull
                val cx=kid+11.2*reach+52*linear(.622,.706)+out(go,152.0)
                val releaseY=BANK-11+1.6*sin(.622*15*3-4)
                val cy=if(t<.622) mix(BANK,min(BANK,tipY+4),latch) else
                    mix(releaseY,BANK,linear(.622,.706))-bankLoft(.622,.706)
                cub(cx,cy,steps=steps+arc(.476,.554),stand=listen-.9*arc(.706,.736))
                if(t in .539.. .656) {
                    val paw=if(t<=.622) mix(cy-2,tipY,latch) else cy-4+2*phase(.622,.656)
                    line(cx+2,cy-2,cx+4,paw,'h'); dot(cx+4,paw,'r')
                }
            }
            else -> {
                val cx=kid+55*linear(.59,.682)+out(go,153.0)
                cub(cx,BANK-bankLoft(.59,.682),steps=steps,asleep=sniff>.93 && t<.573,
                    stand=listen+hold(.484,.533,.567,.58)-.5*bankLoad(.59,.682))
            }
        }
    }

    // A tucked forward roll: the mask travels around the trunk, the paws on the
    // opposite side of the axis. Uncurl in the same supine pose that began the turn.
    private fun Stage.opossumRoll(x: Double, q: Double) {
        val a=2*PI*q
        val curl=hold(.46,.49,.564,.593)
        val back=BANK-.3
        val dx=cos(a); val dy=sin(a)
        focus(x+2*dx,back-4+dy)
        shadow(x,BANK,20)
        tail(G,x-5,back-6,1,0.0,4*curl,1-.92*curl)
        sprite(x,back,BELLY)
        for(d in -1..1 step 2) {
            val foot=x+5*d*dx+7*dy
            val sole=back-4+5*d*dy-(6-3*curl)*dx
            limb(x+4*d*dx,back-4,foot,min(149.0,sole),'s','h')
        }
        sprite(x+(9-3*curl)*dx,back-1-3*curl+4*dy,if(abs(dx)<.48) FRONT else OPH,if(dx>0) 1 else -1)
    }

    private fun Stage.susto() {
        val k=route
        val rise=when(k) { 0 -> .616; 1 -> .452; 2 -> .593; else -> .526 }
        val up=when(k) { 0 -> .673; 1 -> .495; 2 -> .634; else -> .555 }
        val go=when(k) { 0 -> .697; 1 -> .61; 2 -> .646; else -> .659 }
        val roll=hold(.366,.42,rise,up)
        val dash=if(k==2) phase(.46,.593) else 0.0
        val x=enter(100.0,.316)+43*dash+out(go,if(k==2) 133.0 else 176.0)
        val jump=bankLoft(.356,.401)+if(k==3) bankLoft(.555,.636) else 0.0
        val kick=if(k==1) hold(.492,.513,.518,.561) else 0.0
        val knock=if(k==0) arc(.522,.552) else 0.0
        val peek=k==0 && t in .568.. .641
        if(k==2 && t in .46.. .593) opossumRoll(x,dash) else {
            val chin=2.7*arc(.224,.351)+1.8*kick+if(k==3) 2*arc(.547,.635) else 0.0
            val squat=1.2*arc(.323,.356)+if(k==3) 1.8*arc(.636,.676) else 0.0
            beast(G,x,jump,chin=chin,roll=roll-.16*knock,eyes=roll>.4 && !peek,
                walk=stride(.316,go),squat=squat,paw=5*kick,tailLift=6*knock+3*kick)
            if(kick>0) {
                val ankle=x+5+2.75*kick
                line(ankle,149-5*kick,ankle+5*kick,149-4*kick,'i')
                line(ankle,148-5*kick,ankle+5*kick,148-4*kick,'h')
            }
        }
        // The visible bounces lose height: 53, 43, then a route-specific deflection.
        val px: Double
        val py: Double
        if(t<.45) {
            px=130+460*(.45-t)
            py=BANK-bankLoft(.19,.327)-bankLoft(.327,.45)
        } else when(k) {
            0 -> {
                val rollOut=linear(.695,.987)
                px=130-30*linear(.45,.522)-315*(t.coerceIn(.522,.695)-.522)-
                    92*rollOut*(1-.24*rollOut)
                py=BANK-8*linear(.45,.522)+8*linear(.522,.588)-bankLoft(.45,.522)-
                    bankLoft(.522,.588)-bankLoft(.588,.638)-bankLoft(.638,.672)-bankLoft(.672,.695)
            }
            1 -> {
                val rollOut=linear(.735,.974)
                px=130-13*linear(.45,.513)+365*(t.coerceIn(.513,.735)-.513)+
                    87*rollOut*(1-.29*rollOut)
                py=BANK-linear(.45,.513)+linear(.513,.601)-bankLoft(.45,.513)-
                    bankLoft(.513,.601)-bankLoft(.601,.665)-bankLoft(.665,.707)-bankLoft(.707,.735)
            }
            2 -> {
                val rollOut=linear(.701,.948)
                px=130-446*(t.coerceIn(.45,.701)-.45)-110*rollOut*(1-.42*rollOut)
                py=BANK-bankLoft(.45,.55)-bankLoft(.55,.62)-bankLoft(.62,.668)-bankLoft(.668,.701)
            }
            else -> {
                px=130-9*linear(.45,.526)
                py=BANK+6*linear(.45,.526)-bankLoft(.45,.526)
            }
        }
        if(k==3 && t in .48.. .545) reflect(px,156,(8*hold(.48,.526,.526,.545)).roundToInt())
        if(k==3 && t>=.526) {
            // Match the impact speed, then let drag take over below the waterline.
            val dt=sec-.526*14
            val drag=1-exp(-4.455*dt)
            sprite(px-1.9*drag,156+15*drag,POD,1,156)
            ripple(px,156,dt/1.5)
            // Two short jets fall back into the expanding lip, not beyond it.
            if(dt<.8) for(d in -1..1 step 2) for(i in 0..1) {
                val life=if(i==0) .53 else .8
                if(dt>=life) continue
                val dx=px+d*(1+i+(6.9+i*1.6)*dt/life)
                val dy=156-57.5*dt*(life-dt)
                dot(dx,dy,'w'); dot(dx,dy+1,'l')
            }
        } else {
            if(py<=BANK) shadow(px,BANK,((py-122)*.29).roundToInt().coerceIn(0,8))
            sprite(px,py,POD)
            // A light seam turns with the husk, including its final roll in the dark.
            val angle=(px-130)/4.5
            val seam=px+2.5*cos(angle); val sy=py-4.5+2.5*sin(angle)
            line(seam,sy,seam-sin(angle),sy+cos(angle),'f')
        }
    }

    private fun Stage.estrela() {
        val k=route
        val tuck=if(k==0) phase(.606,.692) else 0.0
        val quilt=if(k==0) phase(.665,.732) else 0.0
        val fly=if(k==3) 39*phase(.502,.76)+5*arc(.702,.894) else 0.0
        val go=when(k) { 0 -> .742; 3 -> .663; else -> .675 }
        val walk=out(go,if(k==0 || k==3) 147.0 else 169.0)
        val come=when(k) {
            0 -> 36*phase(.513,.639)
            1 -> 15*phase(.457,.531)
            2 -> 9*phase(.493,.569)
            else -> 12*phase(.53,.602)+25*linear(.602,.663)
        }
        val pace=stride(.385,go)+when(k) {
            0 -> arc(.513,.639)
            1 -> arc(.457,.531)
            2 -> arc(.493,.569)
            else -> arc(.53,.602)
        }
        val chin=2*arc(.211,.405)+when(k) {
            0 -> 2.6*arc(.457,.59)-2*arc(.628,.73)
            1 -> -3*phase(.477,.531)-arc(.534,.557)+7*phase(.557,.595)-4*phase(.638,.741)
            2 -> -3*arc(.49,.58)+1.8*arc(.593,.658)
            else -> 3.5*hold(.467,.582,.784,.934)
        }
        val x=enter(98.0,.385,.018,-40.0)+come+walk
        val jump=if(k==3) bankLoft(.602,.663) else 0.0
        val load=when(k) { 0 -> 1.3*arc(.692,.729); 3 -> bankLoad(.602,.663); else -> 0.0 }
        val back=beast(G,x,jump,chin=chin,walk=pace,squat=load,eyes=k==0 && t in .699.. .721)
        val cx=enter(132.0,.351,.0,-16.0)+when(k) {
            0 -> walk
            2 -> 17*linear(.592,.643)+out(go,140.0)
            3 -> out(.538,152.0)
            else -> out(go,175.0)
        }
        val steps=1-phase(.305,.351)+if(k==1 || k==2) phase(go,go+.05) else 0.0
        val stand=1.7*hold(.371,.436,.465,.529)-if(k==2) .48*bankLoad(.592,.643) else 0.0
        val cy=when(k) {
            0 -> mix(BANK-21*phase(.489,.558),back-8,tuck)
            2 -> BANK-bankLoft(.592,.643)
            else -> BANK-fly
        }
        cub(cx,cy,steps=steps,stand=stand,asleep=quilt>.47,carried=tuck>.43)
        val bottom=cy-1-abs(sin(cx*PI/4))*steps-stand
        val sx: Double
        val sy: Double
        if(t<.45) {
            sx=enter(137.0,.45,.0,263.0)+5*arc(.17,.36)
            sy=96+49*phase(.154,.45)+4*arc(.193,.298)
        } else when(k) {
            0 -> {
                // Lift first, then the mother walks underneath. Fold only after contact.
                sx=cx+5-9*phase(.58,.665)
                sy=cy-5-5*phase(.45,.489)-4*arc(.571,.672)+8*phase(.64,.712)
            }
            1 -> {
                // Left point meets the pink nose; continue its upward speed at release.
                val q=linear(.576,.925)
                sx=137-9*phase(.45,.534)+out(.576,139.0,.986)
                sy=when {
                    t<.534 -> 145-2*phase(.45,.534)-10*arc(.45,.534)
                    t<.576 -> back-7-chin
                    else -> 139.5-47*q*(2-q)
                }
            }
            2 -> {
                val swivel=phase(.45,.557)
                sx=cx+5-15*swivel
                sy=mix(145.0,bottom-2,swivel)-11*arc(.45,.557)
            }
            else -> {
                sx=cx+5+2*arc(.524,.709)
                sy=cy-5-6*phase(.45,.502)
            }
        }
        if(t>=.419 && (k==3 || (k==0 && t<.631) || t<.493)) {
            val reach=phase(.419,.45)*(1-when(k) { 0 -> phase(.594,.631); 3 -> 0.0; else -> phase(.463,.493) })
            val hand=mix(cx+3,sx-2,reach); val high=mix(bottom-1,sy,reach)
            line(cx+2,bottom-2,hand,high,'i'); line(cx+3,bottom-2,hand+1,high,'h')
            dot(hand,high,'r')
        }
        if(quilt>.56) {
            sprite(sx+1,sy,".....i/....iyi/.iiiyyyiii/iyyywwyyyoi/.ioyyyyyoi/..iyioiyi/..ii...ii")
            line(cx,bottom-3,cx+2,bottom-3,'i'); dot(cx+1,bottom-4,'c')
        } else sprite(sx,sy,STAR)
    }

    // At this scale a free flight has g = 116 px/s². On transfers the caller
    // adds a *linear* chord between the two supports, never an eased elevation.
    private fun Stage.c3Flight(index: Int, a: Double, b: Double): Double {
        val dt=tales[index].seconds*(b-a)
        return flight(a,b,14.5*dt*dt)
    }

    private const val KALE = "..iiiii/.iggggmi/igmmmgmmi/igmgmgmgi/igmgmmgmi/imgggggmi/.immmmmi/..iiiii"
    private fun Stage.c3Coil(x: Double, y: Double, size: Double, angle: Double) {
        if(size<=0) return
        val r=(4*size).roundToInt()
        if(r==4) sprite(x,y+3,KALE)
        else for(i in -r..r) {
            val h=if(abs(i)==r) r/2 else r
            line(x+i,y-h,x+i,y+h,'i')
            if(h>0 && abs(i)<r) line(x+i,y-h+1,x+i,y+h-1,if(i<0) 'g' else 'm')
        }
        if(r>1) {
            val dx=cos(angle); val dy=sin(angle)
            line(x+dx*(r-1),y+dy*(r-1),x-dy,y+dx,'g')
            dot(x+dx*(r-1),y+dy*(r-1),'f')
        }
    }

    private fun Stage.couve() {
        val k=route
        val spread=phase(.312,.437)
        val chew=if(k==1) phase(.458,.505)+phase(.517,.558)+phase(.571,.619) else 0.0
        val munch=if(k==1) arc(.458,.505)+arc(.517,.558)+arc(.571,.619) else 0.0
        val tent=if(k==3) phase(.46,.552) else 0.0
        val turn=when(k) { 0 -> phase(.545,.61); 2 -> phase(.643,.72); 3 -> phase(.55,.646); else -> 0.0 }
        val away=if(k==1) phase(.65,.721) else 0.0
        val go=when(k) { 0 -> .613; 1 -> .714; else -> .698 }
        val exit=out(go,173.0)
        val ax=enter(105.0,.302)-8*spread+3.85*chew+if(k==1) -exit else exit
        val bx=enter(131.0,.302,.0,260.0)+8*spread-3.85*chew-16*turn*tent+exit
        val tug=2.6*arc(.314,.437)+1.6*munch
        val chinA=tug+2*tent+if(k==0 || k==2) 2*arc(.474,.561) else 0.0
        val chinB=tug+2*tent+when(k) {
            0 -> -2*arc(.469,.53)
            2 -> -2.5*arc(.47,.51)+2.5*arc(.51,.61)
            else -> 0.0
        }
        val leap=if(k==0) c3Flight(12,.532,.606) else 0.0
        val meet=if(k==1) arc(.618,.656) else 0.0
        val tuck=when(k) {
            0 -> 1.6*arc(.497,.532)+1.8*arc(.606,.642)
            2 -> 1.4*arc(.61,.649)
            else -> meet
        }
        val gait=stride(.302,go)+arc(.312,.437)+munch*.82
        val a=beast(P,ax,turn=away,chin=chinA,eyes=meet>.35,walk=gait,squat=meet)
        val b=beast(P,bx,leap,-1,turn=turn+away,chin=chinB,eyes=meet>.35 || tuck>1.2,
            lead=false,walk=gait+tent*arc(.55,.646),squat=tuck,paw=1.4*arc(.625,.708)*tent)

        // The first animal brings the rolled leaf. Pull out a ribbed blade;
        // when released its left edge winds back up against the other mouth.
        val loose=k==0 || k==2
        val curl=if(loose) linear(.45,.53).pow(2) else 0.0
        val start=mix(ax+9,ax+4,tent)
        val end=mix(bx-9,bx-5+10*turn,tent)
        val y1=a-6-chinA-6*tent
        val y2=b-6-chinB-6*tent
        if(curl<1 && chew<3 && spread>0) {
            val l=mix(start,end-4,curl)
            val r=mix(start,end,spread)
            val width=max(1,(r-l).roundToInt())
            for(i in 0..width) {
                val u=i.toDouble()/width
                val px=l+i
                val vein=mix(mix(y1,141.0,curl),y2,u)-sin(PI*u)*(3.5+tent*3)*spread
                val rib=width-i
                val h=(sin(PI*u)*(3.7+.65*cos(rib*1.56))*(1-chew/3)*spread).roundToInt()
                line(px,vein-h-1,px,vein+h+1,'i')
                line(px,vein-h,px,vein+h,'m')
                if(h>0) line(px,vein-h,px,vein-1,'g')
                if(h>1 && rib%4==1) dot(px,vein+1,'t')
                dot(px,vein,if(rib%4==0) 'f' else 'g')
            }
        }
        if(spread<1) c3Coil(start+4+4*spread,y1,1-spread,4*spread)
        if(!loose || t<=.45) return
        if(t<.53) {
            val cx=mix(start,126.0,curl)
            shadow(cx,BANK,(3*curl).roundToInt())
            c3Coil(cx,mix(y1,141.0,curl),min(1.0,2.6*curl),5*curl)
        } else if(k==0) {
            // Six pixels to the ground; the softer second arc spends the recoil.
            val u=linear(.53,1.0)
            val cx=126+235*u-91*u*u
            val cy=144+6*linear(.53,.553).pow(2)-c3Flight(12,.553,.575)
            shadow(cx,BANK,(7-(BANK-cy)*.6).roundToInt())
            c3Coil(cx,cy-3,1.0,5+(cx-126)/4)
        } else {
            val q=linear(.53,.61)
            val cx=mix(126.0,bx-5+10*turn,q)
            val cy=mix(144.0,b-12,q)-c3Flight(12,.53,.61)
            if(q<1) shadow(cx,BANK,(3-.26*(144-cy)).roundToInt().coerceAtLeast(0))
            c3Coil(cx,cy-3,1.0,5+3*q+arc(.61,.651))
        }
    }

    private const val REEL = "...iiiii/..ihfffhi/.ifrrrrrhi/ifrrarrrrhi/ihrrihirrji/ihrriwirrji/ijrraaarhji/.ijhrrrhji/..ijhhhji/...iiiii"
    private const val BOW = "ii.....ii/irii.iiri/ifrrirfri/iarrirrri/.iiiriii/..ia.ri"
    private fun Stage.roda() {
        val k=route
        val pull=if(k==1) phase(.45,.501) else 0.0
        val mount=if(k==2) linear(.45,.55) else 0.0
        val tie=if(k==3) phase(.458,.536) else 0.0
        val go=when(k) { 0 -> .638; 1 -> .59; 2 -> .576; else -> .649 }
        val runOff=out(go,183.0)
        val x=enter(94.0,.403)+runOff+when(k) {
            0 -> 5*linear(.45,.50)+11*linear(.513,.60)
            1 -> -7*pull+22*linear(.501,.59)
            2 -> 24.8*mount
            else -> 23*linear(.494,.585)
        }
        val reel=if(t<.45) 132+264*(.45-t)+22*(1-phase(.0,.384)) else when(k) {
            1 -> {
                // Tug, overrun, then draw the line taut behind the jumper.
                val u=linear(.45,.59)
                132-50*u*(.74+u*(1.52-1.26*u))+runOff
            }
            2 -> 132-13.2*mount*(2-mount)+runOff
            else -> 132-264*(t-.45)
        }
        val leap=when(k) {
            0 -> c3Flight(13,.45,.50)+c3Flight(13,.513,.60)
            1 -> c3Flight(13,.501,.59)
            2 -> c3Flight(13,.45,.55)
            else -> c3Flight(13,.494,.585)
        }
        val pump=if(k==2) phase(.576,.614) else 0.0
        val pedal=sin(runOff/4.5)*pump
        val squat=1.2*arc(.412,.45)+when(k) {
            0 -> arc(.50,.513)+1.6*arc(.60,.638)
            1 -> 1.4*arc(.455,.501)+1.5*arc(.59,.621)
            2 -> 1.7*arc(.55,.576)+abs(pedal)*.8
            else -> arc(.465,.494)+1.6*arc(.585,.628)
        }
        val chin=-4*hold(.352,.431,.45,.491)+when(k) {
            0 -> 1.6*arc(.507,.576)
            1 -> 2.7*arc(.466,.559)-1.4*arc(.59,.642)
            2 -> -2*arc(.524,.602)+pedal*.7
            else -> 3.3*arc(.462,.535)-2*arc(.59,.649)
        }
        val gait=if(k==2) 1-phase(.348,.403) else stride(.403,go)+arc(.45,.501)*(if(k==1) 1 else 0)
        // The far strand stays behind the snout even when the wheel changes sides.
        val bob=1.15*abs(sin(x*PI/5))*gait*(1-(leap/5).coerceIn(0.0,1.0))
        val lip=141-leap+squat-bob-chin
        val grab=if(k==1 || k==3) phase(.45,.457) else 0.0
        val fx=mix(reel-30*(1-mount),x+8-4*tie,grab)
        val fy=mix(145.0,lip-5*tie,grab)
        val wind=if(k==3) phase(.498,.56) else 0.0
        val rx=mix(reel,fx,wind)
        val ry=mix(145.0,fy,wind)
        if(wind<1 && mount<1) {
            val slack=when(k) {
                1 -> 4*(1-phase(.45,.48))+6*arc(.496,.59)
                3 -> 4*(1-tie)+3*arc(.493,.56)
                else -> 4*(1-mount)
            }
            var px=fx; var py=fy
            for(i in 1..8) {
                val u=i/8.0
                val xx=mix(fx,rx,u)
                val yy=min(149.0,mix(fy,ry,u)+slack*4*u*(1-u))
                line(px,py,xx,yy,'a'); line(px,py-1,xx,yy-1,'r')
                px=xx; py=yy
            }
        }
        shadow(reel,BANK,10)
        sprite(reel,BANK,REEL)
        val angle=(reel-118.8)/4.5
        for(i in -1..1 step 2) dot(reel+3*i*cos(angle),145+3*i*sin(angle),'f')
        val back=beast(P,x,leap,chin=chin,ground=BANK-10*mount,walk=gait,squat=squat,
            paw=if(k==2) 1.3*arc(.51,.55) else arc(.37,.417),eyes=squat>1.35)
        if(pump>0) {
            // Both toes cycle on the near flange, in phase with its rotation.
            for(d in -1..1 step 2) limb(x+d*3,back-2,x+d*(3+1.4*pedal),
                139+(2+d*1.5*cos(angle))*pump,'j','k')
        }
        if(grab>0 && tie<1) dot(x+8,lip,'r')
        if(tie>0) {
            line(fx,fy,fx+3*tie,fy-4*tie,'r')
            line(fx,fy,fx-3*tie,fy-4*tie,'r')
            gulp(fx,fy,BOW,1-tie)
        }
    }

    // Bend the stalk, not the seed held in the incisors. The darker leeward
    // rim keeps the fan readable even as it crosses the cream of the sky.
    private fun Stage.parachute(x: Double, y: Double, tilt: Double, spread: Double) {
        val top=x+tilt
        val elbow=x+tilt*.34
        val hub=y-11+abs(tilt)*.25
        line(x,y,elbow,y-5,'i'); line(elbow,y-5,top,hub,'i')
        line(x+1,y,elbow+1,y-5,'f'); line(elbow+1,y-5,top+1,hub,'f')
        for(i in -5..5) {
            val xx=top+i*2*spread
            val yy=hub-8+i*i*.205+tilt*i*.073
            line(top,hub,xx,yy,'s'); line(top,hub-1,xx,yy-1,'c')
            line(xx-1,yy,xx+1,yy-2,'i')
            line(xx-1,yy+1,xx+1,yy-1,'w')
            dot(xx+1,yy+1,'f')
        }
        rect(x-1,y-1,3,3,'j'); dot(x,y,'o'); dot(x,y-1,'y')
    }

    private fun Stage.paraquedas() {
        val k=route
        val release=when(k) { 0 -> .606; 1 -> .765; 2 -> .501; else -> 1.01 }
        val duration=tales[14].seconds
        val land=.606+sqrt(56.0/116)/duration
        val fall=linear(.606,land)
        val lift=when(k) {
            0 -> 28*(phase(.45,.606)-fall*fall)
            1 -> c3Flight(14,.458,.523)+c3Flight(14,.548,.627)+c3Flight(14,.651,.71)
            2 -> c3Flight(14,.457,.545)
            else -> 30*phase(.45,.69)+5*arc(.613,.831)+7*phase(.791,.967)
        }
        val go=when(k) { 0 -> .706; 1 -> .773; 2 -> .565; else -> 1.0 }
        val x=enter(104.0,.36)+when(k) {
            0 -> 28*linear(.45,go)+out(go,153.0)
            1 -> 73*linear(.458,.71)+out(go,104.0)
            2 -> 18*linear(.457,.545)+out(go,156.0)
            else -> out(.45,177.0)
        }
        val squash=arc(.407,.45)+when(k) {
            0 -> 2.3*arc(land,.695)
            1 -> 1.6*arc(.523,.548)+1.8*arc(.627,.651)+1.5*arc(.71,.743)
            2 -> 1.8*arc(.545,.579)
            else -> 0.0
        }
        val chin=2*hold(.32,.405,release,release+.052)+when(k) {
            0 -> -2*arc(land,.709)+2*arc(.709,.783)
            1 -> 2*arc(.739,.791)
            2 -> -1.7*arc(.516,.564)
            else -> 1.5*arc(.526,.687)
        }
        val gait=stride(.36,go)+when(k) {
            0 -> arc(land,go)
            1 -> hold(.458,.48,.69,.71)
            else -> 0.0
        }
        val back=beast(P,x,lift,chin=chin,paw=min(1.8,lift*.27),eyes=squash>1.35 ||
            (k==0 && t in .633.. .689),walk=gait,squat=squash)
        val take=phase(.354,.414)
        val sx: Double
        val sy: Double
        if(t<release) {
            sx=mix(enter(113.0,.418,.01,265.0),x+9,take)
            sy=mix(104+33*phase(.084,.422)+7*arc(.163,.306),back-6-chin,take)
        } else {
            // Following separation, drag takes the horizontal velocity from
            // the animal's to that of the gust; reversal is not a position cut.
            val age=(t-release)*duration
            val drift=age-.22*(1-exp(-age/.22))
            val speed=when(k) { 0 -> 28/(.256*duration); 2 -> 18/(.088*duration); else -> 0.0 }
            val origin=when(k) { 0 -> 113+28*.156/.256; 2 -> 122.0; else -> 186.0 }
            val wind=when(k) { 0 -> 32.0; 2 -> -36.0; else -> 35.0 }
            sx=origin+speed*age+(wind-speed)*drift
            val height=when(k) { 0 -> 111.0; 2 -> 139-14.5*(.088*duration).pow(2); else -> 137.0 }
            val rise=when(k) { 0 -> 4.4; 2 -> 5.2; else -> 12.5 }
            sy=height-rise*drift+1.7*sin(3*age)*min(drift,1.0)
        }
        val gust=if(k==2) -8*phase(.45,.518) else 5*phase(.45,.574)
        val load=hold(.39,.481,release,release+.071)
        val tilt=1.8*sin(sec*2.6)+gust-3*arc(.218,.401)
        parachute(sx,sy,tilt,.57+.42*take+.19*load+.055*sin(sec*5))
    }

    private fun Stage.tongue(x: Double,y: Double,xx: Double,yy: Double) {
        val elbow=(x+xx)*.5
        val bend=(y+yy)*.5-min(1.8,(xx-x)*.15)
        line(x,y,elbow,bend,'a'); line(elbow,bend,xx,yy,'a')
        line(x,y-1,elbow,bend-1,'r'); line(elbow,bend-1,xx,yy-1,'r')
        line(xx,yy-1,xx+2,yy-3,'r'); line(xx,yy,xx+2,yy+1,'r')
    }

    private val c3BerryRows=BERRY.split('/')
    private fun Stage.c3Berry(x: Double, y: Double, roll: Double=0.0) {
        val w=(6-.27*abs(BANK-y)).roundToInt().coerceIn(0,6)
        shadow(x,BANK,w)
        sprite(x,y,BERRY)
        dot(x+1.6*cos(roll),y-2.3+sin(roll),'v')
    }

    private fun Stage.jabuticaba() {
        val k=route
        val leave=when(k) { 2 -> .579; 3 -> .739; else -> .707 }
        val x=enter(86.0,.345)+out(leave,207.0)
        val flick=arc(.268,.311)*.26+arc(.316,.35)*.42
        val retract=if(k==0 || k==1) .562 else .507
        val lick=phase(.364,.45)-phase(.463,retract)
        val chin=-3*hold(.378,.44,.463,.534)+when(k) {
            0 -> 2.7*arc(.518,.615)+1.6*arc(.618,.68)
            1 -> -2*arc(.54,.577)+2.4*arc(.583,.658)-2*arc(.689,.764)
            2 -> 3*arc(.469,.54)-1.5*arc(.541,.587)
            else -> 2.5*arc(.466,.547)-2.5*arc(.547,.596)+1.7*arc(.628,.724)
        }
        val recoil=when(k) {
            1 -> 1.5*arc(.583,.614)
            2 -> arc(.54,.579)
            3 -> 1.5*arc(.547,.582)+arc(.603,.629)
            else -> arc(.587,.622)
        }
        val back=beast(T,x,chin=chin,walk=stride(.345,leave),squat=recoil,
            eyes=recoil>1.1 || (k==0 && t in .588.. .646),
            tailLift=if(k==1) 5*arc(.535,.618) else 0.0)
        val y=back-5-chin
        val tx=x+16+22*(lick+flick)
        val ty=y+2*lick-3.5*arc(.463,retract)
        if(lick+flick>0) tongue(x+16,y,tx,ty)
        if(t<.45) {
            val berry=enter(125.0,.45,.0,259.0)
            c3Berry(berry,BANK-c3Flight(15,.18,.25)-c3Flight(15,.25,.295),berry/3)
        } else when(k) {
            0 -> {
                // Slide the fruit behind the jaw, not vertically through the track.
                val swallow=phase(.562,.618)
                if(swallow==0.0) sprite(tx+1,ty+3,BERRY)
                else if(swallow<1) {
                    val cx=(tx+1-6*swallow).roundToInt()
                    for(j in c3BerryRows.indices) for(i in c3BerryRows[j].indices) {
                        val c=c3BerryRows[j][i]
                        if(c!='.' && cx+i-3>=x+15) dot(cx+i-3,ty+j-3,c)
                    }
                }
            }
            1 -> {
                val hit=.689
                if(t<.583) sprite(tx+1,ty+3,BERRY)
                else if(t<hit) {
                    val q=linear(.583,hit)
                    val fx=103+50*q
                    val fy=145+13*q-c3Flight(15,.583,hit)
                    shadow(fx,BANK,(5*(1-q)*(1-abs(145-fy)/20)).roundToInt().coerceAtLeast(0))
                    if(fy>=146 && q>.5) {
                        val reflected=316-fy
                        dot(fx,reflected,'p')
                        if(fy>151) line(fx-1,reflected+2,fx+1,reflected+2,'v')
                    }
                    sprite(fx,fy,BERRY)
                } else {
                    val age=(t-hit)*tales[15].seconds
                    val sink=1-exp(-age*8)
                    sprite(153+5*sink,158+9*sink,BERRY,1,158)
                    ripple(153,158,age/1.31)
                    // The berry enters at +84 px/s. Each smaller jet lands
                    // back at the surface, rather than vanishing in midair.
                    for(i in -2..2) {
                        val height=age*(45-8*abs(i)-58*age)
                        if(height>0) {
                            val dx=153+(i*9+4)*age
                            dot(dx,158-height,'w'); dot(dx,159-height,'l')
                        }
                    }
                }
            }
            2 -> {
                val fx=125+162*linear(.45,.977)
                val lift=c3Flight(15,.45,.527)+c3Flight(15,.527,.574)+c3Flight(15,.574,.602)
                c3Berry(fx,BANK-lift,fx/3)
            }
            else -> {
                // Forehead, back, then the taper of tail(T), including its tip sway.
                val tip=.708
                val u=linear(.626,tip)
                val fx=125-28*linear(.45,.547)-12*linear(.547,.603)-5*linear(.603,.626)-
                    25*u-77*linear(tip,.988)
                val fy=when {
                    t<.547 -> BANK-12*linear(.45,.547)-c3Flight(15,.45,.547)
                    t<.603 -> 138+3*linear(.547,.603)-c3Flight(15,.547,.603)
                    t<tip -> back-6+4.6*u+1.7*sin(PI*u)+.6*u*sin(sec*3-4*u)+phase(.655,.669)
                    else -> {
                        val last=146.6+.6*sin(tip*tales[15].seconds*3-4)
                        val touch=tip+sqrt(2*(BANK-last)/116)/tales[15].seconds
                        mix(last,BANK,linear(tip,touch).pow(2))-c3Flight(15,touch,touch+.022)
                    }
                }
                if(t<.547 || t>=tip) c3Berry(fx,fy,fx/3) else sprite(fx,fy,BERRY)
            }
        }
    }

    private fun Stage.corda() {
        val k=route
        val start=when(k) { 1 -> .492; 2 -> .674; else -> .722 }
        val x=enter(139.0,.351)+out(start,157.0)
        val mx=enter(106.0,.424,.115)
        val ready=18.5*phase(.322,.419)
        val duck=if(k==3) hold(.458,.501,.594,.619) else 0.0
        val load=when(k) {
            0 -> arc(.46,.53)+arc(.55,.624)+arc(.644,.722)
            1 -> phase(.45,.492)
            2 -> phase(.45,.506)
            else -> 0.0
        }
        // At rest the tip is raised and retracted. Lowering it extends it
        // underneath the tucked toes; reset before each landing.
        val lift=when(k) {
            0 -> (ready-17*load*load)*(1-phase(.722,.811))
            1 -> ready-17*load-1.5*phase(.507,.563)
            2 -> ready*(1-load)+12.4*(linear(.516,.548).pow(2)-phase(.548,.605))
            else -> ready+2.5*phase(.45,.507)-21*phase(.597,.662)
        }
        val crouch=arc(.419,.455)
        val pass=mx+16*phase(.475,.594)+49*linear(.594,.688)+out(.703,123.0)
        // The belly of the raised tail screens the monkey in the far lane;
        // change order only when the leap has already cleared the back.
        val under=k==3 && t>=.45 && t<.642
        if(under) beast(M,pass,c3Flight(16,.594,.688),chin=-5*duck,lead=false,
            walk=arc(.475,.594),squat=2*duck+crouch,paw=3*duck)
        val tuck=when(k) {
            0 -> .7*load
            1 -> 1.2*arc(.492,.53)
            2 -> arc(.51,.544)+1.8*arc(.624,.666)
            else -> 1.3*arc(.619,.68)
        }
        val chin=2*arc(.319,.458)+when(k) {
            0 -> 1.5*load
            1 -> 2.5*arc(.507,.573)
            2 -> 2*arc(.527,.596)-2*arc(.624,.687)
            else -> -2*arc(.615,.679)
        }
        val back=beast(T,x,chin=chin,tailLift=lift,walk=stride(.351,start),squat=tuck,eyes=tuck>1.3)
        when(k) {
            0 -> {
                val hop=c3Flight(16,.46,.53)+c3Flight(16,.55,.624)+c3Flight(16,.644,.722)
                val squat=crouch+1.5*arc(.53,.55)+1.7*arc(.624,.644)+2*arc(.722,.76)
                beast(M,mx+out(.767,173.0),hop,chin=1.6*load-squat,paw=5*load,
                    lead=false,walk=stride(.424,.767),squat=squat,eyes=squat>1.5)
            }
            1 -> {
                val trip=hold(.492,.552,.61,.671)
                val cx=mx+2*phase(.45,.492)+11*linear(.492,.541)+11*linear(.671,.722)+out(.722,151.0)
                val hop=c3Flight(16,.492,.541)+c3Flight(16,.671,.722)
                beast(M,cx,hop,lead=false,roll=trip,paw=3*arc(.619,.688),eyes=t in .532.. .589,
                    chin=-2*arc(.449,.492)+2*arc(.619,.681),walk=stride(.424,.722)+arc(.45,.492),
                    squat=crouch+.3*arc(.541,.577)+arc(.642,.671)+arc(.722,.751))
            }
            2 -> {
                // Match the actual end of tail(T) until takeoff. From there
                // freeze BOTH release coordinates: the spring falls away.
                val duration=tales[16].seconds
                val take=linear(.472,.51)
                val ride=linear(.548,.624)
                val tipX=x-30+7.75*(lift/21).pow(2)
                val tipY=back-.4+.6*sin(sec*3-4)-lift
                val fromX=109+7.75*(12.4/21).pow(2)
                val fromY=146.6+.6*sin(.548*duration*3-4)-12.4
                val cx=when {
                    t<.51 -> mx+3*take
                    t<.548 -> tipX
                    else -> mix(fromX,x,ride)
                }
                val support=when {
                    t<.51 -> mix(BANK,146.6+.6*sin(.51*duration*3-4),take)
                    t<.548 -> tipY
                    else -> mix(fromY,back-6,ride)
                }
                val hop=c3Flight(16,.472,.51)+c3Flight(16,.548,.624)
                val brace=phase(.592,.624)
                val paw=4*arc(.548,.624)
                val shoulders=beast(M,cx,hop,ground=support,lead=false,walk=1-phase(.369,.424),
                    chin=2*arc(.524,.588)-arc(.624,.674),squat=crouch+arc(.51,.538)+arc(.624,.656),
                    paw=paw,arm=brace==0.0)
                if(brace>0) {
                    val hand=mix(shoulders-4-.6*paw,support-hop-1,brace)
                    limb(cx+1,shoulders-5,cx+mix(3+.7*paw,5.0,brace),hand,'j','h')
                }
            }
            else -> if(!under) beast(M,pass,c3Flight(16,.594,.688),lead=false,
                chin=2*arc(.642,.702),paw=4*arc(.642,.688),walk=stride(.424,.703),
                squat=1.5*arc(.688,.724))
        }
    }

    // Same blossom from bud to full bloom, sampled in plant coordinates.
    private val c3Petals=BLOOM.split('/')
    private val c3Giant=(".....iiiii/....ifrrrri/..iiifrrrriii/.ifrrirrrifrai/ifrrrrrrrfrrrai/"+
        "ifrrriyyyirrrri/irrrryfwfyrrrai/.iaaryfyoyraai/..iiriyyyirii/.ifrrrrrrrrrai/"+
        "ifrrrrirrrrrrai/irrrrairrrrraai/.iaaai.irraaai/..iii.m.iiiii/......mm").split('/')
    private fun Stage.c3Flower(x: Double, y: Double, open: Double, giant: Boolean=false) {
        val r=1+((if(giant) 7 else 3)*open).roundToInt()
        val h=2+((if(giant) 12 else 6)*open).roundToInt()
        val flower=if(giant) c3Giant else c3Petals
        val columns=if(giant) 14.0 else 10.0
        for(j in 0..h) {
            val row=flower[j*flower.lastIndex/h]
            for(i in -r..r) {
                val col=((i+r)*columns/(2*r)).roundToInt()
                if(col<row.length && row[col]!='.') dot(x+i,y+j-h,row[col])
            }
        }
        if(open<.35) line(x,y,x,y-2,'o')
    }

    private fun Stage.c3Blade(x: Double, y: Double, d: Int, open: Double, rise: Double) {
        val n=(11*open).roundToInt()
        if(n==0) return
        for(i in 0..n) {
            val u=i.toDouble()/n
            val xx=x+d*i
            val yy=y-rise*u-1.5*sin(PI*u)
            val h=(2.6*open*sin(PI*u)).roundToInt()
            line(xx,yy-h-1,xx,yy+h,'i')
            if(h>0) line(xx,yy-h,xx,yy+h-1,'m')
            dot(xx,yy-1,if(i%4==1) 't' else 'g')
        }
    }

    private fun Stage.c3Stem(x: Double, y: Double, dx: Double, h: Double, q: Double, giant: Boolean=false) {
        if(q<=0) return
        val xx=x+dx*q; val yy=y-h*q
        val mid=x+dx*q*.35
        line(x,y,mid,y-h*q*.5,'m'); line(mid,y-h*q*.5,xx,yy,'m')
        line(x+1,y,mid+1,y-h*q*.5,'g'); line(mid+1,y-h*q*.5,xx+1,yy,'g')
        c3Blade(mid,y-h*q*.46,if(dx<0) 1 else -1,q,3*q)
        c3Flower(xx,yy,(1.6*q-.6).coerceAtLeast(0.0),giant)
    }

    private fun Stage.sopro() {
        val k=route
        val go=if(k==0) .72 else .684
        val grab=if(k==1) hold(.541,.613,.619,.668) else 0.0
        val x=enter(85.0,.345)+out(go,208.0)+if(k==1) 12*phase(.541,.613) else 0.0
        val sniff=3.3*arc(.301,.393)-3*arc(.393,.459)-3.5*grab+when(k) {
            0 -> 1.9*arc(.492,.61)-1.6*arc(.64,.723)
            1 -> 2.5*arc(.625,.714)
            2 -> 3.2*arc(.551,.721)
            else -> 2*arc(.49,.559)-2*arc(.559,.609)+1.7*arc(.625,.708)
        }
        val tuck=arc(.384,.431)+when(k) {
            1 -> 1.4*grab
            3 -> 1.6*arc(.559,.596)
            else -> 0.0
        }
        val back=beast(T,x,chin=sniff,eyes=t in .393.. .459 || tuck>1.5,
            walk=stride(.345,go)+if(k==1) arc(.541,.613) else 0.0,
            squat=tuck,tailLift=4*arc(.391,.47))
        val lip=back-5-sniff
        val seed=enter(110.0,.405,.0,255.0)+3*phase(.443,.469)
        if(t in .408.. .467) {
            val front=linear(.408,.467)
            val rear=linear(.428,.467)
            for(i in -1..1) {
                line(x+16+13*rear,mix(lip,147.0,rear)+i*3*rear,
                    x+16+13*front,mix(lip,147.0,front)+i*3*front,if(i==0) 'w' else 'l')
            }
        }
        if(k!=3 || t<.483) {
            val sink=if(k==3) .36*arc(.45,.483) else phase(.465,.506)
            sprite(seed,BANK+6*sink,NUT,1,150)
        }
        if(t<=.48) return
        when(k) {
            0 -> {
                // One runner reaches each node before the next bud emerges.
                val root=113+45*linear(.74,.842)
                val tip=113+45*linear(.48,.612)
                if(t<.842) line(root,BANK,tip,BANK,'m')
                for(i in 0..3) {
                    val at=.48+i*.044
                    val end=.677+i*.034
                    val q=hold(at,at+.071,end,end+.063)
                    val lean=(if(i%2==0) 1 else -1)*(2+3*arc(at,at+.103))
                    c3Stem(113.0+15*i,BANK,lean,if(i%2==0) 13.0 else 22.0,q)
                }
            }
            1 -> {
                // Bite across the base first; the root stays planted until then.
                val q=phase(.48,.597)
                val pull=phase(.619,.663)
                val base=mix(seed,x+16,pull)
                val y=mix(BANK,lip+3,pull)
                val bend=8+3*arc(.528,.603)-5*arc(.619,.676)-3*phase(.684,.75)
                c3Stem(base,y,bend,19.0,q,true)
                if(pull>0) line(base,y,base+2*pull,y-2,'j')
            }
            2 -> {
                val grow=phase(.48,.544)
                val open=phase(.516,.573)
                val rise=phase(.564,.739)
                val fx=seed+out(.564,158.0,.965)
                val stroke=(t-.564)*tales[17].seconds*9
                val fy=BANK-10*grow-32*rise+1.7*sin(stroke)*phase(.564,.618)
                val stem=1-phase(.564,.597)
                if(stem>0) line(fx,fy,fx,fy+10*grow*stem,'m')
                val flap=open*(3+7*cos(stroke))
                for(d in -1..1 step 2) c3Blade(fx,fy-1,d,open,flap)
                c3Flower(fx,fy,grow)
            }
            else -> {
                // Only the seed is launched. Once it strikes the forehead a
                // runner grows backwards along the scales and flowers in place.
                if(t<.559) {
                    val q=linear(.483,.559)
                    if(t>=.483) sprite(113-17*q,BANK-12*q-c3Flight(17,.483,.559),NUT)
                } else {
                    val head=back-9-sniff
                    val root=phase(.559,.62)
                    line(x+11,head,x+11-8*root,mix(head,back-6,root),'g')
                    val reach=phase(.62,.676)
                    if(reach>0) line(x+3,back-6,x+3-8*reach,back-6,'m')
                    if(t<.609) gulp(x+11,head,NUT,phase(.559,.609))
                    for(i in 0..2) {
                        val at=.567+i*.055
                        val q=phase(at,at+.064)
                        if(q>0) {
                            val cx=x+11-i*8
                            val cy=if(i==0) head else back-6
                            line(cx,cy,cx,cy-3*q,'g')
                            c3Flower(cx,cy-3*q,q)
                        }
                    }
                }
            }
        }
    }

    // A shuttlecock match. Suppress the free wingbeat only while the wrist
    // controls the shuttle: pinning the flower to a sinusoid would shake the lob.
    private fun ipeFall(seconds: Double, terminal: Double): Double {
        val tau=terminal/115.0
        return terminal*(seconds-tau*(1-exp(-seconds/tau)))
    }

    // Petals edge-on during the hit, cup open on descent. Zero speed at the seam.
    private fun ipeLob(age: Double, rise: Double, h: Double, terminal: Double): Double =
        118-h+if(age<rise) h*(1-age/rise).pow(2) else ipeFall(age-rise,terminal)

    private fun Stage.flor() {
        val k=route
        val rally=k==1 || k==3
        val turn=hold(.365,.426,.45,.515)
        val second=if(rally) hold(.537,.581,.598,.653) else 0.0
        val scoop=if(k==1) phase(.598,.668) else 0.0
        val dive=if(k==3) arc(.598,.794).pow(2) else 0.0
        val watch=if(k==2) hold(.486,.647,.699,.83) else 0.0
        val chase=if(k==1) phase(.622,.668) else 0.0
        val lift=if(k==1) 19*phase(.598,.643)-4.62*scoop else 0.0
        val x=enter(108.0,.45)+out(.668,167.0)+(if(rally) 17*phase(.45,.598) else 0.0)-9*chase+27*watch
        val y=100+21*hold(.125,.426,.71,.94)+21*dive+14*watch-lift+
            1.5*sin(sec*4)*(1-turn-second)*(1-arc(.598,.738))
        val stroke=beat()*(1-turn-second)+.85*arc(.45,.5)+.65*arc(.598,.65)*second-
            .43*(arc(.41,.45)+if(rally) arc(.56,.598) else 0.0)
        val bank=.74*(turn-second)+.42*watch-.5*dive
        val age=(t-.45)*11
        val next=(t-.598)*11
        val fx: Double
        val fy: Double
        when {
            age<=0 -> {
                fx=123-28*age+7*sin(sec*3)*arc(.09,.44)
                fy=90+28*linear(.08,.45)+6*arc(.115,.25)-4*arc(.26,.38)
            }
            rally && next<=0 -> {
                fx=123-13*linear(.45,.598)+3*sin(age*5)*arc(.45,.598)
                fy=ipeLob(age,.541,20.421,23.0)
            }
            k==0 -> {
                fx=123+21*age+23*(1-exp(-age*1.7))
                fy=ipeLob(age,.68,32.0,10.0)+3*sin(age*4)*phase(.53,.69)
            }
            k==1 -> {
                // The feet get to the falling flower from above, not through the face.
                fx=if(next<.77) 110+6*next/.77 else x
                fy=if(next<.77) ipeLob(next,.35,8.0,23.0) else y+9
            }
            k==2 -> {
                val wet=age-2.4
                fx=if(wet<0) 123+24*age else 180.6+18*wet+2.1*(1-exp(-wet/.35))
                fy=if(wet<0) ipeLob(age,.25,4.09136,22.0) else 157+1.6*sin(9*wet)*exp(-2*wet)+sin(4*wet)
                if(wet>-.5) {
                    val width=(9*(1+min(0.0,wet)*2)).roundToInt()
                    if(width>0) reflect(fx,157,width)
                    ripple(180.6,157,wet/1.35)
                }
            }
            else -> {
                fx=110+34*next
                fy=ipeLob(next,.68,32.0,16.0)+2*sin(5*next)*phase(.69,.81)
            }
        }
        bat(x,y,fold=.25*dive,stroke=stroke,bank=bank,dip=watch)
        sprite(fx,fy,BLOOM,1,if(k==2 && age>=2.4) 157 else 233)
        if(k==1 && scoop>.25) for(d in -1..1 step 2) {
            val clutch=phase(.645,.675)
            line(x+d,y-1,x+(3-clutch)*d,y+3*scoop,'i')
            dot(x+(3-clutch)*d,y+3*scoop,'f')
        }
    }

    // The drops inherit the velocity of the chin once, not its later climb.
    private fun Stage.chinDrop(x: Double, y: Double, d: Int) {
        val release=.575+d*.035
        if(t<.483) return
        if(t<release) {
            dot(x+d*2,y+1,'l'); dot(x+d*2,y+2,'w')
            return
        }
        val u=(release-.487)/.246
        val dy=52*u*u*(3-2*u)
        val vy= -52*6*u*(1-u)/(.246*12)
        val life=(sqrt(vy*vy+230*dy)-vy)/115
        val start=111+174*(release-.45)+2*d
        val age=12*(t-release)
        if(age<life) {
            val py=156-dy+age*(vy+57.5*age)
            dot(start+14.5*age,py-1,'l'); dot(start+14.5*age,py,'w')
        } else ripple(start+14.5*life,156,(age-life)/.71)
    }

    private fun Stage.espelho() {
        val k=route
        val q=linear(.45,.733)
        val a=2*PI*q-.627*sin(2*PI*q)
        val orbit=k==3
        val skim=k==2
        val approach=111+174*(t-.45)-58*(1-phase(.0,.45))
        val x=when(k) {
            1 -> approach-47*phase(.45,.607)+out(.59,106.0)
            3 -> if(t<.45) approach else 111+21*sin(a)+174*max(t-.733,0.0)+out(.744,110.0)
            else -> approach+out(.677,79.0)
        }
        // B flinches just short; B+ saves the last six pixels for the return.
        val stop=if(k==1 || orbit) 6*hold(.35,.447,.45,if(orbit) .61 else .57) else 0.0
        val y=106+49*phase(.11,.45)-stop+when(k) {
            0 -> -52*phase(.487,.733)+4*arc(.736,.927)
            1 -> -46*phase(.45,.605)+10*arc(.605,.88)
            2 -> -17*arc(.45,.58).pow(2)-14*arc(.58,.71).pow(2)-49*phase(.71,.897)
            else -> 22*(cos(a)-1)-50*phase(.733,.925)
        }
        val near=((y-125)/30).coerceIn(0.0,1.0)
        val dip=phase(.35,.448)-when(k) {
            0 -> phase(.51,.568)
            1 -> phase(.45,.495)
            2 -> phase(.718,.78)
            else -> phase(.45,.5)-hold(.675,.725,.74,.8)
        }
        val tuck=if(orbit) hold(.48,.54,.64,.712) else 0.0
        val fold=if(k==1) .85*hold(.473,.51,.543,.593) else .47*tuck
        val stroke=mix(mix(beat(),.48+.32*beat(),near),.12,tuck)
        val bank=if(orbit) sin(a) else if(k==1) arc(.47,.616) else 0.0
        val roll=if(orbit) -2*PI*phase(.508,.677) else 0.0
        if(near>.03) {
            // Broken mirror: the wing ridge is the bat's own, foreshortened in water.
            val h=157+.64*(155-y)
            val delay=1.25*cos(sec*11.4)*abs(stroke)
            for(d in -1..1 step 2) {
                val edge=(span(stroke,fold)-1.5*d*bank).roundToInt()
                val tip= -9*stroke+bank*d*4+delay
                for(i in 0..(edge*near).roundToInt()) {
                    val row=h+.65*sin(sec*3+i*.6*d)
                    if(i<=3) {
                        line(x+d*i,row,x+d*i,row+7*near,'n')
                        if(i==2 && near>.38) dot(x+d*i,row+3*near,'l')
                        if(i==3) line(x+d*i,row+5*near,x+d*i,row+8*near,'p')
                    } else if(i%5!=0) {
                        val u=(i-2.0)/(edge-2)
                        val ridge=mix(tip*u-4*sin(PI*u),5*u-2*sin(PI*u),fold)
                        val wing=row+4-(d*i*sin(roll)+ridge*cos(roll))*.62
                        line(x+d*i,wing,x+d*i,wing+2,'n')
                        dot(x+d*i,wing+2,if(i%3==0) 'v' else 'p')
                    }
                }
            }
        }
        if(k==0 || skim) ripple(111,156,(t-.45)/.134)
        if(skim) {
            ripple(111+174*.13,156,(t-.58)/.13)
            ripple(111+174*.26+79*run(.033/.323),156,(t-.71)/.13)
        }
        if(orbit) ripple(111,156,(t-.733)/.145)
        if(k==0) for(i in -1..1) chinDrop(x,y,i)
        bat(x,y,fold=fold,stroke=stroke,bank=bank,dip=dip,roll=roll)
        if(y>154.35 && dip>.75) line(x-1,156,x+1,156,'w')
    }

    private const val MOON = "i.............i/iy...........yi/iwy.........ywi/iywi.......iwyi/.iwwii...iiwwi/.iywwwiiiwwwyi/..iywwwwwwwyi/...iyyyyyyyi/....ioooooi/.....iiiii"
    private val cradleRows=MOON.split('/')

    // Separate along the existing seam. Each horn hooks its own moving wingtip.
    private fun Stage.moonWings(x: Double, y: Double, stroke: Double, open: Double) {
        val wrist=span(stroke,0.0).roundToInt()
        val tip= -9*stroke+1.25*cos(sec*11.4)*abs(stroke)
        val gap=((wrist-3)*open).roundToInt()
        val bottom=mix(y+4,y-2+tip,open)
        for(r in cradleRows.indices) {
            val row=cradleRows[r]
            for(c in row.indices) if(row[c]!='.') {
                val d=if(c<7) -1 else 1
                val ink=if(gap>0 && (c==6 || c==7)) 'i' else row[c]
                dot(x+c-7+d*gap,bottom+r-9,ink)
            }
        }
    }

    private fun Stage.rollingMoon(x: Double, y: Double, angle: Double) {
        val ca=cos(angle); val sa=sin(angle)
        val px=x.roundToInt(); val py=y.roundToInt()
        for(j in -9..9) for(i in -9..9) {
            val c=7+(i*ca-j*sa).roundToInt()
            val r=5+(j*ca+i*sa).roundToInt()
            if(r in cradleRows.indices && c in cradleRows[r].indices) {
                val ink=cradleRows[r][c]
                if(ink!='.') dot(px+i,py+j,ink)
            }
        }
    }

    private fun Stage.lua() {
        val k=route
        val ease=hold(.374,.439,.47,.559)
        val rest=if(k==0) phase(.469,.585) else 0.0
        val string=if(k==1) phase(.471,.657) else 0.0
        val pull=if(k==1) phase(.45,.547) else 0.0
        val open=if(k==3) phase(.472,.64) else 0.0
        val angle=if(k==2) 2*PI*phase(.46,.74) else 0.0
        val fold=rest+if(k==2) .72*arc(.47,.708) else 0.0
        val stroke=beat()*(1-.75*ease)*(1-.35*open)
        val sway=sin(sec*2.6)*(1-ease)*(if(k==2) 1-hold(.47,.57,.635,.725) else 1.0)
        val base=enter(112.0,.43)+out(.602,181.0)
        val seat=102+22*hold(.17,.43,.647,.928)+2.6*sway+2*arc(.43,.495)
        val x=base-17*sin(angle)+1.4*rest*sin(sec*2.2)
        val y=seat+7*(cos(angle)-1)+rest-4*pull
        val mx: Double
        val my: Double
        when {
            k==2 && t>=.60 -> {
                // At half a turn the feet point skyward. The crescent sails free.
                val age=(t-.6)*13
                mx=112+28.48*age
                my=98-11*phase(.6,.806)+1.5*sin(4*age)*phase(.618,.72)
            }
            k==2 -> {
                mx=x+6*sin(angle)
                my=y-6+6*cos(angle)
            }
            else -> {
                mx=enter(112.0,.43,.0,263.0)+out(.602,181.0)-17*pull-7*string+2*string*sin(sec*3)
                my=seat+4+3*hold(.0,.05,.314,.423)-28*string+2*string*sin(sec*4)
            }
        }
        if(pull>0) {
            val knot=x+3
            val mid=(mx+7+knot)*.5-2*sin(PI*pull)
            val midY=(my-9+y-1)*.5+3*(1-string)
            line(mx+7,my-9,mid,midY,'y'); line(mid,midY,knot,y-1,'y')
        }
        when {
            open>0 -> moonWings(x,y,stroke,open)
            k==2 -> rollingMoon(mx,my,angle)
            else -> sprite(mx,my,MOON)
        }
        bat(x,y,fold=fold,asleep=rest>.77,stroke=stroke,bank=.88*sin(angle)+.32*string,roll=-angle)
        if(pull>0) { dot(x+3,y-1,'h'); dot(x+3,y,'f') }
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
        // Tie off the tip; the loose leaf must not look like a second catch.
        line(x+5,y-1,x+4,y+3,'i'); line(x+6,y-1,x+5,y+2,'f')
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
        branch(x-drift,vine)
        val hip=y-lift
        val face=hip-1-chin
        focus(x+2,hip-6)
        for(d in -1..1 step 2) {
            val ankle=x-3+4*d-drift*(1-loose)
            val grip=mix(vine-1,hip-5-3*rest,loose)
            hook(x-2+d*3,hip-5,ankle+d*5*loose,grip,d,if(d<0) 'j' else 'h')
            if(loose<.09) {
                line(ankle-1,vine-1,ankle+1,vine-1,'f')
                line(ankle+1,vine-1,ankle+1,vine+1,'f')
            }
        }
        sprite(x,hip,SLOTH)
        if(rest>.26) {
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

    // The left end of the stem is the pivot. Inverse sampling keeps the edge solid.
    private fun Stage.lastBlade(sx: Double, sy: Double, angle: Double, eaten: Int=0) {
        val ca=cos(angle); val sa=sin(angle)
        val px=sx.roundToInt(); val py=sy.roundToInt()
        for(j in -13..11) for(i in -3..13) {
            val c=(i*ca+j*sa).roundToInt()+eaten
            val r=(j*ca-i*sa).roundToInt()+4
            if(r in leafRows.indices && c>=eaten && c<leafRows[r].length) {
                val ink=leafRows[r][c]
                if(ink!='.') dot(px+i,py+j,if(eaten>0 && c==eaten) 'i' else ink)
            }
        }
    }

    private fun Stage.folha() {
        val k=route
        val x=swing(91.0)
        val y=112+12*phase(.06,.414)-12*phase(.7,.977)+1.7*sin(sec*2.5)
        val grab=hold(.296,.45,.496,.64)
        val fan=if(k==2) hold(.45,.534,.745,.833) else 0.0
        val wave=sin((t-.45)*18*5.7)*fan
        val bite=if(k==0) phase(.479,.589) else 0.0
        val chew=if(k==0) phase(.59,.628)+phase(.644,.682)+phase(.697,.74) else 0.0
        val blink=if(k==1) phase(.553,.615) else 0.0
        val tickle=if(k==3) sin((t-.589)*18*12)*arc(.589,.683) else 0.0
        val sneeze=if(k==3) 2.8*arc(.652,.692)-3.1*arc(.692,.736) else 0.0
        val chin=1.6*arc(.32,.47)+1.5*tickle+sneeze+sin(PI*chew)-blink+1.2*fan
        val face=y-1-chin
        val hx=mix(x+10+7*grab,x+10,bite)+3*fan+2*wave
        val hy=mix(y+3-8*grab,face-2+4*phase(.66,.763),bite)+3.5*wave-2*fan
        sloth(x,y,hx,hy,shut=blink>.56 || abs(tickle)>.42 || abs(sneeze)>1.8 || wave<-.52,chin=chin)
        if(t<.45) {
            val u=phase(.306,.45)
            lastBlade(mix(enter(119.0,.486,.0,259.0),hx,u),
                mix(97+6*sin(sec*3.1)+11*phase(.13,.355),hy,u),.44*sin(sec*4)*(1-u))
        } else when(k) {
            0 -> {
                val eaten=(13*chew/3).roundToInt()
                if(eaten<13) lastBlade(mix(hx,x+8,bite),mix(hy,face-2,bite),.14*bite,eaten)
                if(chew>0) line(x+6,face-2,x+8,face-2,'i')
            }
            1 -> {
                // A gust turns the tip back over the eyes. The wrist goes on empty.
                val q=phase(.45,.608)
                lastBlade(x+17-16*q, mix(y-5,face-6,q)-7*arc(.45,.608),.3*q-.44*arc(.45,.55))
            }
            2 -> {
                lastBlade(hx,hy,.76*wave-.25*fan)
                dot(hx,hy,'f'); dot(hx+1,hy+1,'h')
            }
            else -> {
                val q=phase(.46,.589)
                val age=max(0.0,(t-.692)*18)
                val puff=25*age+37*(1-exp(-age*1.65))
                // Sample the nose at release; the vine retreats in the other direction.
                val sx=if(age>0) 98.41+puff else mix(x+17,x+7,q)+12*arc(.45,.586)
                val sy=if(age>0) 118.54-18*(1-exp(-age*1.7))+4*sin(age*4)
                       else mix(y-5,face-4,q)-10*arc(.45,.589)
                lastBlade(sx,sy,.21*tickle+.55*sin(age*5))
            }
        }
    }

    // Moving feet use distance only in stance; the far paw stays tucked in a jump.
    private fun Stage.bridgeKid(x: Double, sole: Double, turn: Double, walk: Double,
                                up: Double, squat: Double, toe: Double) {
        val d=if(turn<.5) -1 else 1
        val side=2*turn-1
        val pace=walk*(1-up)
        val hip=sole-1-toe+1.15*squat-abs(sin(x*PI/4))*pace
        val w=(9*(1-(BANK-sole)/37)).roundToInt()
        if(w>0) shadow(x,BANK,w)
        for(j in -1..1 step 2) {
            val step=x*d/8+if(j==1) .5 else 0.0
            val u=step-floor(step)
            val swing=max(0.0,2*u-1)
            val off=8*(.25-u+swing-sin(2*PI*swing)/(2*PI))*pace
            val xx=x+2*j+d*off-j*up
            val yy=sole-2*pace*sin(PI*swing)-up
            line(x+2*j,hip-3,xx,yy,'i'); dot(xx+d,yy,'h')
        }
        line(x-3*side,hip-3,x-7*side,hip-1-3*up,'h')
        dot(x-8*side,hip-2-3*up,'r')
        sprite(x,hip,if(abs(side)<.47) FRONT else BABY,d)
    }

    private fun Stage.ponte() {
        val k=route
        val x=swing(92.0)
        val reach=hold(.316,.45,.58,.721)
        val kid=enter(107.0,.436,.016,254.0)
        val toe=hold(.366,.449,.459,.514)
        val load=when(k) {
            0 -> 2*arc(.45,.531)+arc(.641,.733)
            1 -> -1.5*arc(.45,.484)
            2 -> 2*hold(.45,.531,.61,.74)
            else -> 2*hold(.455,.542,.555,.58)-2*arc(.58,.635)
        }
        val y=114+21*phase(.21,.448)-18*phase(.691,.946)+load
        val cx: Double
        val cy: Double
        val grip: Double
        val turn: Double
        val walk: Double
        val tuck: Double
        val squash: Double
        val welcome=1-phase(.406,.436)
        val hand=phase(.386,.45)
        var push=0.0
        var wave=0.0
        when(k) {
            0 -> {
                val lift=hold(.468,.544,.609,.685)
                cx=kid+lift*(x+18-kid+3*sin(2*PI*linear(.493,.655)))+out(.726,162.0)
                cy=BANK-13*lift
                grip=hand-phase(.686,.715)
                turn=phase(.69,.725)
                walk=welcome+phase(.726,.753)
                tuck=lift*.64
                squash=arc(.685,.704)
            }
            1 -> {
                val run=max(0.0,(t-.541)*17)
                cx=kid+3.4*linear(.521,.541).pow(2)+20*run
                cy=BANK-flight(.55,.604,12.0)-flight(.625,.669,8.0)
                grip=hand-phase(.463,.493)
                turn=phase(.485,.521)
                walk=welcome+phase(.521,.544)-hold(.545,.55,.604,.616)-hold(.62,.625,.669,.681)
                tuck=arc(.55,.604)+arc(.625,.669)
                squash=arc(.526,.55)+arc(.604,.625)+arc(.669,.688)
                wave=2.5*arc(.45,.481)+5*arc(.494,.562)+3*arc(.562,.627)
            }
            2 -> {
                val climb=phase(.458,.569)
                val ride=phase(.565,.668)
                cx=mix(kid,x+18,climb)-22*ride
                cy=mix(BANK,y-8,climb)-2*arc(.485,.532)-4*arc(.565,.656)
                grip=hand-phase(.595,.64)
                push=phase(.468,.536)
                turn=0.0
                walk=welcome+.64*hold(.562,.59,.644,.67)
                tuck=.64*arc(.474,.569)
                squash=.7*arc(.658,.688)
            }
            else -> {
                // The hand accelerates the hip to the actual release velocity.
                val coil=phase(.465,.544)
                val kick=linear(.555,.575)
                val air=linear(.575,.646)
                val run=max(0.0,(t-.646)*17)
                cx=kid-4*coil+8.5*kick*kick+50*17*.071*air+15*run+14*(1-exp(-run/.4))
                cy=BANK-10*kick*kick+10*air-flight(.575,.646,21.0)
                grip=hand-phase(.575,.601)
                turn=phase(.507,.546)
                walk=welcome+.45*arc(.465,.544)+phase(.646,.66)
                tuck=arc(.575,.646)
                squash=arc(.532,.555)+arc(.646,.666)
                push=turn
            }
        }
        val palm=if(k==2) push else 0.0
        val hx=mix(x+9+3*reach,min(cx-4+3*palm,x+17),grip)
        val carry=if(k==3 && t>.575) 137-4*arc(.575,.601) else cy-8-toe+5*push+3*palm
        val hy=mix(y+1+8*reach,carry,grip)-wave
        val chin= -2*reach+if(k==2) 3.2*hold(.487,.579,.628,.727) else 0.0
        sloth(x,y,hx,hy,chin=chin,shut=squash>.85 || k==2 && t in .592.. .624)
        bridgeKid(cx,cy,turn,walk,tuck,squash,toe)
        if(grip>.06 && palm<.78 && !(k==3 && t>.575)) {
            val px=mix(cx-4,hx,grip)
            val py=mix(cy-4,hy,grip)
            limb(cx-2,cy-3,px,py,'s','h')
            if(grip>.95) dot(hx,hy,'f')
        }
        if(palm>.75 && grip>.84) line(hx-1,hy,hx+2,hy,'f')
        if(k==2 && t>.485) {
            // A second grip on the fur, then on the braid while riding.
            val ride=phase(.616,.676)
            val hold=phase(.485,.538)
            limb(cx+1,cy-3,cx+1-3*hold,mix(cy-3, y-16,ride),'s','f')
        }
    }

    private val mistRows=CLOUD.split('/')
    private fun Stage.mistPillow(cx: Double, base: Double, squash: Double) {
        val h=9-squash.roundToInt()
        if(h==9) { sprite(cx,base,CLOUD); return }
        for(i in 0..h) {
            val row=mistRows[(i*9.0/h).roundToInt()]
            for(j in row.indices) if(row[j]!='.') dot(cx-11+j,base-h+i,row[j])
        }
    }

    // The shower happens while the hand holds the cloud still. Only the outside
    // drops make it to the path; those over the face split on the crown.
    private fun Stage.mistShower() {
        for(i in 0..12) {
            val age=19*(t-.609-.008*i)
            if(age<0 || age>1.2) continue
            val x=98+(i*7)%15
            val start=102.0
            val end=when(x) {
                in 99..105 -> 111.0
                98,106 -> 112.0
                107,108 -> 114.0
                else -> BANK
            }
            val life=sqrt(2*(end-start)/115)
            val since=age-life
            if(since<0) {
                val tip=start+57.5*age*age
                line(x,max(start,tip-2),x,tip,'l'); dot(x,tip,'w')
            } else if(since<.26) {
                val u=since/.26
                for(d in -1..1 step 2) dot(x+d*3*u,end-4*u*(1-u),'l')
            }
        }
    }

    private fun Stage.rede() {
        val k=route
        val reach=phase(.304,.45)
        val vx= -39+134*sin(.5*PI*linear(.0,.45))-134*(1-cos(.5*PI*linear(.75,1.0)))
        val vy=112+10*phase(.16,.44)-14*phase(.77,.958)
        val pull=phase(.45,.555)
        val incoming=enter(119.0,.45,.0,263.0)
        val bottom=127+2*sin(sec*3)*(1-reach)
        var x=vx
        var hip=vy
        var cx=incoming
        var cy=bottom
        var hx=x+10+3*reach
        var hy=vy+3-2*reach
        var chin=0.0
        var loose=0.0
        var rest=0.0
        var squash=0.0
        var covered=false
        var asleep=false
        when(k) {
            0 -> {
                rest=phase(.559,.665)
                loose=phase(.552,.608)
                squash=2*phase(.549,.587)+arc(.56,.617)
                if(t>=.45) x=95+out(.604,174.0)
                hip+=squash+rest*(2.6*sin((t-.56)*19*2.2)+122-vy)
                cx=mix(incoming,x+3,pull)
                cy=mix(bottom,hip+9-squash,pull)
                hx=mix(hx,x+1,pull)-4*rest
                hy=mix(hy,hip,pull)-6*rest
                chin= -1.6*rest
                asleep=rest>.57
            }
            1 -> {
                val lift=phase(.475,.604)
                val overhead=phase(.524,.606)
                val rain=hold(.609,.636,.727,.77)
                cx=mix(incoming,x+20,pull)-11*overhead
                cy=mix(bottom,vy+3,pull)-23*lift
                hx=mix(hx,cx-4,pull)
                hy=mix(hy,cy-1+lift,pull)
                chin=2*arc(.47,.61)-arc(.63,.672)-arc(.69,.725)
                asleep=rain>.24
            }
            2 -> {
                val blanket=phase(.53,.66)
                cx=mix(incoming,x+9,pull)-7*blanket
                cy=mix(bottom,vy+8,pull)-5*blanket
                hx=mix(hx,cx+1,pull)-5*blanket
                hy=mix(hy,cy-5,pull)-3*blanket
                chin=1.4*arc(.536,.635)-.7*blanket
                covered=true
                asleep=blanket>.72
            }
            else -> {
                val platform=phase(.477,.535)
                val kick=linear(.511,.535)
                val drop=linear(.535,.559)
                val across=linear(.569,.622)
                val home=linear(.633,.684)
                val catch=arc(.684,.6993)
                val brace=hold(.521,.535,.665,.684)
                loose=brace
                squash=3.45*arc(.559,.569)+4*arc(.622,.633)
                x+=7*kick*kick+14*drop+3*across-24*home
                hip+=12*drop*drop+squash-flight(.569,.622,15.0)-
                    12*home-flight(.633,.684,13.5)+4*catch
                cx=mix(incoming,116.0,platform)+3*across+out(.633,151.0)
                cy=mix(bottom,143.0,platform)-12*phase(.641,.85)
                val press=hold(.477,.502,.508,.529)
                hx=mix(hx,x+7,platform)+4*press+5*arc(.56,.621)-6*home
                hy=mix(hy,hip+1,platform)+7*press-8*arc(.569,.622)-6*home
                chin= -2*arc(.486,.551)+2*arc(.591,.642)-catch
                asleep=squash>2 || catch>.56
            }
        }
        if(!covered) mistPillow(cx,cy,squash)
        sloth(x,vy,hx,hy,shut=asleep,chin=chin,lift=vy-hip,loose=loose,rest=rest,drift=x-vx)
        if(covered) mistPillow(cx,cy,squash)
        if(covered || k==1 && t>.51) {
            line(hx-1,hy,hx+1,hy,'f'); dot(hx+1,hy+1,'h')
        }
        if(k==1) mistShower()
    }
}
