# دانشیار
پروژه Android Studio با Kotlin و Jetpack Compose و شناسه `com.daneshyar.app`.

## راه‌اندازی
پروژه را در Android Studio باز کنید، JDK 17 را انتخاب و Gradle Sync را اجرا کنید. در این بسته JAR استاندارد Gradle Wrapper وجود ندارد؛ با نصب Gradle 8.7 و اجرای `gradle wrapper --gradle-version 8.7` آن را بسازید، سپس `./gradlew assembleDebug` را اجرا کنید.

## دریافت APK از GitHub
ریپو را بسازید و push کنید؛ در تب Actions اجرای workflow را باز کنید. artifact با نام `Daneshyar-debug-apk` را دریافت کرده، APK را به گوشی منتقل و نصب کنید.

## فونت
فونت‌ها در `app/src/main/res/font/` هستند. فونت‌های جایگزین Regular، Medium و Bold را با نام‌های `vazirmatn_regular.ttf`، `vazirmatn_medium.ttf` و `vazirmatn_bold.ttf` در همان مسیر بگذارید. وضعیت قابلیت‌های ناقص در `COMPLETION_STATUS.md` ثبت شده است.
