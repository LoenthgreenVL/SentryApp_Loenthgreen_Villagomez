package com.example.sentryapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.sentryapp.screens.SentryScreen
import com.example.sentryapp.ui.theme.ClimaSyncAppTheme

class SentryActivity : ComponentActivity() {
    private lateinit var bluetoothManager: BluetoothManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bluetoothManager = BluetoothManager(this)

        setContent {
            ClimaSyncAppTheme {
                SentryScreen(bluetoothManager)
            }
        }
    }
}