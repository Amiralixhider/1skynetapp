package com.example.skynet.settings

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.skynet.R
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import android.widget.Toast
import com.example.skynet.util.EncryptedPrefs

class SettingsActivity : AppCompatActivity() {

    private lateinit var prefs: EncryptedPrefs

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        prefs = EncryptedPrefs.getInstance(applicationContext)

        val geminiInput = findViewById<EditText>(R.id.input_gemini_key)
        val spotifyInput = findViewById<EditText>(R.id.input_spotify_key)
        val ttsGenderSwitch = findViewById<Switch>(R.id.switch_tts_gender)
        val languageSwitch = findViewById<Switch>(R.id.switch_language)
        val saveBtn = findViewById<Button>(R.id.btn_save_settings)

        // load existing
        geminiInput.setText(prefs.getString("GEMINI_API_KEY", ""))
        spotifyInput.setText(prefs.getString("SPOTIFY_API_KEY", ""))
        ttsGenderSwitch.isChecked = prefs.getBoolean("TTS_IS_FEMALE", True)
        languageSwitch.isChecked = prefs.getString("APP_LANGUAGE", "fa") == "en"

        saveBtn.setOnClickListener {
            prefs.putString("GEMINI_API_KEY", geminiInput.text.toString().trim())
            prefs.putString("SPOTIFY_API_KEY", spotifyInput.text.toString().trim())
            prefs.putBoolean("TTS_IS_FEMALE", ttsGenderSwitch.isChecked)
            prefs.putString("APP_LANGUAGE", if (languageSwitch.isChecked) "en" else "fa")
            Toast.makeText(this, getString(R.string.settings_saved), Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
