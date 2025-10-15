package com.example.skynet.features

import android.content.Context
import com.example.skynet.util.EncryptedPrefs

object ThemeEngine {
    fun setPrimaryColor(context: Context, hex:String) {
        EncryptedPrefs.putString(context, "theme_primary", hex)
    }
    fun getPrimary(context: Context): String? = EncryptedPrefs.get(context).getString("theme_primary", "#1E88E5")
}
