package com.example.skynet.games

import com.example.skynet.audio.TTSManager
import kotlin.random.Random

class WordGuess(private val tts: TTSManager) {
    private val words = listOf("سیب","کتاب","خودکار","ماشین","خانه","گلدان","کامپیوتر","آسمان","دوست","پول")
    private var target: String = ""
    private var attempts = 0
    fun start() {
        target = words[Random.nextInt(words.size)]
        attempts = 0
        tts.speak("بازی حدس کلمه شروع شد. من یک کلمه انتخاب کردم. آن را حدس بزنید.")
    }
    fun guess(word: String) {
        attempts++
        if (word == target) {
            tts.speak("آفرین! درست حدس زدی. تعداد تلاش‌ها: $attempts")
        } else {
            tts.speak("نه، اشتباه است. دوباره امتحان کن.")
        }
    }
}
