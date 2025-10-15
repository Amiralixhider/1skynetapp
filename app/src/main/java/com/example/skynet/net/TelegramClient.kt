package com.example.skynet.net

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST
import retrofit2.http.Field
import retrofit2.http.Path

interface TelegramApi {
    @FormUrlEncoded
    @POST("bot{token}/sendMessage")
    suspend fun sendMessage(@Path("token") token: String, @Field("chat_id") chatId: String, @Field("text") text: String)
}

object TelegramClient {
    fun create(): TelegramApi {
        return Retrofit.Builder().baseUrl("https://api.telegram.org/").addConverterFactory(GsonConverterFactory.create()).build().create(TelegramApi::class.java)
    }
}
