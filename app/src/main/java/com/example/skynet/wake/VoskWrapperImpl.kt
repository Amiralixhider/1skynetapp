package com.example.skynet.wake

import android.content.Context
import android.util.Log
import org.vosk.android.RecognitionListener
import org.vosk.android.Recognizer
import org.vosk.android.SpeechService
import org.vosk.Model
import java.io.IOException

/**
 * VoskWrapper: uses Vosk Android for continuous offline ASR.
 * Steps to enable: add Vosk model folder to app/src/main/assets and ensure dependency is present.
 */
class VoskWrapper(private val ctx: Context, private val onText: (String)->Unit) : RecognitionListener {
    private var model: Model? = null
    private var recognizer: Recognizer? = null
    private var speechService: SpeechService? = null

    fun start() {
        try {
            model = Model(ctx.assets, "vosk-model-small-fa") // ensure this folder exists in assets
            recognizer = Recognizer(model, 16000f)
            speechService = SpeechService(recognizer, 16000f)
            speechService?.startListening(this)
        } catch (e: IOException) {
            Log.e("VoskWrapper", "Model load failed: ${e.message}")
        }
    }

    fun stop() {
        speechService?.stop()
        recognizer?.close()
        model = null
    }

    override fun onResult(hypothesis: String?) {
        hypothesis?.let { onText(it) }
    }
    override fun onPartialResult(hypothesis: String?) {}
    override fun onFinalResult(hypothesis: String?) { hypothesis?.let { onText(it) } }
    override fun onError(exception: Exception?) { Log.e("VoskWrapper","error: ${exception?.message}") }
    override fun onTimeout() {}
}
