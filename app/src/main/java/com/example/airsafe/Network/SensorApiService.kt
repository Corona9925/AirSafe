package com.example.airsafe.Network

import com.example.airsafe.Model.SensorData
import retrofit2.http.GET

interface SensorApiService {

    @GET("data")
    suspend fun getSensorData(): SensorData
}