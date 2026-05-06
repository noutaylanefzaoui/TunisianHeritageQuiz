# 🏛️ Tunisian Heritage Quiz

A modern, interactive Android application designed to test and expand your knowledge of Tunisia's rich cultural and historical heritage. Built with **Jetpack Compose** and following modern Android development best practices.

---

## 🌟 Project Overview

The Tunisian Heritage Quiz offers a premium user experience with several key features:
- **6 Diverse Categories**: Explore Roman Heritage, Punic & Pre-Roman history, Islamic Architecture, and more.
- **Multiple Difficulty Levels**: Choose between Easy, Medium, and Hard modes.
- **Dynamic Quiz Engine**: Features a manual answer submission flow, timer mode, and detailed explanations for every answer.
- **Personalized Settings**: Customize your experience with:
  - **Light/Dark Theme** toggle (Mediterranean-inspired palette).
  - **Sound Effects** for interactive feedback.
  - **Haptic Feedback** (Vibration) for a tactile experience.
  - **Global Timer** toggle.
- **Responsive Design**: Fully adaptive layout for phones and tablets.

---

## 🏗️ Architecture

The project follows the **MVVM (Model-View-ViewModel)** architectural pattern to ensure a clean separation of concerns and maintainability.

### 1. Model (Data Layer)
- **`QuestionDataSource`**: Manages the local repository of Tunisian heritage questions.
- **`Question` / `QuestionCategory`**: Core data models defining the quiz structure.

### 2. ViewModel (Logic Layer)
- **`QuizViewModel`**: The heart of the app. It manages:
  - **UI State**: Uses `StateFlow` to expose a single `QuizUiState` to the views.
  - **Logic**: Handles quiz progression, score calculation, timer management, and user preferences (Theme, Sound, Haptics).

### 3. View (UI Layer)
- **Jetpack Compose**: 100% declarative UI.
- **Navigation**: Managed via a centralized `QuizNavigation` system using `NavHost`.
- **Adaptive Components**: Custom utilities (`WindowSizeClass`) ensure the UI scales beautifully across all device sizes.

---

## 🚀 Setup Instructions

### Prerequisites
- **Android Studio** (Hedgehog 2023.1.1 or newer recommended)
- **Android SDK 34** (Compile SDK)
- **JDK 17**

### Steps to Run
1. **Clone the Repository**:
   ```bash
   git clone <repository-url>
   ```
2. **Open in Android Studio**:
   - Select `File > Open` and navigate to the project folder.
3. **Sync Gradle**:
   - Wait for the Gradle sync to complete. If you see a "Build Tools" error, ensure you have **Build Tools 34.0.0** installed via the SDK Manager.
4. **Run the App**:
   - Select a physical device or an emulator (API 24+) and click the **Run** (green triangle) button.

---

## 🧪 Testing
The project includes a comprehensive test suite:
- **Unit Tests**: Found in `app/src/test`. Covers data logic and ViewModel state.
- **Instrumented Tests**: Found in `app/src/androidTest`. Covers UI navigation and user interactions.

To run tests:
- Right-click the `test` or `androidTest` folder and select **"Run Tests"**.

---

## ⚠️ Known Issues & Limitations
- **Locked Categories**: Only the "Punic & Pre-Roman" category is fully populated. Other categories currently show a "Coming Soon" dialog.
- **Image Assets**: Some questions use placeholder icons if specific drawable assets are missing.
- **Haptics**: Haptic feedback intensity may vary depending on the physical device hardware.

---

