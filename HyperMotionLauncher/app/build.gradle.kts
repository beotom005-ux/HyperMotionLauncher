plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.hypermotion.launcher"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.hypermotion.launcher"
        minSdk = 31
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0-alpha"
    }
}
