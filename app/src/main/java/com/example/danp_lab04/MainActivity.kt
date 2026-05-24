package com.example.danp_lab04

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.example.danp_lab04.navigation.AppNavigation
import com.example.danp_lab04.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var currentTheme by remember { mutableStateOf(AppThemeMode.PURPLE) }
            
            ModularStoreTheme(themeMode = currentTheme) {
                AppNavigation { themeName ->
                    currentTheme = when(themeName) {
                        "BLUE" -> AppThemeMode.BLUE
                        "GREEN" -> AppThemeMode.GREEN
                        "ORANGE" -> AppThemeMode.ORANGE
                        else -> AppThemeMode.PURPLE
                    }
                }
            }
        }
    }
}
