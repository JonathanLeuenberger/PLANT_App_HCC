# PLANT_App_HCC

An Android application designed to help users track plant care schedules, manage custom virtual gardens, unlock achievements, and explore plant species data.

---

## Key Features

- **My Garden**: Add and organize your plants in a 3-column grid layout with drag-and-drop reordering, custom pot styles, pixel flower colors, and background theme customization.
- **Auto-Complete Plant Lookup**: Type a plant name when adding a new plant to get real-time species suggestions with thumbnails, scientific names, and care guide details.
- **Care Task Manager & To-Do List**: Schedule one-time or recurring (weekly, bi-weekly, monthly) care tasks like watering and light checks. Track overdue and upcoming tasks in real time.
- **Interactive Calendar**: View a monthly grid highlighting days with pending care events, and inspect daily tasks by selecting any day on the calendar.
- **Challenges & Plant Shop**: Earn achievement points by caring for your garden and completing tasks. Spend points in the shop to unlock new pots and background artwork (spent points are automatically deducted from your balance).
- **Plant Search & Library**: Explore 16 offline bundled starter plant guides or search thousands of plant species online via the Trefle API integration with photo copyright credits and NC State Extension care notes.

---

## Prerequisites

Before setting up the project, ensure you have the following installed:

1. **Git**: [Download Git](https://git-scm.com/downloads)
2. **Android Studio**: Android Studio (Ladybug, Jellyfish, or newer recommended). [Download Android Studio](https://developer.android.com/studio)
3. **JDK**: JDK 17 or higher (managed automatically by Android Studio).
4. **Android SDK**:
   - Minimum SDK: API 24 (Android 7.0 Nougat)
   - Target SDK: API 34 / 35 (Android 14 / 15)
5. **Device / Emulator**: An active Android Emulator configured via Android Studio, or a physical device running Android 7.0+ with USB Debugging enabled.

---

## Step-by-Step Setup Guide

Follow these steps to clone, build, and run the application on your machine:

### 1. Clone the Repository

Open a terminal or command prompt and run:

```bash
git clone https://github.com/JonathanLeuenberger/PLANT_App_HCC.git
cd PLANT_App_HCC
```

### 2. Open the Project in Android Studio

1. Launch **Android Studio**.
2. Select **Open** (or **File > Open**).
3. Navigate to and select the root directory of the cloned repository (`PLANT_App_HCC`).
4. Click **OK** / **Open**.
5. Wait for Android Studio to import the project and finish the initial Gradle Sync.
   > **Note**: Online plant search connects to a shared HTTPS proxy server hosted on Render (`https://plant-app-hcc.onrender.com`). No private API keys or local backend setups are required to build and run the app.

### 3. Set Up an Android Emulator or Physical Device

#### Option A: Using an Android Emulator
1. In Android Studio, open **Tools > Device Manager**.
2. Click **Create Device**.
3. Select a phone hardware profile (e.g., **Pixel 6** or **Pixel 7**).
4. Select a system image (e.g., **API 34** or **API 35** with Google Play services) and click **Next**.
5. Click **Finish**, then press the **Play** button next to your new virtual device to launch the emulator.

#### Option B: Using a Physical Device
1. On your Android phone, enable **Developer Options** (go to **Settings > About Phone** and tap **Build Number** 7 times).
2. Go to **Settings > System > Developer Options** and enable **USB Debugging**.
3. Connect your device to your computer via USB cable and authorize USB debugging when prompted.

### 4. Build and Run the App

1. In the top toolbar of Android Studio, ensure the target configuration is set to **`app`**.
2. Select your running emulator or physical device from the device dropdown list.
3. Click the green **Run** button (or press `Shift + F10` on Windows/Linux or `Control + R` on macOS).
4. Gradle will compile the project and automatically install and open the app on your device.

---

## Project Structure

```
PLANT_App_HCC/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/plant_app_hcc/
│   │   │   │   ├── AddPlantFragment.kt       # Add plant UI with real-time auto-complete
│   │   │   │   ├── CalendarFragment.kt       # Monthly calendar grid & daily care event view
│   │   │   │   ├── CareTaskManager.kt        # Persistence & schedule logic for care tasks
│   │   │   │   ├── ChallengeStore.kt         # Achievement tracker & shop points manager
│   │   │   │   ├── ChallengesFragment.kt     # Challenge list, badge rewards & shop entry
│   │   │   │   ├── FirstFragment.kt          # "My Garden" main screen & grid reordering
│   │   │   │   ├── MainActivity.kt           # Navigation hub bar & global activity
│   │   │   │   ├── PlantShopFragment.kt      # Shop screen for unlocking pots & scenes
│   │   │   │   ├── TaskDialog.kt             # Dialog for scheduling single/recurring tasks
│   │   │   │   ├── ToDoFragment.kt           # Overdue & upcoming task lists
│   │   │   │   ├── UserGarden.kt             # Garden plant storage & customization model
│   │   │   │   └── search/                   # Java package for online/offline plant search
│   │   │   ├── res/                          # XML layouts, graphics, navigation graph
│   │   │   └── assets/                       # Bundled offline plant catalog & thumbnails
│   └── build.gradle.kts                      # App module build configuration
├── server/                                    # Lightweight Node.js proxy server for Trefle API
└── docs/                                      # Additional documentation and third-party credits
```

---

## Running Tests

### Automated Unit Tests
To run unit tests via command line:

```bash
./gradlew :app:testDebugUnitTest
```

In Android Studio: Right-click `app/src/test` in the Project panel and select **Run 'Tests in 'test''**.

### Build Verification
To verify debug compilation:

```bash
./gradlew :app:assembleDebug
```

---

## License & Credits

- **Care Guides & Summaries**: Plant care notes are informed by NC State Extension Gardener resources.
- **Plant Data API**: Powered by [Trefle.io](https://trefle.io/).
- **Photos**: Sourced under Creative Commons licenses from Wikimedia Commons with full attribution retained in plant profile screens.
