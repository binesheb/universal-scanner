plugins {
    id("com.android.application")

}

android {
    namespace = "com.binesheb.universalscanner"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.binesheb.universalscanner"
        minSdk = 24
        targetSdk = 36
        versionCode = 2
        versionName = "1.0.2"
    }

    val signingValues = listOf("US_KEYSTORE_PATH", "US_KEYSTORE_PASSWORD", "US_KEY_ALIAS", "US_KEY_PASSWORD").map { System.getenv(it) }
    if (signingValues.any { it != null }) {
        require(signingValues.all { !it.isNullOrBlank() }) { "Incomplete release signing configuration" }
        val releaseKey = signingConfigs.create("ownerRelease") {
            storeFile = file(signingValues[0]!!)
            storePassword = signingValues[1]
            keyAlias = signingValues[2]
            keyPassword = signingValues[3]
        }
        buildTypes.getByName("release").signingConfig = releaseKey
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation("androidx.core:core-ktx:1.18.0")
    implementation("androidx.activity:activity-ktx:1.13.0")
    implementation("androidx.appcompat:appcompat:1.8.0")
    implementation("com.google.android.material:material:1.14.0")
    implementation("androidx.camera:camera-core:1.6.2")
    implementation("androidx.camera:camera-camera2:1.6.2")
    implementation("androidx.camera:camera-lifecycle:1.6.2")
    implementation("androidx.camera:camera-view:1.6.2")
    implementation("com.google.mlkit:barcode-scanning:17.3.0")
}
