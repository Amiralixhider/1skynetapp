
package com.example.skynet.media

import android.content.Context
import com.example.skynet.util.EncryptedPrefs
import java.io.File

class SpotifyHelper(private val context: Context) {
    // Placeholder-friendly helper: if user hasn't provided keys, use a local placeholder file
    fun fetchLatestPodcastPlaceholder(): String? {
        // Check if user provided client id (placeholder logic)
        val clientId = EncryptedPrefs.get(context).getString("spotify_client_id", null)
        if (clientId.isNullOrBlank()) {
            // Use bundled placeholder file in res/raw or app files; return null if not present
            val local = File(context.filesDir, "placeholders/podcast_placeholder.mp3")
            return if (local.exists()) local.absolutePath else null
        }
        // If clientId present, real implementation would fetch podcast via Spotify Web API (not implemented here)
        return null
    }

    // Convenience: store client id/secret via EncryptedPrefs (UI already does this)
    companion object {
        fun isConfigured(context: Context): Boolean {
            val clientId = EncryptedPrefs.get(context).getString("spotify_client_id", null)
            val clientSecret = EncryptedPrefs.get(context).getString("spotify_client_secret", null)
            return !clientId.isNullOrBlank() && !clientSecret.isNullOrBlank()
        }
    }
}
