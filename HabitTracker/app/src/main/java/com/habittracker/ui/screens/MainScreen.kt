package com.habittracker.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.unit.dp
import com.habittracker.data.SampleData
import com.habittracker.ui.components.AddButton
import com.habittracker.ui.components.BottomNavBar
import com.habittracker.ui.components.HabitCard
import com.habittracker.ui.theme.LightBackground

@Composable
fun MainScreen(
    modifier: Modifier = Modifier
) {
    var currentRoute by remember { mutableStateOf("home") }
    val habits = SampleData.habits
    
    // Entrance animation
    val enterTransition = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        enterTransition.animateTo(
            targetValue = 1f,
            animationSpec = tween(600, easing = FastOutSlowInEasing)
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(LightBackground)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Top bar with add button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 48.dp, end = 16.dp)
            ) {
                AddButton(
                    onClick = { /* Add new habit */ },
                    modifier = Modifier.align(Alignment.TopEnd)
                )
            }

            // Habit list with staggered entrance animation
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(top = 24.dp),
                verticalArrangement = Arrangement.spacedBy(40.dp)
            ) {
                itemsIndexed(habits) { index, habit ->
                    val itemDelay = index * 100
                    val itemAlpha by animateFloatAsState(
                        targetValue = enterTransition.value,
                        animationSpec = tween(
                            durationMillis = 500,
                            delayMillis = itemDelay,
                            easing = FastOutSlowInEasing
                        ),
                        label = "item_alpha_$index"
                    )
                    
                    val itemOffset by animateFloatAsState(
                        targetValue = if (enterTransition.value > 0.5f) 0f else 50f,
                        animationSpec = tween(
                            durationMillis = 500,
                            delayMillis = itemDelay,
                            easing = FastOutSlowInEasing
                        ),
                        label = "item_offset_$index"
                    )
                    
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .offset(y = itemOffset.dp)
                            .alpha(itemAlpha)
                    ) {
                        HabitCard(habit = habit)
                    }
                }
                
                // Add some bottom padding
                item {
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }

            // Bottom navigation with fade in
            AnimatedVisibility(
                visible = enterTransition.value > 0.5f,
                enter = fadeIn(tween(400)) + slideInVertically(tween(400)) { it / 2 }
            ) {
                BottomNavBar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        currentRoute = route
                    }
                )
            }
        }
    }
}