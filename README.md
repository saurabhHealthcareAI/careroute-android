# CareRoute Automation — Android app

Native Android app for [CareRoute Automation](https://carerouteautomation.io): helps healthcare businesses
explore automation and book a Free Automation Audit, with a private admin area for leads and content.

Built and run at ₹0: open-source libraries, GitHub (code, Actions, Releases), Firebase Spark plan, Google Apps Script.

## Tech
Kotlin · Jetpack Compose · Material 3 (fixed brand theme) · Hilt · Coroutines/Flow · DataStore · Room ·
Navigation Compose (type-safe) · WorkManager · Retrofit/OkHttp · kotlinx.serialization · Coil.
minSdk 24 · targetSdk 36 · compileSdk 37.

## Modules
| Module | What's inside |
|---|---|
| `:app` | Activity, navigation shell, app-wide wiring |
| `:core:ui` | Design system: colours, type, spacing, motion, shared components, previews |
| `:core:domain` | Pure Kotlin models, rules and repository interfaces |
| `:core:data` | Storage and network implementations |
| `:baselineprofile` | Baseline Profile generator + startup Macrobenchmark |
| `:feature:*` | One module per feature (added step by step) |

## Run it
1. Install [Android Studio](https://developer.android.com/studio) (free).
2. Open this folder in Android Studio and let it sync.
3. Pick a phone or emulator and press **Run**.

## Useful commands
```
./gradlew testDebugUnitTest :core:domain:test   # unit tests
./gradlew recordRoborazziDebug                  # record screenshot baselines
./gradlew verifyRoborazziDebug                  # compare against baselines
./gradlew ktlintCheck                           # code style (ktlintFormat to fix)
./gradlew :app:lintDebug                        # Android Lint
./gradlew :app:assembleDebug                    # debug APK
./gradlew :app:generateReleaseBaselineProfile   # needs a connected device
```

## Secrets
Never commit keystores, passwords or `keystore.properties`. Release signing reads them from a local
`keystore.properties` file or from GitHub Secrets in CI (see `app/build.gradle.kts`).

## Content rules
No invented testimonials, reviews, statistics or certifications. "HIPAA-aware" / "GDPR-aware" only.
ROI numbers are always labelled planning estimates. No patient data anywhere.
