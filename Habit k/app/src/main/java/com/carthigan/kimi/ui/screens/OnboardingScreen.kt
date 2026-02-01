package com.carthigan.kimi.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlin.math.pow

@Composable
fun OnboardingScreen(
    onGetStarted: () -> Unit
) {
    val animationProgress = remember { Animatable(0f) }
    
    LaunchedEffect(Unit) {
        delay(300)
        animationProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 2000)
        )
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A1A))
            .clickable { onGetStarted() }
    ) {
        // Animated line with dots
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawBehind {
                    val width = size.width
                    val height = size.height
                    
                    // Define points for the curved path
                    val points = listOf(
                        Offset(width * 0.1f, height * 0.25f),
                        Offset(width * 0.3f, height * 0.35f),
                        Offset(width * 0.5f, height * 0.30f),
                        Offset(width * 0.7f, height * 0.40f),
                        Offset(width * 0.9f, height * 0.45f)
                    )
                    
                    // Draw the curved path
                    val pathLength = points.size - 1
                    val animatedSegments = animationProgress.value * pathLength
                    
                    for (i in 0 until points.size - 1) {
                        val start = points[i]
                        val end = points[i + 1]
                        
                        val segmentProgress = when {
                            animatedSegments >= i + 1 -> 1f
                            animatedSegments < i -> 0f
                            else -> animatedSegments - i
                        }
                        
                        if (segmentProgress > 0f) {
                            val currentEnd = Offset(
                                start.x + (end.x - start.x) * segmentProgress,
                                start.y + (end.y - start.y) * segmentProgress
                            )
                            
                            // Draw curved line segment
                            drawLine(
                                color = Color.White.copy(alpha = 0.6f),
                                start = start,
                                end = currentEnd,
                                strokeWidth = 2f,
                                cap = StrokeCap.Round
                            )
                        }
                    }
                    
                    // Draw dots at each point
                    points.forEachIndexed { index, point ->
                        val dotProgress = (animationProgress.value * points.size - index).coerceIn(0f, 1f)
                        if (dotProgress > 0f) {
                            val radius = 4f + 4f * dotProgress
                            val alpha = 0.4f + 0.6f * dotProgress
                            
                            // Outer glow
                            drawCircle(
                                color = Color.White.copy(alpha = alpha * 0.3f),
                                radius = radius * 2f,
                                center = point
                            )
                            
                            // Main dot
                            drawCircle(
                                color = Color.White.copy(alpha = alpha),
                                radius = radius,
                                center = point
                            )
                        }
                    }
                    
                    // Draw the main animated circle
                    val mainCircleIndex = (animatedSegments).toInt().coerceIn(0, points.size - 2)
                    val mainCircleProgress = animatedSegments - mainCircleIndex
                    
                    if (mainCircleIndex < points.size - 1 && animationProgress.value > 0f) {
                        val start = points[mainCircleIndex]
                        val end = points[mainCircleIndex + 1]
                        
                        val currentPos = Offset(
                            start.x + (end.x - start.x) * mainCircleProgress,
                            start.y + (end.y - start.y) * mainCircleProgress
                        )
                        
                        // Outer ring
                        drawCircle(
                            color = Color.White.copy(alpha = 0.3f),
                            radius = 20f,
                            center = currentPos
                        )
                        
                        // Inner filled circle
                        drawCircle(
                            color = Color.White,
                            radius = 8f,
                            center = currentPos
                        )
                    }
                }
        )
        
        // Text content at bottom
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 32.dp, bottom = 80.dp)
        ) {
            Text(
                text = "track",
                style = TextStyle(
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Light,
                    color = Color.Gray
                )
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "your habit.",
                style = TextStyle(
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            )
        }
    }
}

@Preview
@Composable
fun OnboardingScreenPreview() {
    OnboardingScreen(onGetStarted = {})
}