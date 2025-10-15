package com.example.skynet.features

class CommandChainer {
    private val chain = mutableListOf<String>()
    fun add(command:String) { chain.add(command) }
    fun runAll(processor: (String)->Unit) {
        chain.forEach { processor(it) }
        chain.clear()
    }
}
