package com.fit2081.jiaqi_liu_34422242_a1.ui.theme.Screen

import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.fit2081.jiaqi_liu_34422242_a1.data.factory.InsightsVMFactory
import com.fit2081.jiaqi_liu_34422242_a1.data.Repository.FoodQualityRepository
import com.fit2081.jiaqi_liu_34422242_a1.viewModel.InsightsViewModel

@Composable
fun InsightsScreen(
    userId: String,
    navController: NavController
) {
    val ctx  = LocalContext.current
    val repo = remember { FoodQualityRepository(ctx) }
    val vm: InsightsViewModel = viewModel(
        factory = InsightsVMFactory(repo, userId)
    )
    val userData by vm.userData.collectAsState()

    Scaffold(
        bottomBar = { InsightsBottomBar(navController, userId) }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when (userData) {
                null -> { CircularProgressIndicator() }
                else -> {
                    val d = userData!!
                    Text("Insights: Food Score", fontWeight = FontWeight.Bold, fontSize = 20.sp)

                    RowItem("Vegetables",           d.vegScore,            10)
                    RowItem("Fruits",               d.fruitScore,          10)
                    RowItem("Grains & Cereals",     d.grainScore,          10)
                    RowItem("Whole Grains",         d.wholeGrainScore,     10)
                    RowItem("Meat & Alternatives",  d.meatScore,           10)
                    RowItem("Dairy",                d.dairyScore,          10)
                    RowItem("Water",                d.waterScore,           5)
                    RowItem("Unsaturated Fats",     d.unsaturatedFatScore, 10)
                    RowItem("Sodium",               d.sodiumScore,         10)
                    RowItem("Sugar",                d.sugarScore,          10)
                    RowItem("Alcohol",              d.alcoholScore,         5)
                    RowItem("Discretionary Foods",  d.discretionaryScore,  10)

                    Divider()
                    RowItem("Total Food Quality Score",
                        d.foodQualityScore.toDouble(), 100)

                    Spacer(Modifier.height(12.dp))

                    Button(
                        onClick = {
                            val shareIntent = Intent().apply {
                                action = Intent.ACTION_SEND
                                putExtra(
                                    Intent.EXTRA_TEXT,
                                    "Here is my NutriTrack score!\n" +
                                            "Total Score: ${d.foodQualityScore}/100\n" +
                                            "Try NutriTrack today!"
                                )
                                type = "text/plain"
                            }
                            ctx.startActivity(
                                Intent.createChooser(shareIntent, "Share your score with")
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6200EE))
                    ) { Text("Share with someone", color = Color.White) }

                    Button(
                        onClick = {
                            navController.navigate("nutricoach/$userId")
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6200EE))
                    ) { Text("Improve my diet!", color = Color.White) }
                }
            }
        }
    }
}

@Composable
fun RowItem(title: String, score: Double, max: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(title, modifier = Modifier.weight(2f))
        LinearProgressIndicator(
            progress = (score / max).toFloat().coerceIn(0f, 1f),
            modifier = Modifier
                .weight(5f)
                .height(8.dp)
                .padding(horizontal = 8.dp),
            color = Color(0xFF6200EE)
        )
        Text(
            "${score.toInt()}/$max",
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.End
        )
    }
}
@Composable
private fun InsightsBottomBar(nav: NavController, userId: String) {
    val currentRoute = nav.currentBackStackEntryAsState().value?.destination?.route
    NavigationBar {
        NavigationBarItem(
            selected = currentRoute?.startsWith("score") == true,
            onClick  = { nav.navigate("score/$userId") },
            icon     = { Icon(Icons.Default.Home, "Home") },
            label    = { Text("Home") }
        )
        NavigationBarItem(
            selected = currentRoute?.startsWith("insights") == true,
            onClick  = { nav.navigate("insights/$userId") },
            icon     = { Icon(Icons.Default.Assessment, "Insights") },
            label    = { Text("Insights") }
        )
        NavigationBarItem(
            selected = currentRoute?.startsWith("nutricoach") == true,
            onClick  = { nav.navigate("nutricoach/$userId") },
            icon     = { Icon(Icons.Default.Favorite, "NutriCoach") },
            label    = { Text("NutriCoach") }
        )
        NavigationBarItem(
            selected = currentRoute?.startsWith("settings") == true,
            onClick  = { nav.navigate("settings/$userId") },
            icon     = { Icon(Icons.Default.Settings, "Settings") },
            label    = { Text("Settings") }
        )
    }

}