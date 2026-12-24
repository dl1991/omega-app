// 【新增】omega-next 模块
plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.omegabot.next"
    compileSdk = 35
    defaultConfig {
        minSdk = 26                       // 与 omega 实包 minSdk26 一致
        consumerProguardFiles("consumer-rules.pro")
        ndk { abiFilters += listOf("arm64-v8a") }   // omega 只出 arm64，砍掉 AAR 里另外三套 ABI（省约 100MB）
    }
    buildFeatures { compose = true }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
    packaging {
        jniLibs {
            // 【修改】不再 pickFirst 覆盖 ORT：实查 ELF 版本符号，RealtimeCutVad 要 VERS_1.20.0、sherpa 要 VERS_1.28.2，
            // 覆盖哪份另一方都加载失败。改为 sherpa 用改名隔离的 libonnxruntime_sherpa.so（scripts/fetch-sherpa.sh 生成），
            // 宿主自带的 libonnxruntime.so(1.20.0) 原样保留。
            pickFirsts += listOf("**/libc++_shared.so")
            useLegacyPackaging = false     // .so 不压缩、页对齐（Android 15 16KB 页兼容）
        }
    }
    testOptions { unitTests.isReturnDefaultValues = true }
}

dependencies {
    // sherpa-onnx 官方 Android AAR（Apache-2.0），GitHub Release 直下：
    // https://github.com/k2-fsa/sherpa-onnx/releases/download/v1.13.8/sherpa-onnx-1.13.8.aar
    // SHA256 633c24321e06b1fe79feafa03ea16cbc0f8a286641e2da3559bac91bdb13bd96（2026-12-24 实测）
    // 内含 com.k2fsa.sherpa.onnx.* Kotlin API + libsherpa-onnx-jni.so。CI 里用 scripts/fetch-sherpa.sh 拉取校验。
    // 【修改】AGP 不允许 library 模块依赖本地 .aar → 用拆出来的 classes.jar；.so 在 src/main/jniLibs/arm64-v8a（已 ORT 隔离）
    implementation(files("libs/sherpa-onnx-${libs.versions.sherpa.get()}-classes.jar"))

    implementation(platform(libs.compose.bom))
    implementation(libs.compose.ui)
    implementation(libs.compose.foundation)
    implementation(libs.compose.material3)
    implementation(libs.compose.animation)
    implementation(libs.coroutines.android)
    implementation(libs.okhttp)
    implementation(libs.core.ktx)
    implementation(libs.work.runtime)
    implementation(libs.webkit)
    implementation(libs.lifecycle.service)
    implementation(libs.lifecycle.process)
    implementation(libs.lifecycle.runtime)
    implementation(libs.savedstate)
    implementation(libs.appauth)
    implementation(libs.browser)
    implementation(libs.commons.compress)
    implementation(libs.haze)              // 毛玻璃背景模糊（Apache-2.0）

    testImplementation(libs.junit)
    testImplementation("org.json:json:20240303") // unit test 真 org.json，否则 JSONArray 返回默认值
    testImplementation(libs.coroutines.test)
}
