plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.xisaab.xal"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.xisaab.xal"
        minSdk = 24
        targetSdk = 34
        versionCode = 4
        versionName = "2.2"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}
dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    // OCR offline ah (model-ku wuxuu ku jiraa APK-ga)
    implementation("com.google.mlkit:text-recognition:16.0.1")
}
