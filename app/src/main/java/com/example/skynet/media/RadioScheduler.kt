
package com.example.skynet.media

import android.content.Context
import android.media.MediaPlayer
import android.os.Handler
import android.os.Looper
import com.example.skynet.audio.TTSManager
import java.io.File
import java.util.*
import kotlin.concurrent.timerTask

class RadioScheduler(private val context: Context, private val tts: TTSManager) {
    private val spotify = SpotifyHelper(context)

    private val handler = Handler(Looper.getMainLooper())
    private var playlist: MutableList<File> = mutableListOf()
    private var player: MediaPlayer? = null
    private var currentIndex = 0
    private var random = Random()

    fun scanMusicDirs(paths: List<String>) {
        playlist.clear()
        for (p in paths) {
            val dir = File(p)
            if (dir.exists() && dir.isDirectory) {
                dir.walk().forEach { f ->
                    if (f.isFile && (f.name.endsWith(".flac", true) || f.name.endsWith(".mp3", true))) {
                        playlist.add(f)
                    }
                }
            }
        }
        playlist.shuffle()
    }

    private fun findLyricsForTrack(track: File, preferFa: Boolean = true): File? {
        val baseNoExt = track.absolutePath.substringBeforeLast('.')
        val fa = File(baseNoExt + ".fa.lrc")
        if (preferFa && fa.exists()) return fa
        val en = File(baseNoExt + ".lrc")
        if (en.exists()) return en
        if (!preferFa && fa.exists()) return fa
        return null
    }

    fun playNext(preferFaLyrics: Boolean = true) {
        if (playlist.isEmpty()) return
        currentIndex = (currentIndex + 1) % playlist.size
        val track = playlist[currentIndex]
        player?.release()
        player = MediaPlayer().apply {
            setDataSource(track.absolutePath)
            prepare()
            start()
            setOnCompletionListener {
                // small radio speak between songs occasionally
                if (random.nextInt(5) == 0) {
                    tts.speak("این یک بخش رندوم رادیو است. جوک: " + getRandomJoke())
                }
                playNext(preferFaLyrics)
            }
        }
        // announce track
        val desc = "در حال پخش: " + track.nameWithoutExtension
        tts.speak(desc)
        // show lyrics if available
        val lyrics = findLyricsForTrack(track, preferFaLyrics)
        lyrics?.let {
            // simple: announce that lyrics are available
            tts.speak("متن آهنگ در دسترس است")
        }
    }

    private fun getRandomJoke(): String {
        // minimal stub - real jokes should be pulled from JokeDao
        return "یه جوک خنده‌دار اینجا"
    }

    fun schedulePodcastCheck() {
        // schedule checks at 16:00, 20:00, 24:00 daily (approximate)
        val timer = Timer()
        val now = Calendar.getInstance()
        val hours = listOf(16,20,0) // 0 == 24:00
        for (h in hours) {
            val target = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, if (h==0) 0 else h)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
            }
            if (target.before(now)) target.add(Calendar.DAY_OF_YEAR, 1)
            val delay = target.timeInMillis - now.timeInMillis
            timer.schedule(timerTask {
                // invoke podcast play - Spotify if available, else local
                try {
                    tts.speak("\nپخش پادکست ویژه\n")
                    try {
                        val pod = spotify.fetchLatestPodcastPlaceholder()
                        if (pod != null) {
                            // play local podcast file path
                            player?.release()
                            player = android.media.MediaPlayer().apply {
                                setDataSource(pod)
                                prepare()
                                start()
                            }
                            return@schedule
                        }
                    } catch (e: Exception) {
                        // ignore
                    }

                    // TODO: call SpotifyHelper to fetch podcast if configured
                } catch (e: Exception) {
                    // swallow
                }
                // reschedule for next day
                schedulePodcastCheck()
            }, delay)
        }
    }
}



fun start(paths: List<String>) {
    val preferFa = com.example.skynet.util.EncryptedPrefs.get(context).getString("lyric_pref", "fa") == "fa"
    scanMusicDirs(paths)
    playNext(preferFa)
    schedulePodcastCheck()
}
