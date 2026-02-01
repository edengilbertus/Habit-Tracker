# Habit Tracker App

A pixel-perfect Android habit tracking application built with Kotlin and Jetpack Compose, matching the provided design.

## Features

### Onboarding Screen
- Dark theme with animated curved path
- Animated dots moving along the path
- "track your habit." typography with subtle animations
- Auto-navigation to main screen after 4.5 seconds

### Main Screen
- Clean white interface
- Habit cards with:
  - Habit name (sleep 8hrs, meditate, exercise)
  - Month label
  - Weekly progress indicators
- Day indicators showing:
  - Day numbers in circular badges
  - Day labels (M, T, W, T, F, S, S)
  - Completed vs incomplete states
- Bottom navigation bar with Home, Stats, and Profile icons
- Add button for creating new habits
- Smooth entrance animations

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM with Hilt for dependency injection
- **Navigation**: Jetpack Navigation Compose
- **Animations**: Jetpack Compose Animation APIs

## Project Structure

```
app/src/main/java/com/habittracker/
├── MainActivity.kt
├── HabitTrackerApp.kt
├── data/
│   └── Habit.kt              # Data models
├── di/
│   └── AppModule.kt          # Dependency injection
├── navigation/
│   └── NavGraph.kt           # Navigation setup
└── ui/
    ├── components/
    │   ├── BottomNavBar.kt   # Bottom navigation
    │   ├── DayIndicator.kt   # Day circle indicators
    │   └── HabitCard.kt      # Habit card component
    ├── screens/
    │   ├── MainScreen.kt     # Main habit tracker screen
    │   └── OnboardingScreen.kt # Animated onboarding
    └── theme/
        ├── Color.kt          # Color definitions
        ├── Theme.kt          # Theme configuration
        └── Type.kt           # Typography
```

## Getting Started

1. Open the project in Android Studio
2. Sync Gradle files
3. Run on an emulator or device

## Design Details

### Colors
- **Dark Theme (Onboarding)**: #1C1C1E background
- **Light Theme (Main)**: White background
- **Active Day**: Black circle with white text
- **Inactive Day**: Light gray (#F2F2F7) circle with black text
- **Gray Text**: #8E8E93 for labels

### Typography
- Habit names: 32sp, SemiBold
- "track" text: 52sp, SemiBold, gray
- "your habit.": 52sp, Bold, white
- Day numbers: 16sp, SemiBold
- Day labels: 12sp, Regular
- Month labels: 14sp, Regular

### Animations
- Path drawing animation with 3.5s duration
- Multiple animated dots with staggered delays
- Card entrance animations with stagger
- Day indicator spring animations
- Bottom navigation slide-in