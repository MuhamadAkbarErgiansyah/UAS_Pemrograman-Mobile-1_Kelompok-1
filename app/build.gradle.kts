plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.uas_pemrogramanmobile"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.uas_pemrogramanmobile"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    // Firebase platform BOM (sudah ada, versi Anda 33.16.0)
    implementation(platform("com.google.firebase:firebase-bom:33.16.0"))

    // Existing Firebase dependencies
    implementation("com.google.firebase:firebase-analytics")
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.android.gms:play-services-auth:21.1.1")

    // --- Tambahkan ini untuk Firebase Firestore ---
    implementation("com.google.firebase:firebase-firestore-ktx")

    // --- Tambahkan ini untuk Glide (Image Loading Library) ---
    implementation ("com.github.bumptech.glide:glide:4.16.0") // Versi terbaru saat ini
    annotationProcessor ("com.github.bumptech.glide:compiler:4.16.0")

    // Existing libraries
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material) // Material Components sudah ada, bagus!
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}