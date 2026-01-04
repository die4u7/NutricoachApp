package com.fit2081.jiaqi_liu_34422242_a1.data.Repository

import com.fit2081.jiaqi_liu_34422242_a1.data.NutriCoachTip
import com.fit2081.jiaqi_liu_34422242_a1.data.NutriCoachTipDao
import kotlinx.coroutines.flow.Flow

class NutriCoachRepository(private val dao: NutriCoachTipDao) {
    fun getAllTips(): Flow<List<NutriCoachTip>> = dao.getAllTips()
    suspend fun insertTip(tip: NutriCoachTip) = dao.insert(tip)
}