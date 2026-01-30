# MyMiniApp

A color scheme generator Android application built with Kotlin and Jetpack Compose.

## Overview

MyMiniApp is an Android application that allows users to generate and explore color schemes. The app features user authentication, color scheme generation from APIs, and a guide for color usage. It's built with modern Android development tools and follows best practices with Jetpack Compose for UI development.

## Features

- **User Authentication**: Sign up and login functionality with secure user session management
- **Color Scheme Generation**: Generate harmonious color schemes based on selected colors
- **Color Picker**: Interactive color picker interface to select base colors for scheme generation
- **Color Guide**: Visual guide for understanding and using color schemes
- **Home Screen**: Dashboard and navigation hub for the application
- **Local Database**: Store user data locally using Room database
- **Bottom Navigation**: Easy navigation between different screens

## Tech Stack

### Dependencies
- **Jetpack Compose**: Modern declarative UI framework
- **Kotlin**: Primary programming language (JVM target 11)
- **Room Database**: Local data persistence for user information
- **Ktor Client**: HTTP client for API communication (v3.0.1)
- **Firebase**: User session management
- **Material 3**: Material Design components

### Build Configuration
- **Target SDK**: 35
- **Min SDK**: 35
- **Compile SDK**: 35
- **Java/Kotlin Compatibility**: Java 11

## Project Structure

```
app/
├── src/main/
│   ├── AndroidManifest.xml
│   ├── java/com/bcit/myminiapp/
│   │   ├── MainActivity.kt              # Main activity with navigation setup
│   │   ├── ColorSchemeGeneratorScreen.kt # Color scheme generation screen
│   │   ├── ColorGuideScreen.kt          # Color guide display
│   │   ├── HomeScreen.kt                # Home screen
│   │   ├── SignupLoginScreen.kt         # Authentication screen
│   │   ├── StatelessComposables.kt      # Reusable UI components
│   │   ├── colorapidata/                # Color API integration
│   │   ├── userdata/                    # User database and session management
│   │   ├── navcontent/                  # Navigation components
│   │   │   ├── DrawerContent.kt
│   │   │   ├── MyBottomNav.kt
│   │   │   └── MyTopBar.kt
│   │   └── ui/                          # UI theme and styling
│   └── res/                             # Resources (layouts, drawables, values)
├── build.gradle.kts                     # App-level build configuration
└── build/                               # Build output directory
```

## Key Components

### MainActivity
- Sets up the app navigation structure
- Manages user session with `CompositionLocalProvider`
- Integrates Room database for user persistence
- Initializes color scheme repository

### ColorSchemeGeneratorScreen
- Interactive color picker with Canvas drawing
- Generates color schemes from base color
- Displays color palette with hex values
- Tap gestures for color selection

### User Data Management
- **Room Database**: Handles local user data storage
- **UserRepository**: Manages user data operations
- **UserSessionManager**: Handles user session state

### Color API Integration
- **Ktor Client**: Makes HTTP requests to color API
- **ColorSchemeRepository**: Manages color data and API calls
- **ColorSchemeState**: Manages color scheme UI state

## Permissions

The app requires the following permissions:
- `android.permission.INTERNET`: For API calls
- `android.permission.ACCESS_NETWORK_STATE`: For network connectivity checks

## Setup & Build

### Prerequisites
- Android Studio (latest version recommended)
- Android SDK 35
- Gradle 8.x

### Building the Project

1. Clone the repository
2. Open in Android Studio
3. Sync Gradle files
4. Build the project: `./gradlew build`
5. Run on emulator or device: `./gradlew installDebug`

### Development

```bash
# Build debug APK
./gradlew assembleDebug

# Run tests
./gradlew test

# Clean build
./gradlew clean build
```

## Notes

- KSP (Kotlin Symbol Processing) is configured for Room compiler
- The app uses Jetpack Compose for 100% declarative UI
- User authentication is managed through Firebase
- Color data is cached locally in Room database

## Contributing

For development:
1. Ensure code follows Kotlin style guidelines
2. Test features on both emulator and physical devices
3. Update documentation for new features

## Version

Current Version: 1.0

---

Built with ❤️ using Kotlin and Jetpack Compose
