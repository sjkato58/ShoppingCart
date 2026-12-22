plugins {
    id("shoppingcart.kotlin.jvm")
}

dependencies {
    implementation(libs.kotlinx.coroutines)
    implementation(libs.koin)
    implementation(projects.data.dataBase)
    implementation(projects.domain.domainBase)
    api(projects.core.utilities)

    testImplementation(libs.junit.jupiter)
    testImplementation(libs.kotlin.test)
    testImplementation(projects.data.dataTest)
    testImplementation(projects.domain.domainTest)

    testImplementation(libs.kotlinx.coroutines.test)
}