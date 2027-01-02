plugins {
    alias(libs.plugins.android.application)
}

android {
    buildFeatures {
        viewBinding = true
    }

    namespace = "com.example.capstonefilm"
    compileSdk {
        version = release(37)
    }

    // Daftarkan modul dynamic feature di sini (bukan sebagai dependency).
    dynamicFeatures = [":favorites"]

    defaultConfig {
        applicationId = "com.example.capstonefilm"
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
            // Obfuscation (ProGuard / R8) untuk release build.
            // Aturan keep ada di app/proguard-rules.pro, termasuk keep
            // untuk class yang dibuka lewat refleksi (FavoriteFragment
            // dan DetailFragment) supaya tidak di-rename R8.
            isMinifyEnabled = true
            isShrinkResources = true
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
}

dependencies {
    implementation(project(":core"))

    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)

    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.7.0")
    implementation("androidx.navigation:navigation-fragment-ktx:2.7.7")
    implementation("androidx.navigation:navigation-ui-ktx:2.7.7")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("com.google.android.material:material:1.11.0")
    implementation("com.github.bumptech.glide:glide:4.16.0")
    implementation("io.insert-koin:koin-android:3.5.0")
    // LeakCanary: otomatis mendeteksi memory leak di debug build,
    // tanpa perlu kode tambahan (auto-install di LeakCanary 2.x).
    debugImplementation("com.squareup.leakcanary:leakcanary-android:2.14")
    // Play Feature Delivery: SplitInstallManager untuk memasang modul :favorites.
    implementation("com.google.android.play:feature-delivery:2.1.0")
}
