package com.fit2081.jiaqi_liu_34422242_a1.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fit2081.jiaqi_liu_34422242_a1.data.Repository.loginRepository
import kotlinx.coroutines.launch

class LoginViewModel(private val repository: loginRepository) : ViewModel() {

    private val _userId = MutableLiveData("")
    val userId: LiveData<String> = _userId

    private val _password = MutableLiveData("")
    val password: LiveData<String> = _password

    private val _loginSuccess = MutableLiveData(false)
    val loginSuccess: LiveData<Boolean> = _loginSuccess

    private val _errorMessage = MutableLiveData<String?>(null)
    val errorMessage: LiveData<String?> = _errorMessage

    fun onUserIdChange(newId: String) {
        _userId.value = newId
    }

    fun onPasswordChange(newPassword: String) {
        _password.value = newPassword
    }

    fun performLogin() {
        viewModelScope.launch {
            val success = repository.login(
                _userId.value?.toIntOrNull() ?: -1,
                _password.value ?: ""
            )
            if (success) {
                _loginSuccess.postValue(true)
                _errorMessage.postValue(null)
            } else {
                _errorMessage.postValue("Invalid credentials")
            }
        }
    }
}