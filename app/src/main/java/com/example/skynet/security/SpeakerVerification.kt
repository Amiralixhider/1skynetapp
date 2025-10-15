package com.example.skynet.security

import android.content.Context
import android.util.Log

/**
 * SpeakerVerification: placeholder for proper speaker verification flow.
 *
 * Recommended approach for production:
 * - Use a trained speaker-verification model exported to TFLite (or ONNX + Mobile runtime).
 * - During enrollment, compute an embedding (fixed-length vector) and store securely.
 * - During verification, compute embedding of the sample and compare cosine similarity.
 *
 * This class currently documents expected steps and provides stub methods.
 */
class SpeakerVerification(private val ctx: Context) {
    fun enroll(samplePath: String): Boolean {
        Log.d("SpeakerVerification","enroll called with $samplePath — implement model inference.")
        return false
    }
    fun verify(samplePath: String): Boolean {
        Log.d("SpeakerVerification","verify called with $samplePath — implement model inference.")
        return false
    }
}
