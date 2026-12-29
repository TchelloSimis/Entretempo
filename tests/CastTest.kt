package com.tchellosimis.entretempo

// Colors used by ../16/visits.js; the rest of the landscape is a uniform background.
private fun rgb(value: Int) = value or -0x1000000
private val palette = Palette(0,0,0,0,0,0,0,rgb(0x254258),0,rgb(0x487888),rgb(0xb46e64),0,0,
    rgb(0xffb685),rgb(0xfff2cf),rgb(0xffd574),rgb(0xeb6748),rgb(0x112538))
private val base = Scene(0.0,16.5,"2026-12-23",1,0.0,false,6.0,18.0,0.0,Tone(0,0,0,0,0))
private val pixels = IntArray(240*234)
private fun render(a: Cast, v: Scene, night: Boolean = false): Int {
    pixels.fill(rgb(0x294052))
    a.draw(pixels,v,palette,night)
    return pixels.contentHashCode()
}

private class Story(val name: String, val seconds: Int, val expected: IntArray,
                    val x: Double? = null, val y: Double = 0.0, val action: Double = -1.0,
                    val bx: Double = 0.0, val by: Double = 0.0)

// Reviewed 0.23 Kotlin poses on the original JS timing and input fixtures.
// Composite the runs over an opaque RGB background. Fold all row-major
// ARGB pixels, then all frames in each block, with h = 31*h + value, starting at 1.
// One second per block at 30 Hz; ten seconds at 5 Hz for autonomous three-minute runs.
private val stories = listOf(
    Story("capy", 25, intArrayOf(
            -524227327,1636647059,-1989116079,1497453243,544642984,667462031,
            647643750,414065900,1651359949,-200728721,1611245296,1400894038,
            -983546042,-1377042537,-140514672,-2004161705,-278506583,-409036847,
            -1428752962,-1668951543,1294053679,897731636,268922225,1928410199,
            1453854869), 12.0, 144.0, 8.0, 103.0, 143.0),
    Story("owl", 13, intArrayOf(
            -618403373,1185973777,-2026067439,1833148260,1958683416,108243247,
            -557813811,286526741,-1374417398,1755684391,1200050432,467251427,
            -715926466), 18.0, 123.0, 5.1, 61.0, 137.0),
    Story("boat", 14, intArrayOf(
            85354658,1001653062,-992332607,680409676,-545656881,-2086810703,
            1297582906,-1070906996,-827386341,1149373231,-1051400670,-714139448,
            -1294887396,-105014847), 182.0, 161.0, 5.5, 126.0, 172.0),
    Story("frog", 7, intArrayOf(
            -1993207685,1382346789,1290916582,-2071492971,1988897280,1830293874,
            1538913453), 52.0, 199.0, 1.0, 52.0, 199.0),
    Story("carp", 11, intArrayOf(
            -2113739906,737562253,1423189725,932105190,2105577501,-1452341795,
            892340796,-1487428937,-1866962739,1520337542,-1088637034), 157.0, 183.0, 0.2, 157.0, 183.0),
    Story("owl", 13, intArrayOf(
            1830311952,-1928352381,1276588236,1503916270,-880281192,354580783,
            284377357,362195797,-1411419126,1246590311,172567488,-785405827,
            1295505153), 222.0, 123.0, 5.1, 179.0, 137.0),
    Story("capy", 23, intArrayOf(
            -1267831859,957987688,1672969424,1906096941,1869335202,785159508,
            424199126,1799590548,-1167363316,-1986388364,413156952,304117687,
            -1443032466,997115077,-2135532274,599197726,2125798839,-2131319437,
            -1090181911,1040345942,1785407717,761130530,-212532900), 222.0, 144.0),
    Story("boat", 15, intArrayOf(
            1374375058,-1740540724,-1369394454,-787801781,598211550,-97746243,
            -657582597,1447771416,-52116988,78890291,-1185359949,946417938,
            -1292886746,-1850333189,-304559819), 72.0, 163.75),
    Story("frog", 7, intArrayOf(
            2145777614,-1527905433,701339675,-382553164,-1830236237,1917583618,
            -1802349363), 215.75, 199.25),
    Story("carp", 11, intArrayOf(
            366261807,1823922627,1582688556,623516236,897300416,-1365733696,
            -1777712474,1683387537,-1593220829,23979583,1354322548), 80.75, 179.5),
    Story("quack", 2, intArrayOf(
            1715012940,-1428501129)),
    Story("flap", 3, intArrayOf(
            157230995,421222804,-473825130)),
    Story("dip", 4, intArrayOf(
            -489570239,-2069227170,846447092,-235095399)),
    Story("ship", 11, intArrayOf(
            2088144960,729797881,-300489904,-503969146,-1252673886,-1674697127,
            1302409135,-246208232,-382186250,-1688936813,1455579591)),
    Story("day", 180, intArrayOf(
            1261233209,-1798054763,558791847,-795550199,2033689474,1406627373,
            277458729,-773531164,488871797,-664926393,1046002628,-624299666,
            1121485573,1838717575,-445122316,391203412,1214726525,733120357)),
    Story("night", 180, intArrayOf(
            1092896977,-2072167881,-331904907,-245171645,-194178594,1360687527,
            718961854,-694671081,176128494,1709197951,1669298789,909913613,
            -1781560016,-538262744,237901854,1358601341,1128523361,890019497)),
    Story("rain", 180, intArrayOf(
            -1182482790,978246615,-1899418415,193214109,990597829,791608317,
            98241749,-381007802,570374835,1097540856,1794629858,-1185901634,
            294996523,1513826980,1590319858,-31443174,1432294787,1441582090)),
    Story("autumn", 180, intArrayOf(
            1261233209,1040367384,134169930,-564525640,395777658,-1786791935,
            -228740192,1649221925,1030931183,-1192673029,333661667,-933971713,
            173205660,-1339221472,1542342002,1263591733,2097205834,878288293))
)

