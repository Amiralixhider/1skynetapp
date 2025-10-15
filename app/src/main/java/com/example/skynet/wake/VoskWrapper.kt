package com.example.skynet.wake

import android.content.Context
import android.util.Log

/**
 * VoskWrapper: placeholder for Vosk offline speech recognition.
 * Steps to enable:
 *  - Add vosk-android dependency or AAR.
 *  - Place Vosk model files in app/src/main/assets/vosk-model-xxx
 *  - Use VoskSpeechRecognizer to perform continuous recognition and apply wake-word detection.
 */
class VoskWrapper(private val ctx: Context) {
    fun start(onText: (String) -> Unit) {
        Log.d("VoskWrapper", "start() called — placeholder. Add real Vosk SDK and models.")
    }
    fun stop() { Log.d("VoskWrapper", "stop() called") }
}
