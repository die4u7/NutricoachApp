package com.fit2081.jiaqi_liu_34422242_a1.ui.theme.Screen

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun BottomNavBar(navController: NavController, userId: String) {
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    NavigationBar {
        NavigationBarItem(
            selected = currentRoute?.startsWith("score") == true,
            onClick = { navController.navigate("score/$userId") },
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") }
        )
        NavigationBarItem(
            selected = currentRoute?.startsWith("insights") == true,
            onClick = { navController.navigate("insights/$userId") },
            icon = { Icon(Icons.Default.Assessment, contentDescription = "Insights") },
            label = { Text("Insights") }
        )
        NavigationBarItem(
            selected = currentRoute?.startsWith("nutricoach") == true,
            onClick = { navController.navigate("nutricoach/$userId") },
            icon = { Icon(Icons.Default.Favorite, contentDescription = "NutriCoach") },
            label = { Text("NutriCoach") }
        )
        NavigationBarItem(
            selected = currentRoute?.startsWith("settings") == true,
            onClick = { navController.navigate("settings/$userId") },
            icon = { Icon(Icons.Default.Settings, contentDescription = "Settings") },
            label = { Text("Settings") }
        )
    }
}