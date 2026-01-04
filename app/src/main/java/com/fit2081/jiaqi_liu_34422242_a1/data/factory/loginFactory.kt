package com.fit2081.jiaqi_liu_34422242_a1.data.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.fit2081.jiaqi_liu_34422242_a1.data.Repository.loginRepository
import com.fit2081.jiaqi_liu_34422242_a1.viewModel.LoginViewModel

class LoginViewModelFactory(private val repository: loginRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
            return LoginViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}