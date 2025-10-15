package com.example.skynet.security

import android.content.Context
import android.media.MediaRecorder
import android.os.Environment
import java.io.File
import java.io.FileInputStream
import java.security.MessageDigest

class SpeakerAuth(private val ctx: Context) {
    private var recorder: MediaRecorder? = null
    private val enrollFile = File(ctx.filesDir, "voice_enroll.pcm")

    fun enroll(outputSeconds: Int = 3): Boolean {
        // Record short PCM file — in demo we use 3gp AMR and then hash bytes; not secure for production
        val out = File(ctx.filesDir, "voice_enroll.3gp")
        recorder = MediaRecorder().apply {
            setAudioSource(MediaRecorder.AudioSource.MIC)
            setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP)
            setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB)
            setOutputFile(out.absolutePath)
            prepare()
            start()
        }
        Thread.sleep((outputSeconds*1000).toLong())
        recorder?.stop()
        recorder?.release()
        recorder = null
        // compute hash and save
        val bytes = FileInputStream(out).use { it.readBytes() }
        val hash = MessageDigest.getInstance("SHA-256").digest(bytes).joinToString("") { "%02x".format(it) }
        ctx.getSharedPreferences("skynet_prefs", Context.MODE_PRIVATE).edit().putString("voice_hash", hash).apply()
        return true
    }

    fun verify(sampleSeconds: Int = 3): Boolean {
        // record a sample similarly and compare hash; VERY WEAK method — for demo only
        val out = File(ctx.filesDir, "voice_sample.3gp")
        recorder = MediaRecorder().apply {
            setAudioSource(MediaRecorder.AudioSource.MIC)
            setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP)
            setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB)
            setOutputFile(out.absolutePath)
            prepare()
            start()
        }
        Thread.sleep((sampleSeconds*1000).toLong())
        recorder?.stop()
        recorder?.release()
        recorder = null
        val bytes = FileInputStream(out).use { it.readBytes() }
        val hash = MessageDigest.getInstance("SHA-256").digest(bytes).joinToString("") { "%02x".format(it) }
        val stored = ctx.getSharedPreferences("skynet_prefs", Context.MODE_PRIVATE).getString("voice_hash", null)
        return stored != null && stored == hash
    }
}
