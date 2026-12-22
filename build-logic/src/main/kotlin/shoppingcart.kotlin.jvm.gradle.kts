import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension
import org.gradle.api.tasks.testing.Test

plugins {
    `java-library`
    id("org.jetbrains.kotlin.jvm")
    id("io.gitlab.arturbosch.detekt")
}

val versions = project.buildLogicVersions()

extensions.configure<KotlinJvmProjectExtension> {
    jvmToolchain(versions.projectJvmTarget)
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
}
