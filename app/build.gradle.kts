plugins {
    alias(libs.plugins.android.application)
}


android {
    compileSdk {
        version = release(36)
    }
    namespace = "com.bigkoo.pickerviewdemo"

    defaultConfig {
        applicationId = "com.bigkoo.pickerviewdemo"
        minSdk = 24
        versionCode = 1
        versionName = "1.0"
    }
    buildTypes {
        release {
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}

dependencies {
    implementation(project(":pickerview"))
//    implementation("com.android.support:appcompat-v7:26.1.0")
    implementation("com.google.code.gson:gson:2.7")
}
