package com.example.skynet.features

object SocialPost {
    fun generateFromVoice(transcript:String): String {
        return "Shared: " + transcript.take(200)
    }
}
