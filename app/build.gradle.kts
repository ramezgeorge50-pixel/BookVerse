
plugins {
    alias(libs.plugins.android.application)
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.bookverse"

    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.bookverse"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }

    buildFeatures {
        dataBinding = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {

    // AndroidX
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation("androidx.core:core:1.17.0")
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    implementation(libs.firebase.auth)

    // Material Design
    implementation(libs.material)

    // Navigation Component
    implementation("androidx.navigation:navigation-fragment:2.10.2")
    implementation("androidx.navigation:navigation-ui:2.10.2")

    // Room Database
    implementation("androidx.room:room-runtime:2.8.5")
    annotationProcessor("androidx.room:room-compiler:2.8.5")

    // Retrofit and Gson
    implementation("com.squareup.retrofit2:retrofit:3.0.0")
    implementation("com.squareup.retrofit2:converter-gson:3.0.0")

    // Glide
    implementation("com.github.bumptech.glide:glide:5.0.10")

    // RxJava 3
    implementation("io.reactivex.rxjava3:rxjava:3.1.12")
    implementation("io.reactivex.rxjava3:rxandroid:3.0.2")

    // Lottie
    implementation("com.airbnb.android:lottie:6.7.1")

    // Unit testing
    testImplementation(libs.junit)


    // Import the Firebase BoM
    implementation(platform("com.google.firebase:firebase-bom:35.3.0"))

    // Android instrumentation testing
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
