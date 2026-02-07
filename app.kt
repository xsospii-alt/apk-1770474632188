```kotlin
// File: app/src/main/java/com/example/kapp/MainActivity.kt
package com.example.kapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kapp.ui.theme.KAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KAppTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Greeting("K")
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Hello, $name!",
            fontSize = 48.sp, // Larger font size for prominence
            modifier = Modifier.padding(16.dp)
        )
        Text(
            text = "Welcome to your new app!",
            fontSize = 20.sp,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KAppTheme {
        Greeting("K")
    }
}
```

```kotlin
// File: app/src/main/java/com/example/kapp/ui/theme/Theme.kt
package com.example.kapp.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun KAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
```

```kotlin
// File: app/src/main/java/com/example/kapp/ui/theme/Color.kt
package com.example.kapp.ui.theme

import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)
```

```kotlin
// File: app/src/main/java/com/example/kapp/ui/theme/Type.kt
package com.example.kapp.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)
```

```xml
<!-- File: app/src/main/AndroidManifest.xml -->
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <application
        android:allowBackup="true"
        android:dataExtractionRules="@xml/data_extraction_rules"
        android:fullBackupContent="@xml/backup_rules"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.KApp"
        tools:targetApi="31">
        <activity
            android:name=".MainActivity"
            android:exported="true"
            android:label="@string/app_name"
            android:theme="@style/Theme.KApp">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />

                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>

</manifest>
```

```xml
<!-- File: app/src/main/res/values/strings.xml -->
<resources>
    <string name="app_name">KApp</string>
</resources>
```

```xml
<!-- File: app/src/main/res/values/themes.xml -->
<?xml version="1.0" encoding="utf-8"?>
<resources>

    <style name="Theme.KApp" parent="android:Theme.Material.Light.NoActionBar" />
</resources>
```

```xml
<!-- File: app/src/main/res/values-night/themes.xml -->
<?xml version="1.0" encoding="utf-8"?>
<resources>

    <style name="Theme.KApp" parent="android:Theme.Material.NoActionBar" />
</resources>
```

```xml
<!-- File: app/src/main/res/xml/backup_rules.xml -->
<?xml version="1.0" encoding="utf-8"?>
<!--
   Sample backup rules for development.
   For more information, see:
   https://developer.android.com/guide/topics/data/autobackup
-->
<full-backup-content>
    <!-- Exclude specific shared preferences that contain device-specific information. -->
    <exclude domain="sharedpref" path="device_info.xml"/>
</full-backup-content>
```

```xml
<!-- File: app/src/main/res/xml/data_extraction_rules.xml -->
<?xml version="1.0" encoding="utf-8"?>
<!--
   Sample data extraction rules for development.
   For more information, see:
   https://developer.android.com/about/versions/12/behavior-changes-12#data-extraction
-->
<data-extraction-rules>
    <cloud-backup>
        <exclude domain="sharedpref" path="device_info.xml"/>
        <include domain="file" path="."/>
    </cloud-backup>
</data-extraction-rules>
```

```gradle
// File: build.gradle (Project: KApp)
buildscript {
    ext {
        compose_version = '1.5.4' // Or the latest stable version
        kotlin_version = '1.9.0' // Or the latest stable version
    }
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath 'com.android.tools.build:gradle:8.1.0' // Or the latest stable version
        classpath "org.jetbrains.kotlin:kotlin-gradle-plugin:$kotlin_version"
    }
}

plugins {
    id 'com.android.application' version '8.1.0' apply false // Or the latest stable version
    id 'org.jetbrains.kotlin.android' version '1.9.0' apply false // Or the latest stable version
}
```

