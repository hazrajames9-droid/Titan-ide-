pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Titan-IDE"

include(":app")
include(":core:common")
include(":core:designsystem")
include(":core:data")
include(":core:domain")
include(":core:model")
include(":feature:editor")
include(":feature:terminal")
include(":feature:git")
include(":feature:ai")
include(":feature:projectmanager")
include(":feature:filemanager")
include(":feature:settings")
