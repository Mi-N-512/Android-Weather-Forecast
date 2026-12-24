<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/images/banner-dark.png">
    <img src="docs/images/banner-light.png" width="820" alt="Weather Forecast: An Android/Kotlin weather-app prototype using AccuWeather endpoints through Retrofit.">
  </picture>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-3ddc84?logo=android&logoColor=white" alt="Android">
  <img src="https://img.shields.io/badge/Kotlin-7f52ff?logo=kotlin&logoColor=white" alt="Kotlin">
</p>

<p align="center">
  <a href="#see-it-in-action">See it in action</a> ·
  <a href="#main-features">Features</a> ·
  <a href="#build-and-run">Build and run</a>
</p>

An Android/Kotlin weather-app prototype using AccuWeather endpoints through Retrofit.

## See it in action

<table>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/home.png" width="240" alt="Home: Placeholders for the city, temperatures and humidity."></td>
    <td align="center" width="50%"><img src="docs/screenshots/search.png" width="240" alt="Search: Type a city and tap Search."></td>
  </tr>
  <tr>
    <td align="center"><b>Home.</b> Placeholders for the city, temperatures and humidity.</td>
    <td align="center"><b>Search.</b> Type a city and tap Search.</td>
  </tr>
</table>

<details>
<summary><b>About these pictures</b></summary>

- The pictures come from the real app, running on an Android emulator.
- Live weather needs your own AccuWeather key. None was used here, so the placeholders stay in place.

</details>

## Main features

- Provides a city-search interface with fields for conditions, temperature range, humidity, and an icon.
- Resolves a city to an AccuWeather location key.
- Retrieves the one-day forecast and current conditions on a background thread.
- Exposes loading, success, and error states from a `WeatherModel` ViewModel.

The current `MainActivity` displays the interface but does not yet connect the Search button and views to `WeatherModel`, so the API layer is implemented while the end-to-end screen interaction remains unfinished.

## Build and run

### AccuWeather setup

The hard-coded API key in the original project was removed. Supply your own key as either a Gradle project property or environment variable:

```bash
./gradlew test -PACCUWEATHER_API_KEY=your_key
```

The generated `BuildConfig` field is empty when no key is supplied, which keeps builds and tests secret-free. Do not commit real keys.

### Run and test

Open the project in Android Studio and run the `app` configuration, or run:

```bash
./gradlew test
```

On Windows, use `gradlew.bat test`. The sanitized project was verified with this task successfully.

<details>
<summary><b>Technical notes</b></summary>

### Technology

- Kotlin and Android Views
- Retrofit, OkHttp, and Gson
- LiveData/ViewModel and coroutines dependencies
- Glide image loading dependency
- Minimum Android SDK 28; compile/target SDK 35

</details>
