pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
        maven("https://repo.essential.gg/repository/maven-public")
        maven("https://maven.architectury.dev")
        maven("https://maven.fabricmc.net")
        maven("https://maven.minecraftforge.net")
    }

    plugins {
        val egtVersion = "0.7.3"
        id("gg.essential.multi-version.root") version egtVersion
        id("me.modmuss50.mod-publish-plugin") version "2.2.1"
    }
}

rootProject.name = "compact-chat"

// We use the `build.gradle.kts` file for all the subprojects (cause that's where most the interesting stuff lives),
// so we need to use a different build file for the original root project.
rootProject.buildFileName = "root.gradle.kts"

listOf(
    "1.21.1-fabric",
    "1.21.1-neoforge",
    "26.1-neoforge",
    "26.1-fabric",
    "26.4-fabric",
).forEach { version ->
    include(":$version")
    project(":$version").apply {
        // This is where the `build` folder and per-version overwrites will reside
        projectDir = file("versions/$version")

        // All subprojects get configured by the same `build.gradle.kts` file, the string is relative to projectDir
        // You could use separate build files for each project, but usually that would just be duplicating lots of code
        buildFileName = "../../build.gradle.kts"
    }
}
