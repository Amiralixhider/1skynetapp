package com.example.skynet.features

object VoiceMacros {
    private val macros = mutableMapOf<String, List<String>>()
    fun addMacro(name:String, steps:List<String>) { macros[name]=steps }
    fun getMacro(name:String) = macros[name]
}
