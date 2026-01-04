package com.fit2081.jiaqi_liu_34422242_a1.data

import androidx.room.*

@Entity(
    tableName  = "food_intake",
    foreignKeys = [ForeignKey(
        entity        = patient::class,
        parentColumns = ["userId"],
        childColumns  = ["patientId"],
        onDelete      = ForeignKey.CASCADE
    )],
    indices = [Index(value = ["patientId"])]
)
data class FoodIntake(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val patientId:          Int,
    val selectedCategories: String,
    val persona:            String,
    val mealTime:           String,
    val sleepTime:          String,
    val wakeTime:           String
)