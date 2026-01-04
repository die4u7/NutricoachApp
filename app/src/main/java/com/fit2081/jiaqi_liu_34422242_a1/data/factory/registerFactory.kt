package com.fit2081.jiaqi_liu_34422242_a1.data.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.fit2081.jiaqi_liu_34422242_a1.data.Repository.loginRepository
import com.fit2081.jiaqi_liu_34422242_a1.viewModel.RegisterViewModel

class RegisterViewModelFactory(private val repository: loginRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RegisterViewModel::class.java)) {
            return RegisterViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
