# BMI Calculator – Android App

<p align="center">
  <strong>A simple, modern, and user-friendly BMI Calculator built with Kotlin and Jetpack Compose.</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-Programming%20Language-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin">
  <img src="https://img.shields.io/badge/Jetpack%20Compose-UI-4285F4?logo=jetpackcompose&logoColor=white" alt="Jetpack Compose">
  <img src="https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white" alt="Android">
</p>

---

## Overview

The **BMI Calculator** is an Android application developed using Kotlin and Jetpack Compose. It allows users to calculate their Body Mass Index (BMI) using their weight and height.

The application provides a BMI value and a corresponding health category, helping users understand their BMI result through a simple interface.

## Features

- Enter weight in kilograms (kg).
- Enter height in meters (m).
- Calculate BMI instantly.
- Display the calculated BMI value.
- Identify the BMI category.
- Modern dark-themed user interface.
- Simple and easy-to-use design.

## BMI Calculation

The application uses the standard BMI formula:

\[
BMI = \frac{Weight\ (kg)}{Height\ (m)^2}
\]

### BMI Categories

| BMI Range | Category |
|---|---|
| Below 18.5 | Underweight |
| 18.5 – 24.9 | Normal |
| 25 or above | Overweight |

## Technologies Used

| Technology | Purpose |
|---|---|
| Kotlin | Main programming language |
| Jetpack Compose | Building the user interface |
| Android SDK | Android application development |
| Gradle | Project build system |

## Project Structure

```text
BMICalculator/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/example/bmicalculator/
│           │       └── BMIApp.kt
│           │
│           └── AndroidManifest.xml
│
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── .gitignore
└── README.md
```

## Getting Started

### Prerequisites

- Android SDK
- JDK
- Gradle
- Kotlin-compatible development environment

### Build the Project

1. Clone the repository:

```bash
git clone https://github.com/aklilut40-code/bmi-calculator-android.git
```

2. Navigate into the project directory:

```bash
cd bmi-calculator-android
```

3. Build the application:

```bash
gradle assembleDebug
```

The generated APK will be located at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Example

Suppose a user enters:

- Weight: 60 kg
- Height: 1.70 m

The calculation is:

\[
BMI = \frac{60}{1.70 \times 1.70}
\]

Result: **20.76 – Normal**

## Developer

**Aklilu Tesfay Gebremedhn**

Software Engineering Student  
Mekelle University

## Academic Purpose

This application was developed as part of the **Mobile Application Development (MAD)** course assignment. It demonstrates basic Android application development using Kotlin and Jetpack Compose.

---

<p align="center">
  <strong>Built with Kotlin and Jetpack Compose ❤️</strong>
</p>
