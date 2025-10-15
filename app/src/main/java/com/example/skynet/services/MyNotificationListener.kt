
package com.example.skynet.services

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import com.example.skynet.audio.TTSManager

class MyNotificationListener : NotificationListenerService() {
    override fun onNotificationPosted(sbn: StatusBarNotification) {
        try {
            val pkg = sbn.packageName
            val tts = TTSManager.getInstance(applicationContext)
            val text = sbn.notification.tickerText?.toString() ?: sbn.notification.extras.getString("android.text") ?: ""
            // Only speak for allowed packages - simple stub: speak for all if not empty
            if (text.isNotEmpty()) {
                val allowed = true // should be filtered by user settings
                if (allowed) {
                    // Avoid speaking during DND - apps should check interruption filter; here we do a simple try
                    tts.speak("نوتیفیکیشن از برنامه: $pkg. متن: $text")
                }
            }
        } catch (e: Exception) {
            // ignore
        }
    }
}
