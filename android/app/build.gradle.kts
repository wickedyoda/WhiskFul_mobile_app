import java.io.File

plugins {
    // AGP 9 has built-in Kotlin support: applying org.jetbrains.kotlin.android now
    // fails the build outright ("no longer required for Kotlin support since AGP 9.0").
    id("com.android.application")
}

android {
    compileSdk = 37

    namespace = "com.whiskful.webview"

    defaultConfig {
        applicationId = "com.whiskful.webview"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "alpha-1.0.24"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    // No kotlinOptions block: AGP 9's built-in Kotlin removed it. jvmTarget follows
    // compileOptions below (Java 8), which is what the block used to say.

    // Signing config: same key for debug and release so users can upgrade
    // without uninstalling (Android requires matching signatures for upgrades).
    val ksStoreFile: String? = System.getenv("SIGNING_STORE_FILE")
    val ksStorePassword: String? = System.getenv("SIGNING_STORE_PASSWORD")
    val ksKeyAlias: String? = System.getenv("SIGNING_KEY_ALIAS")
    val ksKeyPassword: String? = System.getenv("SIGNING_KEY_PASSWORD")

    if (!ksStoreFile.isNullOrEmpty() && !ksStorePassword.isNullOrEmpty() &&
        !ksKeyAlias.isNullOrEmpty() && !ksKeyPassword.isNullOrEmpty() &&
        File(ksStoreFile).exists()) {
        signingConfigs {
            create("release") {
                storeFile = File(ksStoreFile)
                storePassword = ksStorePassword
                storeType = "pkcs12"
                keyAlias = ksKeyAlias
                keyPassword = ksKeyPassword
            }
            create("debugSigned") {
                storeFile = File(ksStoreFile)
                storePassword = ksStorePassword
                storeType = "pkcs12"
                keyAlias = ksKeyAlias
                keyPassword = ksKeyPassword
            }
        }
    }

    buildTypes {
        release {
            if (!ksStoreFile.isNullOrEmpty() && !ksStorePassword.isNullOrEmpty() &&
                !ksKeyAlias.isNullOrEmpty() && !ksKeyPassword.isNullOrEmpty() &&
                File(ksStoreFile).exists()) {
                signingConfig = signingConfigs.getByName("release")
            }
            isMinifyEnabled = false
            isDebuggable = false
        }
        debug {
            isMinifyEnabled = false
            isDebuggable = true
            if (!ksStoreFile.isNullOrEmpty() && !ksStorePassword.isNullOrEmpty() &&
                !ksKeyAlias.isNullOrEmpty() && !ksKeyPassword.isNullOrEmpty() &&
                File(ksStoreFile).exists()) {
                signingConfig = signingConfigs.getByName("debugSigned")
            }
        }
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.8.0")
    implementation("androidx.core:core-ktx:1.19.1")
    implementation("com.squareup.okhttp3:okhttp:5.5.0")
}