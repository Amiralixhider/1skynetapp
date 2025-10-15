package com.example.skynet.net

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

data class GeminiRequest(val prompt: String)
data class GeminiResponse(val result: String)

interface GeminiService {
    @POST("/v1/generate")
    suspend fun generate(@Header("Authorization") bearer: String, @Body request: GeminiRequest): GeminiResponse
}

object GeminiClient {
    private fun retrofit(baseUrl: String) = Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    fun create(baseUrl: String) = retrofit(baseUrl).create(GeminiService::class.java)
}
