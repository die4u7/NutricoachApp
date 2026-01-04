package com.fit2081.jiaqi_liu_34422242_a1.viewModel


import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fit2081.jiaqi_liu_34422242_a1.ui.theme.Screen.UserData
import com.fit2081.jiaqi_liu_34422242_a1.data.Repository.FoodQualityRepository
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FoodQualityViewModel(
    private val repository: FoodQualityRepository,
    private val userId: String,
) : ViewModel() {

    val userData: StateFlow<UserData?> = repository.userData

    init {
        Log.d("FQV","VM init, id=$userId")
        viewModelScope.launch {
            repository.loadUserData(userId)
        }
    }
}