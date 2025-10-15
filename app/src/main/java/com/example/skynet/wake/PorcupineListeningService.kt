package com.example.skynet.wake

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log
import ai.picovoice.porcupine.PorcupineManager
import ai.picovoice.porcupine.PorcupineManagerCallback
import java.io.IOException

/**
 * PorcupineListeningService: a service that uses PorcupineManager for wake-word detection.
 * NOTE: You must add Porcupine AAR/dependency and keyword files (.ppn) in assets for this to work.
 */
class PorcupineListeningService : Service() {
    private var porcupineManager: PorcupineManager? = null

    override fun onCreate() {
        super.onCreate()
        try {
            porcupineManager = PorcupineManager.Builder()
                .setKeywordPaths(arrayOf("hey_skynet.ppn")) // replace with your keyword file name
                .build(this, object: PorcupineManagerCallback {
                    override fun invoke(keywordIndex: Int) {
                        Log.d("PorcupineSvc", "wake word detected index=$keywordIndex")
                        // Broadcast or notify main app
                        val i = Intent("com.example.skynet.WAKE_DETECTED")
                        sendBroadcast(i)
                    }
                })
            porcupineManager?.start()
        } catch (e: IOException) {
            Log.e("PorcupineSvc", "Porcupine init failed: ${e.message}")
        }
    }

    override fun onDestroy() {
        porcupineManager?.stop()
        porcupineManager?.delete()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
