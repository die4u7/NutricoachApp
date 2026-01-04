package com.fit2081.jiaqi_liu_34422242_a1.ui.theme.Screen

import android.content.Context
import com.fit2081.jiaqi_liu_34422242_a1.data.NutriDatabase
import com.fit2081.jiaqi_liu_34422242_a1.data.patient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

fun populateDatabaseFromCSV(context: Context, db: NutriDatabase) {
    val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
    if (prefs.getBoolean("csv_imported", false)) return

    CoroutineScope(Dispatchers.IO).launch {
        try {
            context.assets.open("patients.csv").bufferedReader().useLines { lines ->
                val patients = lines.drop(1).mapNotNull { line ->
                    val cols = line.split(",").map { it.trim() }
                    if (cols.size < 63) return@mapNotNull null
                    try {
                        patient(
                            userId = cols[1].toInt(),
                            phoneNumber = cols[0],
                            sex = cols[2],
                            name = null,
                            password = null,
                            HEIFAtotalscoreMale = cols[3].toDouble(),
                            HEIFAtotalscoreFemale = cols[4].toDouble(),
                            DiscretionaryHEIFAscoreMale = cols[5].toDouble(),
                            DiscretionaryHEIFAscoreFemale = cols[6].toDouble(),
                            Discretionaryservesize = cols[7].toDouble(),
                            VegetablesHEIFAscoreMale = cols[8].toDouble(),
                            VegetablesHEIFAscoreFemale = cols[9].toDouble(),
                            Vegetableswithlegumesallocatedservesize = cols[10].toDouble(),
                            LegumesallocatedVegetables = cols[11].toDouble(),
                            Vegetablesvariationsscore = cols[12].toDouble(),
                            VegetablesCruciferous = cols[13].toDouble(),
                            VegetablesTuberandbulb = cols[14].toDouble(),
                            VegetablesOther = cols[15].toDouble(),
                            Legumes = cols[16].toDouble(),
                            VegetablesGreen = cols[17].toDouble(),
                            VegetablesRedandorange = cols[18].toDouble(),
                            FruitHEIFAscoreMale = cols[19].toDouble(),
                            FruitHEIFAscoreFemale = cols[20].toDouble(),
                            Fruitservesize = cols[21].toDouble(),
                            Fruitvariationsscore = cols[22].toDouble(),
                            FruitPome = cols[23].toDouble(),
                            FruitTropicalandsubtropical = cols[24].toDouble(),
                            FruitBerry = cols[25].toDouble(),
                            FruitStone = cols[26].toDouble(),
                            FruitCitrus = cols[27].toDouble(),
                            FruitOther = cols[28].toDouble(),
                            GrainsandcerealsHEIFAscoreMale = cols[29].toDouble(),
                            GrainsandcerealsHEIFAscoreFemale = cols[30].toDouble(),
                            Grainsandcerealsservesize = cols[31].toDouble(),
                            GrainsandcerealsNonwholegrains = cols[32].toDouble(),
                            WholegrainsHEIFAscoreMale = cols[33].toDouble(),
                            WholegrainsHEIFAscoreFemale = cols[34].toDouble(),
                            Wholegrainsservesize = cols[35].toDouble(),
                            MeatandalternativesHEIFAscoreMale = cols[36].toDouble(),
                            MeatandalternativesHEIFAscoreFemale = cols[37].toDouble(),
                            Meatandalternativeswithlegumesallocatedservesize = cols[38].toDouble(),
                            LegumesallocatedMeatandalternatives = cols[39].toDouble(),
                            DairyandalternativesHEIFAscoreMale = cols[40].toDouble(),
                            DairyandalternativesHEIFAscoreFemale = cols[41].toDouble(),
                            Dairyandalternativesservesize = cols[42].toDouble(),
                            SodiumHEIFAscoreMale = cols[43].toDouble(),
                            SodiumHEIFAscoreFemale = cols[44].toDouble(),
                            Sodiummgmilligrams = cols[45].toDouble(),
                            AlcoholHEIFAscoreMale = cols[46].toDouble(),
                            AlcoholHEIFAscoreFemale = cols[47].toDouble(),
                            Alcoholstandarddrinks = cols[48].toDouble(),
                            WaterHEIFAscoreMale = cols[49].toDouble(),
                            WaterHEIFAscoreFemale = cols[50].toDouble(),
                            Water = cols[51].toDouble(),
                            WaterTotalmL = cols[52].toDouble(),
                            BeverageTotalmL = cols[53].toDouble(),
                            SugarHEIFAscoreMale = cols[54].toDouble(),
                            SugarHEIFAscoreFemale = cols[55].toDouble(),
                            Sugar = cols[56].toDouble(),
                            SaturatedFatHEIFAscoreMale = cols[57].toDouble(),
                            SaturatedFatHEIFAscoreFemale = cols[58].toDouble(),
                            SaturatedFat = cols[59].toDouble(),
                            UnsaturatedFatHEIFAscoreMale = cols[60].toDouble(),
                            UnsaturatedFatHEIFAscoreFemale = cols[61].toDouble(),
                            UnsaturatedFatservesize = cols[62].toDouble()
                        )
                    } catch (e: Exception) {
                        null
                    }
                }.toList()
                db.patientDao().insertAll(*patients.toTypedArray())
            }
            prefs.edit().putBoolean("csv_imported", true).apply()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}