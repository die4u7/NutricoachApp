package com.fit2081.jiaqi_liu_34422242_a1.viewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fit2081.jiaqi_liu_34422242_a1.data.Repository.loginRepository
import kotlinx.coroutines.launch

class RegisterViewModel(private val repository: loginRepository) : ViewModel() {

    private val _userId = MutableLiveData("")
    val userId: LiveData<String> = _userId

    private val _phoneNumber = MutableLiveData("")
    val phoneNumber: LiveData<String> = _phoneNumber

    private val _password = MutableLiveData("")
    val password: LiveData<String> = _password

    private val _confirmPassword = MutableLiveData("")
    val confirmPassword: LiveData<String> = _confirmPassword

    private val _registerSuccess = MutableLiveData(false)
    val registerSuccess: LiveData<Boolean> = _registerSuccess

    private val _errorMessage = MutableLiveData<String?>(null)
    val errorMessage: LiveData<String?> = _errorMessage

    fun onUserIdChange(newId: String) { _userId.value = newId }
    fun onPhoneNumberChange(newPhone: String) { _phoneNumber.value = newPhone }
    fun onPasswordChange(newPwd: String) { _password.value = newPwd }
    fun onConfirmPasswordChange(confirm: String) { _confirmPassword.value = confirm }

    fun performRegister() {
        viewModelScope.launch {
            if (_password.value != _confirmPassword.value) {
                _errorMessage.postValue("Passwords do not match")
                return@launch
            }
            val validated = repository.validateUser(
                _userId.value?.toIntOrNull() ?: -1,
                _phoneNumber.value ?: ""
            )
            if (validated != null) {
                repository.savePassword(_userId.value!!.toInt(), _password.value!!)
                _registerSuccess.postValue(true)
                _errorMessage.postValue(null)
            } else {
                _errorMessage.postValue("Invalid ID or phone number")
            }
        }
    }
}