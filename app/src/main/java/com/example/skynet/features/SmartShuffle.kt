package com.example.skynet.features

import kotlin.random.Random

object SmartShuffle {
    fun <T> shuffle(list: List<T>, recentLimit:Int = 5): List<T> {
        // naive: rotate until no recent repetition (stub)
        return list.shuffled(Random.Default)
    }
}
