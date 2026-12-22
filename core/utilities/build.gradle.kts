plugins {
    id("shoppingcart.kotlin.jvm")
}

dependencies {
    implementation(libs.kotlinx.coroutines)
    implementation(libs.koin)

    testImplementation(libs.junit.jupiter)
    testImplementation(libs.kotlin.test)

    testImplementation(libs.kotlinx.coroutines.test)
}