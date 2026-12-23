package com.tchellosimis.entretempo

/** All channels are opaque ARGB8888. Scene coordinates are logical pixels. */
data class Tone(val key:Int, val strong:Int, val side:Int, val deep:Int, val muted:Int)
data class Scene(val time:Double, val hour:Double, val date:String, val season:Int, val rain:Double, val still:Boolean, val rise:Double, val set:Double, val cloud:Double, val tone:Tone)
data class Palette(val top:Int,val sky:Int,val haze:Int,val rim:Int,val back:Int,val far:Int,val tower:Int,val shade:Int,val leaf:Int,val mid:Int,val water:Int,val depth:Int,val foam:Int,val light:Int,val cream:Int,val gold:Int,val red:Int,val ink:Int)
interface Actors { fun draw(pixels:IntArray, v:Scene, p:Palette, night:Boolean) }
