package com.example.skynet.features

object IntentParser {
    data class Intent(val name:String, val slots: Map<String,String> = emptyMap())
    fun parse(text:String): Intent {
        val t = text.lowercase()
        return when {
            t.contains("پخش") && t.contains("موزیک") -> Intent("play_music")
            t.startsWith("تماس") || t.contains("تماس بگیر") -> Intent("call_contact", mapOf("contact" to t))
            t.contains("آلارم") -> Intent("set_alarm")
            t.contains("هوا") -> Intent("get_weather")
            else -> Intent("unknown")
        }
    }
}
