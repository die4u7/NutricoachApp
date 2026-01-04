package com.fit2081.jiaqi_liu_34422242_a1.data.network

import retrofit2.http.GET
import retrofit2.http.Path

interface FruityViceApi {
    @GET("api/fruit/{name}")
    suspend fun getFruitInfo(@Path("name") fruitName: String): FruityViceDto
}