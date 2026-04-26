package com.example.myhoustoncity.data

data class HoustonUiState(
    val selectedCategory: PlaceCategory = PlaceCategory.COFFEE_SHOPS,
    val selectedPlace: Place? = null,
    val isShowingPlaceDetail: Boolean = false
)
