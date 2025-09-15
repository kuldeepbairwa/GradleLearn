import com.android.build.gradle.AppExtension
import org.gradle.api.Plugin
import org.gradle.api.Project

class MyAndroidConventionPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        // Access Android extension (App or Library)
        project.plugins.withId("com.android.application") {
            val androidExtension = project.extensions.getByType(AppExtension::class.java)
            configureApp(androidExtension)
        }

        project.plugins.withId("com.android.library") {
            val androidExtension = project.extensions.getByType(
                com.android.build.gradle.LibraryExtension::class.java
            )
            configureLibrary(androidExtension)
        }
    }

    private fun configureApp(android: AppExtension) {
        android.apply {
            compileSdkVersion(34)
            defaultConfig {
                minSdk = 24
                targetSdk = 34
            }
        }
    }

    private fun configureLibrary(android: com.android.build.gradle.LibraryExtension) {
        android.apply {
            compileSdkVersion(34)
            defaultConfig {
                minSdk = 21
            }
        }
    }
}
