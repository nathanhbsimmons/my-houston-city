package com.example.myhoustoncity.ui

import androidx.lifecycle.ViewModel
import com.example.myhoustoncity.data.HoustonUiState
import com.example.myhoustoncity.data.Place
import com.example.myhoustoncity.data.PlaceCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HoustonViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(HoustonUiState())
    val uiState: StateFlow<HoustonUiState> = _uiState.asStateFlow()

    fun selectCategory(category: PlaceCategory) {
        _uiState.update { currentState ->
            currentState.copy(
                selectedCategory = category,
                selectedPlace = null,
                isShowingPlaceDetail = false
            )
        }
    }

    fun selectPlace(place: Place) {
        _uiState.update { currentState ->
            currentState.copy(
                selectedPlace = place,
                isShowingPlaceDetail = true
            )
        }
    }

    fun clearSelection() {
        _uiState.update { currentState ->
            currentState.copy(
                selectedCategory = null,
                selectedPlace = null,
                isShowingPlaceDetail = false
            )
        }
    }

    fun navigateBackToList() {
        _uiState.update { currentState ->
            currentState.copy(
                selectedPlace = null,
                isShowingPlaceDetail = false
            )
        }
    }

}
