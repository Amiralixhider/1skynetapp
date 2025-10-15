
package com.example.skynet.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.skynet.util.EncryptedPrefs
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import com.example.skynet.R

class SettingsFragment : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val v = inflater.inflate(R.layout.fragment_settings, container, false)
        val spotifyId = v.findViewById<EditText>(R.id.edit_spotify_id)
        val spotifySecret = v.findViewById<EditText>(R.id.edit_spotify_secret)
        val geminiKey = v.findViewById<EditText>(R.id.edit_gemini_key)
        val saveBtn = v.findViewById<Button>(R.id.btn_save_keys)
        val lyricSwitch = v.findViewById<Switch>(R.id.switch_lyrics_fa)

        // load saved values
        spotifyId.setText(EncryptedPrefs.get(requireContext()).getString("spotify_client_id", ""))
        spotifySecret.setText(EncryptedPrefs.get(requireContext()).getString("spotify_client_secret", ""))
        geminiKey.setText(EncryptedPrefs.get(requireContext()).getString("gemini_api_key", ""))
        val pref = EncryptedPrefs.get(requireContext()).getString("lyric_pref", "fa")
        lyricSwitch.isChecked = (pref == "fa")

        saveBtn.setOnClickListener {
            EncryptedPrefs.putString(requireContext(), "spotify_client_id", spotifyId.text.toString())
            EncryptedPrefs.putString(requireContext(), "spotify_client_secret", spotifySecret.text.toString())
            EncryptedPrefs.putString(requireContext(), "gemini_api_key", geminiKey.text.toString())
            EncryptedPrefs.putString(requireContext(), "lyric_pref", if (lyricSwitch.isChecked) "fa" else "en")
            it.isEnabled = false
            it.postDelayed({ it.isEnabled = true }, 800)
        }
        return v
    }
}
