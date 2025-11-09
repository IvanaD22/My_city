package com.example.mycity.ui

import com.example.mycity.model.MyCity

data class MyCityUiState(
    val categoryList: List<Int> = emptyList(),
    val currentRecommendations: List<MyCity> = emptyList(),
    val currentRecommendation: MyCity? = null,
    val currentCategory: Int? = null
)