package com.fit2081.jiaqi_liu_34422242_a1.data.Repository

import android.content.Context
import android.util.Log
import com.fit2081.jiaqi_liu_34422242_a1.ui.theme.Screen.UserData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.withContext

class FoodQualityRepository(val context: Context) {

    companion object {
        private const val PHONE_IDX = 0
        private const val ID_IDX    = 1
    }

    private val _userData = MutableStateFlow<UserData?>(null)
    val userData: StateFlow<UserData?> = _userData

    suspend fun loadUserData(rawId: String) {
        Log.d("Repo", "loadUserData called")
        withContext(Dispatchers.IO) {
            val idArg    = rawId.trim()

            context.assets.open("patients.csv")
                .bufferedReader()
                .useLines { it.take(5).forEach { line ->
                    Log.d("CSV_DUMP", line)
                }}

            try {
                context.assets.open("patients.csv").bufferedReader().useLines { lines ->
                    val row = lines.drop(1).firstOrNull { line ->
                        val c = line.split(',').map { v -> v.trim() }
                        val phoneCsv = c.getOrElse(PHONE_IDX) { "" }.trimStart('0')
                        val idCsv    = c.getOrElse(ID_IDX) { "" }
                        idCsv == idArg
                    }
                    Log.d("Repo", "row=$row")
                    _userData.value = row?.let { parseRowSafe(it) }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                _userData.value = null
            }
        }
    }

    private fun parseRowSafe(row: String): UserData {
        val c = row.split(',').map { it.trim() }

        fun num(i: Int) = c.getOrNull(i)?.toDoubleOrNull() ?: 0.0
        val isFemale    = c.getOrNull(2)?.equals("Female", true) ?: false

        return UserData(
            phoneNumber = c.getOrElse(PHONE_IDX) { "" },
            userId      = c.getOrElse(ID_IDX)    { "" },
            foodQualityScore    = (if (isFemale) num(4) else num(3)).toInt(),
            discretionaryScore  = if (isFemale) num(6)  else num(5),
            vegScore            = if (isFemale) num(9)  else num(8),
            fruitScore          = if (isFemale) num(20) else num(19),
            grainScore          = if (isFemale) num(30) else num(29),
            wholeGrainScore     = if (isFemale) num(35) else num(34),
            meatScore           = if (isFemale) num(38) else num(37),
            dairyScore          = if (isFemale) num(41) else num(40),
            sodiumScore         = if (isFemale) num(44) else num(43),
            alcoholScore        = if (isFemale) num(47) else num(46),
            waterScore          = if (isFemale) num(50) else num(49),
            sugarScore          = if (isFemale) num(56) else num(55),
            unsaturatedFatScore = if (isFemale) num(62) else num(61)
        )
    }
}




