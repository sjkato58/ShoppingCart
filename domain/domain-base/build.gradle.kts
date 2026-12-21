plugins {
    id("java-library")
    alias(libs.plugins.jetbrains.kotlin.jvm)
    alias(libs.plugins.detekt.gradle.plugin)
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    api(projects.data.dataBase)
    api(libs.kotlinx.coroutines)
    api(projects.core.utilities)
}