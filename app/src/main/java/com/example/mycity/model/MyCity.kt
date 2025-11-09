package com.example.mycity.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class MyCity(
    val id: Int,
    @StringRes val categoryResourceId: Int,
    @StringRes val titleResourceId: Int,
    @StringRes val subtitleResourceId: Int,
    @DrawableRes val imageResourceId: Int,
    @DrawableRes val myCityImageBanner: Int,
    @StringRes val myCityDetails: Int
)
