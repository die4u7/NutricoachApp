package com.fit2081.jiaqi_liu_34422242_a1.data.Repository

import com.fit2081.jiaqi_liu_34422242_a1.data.PatientDao


class PatientRepository(private val patientDao: PatientDao) {
    suspend fun updateSelectedFoods(userId: Int, selectedFoods: String) {
        patientDao.updateSelectedFoods(userId, selectedFoods)
    }

    suspend fun getSelectedFoods(userId: Int): String? {
        return patientDao.getSelectedFoods(userId)
    }
}