# AGENTS.md

Guidance for AI coding agents in this project.

## Communication
Reply to the user in Vietnamese. Code, identifiers, code comments and commit messages stay in English.

## Build
```bash
./gradlew :app:compileDebugKotlin   # fastest check after edits
./gradlew assembleDebug             # debug APK
./gradlew lint test                 # lint + unit tests
./gradlew bundleRelease assembleRelease
```

## Project
- Package `com.cenzstudio.baseproject`. Kotlin, Jetpack Compose (Material 3), single Activity, MVVM, Hilt, type-safe Navigation Compose, DataStore, Room, kotlinx.serialization, SDP/SSP.
- SDK: `minSdk 24`, `targetSdk 36`, `compileSdk 37`, AGP `9.4.1`, Gradle `9.6.1`. No Firebase, ads, billing, or backend.
- Modules: `:app`, `:core:datastore`.
- Flow: Splash -> Language -> Intro -> Home (Dashboard / Settings). Routes in `navigation/Routes.kt`, graph in `navigation/NavGraph.kt`.

## Hard rules
- No hardcoded user-facing strings (`strings.xml`), colors (`colors.xml` + `colorResource`), or dp/sp (SDP/SSP).
- Every new or updated string in `values/strings.xml` MUST be translated and added to all 17 `values-*/strings.xml` files in the same task (follow `.agents/skills/localization-sync/SKILL.md`).
- Navigate only through `navigation/NavExtensions.kt` (`safeNavigate`, `safePopBackStack`).
- Ask before changing DataStore keys or anything that deletes user data.
