package com.example.mycity.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MyCityViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(MyCityUiState())
    val uiState: StateFlow<MyCityUiState> = _uiState.asStateFlow()

    init {
        initializeUiState()
    }

    private fun initializeUiState() {
        val categories = LocalMyCityDataProvider.getCategories()
        _uiState.value = MyCityUiState(
            categoryList = categories
        )
    }
    fun selectCategory(categoryResourceId: Int) {
        val recommendations = LocalMyCityDataProvider.getRecommendationsByCategory(categoryResourceId)
        _uiState.value = _uiState.value.copy(
            currentCategory = categoryResourceId,
            currentRecommendations = recommendations,
            currentRecommendation = recommendations.firstOrNull()
        )
    }

    fun selectRecommendation(recommendationId: Int) {
        val selectedRecommendation = LocalMyCityDataProvider.allRecommendations.find {
            it.id == recommendationId
        }
        _uiState.value = _uiState.value.copy(
            currentRecommendation = selectedRecommendation
        )
    }
}
