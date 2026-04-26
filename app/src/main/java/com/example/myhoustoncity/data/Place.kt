package com.example.myhoustoncity.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Place(
    val id: Int,
    @StringRes val nameRes: Int,
    @StringRes val descriptionRes: Int,
    @StringRes val addressRes: Int,
    val category: PlaceCategory,
    @DrawableRes val imageRes: Int
)
