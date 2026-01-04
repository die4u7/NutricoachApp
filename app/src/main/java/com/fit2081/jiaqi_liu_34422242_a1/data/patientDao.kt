package com.fit2081.jiaqi_liu_34422242_a1.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface PatientDao {
    @Query("SELECT * FROM patient WHERE userId = :userId AND phoneNumber = :phoneNumber LIMIT 1")
    suspend fun getPatientByCredentials(userId: Int, phoneNumber: String): patient?

    @Query("SELECT * FROM patient WHERE userId = :userId")
    suspend fun getPatientById(userId: Int): patient?

    @Update
    suspend fun updatePatient(patient: patient)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg patients: patient)

    @Query("UPDATE patient SET selectedFoods = :selectedFoods WHERE userId = :userId")
    suspend fun updateSelectedFoods(userId: Int, selectedFoods: String)

    @Query("SELECT selectedFoods FROM patient WHERE userId = :userId")
    suspend fun getSelectedFoods(userId: Int): String?

    @Query("SELECT COUNT(*) FROM patient")
    suspend fun count(): Int

    @Query("SELECT * FROM patient")
    suspend fun getAllPatients(): List<patient>
}