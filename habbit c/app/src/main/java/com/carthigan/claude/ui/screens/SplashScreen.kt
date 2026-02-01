package com.carthigan.claude.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.carthigan.claude.ui.theme.Black
import com.carthigan.claude.ui.theme.GrayDark
import com.carthigan.claude.ui.theme.White

@Composable
fun SplashScreen(
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val pathProgress = remember { Animatable(0f) }
    val dotPulse = remember { Animatable(0.8f) }
    
    LaunchedEffect(Unit) {
        // Animate the path drawing
        pathProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(2000, easing = FastOutSlowInEasing)
        )
    }
    
    LaunchedEffect(Unit) {
        // Pulse animation for center dot
        dotPulse.animateTo(
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(1000),
                repeatMode = RepeatMode.Reverse
            )
        )
    }
    
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Black)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) { onDismiss() }
    ) {
        // Curved path with dots
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 48.dp)
        ) {
            val width = size.width
            val height = size.height
            val centerY = height * 0.35f
            
            // Define the curved path points
            val startX = width * 0.25f
            val startY = centerY - 80.dp.toPx()
            
            val midX = width * 0.5f
            val midY = centerY
            
            val endX = width * 0.85f
            val endY = centerY + 40.dp.toPx()
            
            // Draw the curved path
            val path = Path().apply {
                moveTo(startX, startY)
                
                // First curve going down and around
                cubicTo(
                    startX + 20.dp.toPx(), startY + 60.dp.toPx(),
                    midX - 60.dp.toPx(), midY + 80.dp.toPx(),
                    midX - 30.dp.toPx(), midY + 60.dp.toPx()
                )
                
                // Continue curve up and around the circle
                cubicTo(
                    midX - 10.dp.toPx(), midY + 40.dp.toPx(),
                    midX + 40.dp.toPx(), midY - 40.dp.toPx(),
                    midX + 60.dp.toPx(), midY
                )
                
                // Final curve going to the end
                cubicTo(
                    midX + 80.dp.toPx(), midY + 40.dp.toPx(),
                    endX - 40.dp.toPx(), endY - 20.dp.toPx(),
                    endX, endY
                )
            }
            
            drawPath(
                path = path,
                color = GrayDark.copy(alpha = 0.6f * pathProgress.value),
                style = Stroke(
                    width = 1.5.dp.toPx(),
                    cap = StrokeCap.Round
                )
            )
            
            // Small dot at start of path
            if (pathProgress.value > 0.1f) {
                drawCircle(
                    color = GrayDark,
                    radius = 4.dp.toPx(),
                    center = Offset(startX, startY)
                )
            }
            
            // Center circle with ring
            val circleCenter = Offset(midX, midY)
            val circleRadius = 28.dp.toPx()
            
            // Outer ring
            drawCircle(
                color = GrayDark.copy(alpha = 0.8f),
                radius = circleRadius,
                center = circleCenter,
                style = Stroke(width = 1.5.dp.toPx())
            )
            
            // Inner dot with pulse animation
            drawCircle(
                color = White,
                radius = 6.dp.toPx() * dotPulse.value,
                center = circleCenter
            )
            
            // Small dot at end of path
            if (pathProgress.value > 0.8f) {
                drawCircle(
                    color = GrayDark.copy(alpha = pathProgress.value),
                    radius = 4.dp.toPx(),
                    center = Offset(endX, endY)
                )
            }
        }
        
        // Text at bottom
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 32.dp, bottom = 120.dp)
        ) {
            Text(
                text = "track",
                fontSize = 32.sp,
                fontWeight = FontWeight.Light,
                fontStyle = FontStyle.Italic,
                color = GrayDark,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "your habit.",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = White,
                letterSpacing = 0.sp
            )
        }
    }
}
