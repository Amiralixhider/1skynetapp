package com.example.skynet.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.util.Log
import java.util.*

class TTSManager(private val ctx: Context) : TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private var ready = false
    private var pending: MutableList<String> = mutableListOf()
    private var preferFemale = true

    init {
        tts = TextToSpeech(ctx.applicationContext, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            // try to pick better voice available on device
            try {
                val voices = tts?.voices
                val candidate = voices?.firstOrNull { v ->
                    val name = v.name.lowercase(Locale.ROOT)
                    if (preferFemale) name.contains("female") || name.contains("zira") || name.contains("vicki") else name.contains("male")
                }
                candidate?.let { tts?.voice = it }
            } catch (e: Exception) {
                Log.w("TTS", "voice selection failed ${e.message}")
            }
            val res = tts?.setLanguage(Locale("fa"))
            ready = true
            for (p in pending) speak(p)
            pending.clear()
        } else {
            Log.w("TTS", "Init failed")
        }
    }

    fun setPreferFemale(pref: Boolean) { preferFemale = pref }

    fun speak(text: String) {
        if (!ready) {
            pending.add(text)
            return
        }
        tts?.speak(text, TextToSpeech.QUEUE_ADD, null, UUID.randomUUID().toString())
    }

    fun stop() {
        tts?.stop()
    }

    fun shutdown() {
        tts?.shutdown()
    }
}


fun setPreferredVoiceGender(isFemale: Boolean) {
    // Hook: real engines may require selecting voice name; this is a placeholder.
    // Save choice to EncryptedPrefs or apply to TTS engine as supported.
    preferredFemale = isFemale
}

fun setPersianNaturalness() {
    try {
        tts.language = java.util.Locale("fa")
        tts.setSpeechRate(0.95f)
        tts.setPitch(1.0f)
    } catch (e: Exception) {
        // fallback
    }
}
