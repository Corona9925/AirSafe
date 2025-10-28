package com.example.airsafe.Vistas

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun HomeScreen(viewModel: SensorViewModel = viewModel()) {
    val data by viewModel.sensorData.collectAsState()
    val error by viewModel.error.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        if (error != null) {
            Text(error!!, color = MaterialTheme.colorScheme.error)
        }else if (data != null) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Lectura actual del sensor", style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(16.dp))
                Text("Lectura: ${data!!.lectura}")
                Text("Lectura Base: ${data!!.base}")
                Text("Diferencia: ${data!!.diferencia}")
                Text("Alerta: ${data!!.alarma}")
            }
        } else {
            CircularProgressIndicator()
        }
    }
}
