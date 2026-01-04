package com.fit2081.jiaqi_liu_34422242_a1.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fit2081.jiaqi_liu_34422242_a1.data.network.FruityViceApi
import com.fit2081.jiaqi_liu_34422242_a1.data.network.FruityViceDto
import com.fit2081.jiaqi_liu_34422242_a1.data.network.GeminiContent
import com.fit2081.jiaqi_liu_34422242_a1.data.network.GeminiPart
import com.fit2081.jiaqi_liu_34422242_a1.data.network.GeminiRequest
import com.fit2081.jiaqi_liu_34422242_a1.data.NutriCoachTip
import com.fit2081.jiaqi_liu_34422242_a1.data.Repository.NutriCoachRepository
import com.fit2081.jiaqi_liu_34422242_a1.data.network.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import com.fit2081.jiaqi_liu_34422242_a1.data.network.UiState
import com.fit2081.jiaqi_liu_34422242_a1.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.asStateFlow

class NutriCoachViewModel(
    private val repository: NutriCoachRepository,
    private val fruityApi: FruityViceApi
) : ViewModel() {
    // ...

    private val _uiState = MutableStateFlow<UiState>(UiState.Initial)
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    private val _tips = MutableStateFlow<List<NutriCoachTip>>(emptyList())
    val tips: StateFlow<List<NutriCoachTip>> = _tips.asStateFlow()

    private val _fruitInfo = MutableStateFlow<FruityViceDto?>(null)
    val fruitInfo: StateFlow<FruityViceDto?> = _fruitInfo.asStateFlow()

    fun generateMotivationalMessageWithAI(fruit: String) {
        _uiState.value = UiState.Loading

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val prompt =
                    "Generate a short encouraging message to help someone improve their fruit intake. Mention $fruit."
                val request = GeminiRequest(
                    contents = listOf(
                        GeminiContent(parts = listOf(GeminiPart(prompt)))
                    )
                )

                val response = RetrofitInstance.geminiApi.generateMessage(
                    BuildConfig.GENAI_API_KEY,
                    request
                )

                val message = response.candidates.firstOrNull()
                    ?.content?.parts?.firstOrNull()?.text

                if (!message.isNullOrBlank()) {
                    saveTip(message)
                    _uiState.value = UiState.Success(message)
                } else {
                    _uiState.value = UiState.Error("Empty response from Gemini API.")
                }

            } catch (e: Exception) {
                val errorMessage = when (e) {
                    is HttpException -> e.response()?.errorBody()?.string() ?: "HTTP ${e.code()}"
                    else -> e.localizedMessage ?: "Unexpected error occurred"
                }
                _uiState.value = UiState.Error(errorMessage)
            }
        }
    }

    fun loadTips() {
        viewModelScope.launch {
            repository.getAllTips().collect { tipsList ->
                _tips.value = tipsList
            }
        }
    }

    private fun saveTip(message: String) {
        viewModelScope.launch {
            repository.insertTip(NutriCoachTip(message = message))
        }
    }

    fun getFruitInfo(name: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                _fruitInfo.value = fruityApi.getFruitInfo(name)
            } catch (e: Exception) {
                _fruitInfo.value = null
            }
        }
    }
}