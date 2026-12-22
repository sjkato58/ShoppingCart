import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.JavaVersion
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension

plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
    id("io.gitlab.arturbosch.detekt")
}

val versions = project.buildLogicVersions()
val javaVersion = JavaVersion.toVersion(versions.projectJvmTarget)

extensions.configure<KotlinAndroidProjectExtension> {
    jvmToolchain(versions.projectJvmTarget)
}

extensions.configure<LibraryExtension> {
    compileSdk = versions.androidCompileSdk

    defaultConfig {
        minSdk = versions.androidMinSdk
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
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
