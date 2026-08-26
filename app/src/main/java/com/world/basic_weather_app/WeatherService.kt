package com.world.basic_weather_app

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface WeatherService {
    @GET("Locations/v1/cities/search")
    fun getLocationKey(
        @Query("q")city:String,
        @Query("apikey")apiKey:String

    ):List<LocationResponse>
    @GET("forecasts/v1/daily/1day/{locationkey}")
    fun getDailyForecast(
        @Path("locationKey")locationKey:String,
        @Query("apikey")apiKey: String,
        @Query("details")details: Boolean = true
    ): DailyForeCastResponse
    @GET("currentconditions/v1/{locationkey}")
    fun getCurrentConditions(
        @Path("locationKey")locationKey:String,
        @Query("apikey")apiKey: String,
        @Query("details")details: Boolean = true
    ):List<WeatherConditions>
}