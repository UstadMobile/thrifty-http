plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidKotlinMultiplatformLibrary)
    id("maven-publish")
}

kotlin {
    android {
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        namespace = "org.openeel.thriftyhttp.libihttpokhttp"

        compilerOptions {

        }

        kotlin {
            jvmToolchain(17)
        }
    }

    jvm{

    }

    sourceSets {
        commonMain.dependencies {
            api(projects.libIhttpCore)
            api(libs.okhttp)
        }
    }
}
