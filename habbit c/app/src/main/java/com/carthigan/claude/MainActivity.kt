package com.carthigan.claude

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.carthigan.claude.ui.HabitViewModel
import com.carthigan.claude.ui.screens.HomeScreen
import com.carthigan.claude.ui.screens.SplashScreen
import com.carthigan.claude.ui.theme.ClaudeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: HabitViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsState()
            
            ClaudeTheme(darkTheme = uiState.showSplash) {
                AnimatedVisibility(
                    visible = uiState.showSplash,
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    SplashScreen(
                        onDismiss = { viewModel.dismissSplash() },
                        modifier = Modifier.fillMaxSize()
                    )
                }
                
                AnimatedVisibility(
                    visible = !uiState.showSplash,
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    HomeScreen(
                        habits = uiState.habits,
                        onAddHabit = { viewModel.addHabit(it) },
                        onToggleDay = { habitId, date ->
                            viewModel.toggleHabitCompletion(habitId, date)
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}