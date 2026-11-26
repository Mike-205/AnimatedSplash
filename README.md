# Animated Splash Screen in Jetpack Compose

An Android application built with **Jetpack Compose** showcasing a modern, smooth, and customized animated splash screen sequence.

## 🚀 Features

- **Custom Canvas Logo Mark**: Renders a geometric vector mark dynamically using Compose `Canvas`.
- **Choreographed Keyframe Animations**: Uses `Animatable` and Kotlin `coroutineScope` to sequence rotation (45°) and scale (2x) animations smoothly with `FastOutSlowInEasing`.
- **Animated Background Gradient**: Uses `drawBehind` with `Brush.linearGradient` driven by `animateFloatAsState` to reveal a branded background gradient.
- **Text Reveal Animation**: Leverages `AnimatedVisibility` with `expandHorizontally` and `fadeIn` transitions.
- **Color State Animations**: Seamlessly transitions logo colors between brand primary and white using `animateColorAsState`.
- **Material 3 Design System**:
  - Customized theme color palette (`BrandColorA` & `BrandColorB`).
  - `PlusJakartaSans` variable font integration across all typography levels.

## 📱 Tech Stack

- **Language**: [Kotlin](https://kotlinlang.org/)
- **UI Toolkit**: [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material 3)
- **Animation Framework**: Compose Animation (`Animatable`, `animateFloatAsState`, `animateColorAsState`, `AnimatedVisibility`)
- **Build System**: Gradle Version Catalogs (`libs.versions.toml`) with Kotlin DSL
- **Minimum SDK**: 26 (Android 8.0)
- **Target SDK**: 37

## 🛠️ Getting Started

### Prerequisites

- [Android Studio](https://developer.android.com/studio) (Ladybug / 2024.2+ recommended)
- JDK 17+

### Running the App

1. Clone the repository:
   ```bash
   git clone https://github.com/Mike-205/AnimatedSplash.git
   cd AnimatedSplash
   ```

2. Open the project in Android Studio or build via command line:
   ```bash
   ./gradlew assembleDebug
   ```

3. Deploy to a connected device or emulator:
   ```bash
   ./gradlew installDebug
   ```

## 📄 License

This project is open source under the MIT License.
