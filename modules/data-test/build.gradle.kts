plugins {
    id("java-library")
    alias(libs.plugins.jetbrains.kotlin.jvm)
    alias(libs.plugins.detekt.gradle.plugin)
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation(project(":modules:data-base"))
}