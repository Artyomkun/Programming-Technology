plugins {
    `kotlin-dsl`
}

repositories {
    google()
    mavenCentral()
    gradlePluginPortal()
}

dependencies {
    implementation(libs.gradle)
    implementation(libs.kotlinGradlePlugin)
    implementation(libs.composeCompilerGradlePlugin)
    implementation(libs.comAndroidApplicationGradlePlugin)
    implementation(libs.orgJetbrainsKotlinPluginComposeGradlePlugin)
}