package com.example.skynet.features

import android.content.Context
import java.io.File

object EncryptedVoiceStore {
    fun saveSample(context: Context, name:String, data:ByteArray) {
        val dir = File(context.filesDir, "voice_samples")
        if (!dir.exists()) dir.mkdirs()
        File(dir, name).writeBytes(data)
    }
    fun list(context: Context): List<File> = File(context.filesDir, "voice_samples").listFiles()?.toList() ?: emptyList()
}
