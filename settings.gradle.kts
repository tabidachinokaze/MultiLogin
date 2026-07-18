pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()
        maven("https://repo.clojars.org/")
        maven("https://repo.papermc.io/repository/maven-public/")
        maven("https://maven.elytrium.net/repo/")
        maven("https://repo.opencollab.dev/main")
    }
}

rootProject.name = "MultiLogin"

include("api")
include("core")
//flow work API
include("flows")
include("loader")

include("velocity")
include("velocity:injector")
//
//include 'bungee'
//include 'bungee:injector'
//
//include 'bukkit'
//include 'bukkit:injector'

