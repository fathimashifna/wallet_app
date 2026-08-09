# WALLET APP

## Overview
The Wallet App is a simple and secure application that allows users to manage their digital wallets. 
It provides features such as adding, removing, and viewing wallet balances, as well as transaction history. 
The app is designed to be user-friendly and accessible, making it easy for users to keep track of their finances.

## Requirements

- Android SDK 29 or higher
- Kotlin 1.4 or higher
- Android Device or Emulator running Android 10 (API level 29) or higher
- Supports Android 10 (API level 29) and above
- Development environment: Android Studio with Kotlin support

## Features
- User login
- Wallet dashboard
- View wallet balances
- View transaction history
- Logout

## Technologies Used
- Kotlin
- Android
- Jetpack Compose
- State management with ViewModel
- Repository pattern for data handling

## Architecture
The Wallet App follows the MVVM (Model-View-ViewModel) architecture pattern.
- **Model**: Represents the data layer, including wallet balances and transaction history.
- **View**: The UI layer, built using Jetpack Compose, which displays wallet information and allows user interaction.
- **ViewModel**: Acts as a bridge between the Model and View, handling business logic and state management.
- **Repository**: Manages data operations and provides a clean API for data access to the rest of the app.
- **State Management**: The app uses ViewModel to manage UI-related data in a lifecycle-conscious way, ensuring that data survives configuration changes.
- **Navigation**: The app uses Jetpack Navigation to handle navigation between different screens, providing a seamless user experience.
- **Testing**: The app includes unit tests for ViewModel and Repository classes, as well as UI tests for the main user flows, ensuring the app functions correctly and reliably.
- **Error Handling**: The app implements error handling mechanisms to gracefully handle network errors, data inconsistencies, and other potential issues, providing feedback to the user when necessary.
- **Security**: The app implements security best practices, including secure storage of sensitive data, user authentication, and protection against common vulnerabilities.
- **Performance Optimization**: The app is optimized for performance, with efficient data loading and smooth UI transitions to provide a responsive user experience.

UI → ViewModel → Repository → Data Source ( Local JSON file)

## Testing

Unit tests are written for the ViewModel and Repository classes to ensure that the business logic and data handling are functioning correctly.
UI tests are also included to verify that the user interface behaves as expected during various user interactions.
Unit Tests are written using :
- JUnit
- Mockito-Kotlin
- Kotlinx Coroutines Test

## How to Run the App
1. Clone the repository to your local machine.
    - Check whether the git installed - git --version
    - copy the repository link
    - open terminal and navigate to the project directory. - cd <project_directory>
    - clone the repository using the command - git clone <repository_link>
   
2. Open the project in Android Studio.
    - Make sure you have the required SDK and Kotlin version installed.
    - Go to the "File" menu, select "Open", and navigate to the cloned project directory to open it.
    
3. Sync gradle and build the project.
4. Run the app on an Android device or emulator running Android 10 (API level 29) or higher.
