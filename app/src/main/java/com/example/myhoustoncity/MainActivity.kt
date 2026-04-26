package com.example.myhoustoncity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.ui.Modifier
import com.example.myhoustoncity.ui.theme.HoustonCityTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HoustonCityTheme {
                val windowSize = calculateWindowSizeClass(this)
                Surface(modifier = Modifier.fillMaxSize()) {
                    HoustonCityApp(windowSize = windowSize.widthSizeClass)
                }
            }
        }
    }
}
