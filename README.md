# Android Weather Forecast

An Android/Kotlin weather-app prototype using AccuWeather endpoints through Retrofit.

## What it does

- Provides a city-search interface with fields for conditions, temperature range, humidity, and an icon.
- Resolves a city to an AccuWeather location key.
- Retrieves the one-day forecast and current conditions on a background thread.
- Exposes loading, success, and error states from a `WeatherModel` ViewModel.

The current `MainActivity` displays the interface but does not yet connect the Search button and views to `WeatherModel`, so the API layer is implemented while the end-to-end screen interaction remains unfinished.

## Technology

- Kotlin and Android Views
- Retrofit, OkHttp, and Gson
- LiveData/ViewModel and coroutines dependencies
- Glide image loading dependency
- Minimum Android SDK 28; compile/target SDK 35

## AccuWeather setup

The hard-coded API key in the original project was removed. Supply your own key as either a Gradle project property or environment variable:

```bash
./gradlew test -PACCUWEATHER_API_KEY=your_key
```

The generated `BuildConfig` field is empty when no key is supplied, which keeps builds and tests secret-free. Do not commit real keys.

## Run and test

Open the project in Android Studio and run the `app` configuration, or run:

```bash
./gradlew test
```

On Windows, use `gradlew.bat test`. The sanitized project was verified with this task successfully.
