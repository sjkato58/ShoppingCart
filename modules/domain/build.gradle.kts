plugins {
    id("java-library")
    alias(libs.plugins.jetbrains.kotlin.jvm)
    alias(libs.plugins.detekt.gradle.plugin)
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation(libs.kotlinx.coroutines)
    implementation(libs.koin)
    implementation(project(":modules:data-base"))
    implementation(projects.modules.domainModels)
    implementation(projects.modules.utilities)

    testImplementation(libs.junit)
    testImplementation(libs.koin.test)
    testImplementation(projects.modules.data)
    testImplementation(project(":modules:data-test"))

    testImplementation(libs.kotlinx.coroutines.test)
}