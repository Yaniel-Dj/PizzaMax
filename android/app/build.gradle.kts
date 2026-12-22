plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.pizzeria.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.pizzeria.app"
        minSdk = 34
        targetSdk = 35
        versionCode = 2
        versionName = "1.1"
    }

    // Mantener Java y Kotlin en el mismo nivel de bytecode.
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}
