package com.example.skynet.features

import android.content.Context
import com.example.skynet.util.EncryptedPrefs

object LowPower {
    fun enable(context:android.content.Context) = EncryptedPrefs.putString(context, "low_power", "1")
    fun isEnabled(context:android.content.Context) = EncryptedPrefs.get(context).getString("low_power","0") == "1"
}
