package com.example.skynet.services

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.content.Context
import androidx.core.app.NotificationCompat
import com.example.skynet.R
import android.util.Log
import java.util.*

class ListeningService : Service() {
    private lateinit var speechRecognizer: SpeechRecognizer
    private val CHANNEL_ID = "skynet_listen_channel"
    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
        val notification: Notification = NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Skynet — Listening")
            .setContentText("Listening for wake word")
            .setSmallIcon(R.drawable.placeholder_logo)
            .build()
        startForeground(1, notification)

        if (SpeechRecognizer.isRecognitionAvailable(this)) {
            speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this)
            speechRecognizer.setRecognitionListener(object: RecognitionListener {
                override fun onReadyForSpeech(params: Bundle?) {}
                override fun onBeginningOfSpeech() {}
                override fun onRmsChanged(rmsdB: Float) {}
                override fun onBufferReceived(buffer: ByteArray?) {}
                override fun onEndOfSpeech() {}
                override fun onError(error: Int) {
                    Log.d("ListeningService", "Recognizer error: $error")
                    restartListening()
                }
                override fun onResults(results: Bundle?) {
                    val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    matches?.let {
                        for (m in it) {
                            if (m.contains("هی اسکای نت") || m.contains("hey skynet", true)) {
                                // TODO: launch assistant UI / notify
                                Log.d("ListeningService", "Wake word detected: $m")
                            } else {
                                // process other commands - send to command processor
                                Log.d("ListeningService", "Recognized: $m")
                            }
                        }
                    }
                    restartListening()
                }
                override fun onPartialResults(partialResults: Bundle?) {}
                override fun onEvent(eventType: Int, params: Bundle?) {}
            })
            startRecognition()\n                // also continue listening for Porcupine WAKE_DETECTED via broadcast receiver
        }
    }

    private fun startRecognition()\n                // also continue listening for Porcupine WAKE_DETECTED via broadcast receiver {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
        speechRecognizer.startListening(intent)
    }

    private fun restartListening() {
        // slight delay to avoid loop tightness
        android.os.Handler(mainLooper).postDelayed({ startRecognition()\n                // also continue listening for Porcupine WAKE_DETECTED via broadcast receiver }, 300)
    }

    override fun onDestroy() {
        super.onDestroy()
        speechRecognizer.destroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun createNotificationChannel() {
        val nm = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val channel = NotificationChannel(CHANNEL_ID, "Skynet Listening", NotificationManager.IMPORTANCE_LOW)
        nm.createNotificationChannel(channel)
    }
}
