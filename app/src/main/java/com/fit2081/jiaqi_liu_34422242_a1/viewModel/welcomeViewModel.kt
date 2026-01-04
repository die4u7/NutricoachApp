package com.fit2081.jiaqi_liu_34422242_a1.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class WelcomeViewModel : ViewModel() {

    private val _navigateToLogin = MutableLiveData(false)
    val navigateToLogin: LiveData<Boolean> = _navigateToLogin

    fun onLoginClicked() {
        _navigateToLogin.value = true
    }

    fun resetNavigation() {
        _navigateToLogin.value = false
    }
}