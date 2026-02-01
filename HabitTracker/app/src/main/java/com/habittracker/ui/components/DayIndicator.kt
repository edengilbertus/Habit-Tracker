package com.habittracker.ui.components

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.habittracker.data.DayProgress
import com.habittracker.ui.theme.DayActive
import com.habittracker.ui.theme.DayInactive
import com.habittracker.ui.theme.DayTextActive
import com.habittracker.ui.theme.DayTextInactive
import com.habittracker.ui.theme.MonthTextGray

@Composable
fun DayIndicator(
    dayProgress: DayProgress,
    modifier: Modifier = Modifier,
    animationDelay: Int = 0
) {
    var isVisible by remember { mutableStateOf(false) }
    
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(animationDelay.toLong())
        isVisible = true
    }
    
    val scale by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0.6f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "day_scale"
    )
    
    val alpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(300),
        label = "day_alpha"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                this.alpha = alpha
            }
    ) {
        // Day number circle
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(
                    if (dayProgress.isCompleted) DayActive else DayInactive
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = dayProgress.dayNumber.toString(),
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (dayProgress.isCompleted) DayTextActive else DayTextInactive
            )
        }
        
        // Day label (M, T, W, etc.)
        Text(
            text = dayProgress.dayLabel,
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            color = MonthTextGray
        )
    }
}

@Composable
fun WeekProgressRow(
    weeklyProgress: List<DayProgress>,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
    ) {
        weeklyProgress.forEachIndexed { index, dayProgress ->
            DayIndicator(
                dayProgress = dayProgress,
                animationDelay = index * 50
            )
        }
    }
}