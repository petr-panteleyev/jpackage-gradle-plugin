// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
import org.gradle.plugin.compatibility.compatibility

group = "org.panteleyev"
version = "2.1.1"

plugins {
    alias(libs.plugins.gradle.publish)
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

gradlePlugin {
    website = "https://github.com/petr-panteleyev/jpackage-gradle-plugin"
    vcsUrl = "https://github.com/petr-panteleyev/jpackage-gradle-plugin.git"
    plugins {
        register("jpackageplugin") {
            id = "org.panteleyev.jpackageplugin"
            version = project.version
            displayName = "JPackage Gradle Plugin"
            description = "A plugin that executes jpackage tool from JDK-14+"
            implementationClass = "org.panteleyev.jpackage.JPackageGradlePlugin"
            tags = listOf("jpackage")

            compatibility {
                features {
                    configurationCache = true
                }
            }
        }
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
