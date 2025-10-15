package com.example.skynet.media

data class LrcLine(val timeMs: Long, val text: String)

object LyricsParser {
    fun parse(lrcContent: String): List<LrcLine> {
        val lines = lrcContent.split("\n")
        val out = mutableListOf<LrcLine>()
        val regex = Regex("\\[(\\d{1,2}:\\d{2}\.\\d{1,2})\\](.*)")
        for (ln in lines) {
            val m = regex.find(ln)
            if (m != null) {
                val time = m.groupValues[1]
                val text = m.groupValues[2]
                val parts = time.split(":")
                val mins = parts[0].toLong()
                val secsParts = parts[1].split(".")
                val secs = secsParts[0].toLong()
                val centi = if (secsParts.size>1) secsParts[1].padEnd(2,'0').substring(0,2).toLong() else 0L
                val ms = mins*60_000 + secs*1000 + centi*10
                out.add(LrcLine(ms, text))
            }
        }
        return out.sortedBy { it.timeMs }
    }
}
