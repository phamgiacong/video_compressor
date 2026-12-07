# Android Base Project Architecture

## 1. Overview
This project is a clean, offline-first Android Jetpack Compose base template (`com.cenzstudio.baseproject`) using:
- **Single Activity + Type-Safe Navigation Compose** (`kotlinx.serialization`)
- **DataStore + Room:** Preferences in `:core:datastore` (`AppSettingsDataStoreManager`), structured local persistence in `:app` (`AppDatabase`, `SampleDao`, `SampleEntity`).
- **MVVM + StateFlow** with Hilt dependency injection
- **Material 3** with responsive sizing (`SDP` / `SSP`) and 18-language localization

## 2. Modules
- `:app` — UI screens, ViewModels, Navigation, DI, Domain models, Repositories, and Utilities.
- `:core:datastore` — `AppSettingsDataStoreManager` (Preferences DataStore) and `LanguageCacheManager` (synchronous `SharedPreferences` cache for `attachBaseContext`).

## 3. Package Structure (`:app`)
```text
app/src/main/java/com/cenzstudio/baseproject/
├── constant/       # App-wide constants (language & region codes)
├── data/           # Repositories & data sources
├── di/             # Hilt modules
├── domain/model/   # Immutable domain models
├── navigation/     # Routes, NavGraph, NavExtensions (safeNavigate, safePopBackStack)
├── ui/
│   ├── component/  # Reusable Compose UI components
│   ├── theme/      # BaseProjectTheme, Typography, Motion
│   ├── splash/     # SplashScreen
│   ├── language/   # LanguageScreen, LanguageViewModel, LanguageUiState
│   ├── intro/      # IntroScreen
│   └── home/       # HomeScreen, HomeViewModel, HomeUiState, tabs/
├── utils/          # Context, Locale, SystemBars, Toast helpers
├── BaseApplication.kt
├── MainActivity.kt
└── MainViewModel.kt
```

## 4. Navigation Flow
`Splash` → `Language` (first launch) → `Intro` (first launch) → `Home` (`Dashboard` / `Settings`).
Opening `Language` from `Settings` updates locale in-place and pops back to `Home`.
