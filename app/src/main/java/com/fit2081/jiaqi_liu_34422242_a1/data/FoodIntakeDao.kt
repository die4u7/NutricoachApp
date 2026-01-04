package com.fit2081.jiaqi_liu_34422242_a1.data


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface FoodIntakeDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(intake: FoodIntake)

    @Query("SELECT * FROM food_intake WHERE patientId = :pid LIMIT 1")
    suspend fun getByPatient(pid: Int): FoodIntake?
}