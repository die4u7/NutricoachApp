package com.fit2081.jiaqi_liu_34422242_a1.data.network


import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
object RetrofitInstance {

    private val fruityRetrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://fruityvice.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private val geminiRetrofit by lazy {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()

        Retrofit.Builder()
            .baseUrl("https://generativelanguage.googleapis.com/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }


    val fruityViceApi: FruityViceApi by lazy {
        fruityRetrofit.create(FruityViceApi::class.java)
    }
    val geminiApi: GeminiApi by lazy {
        geminiRetrofit.create(GeminiApi::class.java)
    }
}
