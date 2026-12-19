plugins {
    alias(libs.versions.toml) "com.android.application"
    alias(libs.versions.toml) "org.jetbrains.kotlin.android"
}

repositories {
    google()
    mavenCentral()
}

android {
    namespace 'com.example.calculator'
    compileSdk = 34
    defaultConfig {
        applicationId = "com.example.calculator"
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.05.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-material")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.activity:activity-compose:1.8.2")
    implementation("androidx.core:core-ktx:1.13.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.0")
}