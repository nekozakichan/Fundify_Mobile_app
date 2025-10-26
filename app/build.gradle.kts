plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.ucucite.fundify"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.ucucite.fundify"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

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

    // dependency  for the country code picker flag
    implementation(libs.countrycodepicker)
    // dependency  for the cardview
    implementation("androidx.cardview:cardview:1.0.0")



}