# MedMonitoring - Lisinopril Monitor

[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://developer.android.com/)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.21-purple.svg)](https://kotlinlang.org/)
[![Compose](https://img.shields.io/badge/Jetpack%20Compose-yes-blue.svg)](https://developer.android.com/jetpack/compose)
[![API](https://img.shields.io/badge/API-26%2B-brightgreen.svg)](https://android-arsenal.com/api?level=26)

A modern Android application for monitoring medication adherence and health metrics, specifically designed for patients taking Lisinopril (blood pressure medication). Built with Jetpack Compose and following clean architecture principles.

## 📋 Table of Contents

- [Features](#features)
- [Screenshots](#screenshots)
- [Tech Stack](#tech-stack)
- [Architecture](#architecture)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Usage](#usage)
- [Project Structure](#project-structure)
- [Configuration](#configuration)
- [Testing](#testing)
- [Contributing](#contributing)
- [License](#license)

## ✨ Features

### Core Functionality
- **Medication Tracking**: Record when you take or miss your Lisinopril dose
- **Blood Pressure Monitoring**: Track systolic and diastolic blood pressure readings
- **Pulse Tracking**: Monitor heart rate alongside blood pressure
- **Dose Management**: Configurable medication dosage (default: 10mg)

### Health & Lifestyle Tracking
- **Healthy Habits**: Tag positive activities (walking, cardio, good sleep, low salt diet, etc.)
- **Unhealthy Factors**: Track negative influences (alcohol, smoking, fast food, salt, etc.)
- **Symptom Monitoring**: Record side effects and symptoms (headache, dizziness, fatigue, dry cough, etc.)
- **Other Medications**: Track concurrent medications (aspirin, statins, beta blockers, etc.)
- **Custom Tags**: Add personalized tags for unique tracking needs
- **Notes**: Free-form notes for additional context

### Data Visualization
- **Interactive Graph**: Visualize blood pressure, pulse, and medication adherence over time
- **Multi-series Charts**: Line charts for BP/pulse with event markers for medication status
- **Scrollable Timeline**: Navigate through historical data with horizontal scrolling
- **Tap Markers**: Detailed value display on graph interaction

### Analytics & Insights
- **Adherence Tracking**: Calculate medication adherence percentage
- **Average Metrics**: View average blood pressure and pulse readings
- **Frequency Analysis**: Identify most frequent symptoms and lifestyle factors
- **Comparative Analysis**: Compare blood pressure on days with taken vs. missed doses
- **Finding Cards**: Automated insights based on your data patterns
- **Extreme Values**: Track highest and lowest readings

### Data Management
- **CSV Export**: Export your health data for backup or analysis
- **CSV Import**: Restore data from exported files
- **Local Storage**: All data stored locally using Room database
- **DataStore Preferences**: User settings and preferences persistence

### Reminders & Notifications
- **Medication Reminders**: Schedule alarms for medication times
- **Measurement Reminders**: Get notified to take readings
- **Diary Reminders**: Regular prompts to log your health data
- **Boot Receiver**: Restore alarms after device reboot

### UI/UX Features
- **Material Design 3**: Modern, adaptive UI with Material You support
- **Dark Mode**: Automatic theme switching based on system settings
- **Dynamic Colors**: Android 12+ dynamic color scheme support
- **Responsive Layout**: Optimized for various screen sizes
- **Tab Navigation**: Easy switching between Record and Statistics screens

## 📸 Screenshots

The project includes multiple screenshot files demonstrating various features:
- `record_*.png` - Record screen UI variations
- `lisinopril_graph_*.png` - Graph visualization features
- `lisinopril_statistics_*.png` - Statistics and analytics screens
- `lisinopril_settings_*.png` - Settings interface
- `lisinopril_split_*.png` - Split-view layouts

## 🛠 Tech Stack

### Languages & Frameworks
- **Kotlin** 2.2.21 - Primary programming language
- **Jetpack Compose** - Modern UI toolkit
- **Material Components 3** - Material Design implementation

### Architecture & DI
- **Hilt** 2.57.1 - Dependency injection
- **MVVM Pattern** - Model-View-ViewModel architecture
- **Clean Architecture** - Separation of concerns with core, domain, and app layers

### Data & Storage
- **Room** 2.8.4 - Local database
- **DataStore Preferences** 1.1.1 - Key-value storage
- **Kotlinx Serialization** 1.6.3 - JSON serialization

### Background Processing
- **WorkManager** 2.9.0 - Scheduled tasks and reminders

### Health Integration
- **Health Connect SDK** 1.1.0-alpha07 - Health data integration (interface definitions)

### Charting
- **Vico** 2.4.0 - Compose-based charting library

### Testing
- **JUnit** 4.13.2 - Unit testing framework
- **AndroidX Test** - Instrumentation testing
- **Espresso** 3.5.1 - UI testing

## 🏗 Architecture

The application follows Clean Architecture principles with three main layers:

```
┌─────────────────────────────────────────┐
│           Presentation Layer            │
│  (app/ui - Activities, ViewModels, UI)  │
├─────────────────────────────────────────┤
│             Domain Layer                │
│    (core/domain - Models, Repository    │
│       Interfaces, Business Logic)       │
├─────────────────────────────────────────┤
│              Data Layer                 │
│  (core/storage - Database, Repositories │
│   Implementation, External Services)    │
└─────────────────────────────────────────┘
```

### Module Structure

#### `com.medmonitoring.app`
- Application entry point and DI setup
- UI components (Activities, ViewModels, Compose screens)

#### `com.medmonitoring.core`
- **analytics**: Analytics engine and rule evaluation
- **config**: Configuration validation and strict mode
- **domain**: Domain models and repository interfaces
- **feature**: Feature building utilities
- **ingestion**: Data ingestion adapters
- **normalization**: Data normalization services
- **reminders**: Alarm scheduling and broadcast receivers
- **reports**: Report generation
- **storage**: Database entities, DAOs, and repository implementations
- **ui.components**: Reusable UI widgets (graphs, steppers, etc.)

#### `com.medmonitoring.program.lisinopril`
- Program-specific definitions and configurations
- Analytics rules and thresholds
- UI definitions for the Lisinopril program

## 📦 Prerequisites

- **Android Studio** Hedgehog (2023.1.1) or newer
- **JDK** 17 or higher
- **Android SDK** API 36 (compileSdk), minimum API 26
- **Gradle** 8.13.2+

## 🚀 Installation

### 1. Clone the Repository
```bash
git clone https://github.com/yourusername/MedMonitoring.git
cd MedMonitoring
```

### 2. Open in Android Studio
- Launch Android Studio
- Select "Open an Existing Project"
- Navigate to the `MedMonitoring` directory
- Wait for Gradle sync to complete

### 3. Build Configuration
The project uses the following build configuration:
- **Compile SDK**: 36
- **Min SDK**: 26
- **Target SDK**: 36
- **Version Code**: 1
- **Version Name**: 1.0

### 4. Run the Application
- Connect an Android device (API 26+) or start an emulator
- Click the "Run" button in Android Studio
- Select your target device

## 📖 Usage

### First Launch
1. Open the app to see the "Lisinopril Monitor" home screen
2. Navigate between "RECORD" and "STATISTICS" tabs

### Recording Data
1. **Date/Time**: Tap the edit icon to adjust recording timestamp
2. **Medication Status**: Select "TAKEN" or "MISSED" using segmented buttons
3. **Dose**: Tap edit to modify dose amount (default: 10mg)
4. **Blood Pressure**: Use number steppers for SYS (70-220) and DIA (40-140)
5. **Pulse**: Set pulse value (40-180 bpm)
6. **Tags**: Select relevant tags from categories:
   - Healthy habits
   - Unhealthy factors
   - Symptoms/Side effects
   - Other medications
   - Custom tags (add your own)
7. **Notes**: Add optional free-text notes
8. **Save**: Tap the floating action button to save the record

### Viewing Statistics
1. Switch to the "STATISTICS" tab
2. View dashboard metrics (adherence, averages)
3. Read automated findings and insights
4. Analyze patterns in your health data

### Managing Reminders
1. Open Settings (gear icon in top bar)
2. Navigate to Reminders section
3. Configure reminder times for:
   - Medication
   - Measurements
   - Diary entries

### Exporting/Importing Data
1. Go to Settings → Data Export/Import
2. Choose "Export CSV" to backup your data
3. Use "Import CSV" to restore from a backup file

## 📁 Project Structure

```
MedMonitoring/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/medmonitoring/
│   │   │   │   ├── app/                    # Application entry point
│   │   │   │   │   ├── MainActivity.kt     # Main activity with UI
│   │   │   │   │   ├── MedApplication.kt   # Hilt application class
│   │   │   │   │   └── di/                 # Dependency injection modules
│   │   │   │   ├── core/                   # Core functionality
│   │   │   │   │   ├── analytics/          # Analytics engine
│   │   │   │   │   ├── config/             # Configuration management
│   │   │   │   │   ├── domain/             # Domain models
│   │   │   │   │   ├── feature/            # Feature builders
│   │   │   │   │   ├── ingestion/          # Data ingestion
│   │   │   │   │   ├── normalization/      # Data normalization
│   │   │   │   │   ├── reminders/          # Alarm scheduling
│   │   │   │   │   ├── reports/            # Report generation
│   │   │   │   │   ├── storage/            # Data layer
│   │   │   │   │   │   ├── db/             # Room database
│   │   │   │   │   │   ├── entity/         # Database entities
│   │   │   │   │   │   └── repository/     # Repository implementations
│   │   │   │   │   └── ui/components/      # Reusable UI components
│   │   │   │   └── program/lisinopril/     # Program-specific config
│   │   │   └── res/                        # Android resources
│   │   └── test/                           # Unit tests
│   └── build.gradle                        # App-level build config
├── build/                                  # Build outputs (generated)
├── gradle/                                 # Gradle wrapper
├── build.gradle                            # Project-level build config
├── settings.gradle                         # Gradle settings
├── gradle.properties                       # Gradle properties
├── gradlew / gradlew.bat                   # Gradle wrapper scripts
└── README.md                               # This file
```

## ⚙️ Configuration

### Program Definition
The Lisinopril program is configured in `LisinoprilDefinitions.kt`:

```kotlin
val program = LisinoprilProgramDefinition(
    programId = "lisinopril-monitor",
    displayName = "Lisinopril Monitor",
    medicationName = "Lisinopril",
    defaultDose = 10.0,
    // ... additional configuration
)
```

### Analytics Rules
Configurable analytics rules include:
- Average metrics (SYS, DIA, Pulse)
- Adherence calculation
- Frequency analysis for tags
- Comparative analysis (taken vs. missed doses)
- Extreme value detection

### Graph Configuration
Customizable graph settings:
```kotlin
val graphDefinition = GraphDefinition(
    metrics = listOf("sys", "dia", "pulse"),
    visibleRecordCount = 5,
    recordSlotWidthDp = 92,
    showGrid = true,
    showLegend = true,
    showTapMarker = true,
    // ... more options
)
```

### Thresholds
Analytics behavior controlled by thresholds:
- `minRecordsForDashboard`: 3 records minimum
- `minRecordsForFindings`: 5 records for insights
- `minOccurrencesForTag`: 3 occurrences for frequency analysis
- `maxFindingCards`: Maximum 6 insight cards displayed

## 🧪 Testing

### Running Tests
```bash
# Run all unit tests
./gradlew test

# Run instrumented tests
./gradlew connectedAndroidTest

# Run specific test class
./gradlew test --tests com.medmonitoring.JsonRecordCodecTest
```

### Test Coverage
The project includes tests for:
- **JsonRecordCodecTest**: JSON serialization/deserialization
- **LisinoprilAnalyticsTest**: Analytics engine validation
- **ConfigCoverageTest**: Configuration completeness checks

### Writing Tests
Tests are located in `app/src/test/java/com/medmonitoring/`. Follow the existing pattern:
```kotlin
import org.junit.Test
import org.junit.Assert.*

class YourTestClass {
    @Test
    fun testYourFeature() {
        // Arrange
        // Act
        // Assert
    }
}
```

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. **Fork** the repository
2. **Create a feature branch**: `git checkout -b feature/amazing-feature`
3. **Commit changes**: `git commit -m 'Add amazing feature'`
4. **Push to branch**: `git push origin feature/amazing-feature`
5. **Open a Pull Request**

### Code Style
- Follow Kotlin coding conventions
- Use meaningful variable and function names
- Add comments for complex logic
- Include tests for new features

### Pull Request Guidelines
- Describe the changes clearly
- Reference any related issues
- Ensure all tests pass
- Update documentation if needed

## 📄 License

This project is licensed under the terms specified in the LICENSE file (if present). 

## 📞 Support

For issues, questions, or suggestions:
- Open an issue on GitHub
- Check existing documentation
- Review test cases for usage examples

## 🔮 Future Enhancements

Potential areas for improvement:
- Cloud sync and backup
- Multi-user support
- Additional medication programs
- Health Connect full integration
- Wear OS companion app
- PDF report generation
- Doctor sharing features
- Medication interaction warnings
- Trend predictions using ML

---

**Built with ❤️ using Kotlin and Jetpack Compose**
