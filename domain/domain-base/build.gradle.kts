plugins {
    id("shoppingcart.kotlin.jvm")
}

dependencies {
    api(libs.kotlinx.coroutines)
    api(projects.core.utilities)
}