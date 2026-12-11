rootProject.name = "thrifty-http"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        mavenLocal()
        maven("https://devserver3.ustadmobile.com/maven2/")
    }
}

include(":lib-cache")
include(":lib-ihttp-core")
include(":lib-ihttp-iostreams")
include(":lib-ihttp-nanohttpd")
include(":lib-ihttp-okhttp")
include(":lib-xxhash")