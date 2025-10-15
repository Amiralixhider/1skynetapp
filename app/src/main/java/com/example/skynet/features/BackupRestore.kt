package com.example.skynet.features

import android.content.Context
import java.io.File

object BackupRestore {
    fun backup(context: Context, outFile: File) : Boolean {
        // Copy DB files to outFile - stub
        return true
    }
    fun restore(context: Context, inFile: File) : Boolean {
        return true
    }
}
