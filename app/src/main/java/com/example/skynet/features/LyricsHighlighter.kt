package com.example.skynet.features

import java.io.File
data class TimedLine(val timeMs:Long, val text:String)
object LyricsHighlighter {
    fun parseLrc(file: File): List<TimedLine> {
        val lines = mutableListOf<TimedLine>()
        file.readLines().forEach { ln ->
            val m = Regex("\\[(\\d+):(\\d+).(\\d+)\\](.*)").find(ln)
            if (m!=null) {
                val min = m.groupValues[1].toLong()
                val sec = m.groupValues[2].toLong()
                val ms = m.groupValues[3].padEnd(3,'0').toLong()
                val text = m.groupValues[4]
                lines.add(TimedLine((min*60+sec)*1000 + ms, text))
            }
        }
        return lines
    }
}
