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
./gradlew uiTest
```

## What to explore next
- Add validation rules in `GreetingService`
- Add a max cap to `CounterModel`
- Convert the UI to FXML and add a controller
