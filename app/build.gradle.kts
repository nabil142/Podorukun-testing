plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {

    namespace = "com.example.demoproduct"

    compileSdk = 36

    defaultConfig {

        applicationId = "com.example.demoproduct"

        minSdk = 26
        targetSdk = 36

        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {

        release {

            isMinifyEnabled = false

            proguardFiles(
                getDefaultProguardFile(
                    "proguard-android-optimize.txt"
                ),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {

        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {

        jvmTarget = "17"
    }

    buildFeatures {

        compose = true
    }

    packaging {

        resources {

            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {

    // CORE
    implementation(libs.androidx.core.ktx)

    implementation(libs.androidx.lifecycle.runtime.ktx)

    implementation(libs.androidx.activity.compose)

    // COMPOSE BOM
    implementation(
        platform(libs.androidx.compose.bom)
    )

    // COMPOSE UI
    implementation(libs.androidx.ui)

    implementation(libs.androidx.ui.graphics)

    implementation(libs.androidx.ui.tooling.preview)

    // MATERIAL 3
    implementation(libs.androidx.material3)

    // NAVIGATION
    implementation(
        "androidx.navigation:navigation-compose:2.7.7"
    )

    // IMAGE LOADER
    implementation(
        "io.coil-kt:coil-compose:2.6.0"
    )

    // VIEWMODEL
    implementation(
        "androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0"
    )

    // MATERIAL ICONS
    implementation(
        "androidx.compose.material:material-icons-extended"
    )

    // ANIMATION
    implementation(
        "androidx.compose.animation:animation"
    )

    // OPTIONAL:
    // SYSTEM UI CONTROLLER
    implementation(
        "com.google.accompanist:accompanist-systemuicontroller:0.34.0"
    )

    // OPTIONAL:
    // SHIMMER EFFECT
    implementation(
        "com.valentinilk.shimmer:compose-shimmer:1.2.0"
    )

    // TEST
    testImplementation(libs.junit)

    androidTestImplementation(libs.androidx.junit)

    androidTestImplementation(
        libs.androidx.espresso.core
    )

    androidTestImplementation(
        platform(libs.androidx.compose.bom)
    )

    androidTestImplementation(
        libs.androidx.ui.test.junit4
    )

    // DEBUG
    debugImplementation(libs.androidx.ui.tooling)

    debugImplementation(
        libs.androidx.ui.test.manifest
    )
}