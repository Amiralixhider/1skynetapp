package com.example.skynet.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface JokeDao {
    @Query("SELECT * FROM jokes")
    suspend fun getAll(): List<Joke>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(jokes: List<Joke>)
}
