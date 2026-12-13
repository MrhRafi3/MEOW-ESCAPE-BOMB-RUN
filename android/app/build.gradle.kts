import java.io.File
import java.io.FileInputStream
import java.util.Properties
import org.gradle.api.GradleException

plugins {
    id("com.android.application")
    id("dev.flutter.flutter-gradle-plugin")
}

// Load keystore
val keystoreProperties = Properties()
val keystorePropertiesFile = rootProject.file("key.properties")
val isReleaseBuildRequested = gradle.startParameter.taskNames.any {
    it.contains("release", ignoreCase = true)
}

if (keystorePropertiesFile.exists()) {
    FileInputStream(keystorePropertiesFile).use { keystoreProperties.load(it) }
} else if (isReleaseBuildRequested) {
    throw GradleException(
        "Missing release signing configuration: expected android/key.properties. " +
            "Create android/key.properties with storePassword, keyPassword, keyAlias, and storeFile."
    )
}

android {
    namespace = "com.rafi.bomb_run"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    defaultConfig {
        applicationId = "com.rafi.bomb_run"
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    // ----------------------------
    // Signing Config for Release
    // ----------------------------
    signingConfigs {
        create("release") {
            if (keystorePropertiesFile.exists()) {
                val storeFilePath = keystoreProperties.getProperty("storeFile")?.trim().orEmpty()
                val storePasswordValue = keystoreProperties.getProperty("storePassword")?.trim().orEmpty()
                val keyAliasValue = keystoreProperties.getProperty("keyAlias")?.trim().orEmpty()
                val keyPasswordValue = keystoreProperties.getProperty("keyPassword")?.trim().orEmpty()

                if (isReleaseBuildRequested) {
                    val missingKeys = buildList {
                        if (storeFilePath.isEmpty()) add("storeFile")
                        if (storePasswordValue.isEmpty()) add("storePassword")
                        if (keyAliasValue.isEmpty()) add("keyAlias")
                        if (keyPasswordValue.isEmpty()) add("keyPassword")
                    }
                    if (missingKeys.isNotEmpty()) {
                        throw GradleException(
                            "Incomplete release signing configuration in android/key.properties: " +
                                "missing ${missingKeys.joinToString(", ")}."
                        )
                    }
                }

                if (storeFilePath.isNotEmpty()) {
                    val userHome = System.getProperty("user.home")
                    val resolvedStoreFile = when {
                        storeFilePath.startsWith("~/") -> File(userHome, storeFilePath.removePrefix("~/"))
                        storeFilePath.startsWith("\$HOME/") -> File(userHome, storeFilePath.removePrefix("\$HOME/"))
                        else -> file(storeFilePath)
                    }
                    if (isReleaseBuildRequested && !resolvedStoreFile.exists()) {
                        throw GradleException(
                            "Release keystore file not found at the path configured in android/key.properties."
                        )
                    }
                    storeFile = resolvedStoreFile
                }
                if (storePasswordValue.isNotEmpty()) storePassword = storePasswordValue
                if (keyAliasValue.isNotEmpty()) keyAlias = keyAliasValue
                if (keyPasswordValue.isNotEmpty()) keyPassword = keyPasswordValue
            }
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = false
            isShrinkResources = false
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
    }
}

flutter {
    source = "../.."
}