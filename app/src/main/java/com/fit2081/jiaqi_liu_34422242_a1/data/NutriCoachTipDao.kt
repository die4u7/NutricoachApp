package com.fit2081.jiaqi_liu_34422242_a1.data


import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface NutriCoachTipDao {
    @Query("SELECT * FROM NutriCoachTips")
    fun getAllTips(): Flow<List<NutriCoachTip>>

    @Insert
    suspend fun insert(tip: NutriCoachTip)
}