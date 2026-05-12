package com.example.sentryapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.sentryapp.BluetoothManager

@Composable
fun SentryScreen(bluetoothManager: BluetoothManager) {
    var isConnected by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(200.dp)
                .background(if (isConnected) Color.Green else Color.Gray, CircleShape)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            isConnected = bluetoothManager.connectToDevice("VERDOSO")
        }) {
            Text(if (isConnected) "Conectado" else "Conectar a VERDOSO")
        }
    }
}


