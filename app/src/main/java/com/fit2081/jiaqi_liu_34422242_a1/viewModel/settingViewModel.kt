package com.fit2081.jiaqi_liu_34422242_a1.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fit2081.jiaqi_liu_34422242_a1.data.PatientDao
import com.fit2081.jiaqi_liu_34422242_a1.data.patient
import kotlinx.coroutines.launch

class settingsViewModel(private val patientDao: PatientDao) : ViewModel() {

    private val _patient = MutableLiveData<patient?>(null)
    val patient: LiveData<patient?> = _patient

    fun loadPatient(userId: Int) {
        viewModelScope.launch {
            _patient.postValue(patientDao.getPatientById(userId))
        }
    }
}