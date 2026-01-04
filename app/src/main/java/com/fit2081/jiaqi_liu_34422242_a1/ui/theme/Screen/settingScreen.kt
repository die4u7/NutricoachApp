package com.fit2081.jiaqi_liu_34422242_a1.ui.theme.Screen

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.fit2081.jiaqi_liu_34422242_a1.data.NutriDatabase
import com.fit2081.jiaqi_liu_34422242_a1.data.factory.settingFactory
import com.fit2081.jiaqi_liu_34422242_a1.viewModel.settingsViewModel

@Composable
fun SettingsScreen(userId: String, navController: NavController, db: NutriDatabase) {
    val viewModel: settingsViewModel = viewModel(
        factory = settingFactory(db.patientDao())
    )

    LaunchedEffect(userId) {
        viewModel.loadPatient(userId.toIntOrNull() ?: -1)
    }

    val patient by viewModel.patient.observeAsState()

    Scaffold(
        bottomBar = {
            BottomNavBar(navController = navController, userId = userId)
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp)
        ) {
            Text("Settings", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(16.dp))

            patient?.let {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Person, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(it.name ?: "Unknown")
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Phone, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(it.phoneNumber)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Badge, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(it.userId.toString())
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Divider()
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    navController.navigate("login") {
                        popUpTo("welcome") { inclusive = true }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Logout, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Logout")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    navController.navigate("clinicianLogin/$userId")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.PersonSearch, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Clinician Login")
            }
        }
    }
}