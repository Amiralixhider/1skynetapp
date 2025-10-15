package com.example.skynet.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SpeakerAuthScreen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("احراز هویت صوتی", style = MaterialTheme.typography.h6)
        Spacer(modifier = Modifier.height(8.dp))
        Text("برای ثبت صدا لطفا دکمه ثبت را فشار دهید و متن نمایش داده‌شده را بلند بخوانید.")
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { /* enroll -> call SpeakerAuth.enroll */ }) { Text("ثبت صدا") }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { /* verify -> call SpeakerAuth.verify */ }) { Text("تایید صدا") }
    }
}
