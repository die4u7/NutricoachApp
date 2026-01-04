package com.fit2081.jiaqi_liu_34422242_a1.viewModel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fit2081.jiaqi_liu_34422242_a1.data.Repository.FoodQualityRepository
import kotlinx.coroutines.launch

class InsightsViewModel(
    private val repo: FoodQualityRepository,
    private val userId: String
) : ViewModel() {

    val userData = repo.userData

    init {
        viewModelScope.launch {
            repo.loadUserData(userId)
        }
    }
}