package com.fit2081.jiaqi_liu_34422242_a1.ui.theme.Screen

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.fit2081.jiaqi_liu_34422242_a1.BuildConfig
import com.fit2081.jiaqi_liu_34422242_a1.data.network.GeminiContent
import com.fit2081.jiaqi_liu_34422242_a1.data.network.GeminiPart
import com.fit2081.jiaqi_liu_34422242_a1.data.network.GeminiRequest
import com.fit2081.jiaqi_liu_34422242_a1.data.NutriDatabase
import com.fit2081.jiaqi_liu_34422242_a1.data.network.RetrofitInstance
import kotlinx.coroutines.launch

//https://www.monash.edu/student-academic-success/build-digital-capabilities/create-online/acknowledging-the-use-of-generative-artificial-intelligence

@Composable
fun ClinicianDashboardScreen(navController: NavController, db: NutriDatabase, userId: String) {
    var avgMale by remember { mutableStateOf(0.0) }
    var avgFemale by remember { mutableStateOf(0.0) }
    var patterns by remember { mutableStateOf(listOf<String>()) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        val patients = db.patientDao().getAllPatients()
        val males = patients.filter { it.sex.equals("Male", true) }
        val females = patients.filter { it.sex.equals("Female", true) }

        avgMale = males.map { it.HEIFAtotalscoreMale }.average()
        avgFemale = females.map { it.HEIFAtotalscoreFemale }.average()
    }
    Scaffold(
        bottomBar = { BottomNavBar(navController = navController, userId = userId) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
                .fillMaxSize()
        ) {
            Text("Clinician Dashboard", style = MaterialTheme.typography.headlineMedium)

            Spacer(modifier = Modifier.height(24.dp))

            Text("Average HEIFA (Male): %.2f".format(avgMale))
            Text("Average HEIFA (Female): %.2f".format(avgFemale))

            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = {
                scope.launch {
                    val patients = db.patientDao().getAllPatients()
                    val allCsvData = patients.joinToString("\n") {
                        "${it.userId},${it.sex},${it.FruitHEIFAscoreMale},${it.Fruitvariationsscore},${it.VegetablesHEIFAscoreMale}"
                    }
                    val api = RetrofitInstance.geminiApi
                    val response = api.generateMessage(
                        apiKey = BuildConfig.GENAI_API_KEY,
                        request = GeminiRequest(
                            contents = listOf(
                                GeminiContent(
                                    parts = listOf(
                                        GeminiPart(
                                            "Given this CSV-style dataset:\n$allCsvData\nGive me 3 interesting patterns in bullet points."
                                        )
                                    )
                                )
                            )
                        )
                    )
                    val text = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                    patterns = text?.split("\n")?.filter { it.isNotBlank() } ?: emptyList()
                }
            }) {
                Icon(Icons.Default.Search, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Find Data Pattern")
            }
            Spacer(modifier = Modifier.height(12.dp))
            patterns.forEach {
                Card(modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)) {
                    Text(it, modifier = Modifier.padding(12.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {
                patterns = emptyList()
            }) {
                Text("Done")
            }
        }
    }
}