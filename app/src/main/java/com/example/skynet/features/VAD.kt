package com.example.skynet.features

object VAD {
    // Simple VAD thresholding stub - real VAD should use audio processing lib
    fun isSpeech(audioLevel: Float, threshold: Float = 0.02f): Boolean {
        return audioLevel > threshold
    }
}
