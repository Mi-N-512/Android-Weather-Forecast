package com.world.basic_weather_app

data class WeatherConditions(
    val Temperature: Temperature,
    val RelativeHumidity:Int,
    val WeatherIcon:Int,
    val WeatherText:String
)

data class Temperature(
    val Metric: Value,
    val Imperial: Value
)

data class  Value(
    val Value:Double,
    val Unit:String,
    val UnitType:Int
)

data class DailyForeCastResponse(
    val DailyForecasts:List<DailyForecast>
)

data class DailyForecast (
    val Temperature: TemperatureRange,
    val Day: WeatherInfo,
    val Night: WeatherInfo,
)

data class TemperatureRange(
    val Minimum: Temperature,
    val Maximum: Temperature
)

data class WeatherInfo(
    val Icon:Int,
    val IconPhrase:String
)

data class LocationResponse(
    val Key:String,
    val LocalizedName:String
)

