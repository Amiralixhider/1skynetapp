package com.example.skynet.features

object QuickReplies {
    private val templates = mutableMapOf(
        "hi" to "سلام!",
        "on_my_way" to "دارم میام"
    )
    fun get(key:String) = templates[key]
    fun add(key:String, value:String) { templates[key]=value }
}
