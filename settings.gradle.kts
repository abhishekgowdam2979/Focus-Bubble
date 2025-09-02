pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal() // Required for Kotlin plugins
    }
}


dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Focus Bubble"
include(":app")
