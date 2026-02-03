# JavaFX Tutorial (Gradle + Java 21)

This project is a small JavaFX app with unit tests and an optional UI test using TestFX.

## Requirements
- Java 21 (you already have `openjdk-21`)

## Run the app
```bash
./gradlew run
```

## Run unit tests
```bash
./gradlew test
```

## Run UI tests (opens a window)
```bash
./gradlew uiTest --rerun-tasks
```

### If you don't see a window
By default, TestFX may run headless, and Gradle can skip the test if it's already up-to-date.

Force it to run and show the window:
```bash
./gradlew uiTest --rerun-tasks -Dtestfx.headless=false -Dprism.order=sw
```

macOS note: you may need to grant Accessibility permissions to Terminal/IDE so TestFX can control the UI.

## What to explore next
- Add validation rules in `GreetingService`
- Add a max cap to `CounterModel`
- Convert the UI to FXML and add a controller
