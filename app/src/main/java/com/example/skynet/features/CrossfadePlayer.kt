package com.example.skynet.features

import android.media.MediaPlayer
import kotlin.concurrent.thread

class CrossfadePlayer {
    private var current: MediaPlayer? = null
    private var next: MediaPlayer? = null

    fun play(path:String) {
        current?.release()
        current = MediaPlayer().apply {
            setDataSource(path)
            prepare()
            start()
        }
    }
    fun crossfadeTo(path:String, durationMs:Int = 2000) {
        next?.release()
        next = MediaPlayer().apply {
            setDataSource(path)
            prepare()
            setVolume(0f,0f)
            start()
        }
        // simple fade logic
        thread {
            val steps = 20
            for (i in 0..steps) {
                val frac = i.toFloat()/steps
                current?.setVolume(1-frac,1-frac)
                next?.setVolume(frac,frac)
                Thread.sleep((durationMs/steps).toLong())
            }
            current?.stop(); current?.release(); current=null
            next = null
        }
    }
}
