package com.fit2081.jiaqi_liu_34422242_a1.data.network
sealed interface UiState {
    object Initial : UiState

    object Loading : UiState

    data class Success(val outputText: String) : UiState

    data class Error(val errorMessage: String) : UiState
}