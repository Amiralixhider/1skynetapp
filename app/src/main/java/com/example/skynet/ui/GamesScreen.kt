package com.example.skynet.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.skynet.audio.TTSManager
import com.example.skynet.games.WordGuess
import com.example.skynet.games.TwentyQuestions

@Composable
fun GamesScreen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("بخش بازی‌ها", style = MaterialTheme.typography.h6)
        Spacer(modifier = Modifier.height(8.dp))
        Text("1) حدس کلمه") 
        Button(onClick = { /* start via service */ }) { Text("شروع حدس کلمه") }
        Spacer(modifier = Modifier.height(12.dp))
        Text("2) بیست سوالی") 
        Button(onClick = { /* start via service */ }) { Text("شروع بیست سوالی") }
    }
}