private fun compare(story: Story): Int = with(story) {
    val auto = seconds==180
    val a = Cast(if (auto) -1 else 15)
    val night = name=="night" || name=="ship" || name=="owl"
    val view = base.copy(hour=if (name=="ship") 21.5 else 16.5, rain=if (name=="rain") .35 else 0.0,
        season=if (name=="autumn") 3 else 1)
    val fps = if (auto) 5 else 30
    val block = if (auto) 50 else 30
    check(expected.size*block == seconds*fps)
    var hash = 1
    for (i in 0 until seconds*fps) {
        hash = hash*31 + render(a,view.copy(time=i.toDouble()/fps),night)
        if (i==0) {
            if (x!=null) check(a.explore(x,y) && a.scene()==name)
            val taps = when (name) { "quack" -> 1; "flap" -> 2; "dip", "ship" -> 3; else -> 0 }
            repeat(taps) { check(a.tap(91.0,184.0)) }
        }
        if (i==(action*fps+.5).toInt()) check(a.explore(bx,by))
        if ((i+1)%block==0) {
            check(hash==expected[i/block]) { "$name x=$x frame $i: $hash != ${expected[i/block]}" }
            hash = 1
        }
    }
    if (!auto) check(a.scene()==null)
    seconds*fps
}

private fun gates() {
    val a = Cast(15)
    check(!a.tap(91.0,184.0) && !a.explore(12.0,144.0))
    render(a,base)
    check(!a.tap(108.01,184.0) && !a.tap(91.0,197.01))
    check(!a.explore(38.0,153.0) && !a.explore(202.0,101.0) && !a.explore(200.0,222.0))
    check(a.explore(12.0,144.0))
    val live = render(a,base.copy(time=1.4))
    check(live==render(a,base.copy(time=10.0,still=true)))
    check(!a.explore(12.0,144.0) && a.scene()=="capy")
    check(render(a,base.copy(time=10.1))!=live)
    val b = Cast(15)
    render(b,base.copy(still=true))
    check(b.tap(108.0,184.0) && b.tap(91.0,197.0))
    val c = Cast(15)
    check(render(b,base.copy(time=.6))==render(c,base.copy(time=.6)))
    val ship = Cast(15)
    render(ship,base.copy(hour=21.0),true)
    repeat(3) { check(ship.tap(91.0,184.0)) }
    check(!ship.explore(12.0,144.0))
    render(ship,base.copy(hour=21.1,time=4.0),true)
    check(ship.tap(91.0,166.0) && !ship.explore(52.0,199.0))
    val reset = Cast(15)
    render(reset,base)
    repeat(2) { check(reset.tap(91.0,184.0)) }
    render(reset,base.copy(hour=21.0),true)
    check(reset.tap(91.0,184.0) && reset.explore(12.0,123.0) && reset.scene()=="owl")
    val rain = Cast(15)
    render(rain,base.copy(time=5.0,rain=.5))
    check(!rain.explore(12.0,144.0))
}

private fun cadence(fps: Int): List<Int> {
    val a = Cast(15)
    val samples = ArrayList<Int>()
    render(a,base)
    check(a.explore(157.0,183.0))
    for (i in 1..fps*11) {
        val frame = render(a,base.copy(time=i.toDouble()/fps))
        if (i==fps/5) check(a.explore(157.0,183.0))
        if (i%fps==0) samples.add(frame)
    }
    return samples
}

fun main() {
    val count = stories.sumOf { compare(it) }
    gates()
    val reference = cadence(30)
    check(reference==cadence(15) && reference==cadence(60))
    println("Cast OK: ${stories.size} classic scenarios, $count frames; gates and 15/30/60 Hz")
}
