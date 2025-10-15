package com.example.skynet.features

import android.content.Context
import com.example.skynet.util.EncryptedPrefs

object PrivacyMode {
    fun set(context: Context, enabled:Boolean) = EncryptedPrefs.putString(context, "privacy_mode", if (enabled) "1" else "0")
    fun isEnabled(context: Context) = EncryptedPrefs.get(context).getString("privacy_mode","0") == "1"
}
