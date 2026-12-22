import com.android.build.api.dsl.ApplicationExtension
import org.gradle.api.JavaVersion
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("io.gitlab.arturbosch.detekt")
}

val versions = project.buildLogicVersions()
val javaVersion = JavaVersion.toVersion(versions.projectJvmTarget)

extensions.configure<KotlinAndroidProjectExtension> {
    jvmToolchain(versions.projectJvmTarget)
}

extensions.configure<ApplicationExtension> {
    compileSdk = versions.androidCompileSdk

    defaultConfig {
        minSdk = versions.androidMinSdk
        targetSdk = versions.androidTargetSdk
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = javaVersion
        targetCompatibility = javaVersion
    }

    testOptions {
        unitTests.all {
            it.useJUnitPlatform()
        }
    }
}
