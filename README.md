# 📱 Android Base Project

[![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white)](https://www.android.com/)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.4.20-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Jetpack Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-4285F4?logo=jetpackcompose&logoColor=white)](https://developer.android.com/jetpack/compose)
[![Material 3](https://img.shields.io/badge/Design-Material%203-7B1FA2?logo=materialdesign&logoColor=white)](https://m3.material.io/)
[![Architecture](https://img.shields.io/badge/Architecture-Clean%20%2B%20MVI%2FUDF-FF6F00)](https://developer.android.com/topic/architecture)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)

Production-ready Android starter template for solo developers and enterprise apps.  
**Build once → Clone → Customize → Publish to Google Play.**

> 📚 **Chi tiết tài liệu kiến trúc:** Xem thêm hướng dẫn thiết kế chuyên sâu tại [ARCHITECTURE.md](ARCHITECTURE.md).

---

## 1. 🛠️ Thông số kỹ thuật (Tech Stack & Specifications)

| Thành phần | Phiên bản / Công nghệ | Ghi chú |
| :--- | :--- | :--- |
| **Language** | Kotlin `2.4.20` | 100% Kotlin với Coroutines & Flow |
| **Min SDK** | `API 26` (Android 8.0) | Tương thích >95% thiết bị Android |
| **Compile & Target SDK** | `API 37` | Cập nhật theo chuẩn Android mới nhất |
| **Java Compatibility** | `Java 21` (LTS) | Toolchain JDK 21 |
| **Build System** | AGP `9.3.0` + Gradle `9.x` | Gradle Version Catalog (`libs.versions.toml`) |
| **UI Framework** | **Jetpack Compose** + **Material 3** | Zero XML - 100% Declarative UI |
| **Architecture** | **Clean Architecture + UDF** | UI Layer, Domain Layer, Data Layer |
| **Dependency Injection** | **Hilt** `2.60.1` + KSP | DI compile-time an toàn |
| **Networking & Serialization** | **Retrofit 2** + **OkHttp 5** + Kotlinx Serialization | Tích hợp Logging & Auth Interceptors |
| **Local Storage** | **Jetpack DataStore** Preferences | Lưu trữ cấu hình bất đồng bộ |
| **Monetization & Analytics** | Google Mobile Ads (`AdMob`), Play Billing `9.1.0`, Firebase (Analytics, Crashlytics, Remote Config) | Tích hợp sẵn sàng cho phát hành |

---

## 2. 🏛️ Tổng quan kiến trúc (Architecture Overview)

Dự án tuân thủ nghiêm ngặt mô hình **Clean Architecture** kết hợp luồng dữ liệu 1 chiều **Unidirectional Data Flow (UDF)**:

```mermaid
flowchart TD
    subgraph UI_Layer ["🎨 UI Layer (Presentation)"]
        direction TB
        Screen["🖥️ Composable Screen\n(Stateless / Stateful UI)"]
        VM["🧠 Jetpack ViewModel\n(State Holder)"]
        
        Screen -- "1. Gửi User Intent / UI Event" --> VM
        VM -- "6. Emit UiState (StateFlow)" --> Screen
    end

    subgraph Domain_Layer ["⚙️ Domain Layer (Pure Kotlin Business Logic)"]
        direction TB
        UseCase["⚡ UseCase / Interactor\n(Single Responsibility Business Rule)"]
    end

    subgraph Data_Layer ["💾 Data Layer (Single Source of Truth)"]
        direction TB
        Repo["📦 Repository Pattern\n(Interface & Implementation)"]
        
        subgraph DataSources ["Data Sources"]
            LocalDS["🗄️ Local Data Source\n(Room DB / DataStore)"]
            RemoteDS["🌐 Remote Data Source\n(Retrofit / OkHttp API)"]
        end
        
        Repo <--> LocalDS
        Repo <--> RemoteDS
    end

    VM -- "2. Thực thi nghiệp vụ" --> UseCase
    UseCase -- "3. Yêu cầu dữ liệu sạch" --> Repo
    Repo -- "4. Đồng bộ Offline-first (SSOT)" --> Repo
    Repo -- "5. Trả về Domain Models (Flow<Result<T>>)" --> UseCase
    UseCase --> VM
```

### Vai trò các tầng:
- **UI Layer:** Tách bạch Stateful (`Route`) và Stateless (`Screen`). Quản lý state tập trung qua `StateFlow` trong ViewModel và lắng nghe qua `collectAsStateWithLifecycle()`.
- **Domain Layer:** Pure Kotlin không phụ thuộc Android SDK, chứa UseCases thực hiện nghiệp vụ đơn lẻ (`invoke` operator).
- **Data Layer:** Đóng vai trò Single Source of Truth (SSOT), quản lý Repository, Remote API, Local DataStore/Room và Offline-first sync.

---

## 3. 📂 Cấu trúc thư mục (Package Structure)

```text
com.cenzstudio.baseproject/
├── core/
│   ├── ads/              # AdsManager (Banner, Interstitial, Rewarded)
│   ├── analytics/        # Firebase Analytics wrapper
│   ├── billing/          # Google Play Billing wrapper
│   ├── config/           # AppConfig (centralized constants)
│   ├── crashlytics/      # Firebase Crashlytics wrapper
│   ├── datastore/        # DataStore preferences
│   ├── designsystem/     # Theme, Colors, Typography, Reusable Components
│   ├── di/               # Hilt modules
│   ├── navigation/       # Navigation graph & routes
│   ├── network/          # Retrofit + OkHttp setup
│   └── remoteconfig/     # Firebase Remote Config wrapper
├── feature/
│   ├── home/             # Sample Home screen + ViewModel
│   └── settings/         # Settings screen + ViewModel
├── BaseApplication.kt   # @HiltAndroidApp
└── MainActivity.kt      # Entry point (@AndroidEntryPoint)
```

---

## 4. 🚀 Cài đặt & Khởi chạy (Setup & Getting Started)

1. **Clone repository:**
   ```bash
   git clone https://github.com/phamgiacong/base_project.git
   ```
2. **Mở dự án trong Android Studio:** (Khuyến nghị bản Ladybug hoặc mới hơn với JDK 21).
3. **Đồng bộ Gradle:** Đợi Gradle sync hoàn tất.

### Cấu hình Firebase
1. Tạo project trên [Firebase Console](https://console.firebase.google.com).
2. Thêm Android App với `applicationId` của bạn.
3. Tải file `google-services.json` đặt vào thư mục `app/`.
4. Bật Analytics, Crashlytics và Remote Config trên console.

### Cấu hình AdMob
1. Đổi App ID trong `AndroidManifest.xml`.
2. Cập nhật các Unit ID trong `core/config/AppConfig.kt`.
3. *Lưu ý: Luôn sử dụng Test Unit ID trong quá trình phát triển.*

### Cấu hình Google Play In-App Billing
1. Đăng tải bản build Internal Testing lên Google Play Console.
2. Tạo các In-App Products khớp với ID định nghĩa trong `AppConfig.kt`.
3. Thêm tài khoản email tester vào mục License Testing.

---

## 5. 🛠️ Tạo ứng dụng mới từ Template này (Clone to New App)

```text
1. Copy toàn bộ thư mục dự án
2. Mở trong Android Studio
3. Refactor → Rename package (com.cenzstudio.baseproject → com.yourcompany.app)
4. Cập nhật applicationId trong app/build.gradle.kts
5. Cập nhật app_name trong res/values/strings.xml
6. Cập nhật AppConfig.kt (AdMob IDs, Billing IDs, URLs, Base URL)
7. Thay thế launcher icon trong res/mipmap
8. Tùy biến theme colors trong core/designsystem/theme/Color.kt
9. Đặt file google-services.json mới vào app/
10. Triển khai tính năng mới trong feature/ package
11. Chạy test → Build release AAB → Phát hành lên Google Play
```

---

## 6. ⚙️ Cấu hình tập trung (App Configuration)

Mọi cấu hình quan trọng đều được tập trung tại `core/config/AppConfig.kt`:

| Config | Description |
| :--- | :--- |
| `APP_NAME` | Tên hiển thị ứng dụng |
| `ADMOB_APP_ID` | AdMob Application ID |
| `BANNER_AD_ID` | Banner ad unit ID |
| `INTERSTITIAL_AD_ID` | Interstitial ad unit ID |
| `REWARDED_AD_ID` | Rewarded ad unit ID |
| `PRODUCT_REMOVE_ADS` | Mã sản phẩm in-app: Xóa quảng cáo |
| `PRODUCT_PREMIUM_LIFETIME` | Mã sản phẩm in-app: Bản quyền trọn đời |
| `INTERSTITIAL_COOLDOWN_MS` | Thời gian giãn cách giữa các lần hiện interstitial |
| `PRIVACY_POLICY_URL` | URL Chính sách quyền riêng tư |
| `TERMS_URL` | URL Điều khoản dịch vụ |
| `BASE_URL` | Base URL của Backend API |

---

## 7. 🔨 Lệnh Build & Kiểm thử (Build & Test Commands)

```bash
# Chạy Unit Tests
./gradlew testDebugUnitTest

# Chạy Android Lint kiểm tra code
./gradlew lintDebug

# Build Debug APK
./gradlew assembleDebug

# Build Release Android App Bundle (AAB)
./gradlew bundleRelease
```

---

## 8. 🛡️ Quy định đóng góp & Bảo vệ nhánh Main (Git Workflow & CD)

> [!IMPORTANT]
> **Tuyệt đối KHÔNG tự động push hoặc merge trực tiếp code vào nhánh `main`:**
> 1. Toàn bộ code phát triển tính năng hoặc sửa lỗi phải làm việc trên nhánh phụ hoặc nhánh `develop`.
> 2. Khi muốn đưa code vào `main`, phải tạo **Pull Request (PR)** từ `develop` (hoặc feature branch) vào `main`.
> 3. Chỉ được phép merge sau khi được người có thẩm quyền (Maintainer / Owner) **review và nhấn Approve**.

### GitHub Actions CD Workflow tích hợp sẵn:
- **`release_android_aab.yml` (Main CD):** Tự động tính toán `versionCode`/`versionName`, ký số cố định qua `release.jks` + `keystore.properties` (hoặc GitHub Secrets), build Release AAB + APK và tạo GitHub Release khi push/merge lên `main` hoặc đẩy tag `v*`.

### Cách kích hoạt Branch Protection Rule trên GitHub:
Để GitHub tự động khóa nhánh `main` và bắt buộc có phê duyệt mới được merge:
1. Vào repository trên GitHub (ví dụ: **phamgiacong/base_project**).
2. Vào **Settings** > **Branches** > Bấm **Add branch protection rule** (hoặc chọn nhánh `main`).
3. Điền **Branch name pattern**: `main`.
4. Tích chọn các mục sau:
   - ✅ **Require a pull request before merging** (Cấm push trực tiếp vào `main`, bắt buộc qua PR).
   - ✅ **Require approvals** (Chọn ít nhất 1 người approve mới được phép merge).
   - ✅ **Do not allow bypassing the above settings** (Áp dụng quy tắc cho cả Quản trị viên).
5. Bấm **Create** hoặc **Save changes**.

---

## 9. 🛡️ Data Safety & Privacy

Khi phát hành ứng dụng lên Google Play Console, khai báo Data Safety cho các SDK tích hợp:
- **Firebase Analytics:** Thu thập dữ liệu tương tác ẩn danh, device identifiers.
- **Firebase Crashlytics:** Báo cáo crash logs và stack traces.
- **Google Mobile Ads (AdMob):** Advertising ID, thông tin chẩn đoán.
- **Google Play Billing:** Lịch sử giao dịch mua hàng in-app.

---

## 10. 📄 License

Dự án được phân phối dưới giấy phép Apache 2.0. Xem chi tiết tại [LICENSE](LICENSE).
