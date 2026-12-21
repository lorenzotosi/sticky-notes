// SPDX-License-Identifier: MIT
// SPDX-FileCopyrightText: 2026 Lorenzo Tosi, Alessandro Stefani

pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

/*
 * Automatic retrieval of the JDK/JRE from Foojay-Disco.
 */
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}

rootProject.name = "sticky-notes"
include(":commons", ":backend", ":frontend")
