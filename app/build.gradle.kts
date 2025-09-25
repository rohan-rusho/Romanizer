plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.banglaislamicjibon_official.Bangla_Kobita"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.banglaislamicjibon_official.Bangla_Kobita"
        minSdk = 24
        targetSdk = 36
        versionCode = 3
        versionName = "3.0.1"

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
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}