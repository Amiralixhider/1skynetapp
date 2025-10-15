package com.example.skynet.features

import android.content.Context
import java.io.File

object VoiceLogs {
    fun list(context: Context): List<File> {
        val dir = File(context.filesDir, "voice_logs")
        if (!dir.exists()) dir.mkdirs()
        return dir.listFiles()?.toList() ?: emptyList()
    }
    fun delete(file: File) = file.delete()
    fun clearAll(context: Context) {
        list(context).forEach { it.delete() }
    }
}
