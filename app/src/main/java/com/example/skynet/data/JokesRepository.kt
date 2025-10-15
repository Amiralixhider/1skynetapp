package com.example.skynet.data

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class JokesRepository(private val context: Context) {
    private val db = AppDatabase.getInstance(context)
    private val dao = db.jokeDao()

    suspend fun ensurePrepopulated() {
        val current = dao.getAll()
        if (current.isEmpty()) {
            val jokes = loadFromAssets()
            dao.insertAll(jokes.map { Joke(text = it) })
        }
    }

    private suspend fun loadFromAssets(): List<String> = withContext(Dispatchers.IO) {
        val isr = context.assets.open("jokes.json").bufferedReader(Charsets.UTF_8)
        val json = isr.use { it.readText() }
        val type = object: TypeToken<List<String>>(){}.type
        Gson().fromJson<List<String>>(json, type)
    }

    suspend fun allJokes(): List<Joke> = dao.getAll()
}
