plugins {
    id("java-library")
    alias(libs.plugins.jetbrains.kotlin.jvm)
    alias(libs.plugins.detekt.gradle.plugin)
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation(projects.data.dataBase)
    implementation(projects.data.dataTest)
    implementation(projects.domain.domainBase)
}
