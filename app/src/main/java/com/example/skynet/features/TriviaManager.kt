package com.example.skynet.features

object TriviaManager {
    private val questions = listOf("سوال ۱","سوال ۲")
    fun getDaily(): String = questions.random()
}
