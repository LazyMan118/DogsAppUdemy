buildscript {
    repositories {
        google()
        mavenCentral()
    }

    dependencies {
        val navVersion = "2.9.8"

        classpath("androidx.navigation:navigation-safe-args-gradle-plugin:$navVersion")
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
}