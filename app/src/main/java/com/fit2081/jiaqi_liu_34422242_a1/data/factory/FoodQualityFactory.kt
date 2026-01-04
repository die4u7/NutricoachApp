package com.fit2081.jiaqi_liu_34422242_a1.data.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.fit2081.jiaqi_liu_34422242_a1.data.Repository.FoodQualityRepository
import com.fit2081.jiaqi_liu_34422242_a1.viewModel.FoodQualityViewModel

class FoodQualityVMFactory(
    private val repo: FoodQualityRepository,
    private val userId: String,
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return FoodQualityViewModel(repo, userId) as T
    }
}