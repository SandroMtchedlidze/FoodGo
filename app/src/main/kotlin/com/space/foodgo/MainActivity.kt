package com.space.foodgo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.space.foodgo.navigator.FoodGoContainer
import com.space.presentation.screen.MenuScreen
import com.space.ui.theme.FoodGoAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FoodGoAppTheme {
                FoodGoContainer()
            }
        }
    }
}