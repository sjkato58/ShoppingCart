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
    implementation(projects.domain.domainBase)
    implementation(projects.core.utilities)

    testImplementation(libs.junit)
    testImplementation(libs.koin.test)
    testImplementation(projects.data.data)
    testImplementation(projects.domain.domainTest)

    testImplementation(libs.kotlinx.coroutines.test)
}