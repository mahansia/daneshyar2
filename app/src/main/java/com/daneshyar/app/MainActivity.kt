package com.daneshyar.app
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.daneshyar.app.util.*
import java.time.LocalDate

class MainActivity:ComponentActivity(){ override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState); setContent { CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) { MaterialTheme(colorScheme=lightColorScheme(primary=Color(0xff0b3a82),secondary=Color(0xff1e6fd9),background=Color(0xfff3f6fc))) { Home() } } } } }
@Composable private fun Home(){ val tiles=listOf("برنامه هفتگی" to "📘","امتحانات" to "🟠","وظایف و تحقیقات" to "✅","اقساط و بدهی" to "💜","حضور و غیاب" to "🟡","یادداشت‌ها" to "📝","تقویم دانشگاهی" to "📅","تایمر مطالعه" to "⏱","نمرات و معدل" to "📊","پروفایل" to "👤","تنظیمات" to "⚙")
 Column(Modifier.fillMaxSize().background(Color(0xfff3f6fc)).verticalScroll(rememberScrollState())) {
  Box(Modifier.fillMaxWidth().height(210.dp).background(Brush.linearGradient(listOf(Color(0xff0b3a82),Color(0xff1e6fd9)))).padding(24.dp)){ Column { Text("سلام، دانشجو",color=Color.White,fontSize=27.sp,fontWeight=FontWeight.Bold); val j=JalaliDate.fromGregorian(LocalDate.now()); Text("${j.year}/${j.month}/${j.day}".toPersianDigits(),color=Color.White) } }
  Column(Modifier.offset(y=(-24).dp).padding(horizontal=16.dp)) {
   Row { Summary("کلاس بعدی","برنامه خود را اضافه کنید",Color(0xff1e6fd9),Modifier.weight(1f)); Spacer(Modifier.width(10.dp)); Summary("امتحان نزدیک","فعلاً امتحانی ثبت نشده",Color(0xffe8590c),Modifier.weight(1f)) }
   Spacer(Modifier.height(10.dp)); Row { Summary("وظایف امروز","کارهایتان را مدیریت کنید",Color(0xff2f9e44),Modifier.weight(1f)); Spacer(Modifier.width(10.dp)); Summary("قسط بعدی","شهریه و پرداخت‌ها",Color(0xff7048e8),Modifier.weight(1f)) }
   Spacer(Modifier.height(20.dp)); tiles.chunked(2).forEach { row->Row { row.forEach { (name,icon)->Card(Modifier.weight(1f).padding(5.dp).height(112.dp).clickable{},shape=RoundedCornerShape(22.dp),elevation=CardDefaults.cardElevation(3.dp)){Column(Modifier.fillMaxSize().padding(14.dp),verticalArrangement=Arrangement.SpaceBetween){Text(icon,fontSize=24.sp);Text(name,fontSize=15.sp,fontWeight=FontWeight.Medium)}} }; if(row.size==1) Spacer(Modifier.weight(1f)) } }
  }
 }
}
@Composable private fun Summary(title:String,body:String,color:Color,modifier:Modifier){Card(modifier,shape=RoundedCornerShape(20.dp),elevation=CardDefaults.cardElevation(4.dp)){Column(Modifier.padding(14.dp)){Text(title,color=color,fontWeight=FontWeight.Bold);Spacer(Modifier.height(8.dp));Text(body,fontSize=12.sp)}}}
