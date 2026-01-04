package com.fit2081.jiaqi_liu_34422242_a1.data.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.fit2081.jiaqi_liu_34422242_a1.data.network.FruityViceApi
import com.fit2081.jiaqi_liu_34422242_a1.data.NutriCoachTipDao
import com.fit2081.jiaqi_liu_34422242_a1.data.Repository.NutriCoachRepository
import com.fit2081.jiaqi_liu_34422242_a1.viewModel.NutriCoachViewModel

class NutriCoachFactory(
    private val dao: NutriCoachTipDao,
    private val fruityApi: FruityViceApi
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val repository = NutriCoachRepository(dao)
        return NutriCoachViewModel(repository, fruityApi) as T
    }
}