```gradle
// File: app/build.gradle (Module: app)
plugins {
    id 'com.android.application'
    id 'org.jetbrains.kotlin.android'
}

android {
    namespace 'com.example.kapp'
    compileSdk 34 // Or the latest stable API level

    defaultConfig {
        applicationId "com.example.kapp"
        minSdk 24
        targetSdk 34 // Or the latest stable API level
        versionCode 1
        versionName "1.0"

        testInstrumentationRunner "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary true
        }
    }

    buildTypes {
        release {
            minifyEnabled false
            proguardFiles getDefaultProguardFile('proguard-android-optimize.txt'), 'proguard-rules.pro'
        }
    }
    compileOptions {
        sourceCompatibility JavaVersion.VERSION_1_8
        targetCompatibility JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = '1.8'
    }
    buildFeatures {
        compose true
    }
    composeOptions {
        kotlinCompilerExtensionVersion '1.5.4' // Must match the compose_version in project build.gradle
    }
    packaging {
        resources {
            excludes += '/META-INF/{AL2.0,LGPL2.1}'
        }
    }
}

dependencies {

    implementation 'androidx.core:core-ktx:1.12.0' // Or the latest stable version
    implementation 'androidx.lifecycle:lifecycle-runtime-ktx:2.6.2' // Or the latest stable version
    implementation 'androidx.activity:activity-compose:1.8.1' // Or the latest stable version
    implementation platform('androidx.compose:compose-bom:2023.08.00') // Or the latest stable version
    implementation 'androidx.compose.ui:ui'
    implementation 'androidx.compose.ui:ui-graphics'
    implementation 'androidx.compose.ui:ui-tooling-preview'
    implementation 'androidx.compose.material3:material3'
    testImplementation 'junit:junit:4.13.2'
    androidTestImplementation 'androidx.test.ext:junit:1.1.5'
    androidTestImplementation 'androidx.test.espresso:espresso-core:3.5.1'
    androidTestImplementation platform('androidx.compose:compose-bom:2023.08.00')
    androidTestImplementation 'androidx.compose.ui:ui-test-junit4'
    debugImplementation 'androidx.compose.ui:ui-tooling'
    debugImplementation 'androidx.compose.ui:ui-test-manifest'
}
```

```proguard
# File: app/proguard-rules.pro
# Add project specific ProGuard rules here.
# By default, the Android Gradle plugin sets up rules for Kotlin and Android libraries.
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name of your JavaScript interface class.
# -keepclassmembers class fqcn.of.javascript.interface.for.webview {
#    <methods>;
# }
```

```
# File: .gitignore
/local.properties
/.gradle
.idea/
.DS_Store
/build
/captures
.externalNativeBuild
.cxx/
*.iml
*.ap_generated_sources
*.bak
*.pyc
*.swp
*~
.gradle/
/out/
/app/build
/app/.cxx
/app/.externalNativeBuild
/app/*.iml
/app/local.properties
/app/proguard-rules.pro
```

```
# File: README.md
# KApp

A basic Android application named "KApp" created with Kotlin and Jetpack Compose.

## Project Structure

This project follows the standard Android project structure:

- `app/src/main/java/com/example/kapp/`: Contains the Kotlin source code.
    - `MainActivity.kt`: The main activity of the application, displaying "Hello, K!".
    - `ui/theme/`: Contains Compose theming definitions (Color, Theme, Type).
- `app/src/main/res/`: Contains application resources.
    - `values/`: Defines colors, strings, and themes.
    - `values-night/`: Defines themes for dark mode.
    - `xml/`: Backup and data extraction rules.
- `app/build.gradle`: Module-level Gradle build script.
- `build.gradle`: Project-level Gradle build script.
- `AndroidManifest.xml`: Application manifest file.
- `proguard-rules.pro`: ProGuard rules for code shrinking.
- `.gitignore`: Specifies intentionally untracked files to ignore.

## How to Run

1.  **Open in Android Studio**: Open the project in Android Studio (Jellyfish | 2023.3.1 or newer recommended).
2.  **Sync Gradle**: Android Studio will automatically sync the Gradle files. If not, click "Sync Project with Gradle Files" in the toolbar.
3.  **Run on Device/Emulator**: Select a target device or emulator and click the "Run 'app'" button (green play icon) in the toolbar.

The app will launch and display "Hello, K!" on the screen.
```