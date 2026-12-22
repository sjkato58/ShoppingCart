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
    implementation(projects.data.dataBase)
    implementation(projects.domain.domainBase)
    api(projects.core.utilities)

    testImplementation(libs.junit)
    testImplementation(libs.kotlin.test)
    testImplementation(projects.data.dataTest)
    testImplementation(projects.domain.domainTest)

    testImplementation(libs.kotlinx.coroutines.test)
}