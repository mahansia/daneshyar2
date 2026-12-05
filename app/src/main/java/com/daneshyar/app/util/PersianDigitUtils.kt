package com.daneshyar.app.util
object PersianDigitUtils {
 fun String.toPersianDigits(): String = map { if (it in '0'..'9') ('۰'.code + it.code-'0'.code).toChar() else it }.joinToString("")
 fun formatMoney(value: Long, rial: Boolean=false): String = String.format("%,d",value).replace(",","٬").toPersianDigits()+if(rial) " ریال" else " تومان"
}
