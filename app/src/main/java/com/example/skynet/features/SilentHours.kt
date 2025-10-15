package com.example.skynet.features

import android.content.Context
import com.example.skynet.util.EncryptedPrefs

object SilentHoursManager {
    fun setRange(context: Context, startHour:Int, endHour:Int) {
        EncryptedPrefs.putString(context, "silent_start", startHour.toString())
        EncryptedPrefs.putString(context, "silent_end", endHour.toString())
    }
    fun isSilentNow(): Boolean {
        // basic stub - implement based on current time and prefs
        return false
    }
}
