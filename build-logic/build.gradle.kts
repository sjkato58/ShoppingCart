import org.gradle.api.artifacts.VersionCatalogsExtension

plugins {
    `kotlin-dsl`
}

val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

dependencies {
    implementation("com.android.tools.build:gradle:${libs.findVersion("agp").get().requiredVersion}")
    implementation("org.jetbrains.kotlin:kotlin-gradle-plugin:${libs.findVersion("kotlin").get().requiredVersion}")
    implementation("org.jetbrains.kotlin:compose-compiler-gradle-plugin:${libs.findVersion("kotlin").get().requiredVersion}")
    implementation("io.gitlab.arturbosch.detekt:detekt-gradle-plugin:${libs.findVersion("detekt").get().requiredVersion}")
}

val targetJvm = libs.findVersion("projectJvmTarget").get().requiredVersion.toInt()
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(targetJvm))
    }
}
