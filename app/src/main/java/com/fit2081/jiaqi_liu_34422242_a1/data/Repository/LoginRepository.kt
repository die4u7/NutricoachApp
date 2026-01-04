package com.fit2081.jiaqi_liu_34422242_a1.data.Repository

import com.fit2081.jiaqi_liu_34422242_a1.data.PatientDao
import com.fit2081.jiaqi_liu_34422242_a1.data.patient

class loginRepository(private val patientDao: PatientDao) {
    suspend fun validateUser(userId: Int, phoneNumber: String): patient? {
        return patientDao.getPatientByCredentials(userId, phoneNumber)
    }

    suspend fun savePassword(userId: Int, password: String) {
        val patient = patientDao.getPatientById(userId)
        if (patient != null) {
            val updated = patient.copy(password = password)
            patientDao.updatePatient(updated)
        }
    }

    suspend fun login(userId: Int, password: String): Boolean {
        val patient = patientDao.getPatientById(userId)
        return patient?.password == password
    }
}