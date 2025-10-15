package com.example.skynet.features

import android.app.Activity
import android.media.MediaRecorder
import android.os.Bundle
import java.io.File

class HotwordPersonalizer : Activity() {
    var recorder: MediaRecorder? = null
    lateinit var outFile: File
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        outFile = File(filesDir, "hotword_sample.wav")
    }
    fun startRecord() {
        recorder = MediaRecorder().apply {
            setAudioSource(MediaRecorder.AudioSource.MIC)
            setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP)
            setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB)
            setOutputFile(outFile.absolutePath)
            prepare()
            start()
        }
    }
    fun stopRecord() {
        recorder?.apply {
            stop()
            release()
        }
        recorder = null
        // TODO: send sample to Porcupine training or store for local matching
    }
}
