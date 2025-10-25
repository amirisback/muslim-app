import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.text.SimpleDateFormat
import java.util.Date

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("kotlin-parcelize")
    id("com.google.devtools.ksp")
    id("com.google.dagger.hilt.android")
    id("com.google.gms.google-services")
    id("com.google.firebase.crashlytics")
}

ksp {
    arg("room.schemaLocation", "$projectDir/schemas") // If Using Ksp
}


android {
    namespace = ProjectSetting.NAME_SPACE
    compileSdk = ProjectSetting.COMPILE_SDK

    defaultConfig {
        applicationId = ProjectSetting.APP_ID
        minSdk = ProjectSetting.MIN_SDK
        targetSdk = ProjectSetting.TARGET_SDK
        versionCode = ProjectSetting.VERSION_CODE
        versionName = ProjectSetting.VERSION_NAME

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

    }

    signingConfigs {
        create("release") {
            // You need to specify either an absolute path or include the
            // keystore file in the same directory as the build.gradle file.
            // [PROJECT FOLDER NAME/app/[COPY YOUT KEY STORE] .jks in here
            storeFile = file("../keys/qomunal.jks")
            storePassword = "!Secret123"
            keyAlias = "key0"
            keyPassword = "!Secret123"
        }
    }

    buildTypes {
        getByName("debug") {

            applicationIdSuffix = ".dev"

            // Inject app name for debug
            resValue("string", "app_name", "Tokowibu Dev")

        }

        getByName("release") {

            // Inject app name for debug
            resValue("string", "app_name", "Tokowibu")

            isMinifyEnabled = false

            // Generated Signed APK / AAB
            signingConfig = signingConfigs.getByName("release")

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }

    }

    compileOptions {
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    
    buildFeatures {
        viewBinding = true
        buildConfig = true
    }

}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
        freeCompilerArgs.add("-opt-in=kotlin.RequiresOptIn")
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.google.material)

    implementation("androidx.localbroadcastmanager:localbroadcastmanager:1.1.0")

    implementation(libs.androidx.constraintlayout)
    implementation(libs.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)

    implementation("androidx.multidex:multidex:2.0.1")

    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.lifecycle.livedata.ktx)
    implementation(libs.androidx.lifecycle.common.java8)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.process)

    implementation(libs.androidx.recyclerview)
    implementation("androidx.preference:preference-ktx:1.2.1")

    implementation("androidx.coordinatorlayout:coordinatorlayout:1.3.0")

    implementation(platform(libs.firebase.bom))
    implementation("com.google.firebase:firebase-analytics-ktx")

    implementation("com.google.android.gms:play-services-ads-lite:24.6.0")
    implementation(libs.preference.ktx)

    ksp("com.android.databinding:compiler:3.1.4")

    implementation("androidx.lifecycle:lifecycle-extensions:2.2.0")

    implementation("com.github.razir.progressbutton:progressbutton:2.1.0")
    implementation(libs.permissionx)
    implementation("com.wajahatkarim3.EasyFlipView:EasyFlipView:3.0.0")

    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)

    implementation("com.yuyakaido.android:card-stack-view:2.3.4")
    implementation("cn.carbswang.android:NumberPickerView:1.2.0")

    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.1.5")
    implementation("com.github.kizitonwose:CalendarView:1.0.3")

    // optional - Kotlin Extensions and Coroutines support for Room
    implementation(libs.androidx.room.ktx)
    implementation(libs.androidx.room.runtime)
    ksp(libs.androidx.room.compiler)

    // optional - Test helpers
    testImplementation("androidx.room:room-testing:2.8.3")

    implementation("com.android.billingclient:billing-ktx:8.0.0")

    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.gson)
    implementation(libs.okhttp3.logging.interceptor)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation("androidx.test.espresso:espresso-contrib:3.7.0")
    androidTestImplementation(libs.androidx.runner)
    androidTestImplementation("com.android.support.test:rules:1.2.0")
    implementation("androidx.test.espresso:espresso-idling-resource:3.7.0")
}