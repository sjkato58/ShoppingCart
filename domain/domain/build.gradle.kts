plugins {
    id("shoppingcart.kotlin.jvm")
}

dependencies {
    implementation(libs.kotlinx.coroutines)
    implementation(libs.koin)
    implementation(projects.domain.domainBase)
    implementation(projects.core.utilities)

    testImplementation(libs.junit.jupiter)
    testImplementation(libs.koin.test)
    testImplementation(projects.data.data)
    testImplementation(projects.domain.domainTest)

    testImplementation(libs.kotlinx.coroutines.test)
}