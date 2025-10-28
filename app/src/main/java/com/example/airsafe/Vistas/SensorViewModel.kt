package com.example.airsafe.Vistas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.airsafe.Model.SensorData
import com.example.airsafe.Network.RetrofitClient
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SensorViewModel : ViewModel() {
    private val _sensorData = MutableStateFlow<SensorData?>(null)
    val sensorData: StateFlow<SensorData?> = _sensorData

    init {
        // Se lanza automáticamente al crear el ViewModel
        startAutoRefresh()
    }

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private fun startAutoRefresh() {
        viewModelScope.launch {
            while (true) {
                try {
                    val data = RetrofitClient.api.getSensorData()
                    _sensorData.value = data
                    _error.value = null
                } catch (e: Exception) {
                    _error.value = "Error de conexión con el sensor"
                }
                delay(1000L)
            }
        }
    }


}