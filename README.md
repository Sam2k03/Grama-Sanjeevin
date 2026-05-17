# Grama Sanjeevini (Village Life-Giver) 🌿💊

Grama Sanjeevini is a **Rural Pharmacy Network** application designed to bridge the medicine gap in remote Indian villages. By connecting local medical stores into a single digital mesh, it ensures that villagers can find critical and life-saving medicines without having to travel long distances to cities.

## 🚀 Key Features

- **Cross-Village Medicine Search**: Real-time lookup of medicine availability across 5–10 neighboring village pharmacies.
- **Life-Saving Drug View**: A dedicated, red-badged emergency screen for critical supplies like Insulin and Snake Venom Antidote.
- **Location-Based Filtering**: Finds pharmacies within a 10–20 km radius using GPS coordinates.
- **GenAI Assistance**: Powered by **Google Gemini API** to parse natural language queries (e.g., "sugar medicine" → "Metformin").
- **Pharmacist Portal**: Secure OTP-based login for pharmacists to manage inventory and tag near-expiry stock for discounts.
- **Expiry Watch**: Proactive alerts for medicines expiring within 30 days to reduce wastage.

## 🛠️ Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose with Material 3
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Firebase Firestore (Real-time Sync)
- **Authentication**: Firebase Auth (Phone OTP)
- **AI Integration**: Google Gemini API
- **Maps & Location**: Google Play Services Location

## 📦 Project Structure

```text
GramaSanjeevini/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/gramasanjeevini/
│   │   │   ├── data/           # Models, Repositories, Mock Data
│   │   │   ├── ui/             # Compose Screens & Themes
│   │   │   ├── viewmodel/      # Business Logic
│   │   │   └── MainActivity.kt # Entry Point
│   │   └── res/                # Resources (Icons, Strings, Colors)
│   └── google-services.json    # Firebase Config (Required)
├── build.gradle.kts            # Project Config
└── gradle.properties           # JVM & AndroidX Settings
```

## ⚙️ Setup Instructions

### 1. Firebase Configuration
1. Create a project in the [Firebase Console](https://console.firebase.google.com/).
2. Add an Android App with package name `com.example.gramasanjeevini`.
3. Download `google-services.json` and place it in the `app/` folder.
4. Enable **Firestore** and **Phone Authentication**.

### 2. Gemini AI Setup
1. Get an API key from [Google AI Studio](https://aistudio.google.com/).
2. Open `Constants.kt` and replace `YOUR_GEMINI_API_KEY_HERE` with your actual key.

### 3. Build and Run
1. Open the project in **Android Studio (Hedgehog or newer)**.
2. Wait for Gradle sync to complete.
3. Run the app on an emulator or physical device.

## 🤝 Contribution
Every line of code in Grama Sanjeevini has the potential to save a life. Contributions to improve the UI, add multi-language support (Kannada/Hindi), or enhance the AI parsing are welcome!

---
*Built with ❤️ for Rural Healthcare Innovation.*
