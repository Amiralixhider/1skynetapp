package com.example.skynet.features

import android.content.Context
import com.example.skynet.util.EncryptedPrefs

object FavoritesManager {
    fun addFavorite(context: Context, name:String, phone:String) {
        EncryptedPrefs.putString(context, "fav_"+name, phone)
    }
    fun getFavorite(context: Context, name:String): String? {
        return EncryptedPrefs.get(context).getString("fav_"+name, null)
    }
}
