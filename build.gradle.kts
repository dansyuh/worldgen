import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import net.minecrell.pluginyml.bukkit.BukkitPluginDescription
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinVersion

plugins {
    kotlin("jvm") version "2.3.21"

    id("com.gradleup.shadow") version "9.6.1"
    id("net.minecrell.plugin-yml.bukkit") version "0.5.1"
}

group = "cc.dansyuh"
version = "1.0"

bukkit {
    name = "WorldGen"
    main = "cc.dansyuh.worldgen.WorldGeneratorPlugin"
    version = "1.0"
    apiVersion = "1.21"
    author = "Daniel Harris"
    description = "Flattens spawn and forces a biome around the origin."
    load = BukkitPluginDescription.PluginLoadOrder.STARTUP
}

repositories {
    mavenCentral()

    maven {
        name = "papermc"
        url = uri("https://repo.papermc.io/repository/maven-public/")
    }
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}

dependencies {
    implementation(kotlin("stdlib"))
    compileOnly("io.papermc.paper:paper-api:26.2.build.+")
}

tasks.named<ShadowJar>("shadowJar") {
    archiveClassifier.set("")
    mergeServiceFiles()
}

tasks.named<Jar>("jar") {
    archiveClassifier.set("thin")
}

kotlin {
    jvmToolchain(25)
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_25)
        languageVersion.set(KotlinVersion.KOTLIN_2_1)
        freeCompilerArgs.add("-Xextended-compiler-checks")
    }
}
