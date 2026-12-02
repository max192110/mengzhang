plugins {
    id("com.android.application")
}

android {
    namespace = "com.xmb.mengzhang"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.xmb.mengzhang"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
        debug {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    // 页面已经在 assets 里，不需要额外依赖
}

dependencies {
}
