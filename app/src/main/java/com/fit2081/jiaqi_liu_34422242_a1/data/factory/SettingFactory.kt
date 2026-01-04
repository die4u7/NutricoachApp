package com.fit2081.jiaqi_liu_34422242_a1.data.factory


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.fit2081.jiaqi_liu_34422242_a1.data.PatientDao
import com.fit2081.jiaqi_liu_34422242_a1.viewModel.settingsViewModel

class settingFactory(private val dao: PatientDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(settingsViewModel::class.java)) {
            return settingsViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}