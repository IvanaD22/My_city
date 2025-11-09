package com.example.mycity.ui


sealed class MyCityDestinations(val route: String) {
    object Category : MyCityScreen("category")

    object RecommendationList : MyCityScreen("recommendation_list")

    object Detail : MyCityScreen("detail")
}