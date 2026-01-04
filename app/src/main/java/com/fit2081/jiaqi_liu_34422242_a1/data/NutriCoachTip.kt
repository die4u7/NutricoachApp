package com.fit2081.jiaqi_liu_34422242_a1.data

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "NutriCoachTips")
data class NutriCoachTip(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val message: String
)