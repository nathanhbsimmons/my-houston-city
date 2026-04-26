package com.example.myhoustoncity.data

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.myhoustoncity.R
import com.example.myhoustoncity.ui.theme.GoogleBlue
import com.example.myhoustoncity.ui.theme.GoogleGreen
import com.example.myhoustoncity.ui.theme.GoogleRed
import com.example.myhoustoncity.ui.theme.GoogleYellow

enum class PlaceCategory(
    @StringRes val titleRes: Int,
    val icon: ImageVector,
    val color: Color
) {
    COFFEE_SHOPS(R.string.category_coffee, Icons.Filled.LocalCafe, GoogleYellow),
    RESTAURANTS(R.string.category_restaurants, Icons.Filled.Restaurant, GoogleRed),
    KID_FRIENDLY(R.string.category_kid_friendly, Icons.Filled.ChildCare, GoogleBlue),
    PARKS(R.string.category_parks, Icons.Filled.Park, GoogleGreen),
    SHOPPING(R.string.category_shopping, Icons.Filled.ShoppingBag, GoogleRed)
}
