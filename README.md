# Calorimeter AI - Android App

Native Android application for meal tracking and calorie monitoring, built with Kotlin and Jetpack Compose.

## 🚀 Features

- **Multi-Input Meal Tracking**
  - Text input with natural language parsing
  - Voice recording with automatic transcription
  - Photo capture with OCR receipt scanning
  
- **Smart Nutrition Analysis**
  - Automatic calorie calculation
  - Protein, fat, and carbohydrate tracking
  - Meal item breakdown with confidence scores

- **Profile & Goals**
  - BMR/TDEE calculator (Mifflin-St Jeor equation)
  - Personalized calorie targets
  - Activity level and goal tracking

- **Daily Reporting**
  - Today's meals overview
  - Historical meal browsing
  - Date range filtering
  - Running totals for macros

- **Multi-language Support**
  - English, Russian, Ukrainian, Hebrew, Spanish
  - Localized UI and meal parsing

## 📋 Requirements

- Android 8.0 (API 26)+
- Android Studio Hedgehog (2023.1.1)+
- Kotlin 1.9+
- Gradle 8.0+

## 🏗️ Architecture

```
app/src/main/java/com/calorimeter/ai/
├── model/               # Data models matching backend API
├── network/             # Retrofit API client and services
├── repository/          # Data repositories
├── viewmodel/           # ViewModels with StateFlow
├── ui/                  # Composable screens
│   ├── onboarding/     # Welcome and setup screens
│   ├── mealinput/      # Text/voice/photo input screens
│   ├── profile/        # Profile editor and calculator
│   └── reports/        # Daily reports and history
├── utils/              # Helpers, extensions, constants
└── MainActivity.kt     # Main entry point
```

## 🔧 Setup

### 1. Configure Backend URL

Edit `app/src/main/java/com/calorimeter/ai/utils/Config.kt` and set your backend URL:

```kotlin
const val BASE_URL = "https://your-backend-url.com"
```

### 2. Set API Key

The app uses API key authentication. Options:

**Option A: Shared API Key (Recommended for MVP)**
```kotlin
// In Config.kt
const val API_KEY = "your-api-key-here"
```

**Option B: User Registration (Future)**
- Implement `/auth/register` endpoint in backend
- Store user-specific API keys in Android Keystore

### 3. Open in Android Studio

```bash
cd calorimeter_ai_android
# Open the project in Android Studio
```

### 4. Build and Run

1. Sync Gradle
2. Select target device/emulator
3. Click Run or press `Shift + F10`

## 🔐 Security

- API keys stored in Android Keystore
- HTTPS required for production
- Certificate pinning recommended for production
- ProGuard/R8 obfuscation enabled

## 🌐 Backend Integration

This app integrates with the [Calorimeter AI Backend](https://github.com/doguz2509/calorimeter_ai).

### Key Endpoints Used

- `POST /meal/parse` - Parse text meal descriptions
- `POST /speech/analyze` - Transcribe and parse voice
- `POST /receipt/analyze` - OCR and parse photos
- `POST /meal/save` - Save meals to database
- `GET /meal/user/{user_id}` - Fetch user meals
- `GET /profile/{user_id}` - Get user profile
- `POST /profile/save` - Update profile

## 📱 Screens

1. **Welcome/Onboarding** - First-time setup
2. **Main Dashboard** - Quick access to meal input modes
3. **Text Input** - Type meal description
4. **Voice Input** - Record meal description
5. **Photo Input** - Scan receipts or food photos
6. **Meal Confirmation** - Preview and edit before saving
7. **Daily Report** - Today's meals and totals
8. **History** - Browse past meals by date
9. **Profile** - Edit personal information
10. **Calculator** - Multi-step calorie calculator wizard
11. **Settings** - Language, timezone, preferences

## 🧪 Testing

```bash
# Run unit tests
./gradlew test

# Run instrumented tests
./gradlew connectedAndroidTest

# Run UI tests
./gradlew connectedCheck
```

## 📦 Dependencies

- **Jetpack Compose** - Modern declarative UI
- **Retrofit** - REST API client
- **OkHttp** - HTTP client
- **Kotlin Coroutines** - Async operations
- **ViewModel & LiveData** - State management
- **Hilt/Dagger** - Dependency injection
- **Coil** - Image loading
- **Material 3** - Design system
- **CameraX** - Camera integration
- **ML Kit** - OCR capabilities

## 🚢 Deployment

### Internal Testing

1. Build signed APK/AAB in Android Studio
2. Upload to Google Play Console (Internal Testing track)
3. Share with internal testers

### Production Release

1. Configure release signing in `build.gradle`
2. Build release bundle: `./gradlew bundleRelease`
3. Upload to Google Play Console
4. Submit for review
5. Release to production after approval

## 📄 License

MIT License - see [LICENSE](LICENSE) file

## 🤝 Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/amazing-feature`)
3. Commit changes (`git commit -m 'Add amazing feature'`)
4. Push to branch (`git push origin feature/amazing-feature`)
5. Open Pull Request

## 📧 Contact

- **Backend Repository**: [doguz2509/calorimeter_ai](https://github.com/doguz2509/calorimeter_ai)
- **iOS App**: [doguz2509/calorimeter_ai_ios](https://github.com/doguz2509/calorimeter_ai_ios)

## 🗺️ Roadmap

- [ ] Offline mode with Room database
- [ ] Google Fit integration
- [ ] Wear OS companion app
- [ ] Home screen widgets
- [ ] Tasker/automation support
- [ ] Dark theme refinements
- [ ] Tablet optimization
- [ ] Barcode scanner for packaged foods
