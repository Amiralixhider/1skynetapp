package com.example.skynet.games

import com.example.skynet.audio.TTSManager
import kotlin.random.Random

class TwentyQuestions(private val tts: TTSManager) {
    private val items = listOf("گربه","هواپیما","میز","کتاب","رادیو","تلفن","دوچرخه","ساعت")
    private var target = ""
    private var questionsAsked = 0
    fun start() {
        target = items[Random.nextInt(items.size)]
        questionsAsked = 0
        tts.speak("بازی بیست سوالی شروع شد. من به یک چیز فکر کردم. سوال بپرسید تا حدس بزنید.")
    }
    fun answerYesNo(question: String, yes: Boolean) {
        questionsAsked++
        // naive heuristic — randomize answers slightly to simulate thinking
        val truth = Random.nextBoolean()
        tts.speak(if (truth) "بله" else "خیر")
        if (questionsAsked >= 20) {
            tts.speak("تعداد سوال‌ها تمام شد. جواب این بود: $target")
        }
    }
}
