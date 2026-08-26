package com.world.basic_weather_app

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    val weatherAPI:WeatherService by lazy{
        Retrofit.Builder()
            .baseUrl("https://dataservice.accuweather.com")
            .addConverterFactory(GsonConverterFactory.create()).build()
            .create(WeatherService::class.java)
    }

}