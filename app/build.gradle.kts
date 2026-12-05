plugins { alias(libs.plugins.android.application); alias(libs.plugins.kotlin.android); alias(libs.plugins.kotlin.compose); alias(libs.plugins.ksp) }
android { namespace="com.daneshyar.app"; compileSdk=34
 defaultConfig { applicationId="com.daneshyar.app"; minSdk=29; targetSdk=34; versionCode=1; versionName="1.0" }
 compileOptions { sourceCompatibility=JavaVersion.VERSION_17; targetCompatibility=JavaVersion.VERSION_17 }
 kotlinOptions { jvmTarget="17" }
 buildFeatures { compose=true }
}
dependencies {
 implementation(platform(libs.compose.bom)); implementation(libs.compose.ui); implementation(libs.compose.preview); implementation(libs.compose.material3); implementation(libs.compose.icons); implementation(libs.activity.compose); implementation(libs.nav.compose); implementation(libs.lifecycle.runtime); implementation(libs.lifecycle.compose)
 implementation(libs.room.runtime); implementation(libs.room.ktx); ksp(libs.room.compiler); implementation(libs.biometric); implementation(libs.security.crypto); implementation(libs.glance.appwidget)
}
