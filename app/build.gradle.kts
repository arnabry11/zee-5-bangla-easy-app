import java.util.Properties

plugins { id("com.android.application") }

// Signing key lives outside the repo; without it, assembleRelease produces an unsigned APK.
val signing = File(System.getProperty("user.home"), ".android/zee-bangla-release.properties")
    .takeIf { it.exists() }
    ?.let { file -> Properties().apply { file.inputStream().use(::load) } }

android {
    namespace = "com.zeebangla.launcher"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.zeebangla.launcher"
        minSdk = 23
        targetSdk = 36
        versionCode = (findProperty("appVersionCode") as String?)?.toInt() ?: 1
        versionName = findProperty("appVersionName") as String? ?: "1.0"
    }
    signing?.let { props ->
        signingConfigs.create("release") {
            storeFile = file(props.getProperty("storeFile"))
            storePassword = props.getProperty("password")
            keyAlias = "release"
            keyPassword = props.getProperty("password")
        }
        buildTypes.getByName("release").signingConfig = signingConfigs.getByName("release")
    }
}
