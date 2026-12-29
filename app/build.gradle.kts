plugins {
    alias(libs.plugins.android.application)
    id("androidx.navigation.safeargs")
}

android {
    namespace = "com.example.dogsappudemy"

    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.dogsappudemy"
        minSdk = 23
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"
    }

    // Έξω από το defaultConfig
    buildFeatures {
        dataBinding = true
        viewBinding = true
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf(
                    "androidx.**",
                    "kotlin.**",
                    "kotlinx.**"
                )
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

// Library versions
val lifecycleVersion = "2.9.4"
val retrofitVersion = "2.11.0"
val glideVersion = "4.16.0"
val rxJavaVersion = "2.2.21"
val rxAndroidVersion = "2.1.1"
val roomVersion = "2.8.5"
val navVersion = "2.9.8"
val preferencesVersion = "1.2.1"
val recyclerViewVersion = "1.4.0"
val paletteVersion = "1.0.0"

dependencies {
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.fragment)
    implementation(libs.material)

    // Navigation
    implementation("androidx.navigation:navigation-fragment:$navVersion")
    implementation("androidx.navigation:navigation-ui:$navVersion")

    // Lifecycle
    implementation("androidx.lifecycle:lifecycle-viewmodel:$lifecycleVersion")
    implementation("androidx.lifecycle:lifecycle-livedata:$lifecycleVersion")

    // Room
    implementation("androidx.room:room-runtime:$roomVersion")
    annotationProcessor("androidx.room:room-compiler:$roomVersion")

    // Retrofit
    implementation("com.squareup.retrofit2:retrofit:$retrofitVersion")
    implementation("com.squareup.retrofit2:converter-gson:$retrofitVersion")
    implementation("com.squareup.retrofit2:adapter-rxjava2:$retrofitVersion")

    // RxJava
    implementation("io.reactivex.rxjava2:rxjava:$rxJavaVersion")
    implementation("io.reactivex.rxjava2:rxandroid:$rxAndroidVersion")

    // Glide
    implementation("com.github.bumptech.glide:glide:$glideVersion")

    // UI
    implementation("androidx.recyclerview:recyclerview:$recyclerViewVersion")
    implementation("androidx.palette:palette:$paletteVersion")
    implementation("androidx.preference:preference:$preferencesVersion")

    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}