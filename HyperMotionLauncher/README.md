# HyperMotion Launcher - first implementation scaffold

- Package: `com.hypermotion.launcher`
- minSdk 31, target/compile SDK 35
- Native Android launcher activity (`HOME` intent)
- Lists launchable apps
- Android AppWidgetHost picker and widget view persistence
- Separate Settings and About screens

## Build
Open this folder in Android Studio (Giraffe or newer), allow Gradle sync, then:
Build > Build Bundle(s) / APK(s) > Build APK(s).

The first implementation is a functional foundation, not a finished release.
Before public release, test widget binding and resize behavior on the target tablet,
add drag/drop workspace placement, search, adaptive icon assets, animation polish,
and verify Android 16 / HyperOS 3 behavior on-device.

## Build APK automatically with GitHub Actions
Push this project to a GitHub repository. Open the Actions tab and run
"Build HyperMotion APK" (or push to main/master). Download the
`HyperMotion-debug-APK` artifact from the completed workflow run.
