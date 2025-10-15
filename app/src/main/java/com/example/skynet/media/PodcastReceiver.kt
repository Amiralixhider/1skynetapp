package com.example.skynet.media

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.skynet.audio.TTSManager

class PodcastReceiver: BroadcastReceiver() {
    override fun onReceive(ctx: Context?, intent: Intent?) {
        ctx ?: return
        val idx = intent?.getIntExtra("podcast_index", 0) ?: 0
        val tts = TTSManager(ctx)
        // play local asset podcastX.mp3 if exists, else speak a short sketch
        val manager = MediaPlayerManager(ctx)
        try {
            val assetName = "podcast${idx+1}.mp3"
            // This demo expects podcast files in app assets or storage; for now speak summary
            tts.speak("این زمان پخش پادکست شماره ${idx+1} است. برای پخش Spotify باید API key خود را اضافه کنید.")
        } catch (e: Exception) {
            tts.speak("خطا در پخش پادکست")
        }
    }
}
