package com.fit2081.jiaqi_liu_34422242_a1.ui.theme.Screen
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Login
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ClinicianLoginScreen(navController: NavController, userId: String) {
    var key by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = { BottomNavBar(navController = navController, userId = userId) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Clinician Login", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = key,
                onValueChange = { key = it },
                label = { Text("Clinician Key") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (key.trim() == "dollar-entry-apples") {
                        navController.navigate("clinicianDashboard/$userId")
                    } else {
                        showError = true
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Login, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Clinician Login")
            }

            if (showError) {
                Spacer(modifier = Modifier.height(8.dp))
                Text("Invalid key. Please try again.", color = MaterialTheme.colorScheme.error)
            }
        }
    }
}