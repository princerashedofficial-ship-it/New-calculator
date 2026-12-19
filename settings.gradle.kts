pluginManagement {
    repositories {
        google()
        mavenCentral()
    }
}

plugin('com.android.application')
plugin('org.jetbrains.kotlin.android')

android {
    namespace 'com.example.calculator'
    compileSdk 34
    defaultConfig {
        applicationId 'com.example.calculator'
        minSdk 21
        targetSdk 34
        versionCode 1
        versionName '1.0'
    }
    buildFeatures {
        compose true
    }
}

dependencies {
    implementation('androidx.core:core-ktx:1.13.0')
    implementation('androidx.compose:compose-bom:2024.05.00')
    implementation('androidx.material3:material3')
    implementation('androidx.activity:activity-compose:1.8.2')
}