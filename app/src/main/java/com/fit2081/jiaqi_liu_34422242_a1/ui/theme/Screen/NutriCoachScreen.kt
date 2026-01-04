package com.fit2081.jiaqi_liu_34422242_a1.ui.theme.Screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.fit2081.jiaqi_liu_34422242_a1.data.NutriDatabase
import com.fit2081.jiaqi_liu_34422242_a1.viewModel.NutriCoachViewModel
import coil.compose.AsyncImage
import com.fit2081.jiaqi_liu_34422242_a1.data.network.RetrofitInstance
import com.fit2081.jiaqi_liu_34422242_a1.data.network.UiState
import com.fit2081.jiaqi_liu_34422242_a1.data.factory.NutriCoachFactory
import com.fit2081.jiaqi_liu_34422242_a1.data.patient
import kotlinx.coroutines.launch

@Composable
fun NutriCoachScreenUI(
    viewModel: NutriCoachViewModel,
    isFruitOptimal: Boolean
) {
    val uiState by viewModel.uiState.collectAsState()
    val fruitInfo by viewModel.fruitInfo.collectAsState()
    val tips by viewModel.tips.collectAsState()

    var fruitName by rememberSaveable { mutableStateOf("") }
    var result by rememberSaveable { mutableStateOf("") }
    var showAllTips by rememberSaveable { mutableStateOf(false) }

    if (uiState is UiState.Error) result = (uiState as UiState.Error).errorMessage
    else if (uiState is UiState.Success) result = (uiState as UiState.Success).outputText

    LaunchedEffect(Unit) {
        viewModel.loadTips()
    }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("NutriCoach", style = MaterialTheme.typography.headlineMedium)

            Spacer(modifier = Modifier.height(12.dp))

            if (isFruitOptimal) {
                AsyncImage(
                    model = "https://picsum.photos/600/300",
                    contentDescription = "Random Image",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                )
            } else {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    OutlinedTextField(
                        value = fruitName,
                        onValueChange = { fruitName = it },
                        label = { Text("Fruit Name") },
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = { viewModel.getFruitInfo(fruitName) },
                        enabled = fruitName.isNotBlank()
                    ) {
                        Icon(Icons.Default.Search, contentDescription = null)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Details")
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                fruitInfo?.let {
                    NutrientRow("Family", it.family)
                    NutrientRow("Calories", it.nutritions.calories.toString())
                    NutrientRow("Fat", it.nutritions.fat.toString())
                    NutrientRow("Sugar", it.nutritions.sugar.toString())
                    NutrientRow("Carbs", it.nutritions.carbohydrates.toString())
                    NutrientRow("Protein", it.nutritions.protein.toString())
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { viewModel.generateMotivationalMessageWithAI(fruitName) },
                    enabled = fruitName.isNotBlank()
                ) {
                    Icon(Icons.Default.Chat, contentDescription = null)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Motivational Message (AI)")
                }

                Spacer(modifier = Modifier.height(12.dp))

                when (uiState) {
                    is UiState.Loading -> CircularProgressIndicator()
                    is UiState.Success,
                    is UiState.Error -> {
                        val color = if (uiState is UiState.Error)
                            MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                        Text(
                            text = result,
                            color = color,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                    else -> {}
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = { showAllTips = true }) {
                Text("Show All Tips")
            }
        }
    }

    if (showAllTips) {
        AlertDialog(
            onDismissRequest = { showAllTips = false },
            title = { Text("AI Tips") },
            text = {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    tips.forEach {
                        Card(modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                        ) {
                            Text(
                                text = it.message,
                                modifier = Modifier.padding(12.dp),
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showAllTips = false }) {
                    Text("Done")
                }
            }
        )
    }
}

@Composable
fun NutrientRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("$label:", style = MaterialTheme.typography.bodyMedium)
        Text(value, style = MaterialTheme.typography.bodyMedium)
    }
}
@Composable
fun NutriCoachScreen(
    userId: Int,
    db: NutriDatabase,
    viewModel: NutriCoachViewModel = viewModel(factory = NutriCoachFactory(
        db.NutriCoachTipDao(),
        fruityApi = RetrofitInstance.fruityViceApi
    )),
    navController: NavController
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var isFruitOptimal by remember { mutableStateOf<Boolean?>(null) }
    var currentPatient: patient? by remember { mutableStateOf(null) }

    // 加载数据库信息
    LaunchedEffect(Unit) {
        coroutineScope.launch {
            val patient = db.patientDao().getPatientById(userId)
            currentPatient = patient
            isFruitOptimal = when (patient?.sex?.trim()) {
                "Male" -> patient.FruitHEIFAscoreMale == 5.0
                "Female" -> patient.FruitHEIFAscoreFemale == 5.0
                else -> false
            }
        }
    }

    Scaffold(
        bottomBar = {
            BottomNavBar(navController = navController, userId = userId.toString())
        }
    ) { padding ->
        when (isFruitOptimal) {
            null -> Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }

            else -> Column(modifier = Modifier.padding(padding)) {
                NutriCoachScreenUI(
                    viewModel = viewModel,
                    isFruitOptimal = isFruitOptimal!!
                )
            }
        }
    }
}