package com.fit2081.jiaqi_liu_34422242_a1.data.network


import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST
//I use Ai to generate in a guide way
interface GeminiApi {
    @POST("v1beta/models/gemini-2.0-flash:generateContent")
    suspend fun generateMessage(
        @Header("X-Goog-Api-Key") apiKey: String,
        @Body request: GeminiRequest
    ): GeminiResponse
}