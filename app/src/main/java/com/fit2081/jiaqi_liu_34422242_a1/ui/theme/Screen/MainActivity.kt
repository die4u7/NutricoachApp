package com.fit2081.jiaqi_liu_34422242_a1.ui.theme.Screen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import java.time.LocalTime
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.material3.TimePicker
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.IconButton
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fit2081.jiaqi_liu_34422242_a1.R
import com.fit2081.jiaqi_liu_34422242_a1.data.NutriDatabase
import com.fit2081.jiaqi_liu_34422242_a1.data.factory.WelcomeFactory
import com.fit2081.jiaqi_liu_34422242_a1.data.network.RetrofitInstance
import com.fit2081.jiaqi_liu_34422242_a1.viewModel.WelcomeViewModel
import com.fit2081.jiaqi_liu_34422242_a1.data.factory.NutriCoachFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = NutriDatabase.getDatabase(this)
        setContent {
            NutriTrackApp()
        }
    }
}
@Composable
fun NutriTrackApp() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val db = NutriDatabase.getDatabase(context)
    populateDatabaseFromCSV(context, db)
    NavHost(navController = navController, startDestination = "welcome") {
        composable("welcome") {
            val viewModel: WelcomeViewModel = viewModel(factory = WelcomeFactory())
            WelcomeScreen(navController = navController, viewModel = viewModel)
        }
        composable("login") {
            LoginScreen(navController = navController, db = db)
        }
        composable("register") {
            registerScreen(navController = navController, db = db)
        }
        composable("questionnaire/{userId}/{phoneNumber}") { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: ""
            val phoneNumber = backStackEntry.arguments?.getString("phoneNumber") ?: ""
            foodQuestionnaireScreen(navController, userId, phoneNumber)
        }
        composable("score/{userId}") { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: ""
            FoodQualityScreen(userId, navController)
        }

        composable("insights/{userId}") { backStack ->
            InsightsScreen(
                userId = backStack.arguments?.getString("userId") ?: "",
                navController = navController
            )
        }
        composable("nutricoach/{userId}") { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId")?.toIntOrNull() ?: -1
            val context = LocalContext.current
            val db = NutriDatabase.getDatabase(context)
            val tipDao = db.NutriCoachTipDao()
            val api = RetrofitInstance.fruityViceApi
            val factory = NutriCoachFactory(tipDao, api)
            NutriCoachScreen(
                userId = userId,
                db = db,
                navController = navController
            )
        }
        composable("settings/{userId}") { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: ""
            val context = LocalContext.current
            val db = NutriDatabase.getDatabase(context)
            SettingsScreen(
                userId = userId,
                navController = navController,
                db = db
            )
        }
        composable("clinicianLogin/{userId}") {
            val userId = it.arguments?.getString("userId") ?: ""
            ClinicianLoginScreen(navController = navController, userId = userId)
        }
        composable("clinicianDashboard/{userId}") {
            val userId = it.arguments?.getString("userId") ?: ""
            ClinicianDashboardScreen(navController = navController, db = db, userId = userId)
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun foodQuestionnaireScreen(navController: NavController, userId: String, phoneNumber: String) {
    val foodOptions = listOf(
        "Fruits", "Vegetables", "Grains", "Red Meat", "Seafood",
        "Poultry", "Fish", "Eggs", "Nuts/Seeds"
    )
    val selectedFoods = remember { mutableStateListOf<String>() }

    var expanded by remember { mutableStateOf(false) }


    val personaOptions = listOf(
        "Health Devotee", "Mindful Eater", "Wellness Striver",
        "Balance Seeker", "Health Procrastinator", "Food Carefree"
    )
    var selectedPersona by remember { mutableStateOf("") }
    var showPersonaInfoDialog by remember { mutableStateOf(false) }

    var biggestMealTime by remember { mutableStateOf<LocalTime?>(null) }
    var sleepTime by remember { mutableStateOf<LocalTime?>(null) }
    var wakeTime by remember { mutableStateOf<LocalTime?>(null) }

    var showTimePickerFor by remember { mutableStateOf<String?>(null) }
    val timePickerState = rememberTimePickerState()


    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ){
        Text("Food Intake Questionnaire", fontSize = 24.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(16.dp))
        Text("Tick all the food categories you can eat")

        FoodGridSection(foodOptions, selectedFoods)

        Spacer(modifier = Modifier.height(24.dp))
        Text("Your Persona", fontSize = 18.sp, fontWeight = FontWeight.Medium)

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            TextField(
                value = selectedPersona,
                onValueChange = {},
                readOnly = true,
                label = { Text("Select Option") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                personaOptions.forEach { persona ->
                    DropdownMenuItem(
                        text = { Text(text = persona) },
                        onClick = {
                            selectedPersona = persona
                            expanded = false
                            showPersonaInfoDialog = true
                        }
                    )
                }
            }
        }
        if (showPersonaInfoDialog && selectedPersona.isNotBlank()) {
            AlertDialog(
                onDismissRequest = { showPersonaInfoDialog = false },
                title = { Text(text = selectedPersona, fontWeight = FontWeight.Bold) },
                text = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Image(
                            painter = painterResource(id = getPersonaImage(selectedPersona)),
                            contentDescription = selectedPersona,
                            modifier = Modifier
                                .size(140.dp)
                                .padding(8.dp)
                        )
                        Text(
                            text = getPersonaDescription(selectedPersona),
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                },
                confirmButton = {
                    TextButton(onClick = { showPersonaInfoDialog = false }) {
                        Text("Yes!")
                    }
                },
                dismissButton = {
                    TextButton(onClick = {
                        selectedPersona = ""
                        showPersonaInfoDialog = false
                    }) {
                        Text("No!")
                    }
                }
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text("Timings", fontSize = 18.sp, fontWeight = FontWeight.Medium)
        TimePickerRow("What time do you eat your biggest meal?", biggestMealTime) {
            showTimePickerFor = "meal"
        }

        TimePickerRow("What time do you go to sleep?", sleepTime) {
            showTimePickerFor = "sleep"
        }

        TimePickerRow("What time do you wake up?", wakeTime) {
            showTimePickerFor = "wake"
        }


        if (showTimePickerFor != null) {
            AlertDialog(
                onDismissRequest = { showTimePickerFor = null },
                confirmButton = {
                    TextButton(onClick = {
                        val selectedTime = LocalTime.of(timePickerState.hour, timePickerState.minute)
                        when (showTimePickerFor) {
                            "meal" -> biggestMealTime = selectedTime
                            "sleep" -> sleepTime = selectedTime
                            "wake" -> wakeTime = selectedTime
                        }
                        showTimePickerFor = null
                    }) {
                        Text("OK")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showTimePickerFor = null }) {
                        Text("Cancel")
                    }
                },
                title = { Text("Select Time") },
                text = {
                    TimePicker(state = timePickerState)
                }
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = {
                navController.navigate("score/${userId}")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save")
        }
    }
}
@Composable
fun FoodGridSection(foodOptions: List<String>, selectedFoods: SnapshotStateList<String>) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier
            .fillMaxWidth()
            .height(360.dp),
        contentPadding = PaddingValues(8.dp)
    ) {
        items(foodOptions.size) { index ->
            val food = foodOptions[index]
            val isSelected = selectedFoods.contains(food)

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .padding(8.dp)
                    .clickable {
                        if (isSelected) selectedFoods.remove(food)
                        else selectedFoods.add(food)
                    }
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = isSelected,
                        onCheckedChange = {
                            if (it) selectedFoods.add(food)
                            else selectedFoods.remove(food)
                        }
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(food, fontSize = 12.sp)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Image(
                    painter = painterResource(id = getFoodImageResId(food)),
                    contentDescription = food,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .border(2.dp, if (isSelected) Color.Green else Color.Gray, CircleShape)
                )
            }
        }
    }
}
@Composable
fun TimePickerRow(label: String, time: LocalTime?, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, modifier = Modifier.weight(1f), fontSize = 14.sp)
        IconButton(onClick = onClick) {
            Icon(Icons.Default.AccessTime, contentDescription = "Pick Time")
        }
        Text(text = time?.toString() ?: "00:00", fontSize = 14.sp)
    }
}
@Composable
fun getPersonaImage(persona: String): Int {
    return when (persona) {
        "Health Devotee" -> R.drawable.persona_health_devotee
        "Mindful Eater" -> R.drawable.persona_mindful_eater
        "Wellness Striver" -> R.drawable.persona_wellness_striver
        "Balance Seeker" -> R.drawable.persona_balance_seeker
        "Health Procrastinator" -> R.drawable.persona_health_procrastinator
        "Food Carefree" -> R.drawable.persona_food_carefree
        else -> R.drawable.ic_launcher_foreground
    }
}
fun getPersonaDescription(persona: String): String {
    return when (persona) {
        "Health Devotee" -> "I’m passionate about healthy eating & health plays a big part in my life. I use social media to follow active lifestyle personalities or get new recipes/exercise ideas. I may even buy superfoods or follow a particular type of diet. I like to think I am super healthy."
        "Mindful Eater" -> "I’m health-conscious and being healthy and eating healthy is important to me. Although health means different things to different people, I make conscious lifestyle decisions about eating based on what I believe healthy means. I look for new recipes and healthy eating information on social media."
        "Wellness Striver" -> "I aspire to be healthy (but struggle sometimes). Healthy eating is hard work! I’ve tried to improve my diet, but always find things that make it difficult to stick with the changes. Sometimes I notice recipe ideas or healthy eating hacks, and if it seems easy enough, I’ll give it a go."
        "Balance Seeker" -> "I try and live a balanced lifestyle, and I think that all foods are okay in moderation. I shouldn’t have to feel guilty about eating a piece of cake now and again. I get all sorts of inspiration from social media like finding out about new restaurants, fun recipes and sometimes healthy eating tips."
        "Health Procrastinator" -> "I’m contemplating healthy eating but it’s not a priority for me right now. I know the basics about what it means to be healthy, but it doesn’t seem relevant to me right now. I have taken a few steps to be healthier but I am not motivated to make it a high priority because I have too many other things going on in my life."
        "Food Carefree" -> "I’m not bothered about healthy eating. I don’t really see the point and I don’t think about it. I don’t really notice healthy eating tips or recipes and I don’t care what I eat."
        else -> ""
    }
}
fun getFoodImageResId(food: String): Int {
    return when (food) {
        "Fruits" -> R.drawable.food_fruit
        "Vegetables" -> R.drawable.food_vegetables
        "Grains" -> R.drawable.food_grains
        "Red Meat" -> R.drawable.food_red_meat
        "Seafood" -> R.drawable.food_seafood
        "Poultry" -> R.drawable.food_poultry
        "Fish" -> R.drawable.food_fish
        "Eggs" -> R.drawable.food_eggs
        "Nuts/Seeds" -> R.drawable.food_nuts_seeds
        else -> R.drawable.ic_launcher_foreground
    }
}
data class UserData(
    val phoneNumber: String,
    val userId: String,
    val foodQualityScore: Int,
    val vegScore: Double,
    val fruitScore: Double,
    val grainScore: Double,
    val wholeGrainScore: Double,
    val meatScore: Double,
    val dairyScore: Double,
    val waterScore: Double,
    val unsaturatedFatScore: Double,
    val sodiumScore: Double,
    val sugarScore: Double,
    val alcoholScore: Double,
    val discretionaryScore: Double,
)
