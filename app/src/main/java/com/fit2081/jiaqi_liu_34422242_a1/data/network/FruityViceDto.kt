package com.fit2081.jiaqi_liu_34422242_a1.data.network
import kotlinx.serialization.Serializable

@Serializable
data class FruityViceDto(
    val carbohydrates: Double,
    val genus: String,
    val protein: Double,
    val name: String,
    val fat: Double,
    val calories: Int,
    val id: Int,
    val family: String,
    val sugar: Double,
    val order: String,
    val nutritions: NutritionInfo
)
data class NutritionInfo(
    val calories: Double,
    val fat: Double,
    val sugar: Double,
    val carbohydrates: Double,
    val protein: Double
)
