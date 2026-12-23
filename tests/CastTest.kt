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

// Golden poses from the unmodified ../16/cast/cast.js, run in Node. For each fillRect,
// composite CSS RGBA over opaque RGB with nearest channel rounding. Fold all row-major
// ARGB pixels, then all frames in each block, with h = 31*h + value, starting at 1.
// One second per block at 30 Hz; ten seconds at 5 Hz for autonomous three-minute runs.
private val stories = listOf(
    Story("capy", 25, intArrayOf(
            -297375044,-2058119312,1583296231,989638860,602192336,-76197924,
            1105672028,1866192813,-146633146,1757599881,934122046,-937679705,
            -538835148,1065392787,-1193814719,515679693,677626446,1688207247,
            -1686695815,-853286546,-58414538,404304346,-199524742,-1372968682,
            -1087428458), 12.0, 144.0, 8.0, 103.0, 143.0),
    Story("owl", 13, intArrayOf(
            103607403,-363760533,986843912,1583223423,-2064400329,-111095421,
            -539889877,340544623,721208602,1874119713,1308038178,-1305073711,
            240198010), 18.0, 123.0, 5.1, 61.0, 137.0),
    Story("boat", 14, intArrayOf(
            -1508321555,-1897966426,196173521,-931434611,579449666,1102161992,
            1584027739,-547366035,1951660666,-1618591291,1547291365,-1347753892,
            -900019730,-1436305383), 182.0, 161.0, 5.5, 126.0, 172.0),
    Story("frog", 7, intArrayOf(
            362349254,-1072535956,-1897158703,-150494957,884462501,1293128934,
            869958877), 52.0, 199.0, 1.0, 52.0, 199.0),
    Story("carp", 11, intArrayOf(
            -1624712644,391584966,-801626174,-1989288737,1482215922,728715771,
            -1661292416,-1651426560,-1514487055,-883068025,1680933281), 157.0, 183.0, 0.2, 157.0, 183.0),
    Story("owl", 13, intArrayOf(
            1567228922,833388803,222632209,866840522,-1374799918,-951550360,
            -451091575,1095667687,-930862703,1401889529,-543302258,363572420,
            240198010), 222.0, 123.0, 5.1, 179.0, 137.0),
    Story("capy", 23, intArrayOf(
            820770582,-233921078,-66948709,1503783886,900037552,-479176830,
            -1014840092,1227720741,-1124993125,-94709003,-2056768042,-821596186,
            -1133039215,560867851,1341970508,-1954659674,-1197663989,827089596,
            -447917096,20071803,-1358097868,-1078114266,-190666033), 222.0, 144.0),
    Story("boat", 15, intArrayOf(
            952769759,1267996149,-1878658137,1746822982,-275829480,690816559,
            -1647191586,-461050567,-1645871100,-668219143,-768076246,425681246,
            1532600584,-373237319,1890055950), 72.0, 163.75),
    Story("frog", 7, intArrayOf(
            -690584993,2098751446,-2080289152,-2126744497,-1147199666,-970038353,
            869958877), 215.75, 199.25),
    Story("carp", 11, intArrayOf(
            -689088964,-503035339,-2034035215,109281630,1400223540,1380544055,
            -1550919618,-491766079,-721432576,-883068025,1680933281), 80.75, 179.5),
    Story("quack", 2, intArrayOf(
            -1807777896,1333907095)),
    Story("flap", 3, intArrayOf(
            1772429171,1184654176,1429361963)),
    Story("dip", 4, intArrayOf(
            912843902,-1043050387,49573962,189227903)),
    Story("ship", 11, intArrayOf(
            -2108593158,-83046427,582238794,-226207564,-1749352898,-1501948621,
            -1542812728,-930834861,-1123540863,849426090,-1018275080)),
    Story("day", 180, intArrayOf(
            83795002,-137758658,-1910887244,-1987005289,-945466040,-156625582,
            -1848973810,521005237,-496342408,1620515264,1193405511,1791741144,
            -204491323,577637213,100012282,-1287276500,-1855454144,-432589951)),
    Story("night", 180, intArrayOf(
            1730367345,-546751318,1587758582,1283822454,-680056122,1465220346,
            -1485797030,-1404158778,947538619,-437996004,-454320524,1333956306,
            -1017453407,833640028,-1602071494,-864689474,-1158654362,-295844849)),
    Story("rain", 180, intArrayOf(
            1809102507,122982247,-1479440068,-2114818215,-1461241084,-239827224,
            -1333500268,-938531499,-1504624745,367446734,-395485126,140304579,
            -407789549,-1637332818,1278504800,-1532171038,-686289025,1410935803)),
    Story("autumn", 180, intArrayOf(
            83795002,-196916430,-612522534,-1869959525,-1311250062,1193750357,
            -133388438,-885794472,-1535204161,2053817830,-607476827,-390765407,
            -1487111715,-954686795,30073635,-2026491501,1432957,-297587570))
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
    println("Cast OK: ${stories.size} JS stories, $count frames; gates and 15/30/60 Hz")
}
