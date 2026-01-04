package com.fit2081.jiaqi_liu_34422242_a1.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.fit2081.jiaqi_liu_34422242_a1.ui.theme.Screen.populateDatabaseFromCSV
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


@Database(
    entities = [
        patient::class,
        NutriCoachTip::class
    ],
    version = 1
)
abstract class NutriDatabase : RoomDatabase() {
    abstract fun patientDao(): PatientDao
    abstract fun NutriCoachTipDao(): NutriCoachTipDao
    companion object {
        @Volatile private var INSTANCE: NutriDatabase? = null

        fun getDatabase(context: Context): NutriDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NutriDatabase::class.java,
                    "nutri_database"
                )
                    .fallbackToDestructiveMigration()
                    .addCallback(object : Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            CoroutineScope(Dispatchers.IO).launch {
                                populateDatabaseFromCSV(context, INSTANCE!!)
                            }
                        }
                    })
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}


















