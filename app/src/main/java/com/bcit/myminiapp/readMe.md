
📦 myminiapp
┣ 📂 colorapidata                        # Handles color-related API interactions
┃ ┣ 📜 ColorDataModel.kt                 # Data model for color API responses
┃ ┣ 📜 ColorSchemeRepository.kt          # Repository to fetch color schemes
┃ ┣ 📜 Endpoints.kt                      # API endpoint definitions
┃ ┗ 📜 MyHttpClient.kt                   # HTTP client for API requests
┃
┣ 📂 navcontent                          # Navigation components (BottomNav, Drawer, etc.)
┃ ┣ 📜 BottomNav.kt                      # Bottom navigation bar
┃ ┣ 📜 DrawerContent.kt                  # Navigation drawer content
┃ ┗ 📜 TopBar.kt                         # App top bar
┃
┣ 📂 ui.theme                            # Theming (colors, typography, etc.)
┃ ┣ 📜 Color.kt                          # Defines color palette
┃ ┣ 📜 Theme.kt                          # Global theme settings
┃ ┗ 📜 Type.kt                           # Typography definitions
┃
┣ 📂 userdata                            # User-related data and session management
┃ ┣ 📜 LocalUser.kt                      # Data class for storing local user info
┃ ┣ 📜 UserRepository.kt                 # Repository for handling user authentication and data
┃ ┣ 📜 UserSessionManager.kt             # Manages user sessions (e.g., login state)
┃ ┗ 📜 UsersState.kt                     # Holds user-related UI state
┃
┃ 📜 ColorGuideScreen.kt                 # Screen showing color theory guide
┃ 📜 ColorSchemeGeneratorScreen.kt       # Screen for generating color schemes
┃ 📜 HomeScreen.kt                       # Main home screen
┃ 📜 SignupLoginScreen.kt                # Signup and login UI
┃ 📜 SignupLoginStates.kt                # Stateful composables
┃ 📜 StatelessComposables.kt             # Stateless UI components
┃ 📜 MainActivity.kt                     # Entry point of the app
┣ 📜 readMe.md                           # Project documentation

# MyMiniApp

## Overview

MyMiniApp is a Kotlin Android app that fetches and manages color schemes via an API while handling 
user authentication and session management. This document outlines its key components, including 
data handling, navigation, and authentication.

## Color Data Model

The `ColorDataModel` class defines the structure for color-related data retrieved from the API. It 
includes fields such as color hex values, RGB breakdowns, and possible scheme combinations. This 
model acts as the intermediary between the API response and the UI.

## Database Structure

The app utilizes a local database to store user information and session states. The database is 
managed through a DAO (Data Access Object) pattern.

- **LocalUser.kt**: Represents a user entity in the database.
- **UserDAO**: Provides functions for inserting, updating, and retrieving user records.

## ColorSchemeRepository & HTTP Client

The `ColorSchemeRepository` class is responsible for making network requests to fetch color schemes 
from the API. It utilizes `MyHttpClient` to send and receive HTTP requests.

- **MyHttpClient** handles API calls asynchronously and returns parsed JSON responses to 
- `ColorSchemeRepository`.
- The repository processes the data and converts it into `ColorDataModel` instances, which are then 
- used in the UI.

## Navigation Components & Routes

The app includes the following navigation elements:

- **BottomNav.kt**: Implements the bottom navigation bar, allowing users to switch between major screens.
- **TopBar.kt**: Provides a top navigation bar with actions such as search and settings.
- **DrawerContent.kt**: Implements a navigation drawer for accessing additional features and settings.

### Defined Routes:

- **HomeScreen.kt**: The main screen where users can explore color schemes.
- **ColorGuideScreen.kt**: A guide explaining color theory and best practices.
- **ColorSchemeGeneratorScreen.kt**: Allows users to generate and customize color palettes.
- **SignupLoginScreen.kt**: Handles user authentication and registration.

## User Authentication & Session Management

### UserSessionManager

The `UserSessionManager` handles user authentication and session persistence. It maintains session 
details in a state variable and provides authentication methods such as login, logout, and user 
retrieval. This allows the app to track logged-in users across different screens.

### LocalUser & UserDAO

- `LocalUser.kt` defines the structure of a user entity, including user ID, email, and saved color schemes.
- `UserDAO` defines CRUD operations for managing user data in the database.

### UserRepository & UserState

- `UserRepository` acts as an interface for interacting with user-related data. It communicates with
    `UserDAO` to fetch and update user details.
- `UserState` is a state holder that tracks the current user’s session and preferences. It interacts
with `UserRepository` to update and provide real-time user information.

## Conclusion

MyMiniApp integrates color scheme generation with a user authentication system. The architecture 
separates the business and data logic from the UI logic, making it scalable and maintainable. 
Future improvements may include additional authentication methods and expanded color scheme functionalities.
