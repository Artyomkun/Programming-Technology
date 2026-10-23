import org.gradle.kotlin.dsl.implementation

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.google.devtools.ksp") version "2.3.13"
}

group = "org.example"
version = "1.0-SNAPSHOT"

android {
    namespace = "homework"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.homework"
        minSdk = 33
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        signingConfig = signingConfigs.getByName("debug")
    }

    buildFeatures {
        viewBinding = true
        compose = true
    }

    lint {
        disable += "PropertyEscape"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildToolsVersion = "36.0.0"
    ndkVersion = "28.2.13676358"
}

dependencies {
    implementation(platform(libs.androidxComposeBom))
    implementation(libs.ui)
    implementation(libs.uiToolingPreview)
    debugImplementation(libs.uiTooling)
    implementation(libs.material3)
    implementation(libs.androidxActivityCompose)
    implementation(libs.coreKtx)
    implementation(libs.appcompat)
    implementation(libs.fragmentKtx)
    implementation(libs.material)
    implementation(libs.coreSplashscreen)
    implementation(libs.navigation.fragment)
    implementation(libs.navigation.ui)
    implementation(libs.lottie)
    implementation(libs.roomRuntime)
    implementation(libs.roomKtx)
    implementation(libs.lifecycleRuntimeKtx)
    ksp(libs.roomCompiler)
}
