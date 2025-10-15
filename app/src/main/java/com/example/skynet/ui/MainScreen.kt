package com.example.skynet.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import android.content.Context
import android.content.Intent
import com.example.skynet.settings.SettingsActivity
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import com.example.skynet.R

@Composable
fun MainScreen(onStartListening: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Skynet") }, actions = {
                IconButton(onClick = { /* open settings */ }) {
                    Icon(Icons.Default.Settings, contentDescription = "Settings")
                }
            })
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(modifier = Modifier.height(24.dp))
            // Placeholder logo (replace drawable)
            Image(painter = painterResource(id = R.drawable.placeholder_logo), contentDescription = "logo")
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { onStartListening() }) {
                Text("Start Listening (Foreground Service)")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("ویژگی‌ها: آفلاین، کنترل تلفن، رادیو، جوک‌ها، بازی‌ها، تشخیص‌صدا و ...")
        }
    }
}
