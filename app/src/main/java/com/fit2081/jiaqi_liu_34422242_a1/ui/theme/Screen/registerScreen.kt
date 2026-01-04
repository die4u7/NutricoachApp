package com.fit2081.jiaqi_liu_34422242_a1.ui.theme.Screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.fit2081.jiaqi_liu_34422242_a1.data.NutriDatabase
import com.fit2081.jiaqi_liu_34422242_a1.data.Repository.loginRepository
import com.fit2081.jiaqi_liu_34422242_a1.data.factory.RegisterViewModelFactory
import com.fit2081.jiaqi_liu_34422242_a1.viewModel.RegisterViewModel

@Composable
fun registerScreen(navController: NavController, db: NutriDatabase) {
    val repository = loginRepository(db.patientDao())
    val viewModel: RegisterViewModel = viewModel(
        factory = RegisterViewModelFactory(repository)
    )

    val userId by viewModel.userId.observeAsState("")
    val phoneNumber by viewModel.phoneNumber.observeAsState("")
    val password by viewModel.password.observeAsState("")
    val confirmPassword by viewModel.confirmPassword.observeAsState("")
    val registerSuccess by viewModel.registerSuccess.observeAsState(false)
    val errorMessage by viewModel.errorMessage.observeAsState()

    if (registerSuccess) {
        LaunchedEffect(Unit) {
            navController.popBackStack()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Register", fontSize = 24.sp)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = userId,
            onValueChange = { viewModel.onUserIdChange(it) },
            label = { Text("My ID") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = phoneNumber,
            onValueChange = { viewModel.onPhoneNumberChange(it) },
            label = { Text("Phone Number") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { viewModel.onPasswordChange(it) },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { viewModel.onConfirmPasswordChange(it) },
            label = { Text("Confirm Password") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { viewModel.performRegister() }) {
            Text("Register")
        }

        errorMessage?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Text(it, color = Color.Red)
        }
    }
}
