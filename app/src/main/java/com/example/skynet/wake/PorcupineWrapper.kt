package com.example.skynet.wake

import android.content.Context
import android.util.Log

/**
 * PorcupineWrapper: placeholder initializer for Porcupine/Porcupine AAR.
 * To activate:
 * 1) Obtain Porcupine Android AAR or native lib from Picovoice (needs license).
 * 2) Place AAR in app/libs/ and add implementation(...) in build.gradle.
 * 3) Put keyword files (.ppn) and porcupine_params.pv in app/src/main/assets/
 *
 * This wrapper expects the model/keyword files in assets and provides a `start()` method.
 * NOTE: This file is a stub. You must add the real SDK and call the proper API.
 */
class PorcupineWrapper(private val ctx: Context) {
    fun start(onWake: () -> Unit) {
        Log.d("PorcupineWrapper", "start() called — placeholder. Add real Porcupine SDK and models.")
        // Real implementation: init Porcupine with model + keyword -> set callback to onWake()
    }
    fun stop() { Log.d("PorcupineWrapper", "stop() called") }
}
