
plugins {
    id("com.android.application") version "8.8.2" apply false

    id("org.jetbrains.kotlin.android") version "2.0.21" apply false

    id("org.jetbrains.kotlin.plugin.compose") version "2.0.21" apply false

    id("com.google.gms.google-services") version "4.4.2" apply false

    // Room Database에서 사용하는 KSP 플러그인
    id("com.google.devtools.ksp") version "2.0.21-1.0.28" apply false
}
