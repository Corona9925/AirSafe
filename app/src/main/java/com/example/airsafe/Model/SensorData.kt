package com.example.airsafe.Model

data class SensorData(
    val lectura: Int,
    val base: Int,
    val diferencia: Int,
    val alarma: Boolean
)