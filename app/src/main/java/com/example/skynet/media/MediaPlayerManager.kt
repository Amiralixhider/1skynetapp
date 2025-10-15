package com.example.skynet.media

import android.content.Context
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem

class MediaPlayerManager(private val ctx: Context) {
    private val player: ExoPlayer = ExoPlayer.Builder(ctx).build()

    fun playUri(uri: String) {
        player.setMediaItem(MediaItem.fromUri(uri))
        player.prepare()
        player.play()
    }

    fun stop() {
        player.stop()
    }
}
