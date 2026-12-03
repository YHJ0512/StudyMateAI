
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.google.gms.google-services")

    // Room Database 코드 생성
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.example.studymateai"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.studymateai"

        minSdk = 24
        targetSdk = 35

        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    // Java 17
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    // Kotlin JVM 17
    kotlin {
        compilerOptions {
            jvmTarget.set(
                org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
            )
        }
    }

    // Jetpack Compose 활성화
    buildFeatures {
        compose = true
    }
}

dependencies {

    // Compose 라이브러리
    implementation(
        platform("androidx.compose:compose-bom:2024.12.01")
    )

    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3")

    // 비동기 작업
    implementation(
        "org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0"
    )

    // Firebase 라이브러리
    implementation(
        platform("com.google.firebase:firebase-bom:35.1.0")
    )

    // Gemini AI
    implementation("com.google.firebase:firebase-ai")

    // Firebase App Check
    implementation("com.google.firebase:firebase-appcheck")

    // 에뮬레이터 테스트용
    debugImplementation(
        "com.google.firebase:firebase-appcheck-debug"
    )

    // Room Database
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")

    // Room 코드 자동 생성
    ksp("androidx.room:room-compiler:2.6.1")
}
