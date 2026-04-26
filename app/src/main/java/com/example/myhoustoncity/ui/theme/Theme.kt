package com.example.myhoustoncity.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = GoogleBlue,
    onPrimary = White,
    primaryContainer = GoogleBlueLight,
    onPrimaryContainer = GoogleBlueDark,
    secondary = MediumGray,
    onSecondary = White,
    secondaryContainer = LightGray,
    onSecondaryContainer = DarkGray,
    tertiary = GoogleBlue,
    background = White,
    onBackground = DarkGray,
    surface = White,
    onSurface = DarkGray,
    surfaceVariant = OffWhite,
    onSurfaceVariant = MediumGray,
    outline = LightGray
)

@Composable
fun HoustonCityTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
