package com.carthigan.opus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.carthigan.opus.ui.theme.OpusTheme
import com.carthigan.opus.ui.screens.HabitScreen
import com.carthigan.opus.ui.screens.SplashScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OpusTheme {
                var currentScreen by remember { mutableStateOf("splash") }
                
                Surface(modifier = Modifier.fillMaxSize()) {
                    when (currentScreen) {
                        "splash" -> SplashScreen(onContinue = { currentScreen = "habit" })
                        "habit" -> HabitScreen()
                    }
                }
            }
        }
    }
}