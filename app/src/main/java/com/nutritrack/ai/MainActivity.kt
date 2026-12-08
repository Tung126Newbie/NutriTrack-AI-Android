package com.nutritrack.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.nutritrack.ai.ui.screens.DashboardScreen
import com.nutritrack.ai.ui.theme.NutriTrackAITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NutriTrackAITheme {
                DashboardScreen()
            }
        }
    }
}
