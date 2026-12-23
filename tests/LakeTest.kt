package com.tchellosimis.entretempo

import java.io.File
import java.util.zip.CRC32

private fun c(s:String)=0xff000000.toInt() or s.toInt(16)
private val tone=Tone(c("b0a090"),c("335577"),c("bbaacc"),c("102030"),c("779988"))
private val scenes=listOf(
    Scene(0.0,12.0,"2026-01-01",1,0.0,false,6.0,18.0,0.0,tone),
    Scene(123.4,23.0,"2026-07-01",4,.7,false,6.2,17.7,.85,tone),
    Scene(37.3,6.5,"2026-09-01",3,.12,false,5.8,18.4,.3,tone),
    Scene(5.8,18.0,"2026-04-01",2,0.0,true,6.0,18.0,.55,tone)
)
private val crc=listOf(0x6d4d49e0L,0xe9feef68L,0xc010d7ddL,0x1a24a8d2L)
private val palettes=listOf(
"0c3451 206e96 76c3c8 ffe6ac 73aeb6 4988a0 284f68 133448 195455 6c978c 5194a7 163f50 9dc0b0 b1dbd0 fff5d6 ffce64 e75337 0e2231",
"0c182a 172947 374d6c 5f6d8d 344865 213754 182941 112236 153145 526778 385473 122238 768b99 98c3d1 f9edc2 f5bc73 eb8161 0f1e2f",
"222c4d 584a70 c99391 f1d9a5 a3808a 6b6781 344460 243249 324e58 96828a b38e8d 313d55 cfb192 ead4ac faf1d5 fcc261 e87252 102131",
"18243e 483d5e b66d6f d8b17e ab6a66 7b4f60 37344b 212c41 294252 837278 9d7076 2a2f45 c6a584 dcc599 fbf0c0 fbad58 ee5f41 101f2f")
private fun values(p:Palette)=listOf(p.top,p.sky,p.haze,p.rim,p.back,p.far,p.tower,p.shade,p.leaf,p.mid,p.water,p.depth,p.foam,p.light,p.cream,p.gold,p.red,p.ink)
private fun bytes(p:IntArray):ByteArray { val b=ByteArray(p.size*4); for(i in p.indices){val x=p[i];b[i*4]=(x ushr 24).toByte();b[i*4+1]=(x ushr 16).toByte();b[i*4+2]=(x ushr 8).toByte();b[i*4+3]=x.toByte()};return b }
private fun pixels()=IntArray(240*234){0xff000000.toInt()}
fun main(){
    for(i in scenes.indices){val lake=Lake();if(i==2){lake.touch(100.0,180.0,36.9);lake.touch(30.0,153.0,37.0);lake.touch(120.0,222.0,37.0)};val a=IntArray(240*234);val palette=lake.paint(a,scenes[i],null);check(values(palette)==palettes[i].split(' ').map(::c));check(a.all{it ushr 24==255});val data=bytes(a);val sum=CRC32().apply{update(data)}.value
        val dir=System.getenv("LAKE_REF_DIR");if(dir!=null){val ref=File(dir,"ref$i.bin").readBytes();if(!data.contentEquals(ref)){var count=0;var first=-1;for(j in a.indices)if((0..3).any{data[j*4+it]!=ref[j*4+it]}){if(first<0)first=j;count++};error("cena $i: $count pixels diferentes; primeiro (${first%240},${first/240}), CRC ${sum.toString(16)}")}}
        check(sum==crc[i]){"cena $i: CRC ${sum.toString(16)} esperado ${crc[i].toString(16)}"}
    }
    val lake=Lake();val v=scenes[0];var called=0;var supplied:Palette?=null;val a=pixels();val marker=0xff12ab34.toInt();val p=lake.paint(a,v,object:Actors{override fun draw(pixels:IntArray,v:Scene,p:Palette,night:Boolean){called++;check(!night);supplied=p;pixels[200*240+120]=marker;pixels[233*240+120]=marker}});check(called==1&&p==supplied);check(a[200*240+120]==marker);check(a[233*240+120]==p.ink)
    var sawNight=false;lake.paint(pixels(),scenes[1],object:Actors{override fun draw(pixels:IntArray,v:Scene,p:Palette,night:Boolean){sawNight=night}});check(sawNight)
    val base=pixels();Lake().paint(base,v,null);val invalid=Lake();invalid.touch(120.0,153.999,0.0);invalid.touch(120.0,222.0,0.0);val untouched=pixels();invalid.paint(untouched,v,null);check(base.contentEquals(untouched))
    val touched=Lake();touched.touch(120.0,180.0,0.0);val moved=pixels();touched.paint(moved,v.copy(time=.5),null);val plain=pixels();Lake().paint(plain,v.copy(time=.5),null);check(!moved.contentEquals(plain));val expired=pixels();touched.paint(expired,v.copy(time=2.0),null);val fresh=pixels();Lake().paint(fresh,v.copy(time=2.0),null);check(expired.contentEquals(fresh))
    val overflow=Lake();val lastSeven=Lake();for(i in 0..7){overflow.touch(60.0+i*13,180.0,0.0);if(i>0)lastSeven.touch(60.0+i*13,180.0,0.0)};val first=pixels();val second=pixels();overflow.paint(first,v.copy(time=.5),null);lastSeven.paint(second,v.copy(time=.5),null);check(first.contentEquals(second))
    println("LakeTest: 4 referências de cena e paleta + integração e gestos OK")
}
