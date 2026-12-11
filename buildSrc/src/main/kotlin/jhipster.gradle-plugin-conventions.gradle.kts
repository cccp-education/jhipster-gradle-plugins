import org.gradle.plugin.compatibility.compatibility
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

/**
 * Convention plugin pour les sous-projets publiant un plugin Gradle.
 *
 * Cible Java 25+ — les consommateurs du plugin doivent utiliser Java 25 minimum.
 *
 * Note : `kotlin-dsl` est appliqué par buildSrc/build.gradle.kts sur buildSrc
 * lui-même, ce qui rend le compilateur Kotlin disponible ici.
 * Ce convention plugin applique uniquement les plugins nécessaires aux
 * sous-projets consommateurs (java-gradle-plugin, maven-publish, plugin-publish).
 */
plugins {
    id("java-gradle-plugin")
    id("maven-publish")
    id("com.gradle.plugin-publish")
    kotlin("jvm")
}

// Gradle Plugin Portal compatibility metadata (Plugin Publish 2.1+).
// Declaring a feature as unsupported is the honest default; a consumer that
// has proven a feature can override this in its own `gradlePlugin` block.
gradlePlugin {
    plugins.all {
        compatibility {
            features {
                configurationCache.set(false)
                isolatedProjects.set(false)
            }
        }
    }
}

group = "education.cccp"

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_25
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
    jvmToolchain(25)
}

java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
    withSourcesJar()
    withJavadocJar()
}

repositories {
    mavenCentral()
    gradlePluginPortal()
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
    testLogging {
        events("FAILED", "SKIPPED")
    }
}

publishing {
    repositories {
        maven {
            name = "localRepo"
            url  = uri(rootProject.layout.buildDirectory.dir("local-repo"))
        }
    }
}