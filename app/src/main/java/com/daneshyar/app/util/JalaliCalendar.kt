package com.daneshyar.app.util
import java.time.LocalDate
/** Gregorian/Jalali conversion using the 33-year break cycle. */
data class JalaliDate(val year:Int,val month:Int,val day:Int) {
 companion object {
  private val breaks=intArrayOf(-61,9,38,199,426,686,756,818,1111,1181,1210,1635,2060,2097,2192,2262,2324,2394,2456,3178)
  fun jalCal(jy:Int):Int { var jp=breaks[0]; var leapJ=-14; for(i in 1 until breaks.size){ val jm=breaks[i]; val jump=jm-jp; if(jy<jm) break; leapJ+=jump/33*8+(jump%33)/4; jp=jm }; val n=jy-jp; leapJ+=n/33*8+(n%33+3)/4; if((breaks.last()-jp)%33==4 && breaks.last()-jy==4) leapJ++; val gy=jy+621; val leapG=gy/4-(gy/100+1)*3/4-150; return (leapJ-leapG+1)%4 }
  fun fromGregorian(g:LocalDate):JalaliDate { var jy=g.year-621; var start=toGregorian(jy,1,1); if(g.isBefore(start)){jy--;start=toGregorian(jy,1,1)}; var d=java.time.temporal.ChronoUnit.DAYS.between(start,g).toInt(); val m=if(d<186)d/31+1 else (d-186)/30+7; val day=if(m<=6)d%31+1 else (d-186)%30+1; return JalaliDate(jy,m,day) }
  fun toGregorian(jy:Int,jm:Int,jd:Int):LocalDate { val gy=jy+621; val march=jalCal(jy); val base=LocalDate.of(gy,3,21).plusDays((march-1).toLong()); val days=if(jm<=6)(jm-1)*31+jd-1 else 186+(jm-7)*30+jd-1; return base.plusDays(days.toLong()) }
 }
}
