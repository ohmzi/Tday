pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    plugins {
        id("com.android.application") version "9.5.3"
        id("com.android.library") version "9.5.3"
        id("org.jetbrains.kotlin.android") version "2.5.0"
        id("org.jetbrains.kotlin.multiplatform") version "2.5.0"
        id("org.jetbrains.kotlin.plugin.serialization") version "2.5.0"
        id("org.jetbrains.kotlin.plugin.compose") version "2.5.0"
        id("com.google.devtools.ksp") version "2.3.15"
        id("com.google.dagger.hilt.android") version "2.61"
        id("io.sentry.android.gradle") version "6.28.0"
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "TdayCompose"
include(":app")
include(":shared")

project(":shared").projectDir = file("../shared")
