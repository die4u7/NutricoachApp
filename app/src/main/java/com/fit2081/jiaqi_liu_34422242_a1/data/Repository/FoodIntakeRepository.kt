package com.fit2081.jiaqi_liu_34422242_a1.data.Repository

import com.fit2081.jiaqi_liu_34422242_a1.data.FoodIntake
import com.fit2081.jiaqi_liu_34422242_a1.data.FoodIntakeDao


class FoodIntakeRepository(private val dao: FoodIntakeDao) {
    suspend fun save(intake: FoodIntake)           = dao.insert(intake)
    suspend fun load(patientId: Int): FoodIntake?  = dao.getByPatient(patientId)
}