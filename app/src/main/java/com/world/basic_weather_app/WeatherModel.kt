package com.world.basic_weather_app

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class WeatherModel : ViewModel() {
    private val apiKey = BuildConfig.ACCUWEATHER_API_KEY
    private val weatherOutcome = MutableLiveData<NetworkResponse<WeatherState>>()

    val weatherResult:LiveData<NetworkResponse<WeatherState>> = weatherOutcome
    data class WeatherState (
        val city: String,
        val currentTemp: Double,
        val minTemp : Double,
        val maxTemp: Double,
        val relativeHumidity : Double,
        val weatherIcon : Int,
        val weatherPhrase: String
    )

    fun getWeather(city:String){
        if (apiKey.isBlank()) {
            weatherOutcome.value = NetworkResponse.Error(
                "Set ACCUWEATHER_API_KEY before requesting weather data."
            )
            return
        }

        weatherOutcome.value = NetworkResponse.Loading
        Thread {
            try {
                val locations = RetrofitInstance.weatherAPI.getLocationKey(city, apiKey)
                val location = locations.firstOrNull()
                    ?: throw IllegalArgumentException("No matching city was found.")
                val forecast = RetrofitInstance.weatherAPI
                    .getDailyForecast(location.Key, apiKey)
                    .DailyForecasts
                    .first()
                val current = RetrofitInstance.weatherAPI
                    .getCurrentConditions(location.Key, apiKey)
                    .first()

                weatherOutcome.postValue(
                    NetworkResponse.Success(
                        WeatherState(
                            city = location.LocalizedName,
                            currentTemp = current.Temperature.Metric.Value,
                            minTemp = forecast.Temperature.Minimum.Metric.Value,
                            maxTemp = forecast.Temperature.Maximum.Metric.Value,
                            relativeHumidity = current.RelativeHumidity.toDouble(),
                            weatherIcon = current.WeatherIcon,
                            weatherPhrase = current.WeatherText
                        )
                    )
                )
            } catch (error: Exception) {
                weatherOutcome.postValue(
                    NetworkResponse.Error(error.message ?: "Unable to load weather data.")
                )
            }
        }.start()
    }
}

sealed class NetworkResponse<out T> {
    data object Loading : NetworkResponse<Nothing>()
    data class Success<T>(val data: T) : NetworkResponse<T>()
    data class Error(val message: String) : NetworkResponse<Nothing>()
}

