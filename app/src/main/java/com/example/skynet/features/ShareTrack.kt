package com.example.skynet.features

import android.content.Context
import android.content.Intent
import java.io.File

object ShareTrack {
    fun share(context: Context, file: File) {
        val i = Intent(Intent.ACTION_SEND)
        i.type = "audio/*"
        val uri = androidx.core.content.FileProvider.getUriForFile(context, context.packageName + ".provider", file)
        i.putExtra(Intent.EXTRA_STREAM, uri)
        i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        context.startActivity(Intent.createChooser(i, "Share track"))
    }
}
