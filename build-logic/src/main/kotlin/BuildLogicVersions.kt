import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType

data class BuildLogicVersions(
    val projectJvmTarget: Int,
    val androidCompileSdk: Int,
    val androidMinSdk: Int,
    val androidTargetSdk: Int
)

fun Project.buildLogicVersions(): BuildLogicVersions {
    val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")
    return BuildLogicVersions(
        projectJvmTarget = libs.findVersion("projectJvmTarget").get().requiredVersion.toInt(),
        androidCompileSdk = libs.findVersion("androidCompileSdk").get().requiredVersion.toInt(),
        androidMinSdk = libs.findVersion("androidMinSdk").get().requiredVersion.toInt(),
        androidTargetSdk = libs.findVersion("androidTargetSdk").get().requiredVersion.toInt()
    )
}
