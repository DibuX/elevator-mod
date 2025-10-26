import java.net.URI

plugins {
    id("fabric-loom") version "1.2-SNAPSHOT"
    id("maven-publish")
    id("java")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

repositories {
    mavenCentral()
    maven { url = uri("https://maven.fabricmc.net/") }
}

val minecraftVersion = "1.20.1"
val yarnMappings = "1.20.1+build.1"
val loaderVersion = "0.14.24"
val fabricApiVersion = "0.73.8+1.20.1"

dependencies {
    minecraft("com.mojang:minecraft:$minecraftVersion")
    mappings("net.fabricmc:yarn:$yarnMappings:v2")
    modImplementation("net.fabricmc:fabric-loader:$loaderVersion")
    modImplementation("net.fabricmc.fabric-api:fabric-api:$fabricApiVersion")
}

tasks.processResources {
    inputs.property("version", project.version)
    filesMatching("fabric.mod.json") {
        expand("version" to project.version)
    }
}
