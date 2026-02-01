package com.carthigan.pro.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.carthigan.pro.ui.theme.DarkBackground
import com.carthigan.pro.ui.theme.PathActiveColor
import com.carthigan.pro.ui.theme.PathColor
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onNavigateToDashboard: () -> Unit) {
    val progress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 2000)
        )
        delay(500)
        onNavigateToDashboard()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            val path = Path().apply {
                moveTo(0f, height * 0.3f)
                cubicTo(
                    width * 0.2f, height * 0.3f,
                    width * 0.3f, height * 0.4f,
                    width * 0.5f, height * 0.4f
                )
                cubicTo(
                    width * 0.7f, height * 0.4f,
                    width * 0.8f, height * 0.35f,
                    width, height * 0.45f
                )
            }

            // Draw base path
            drawPath(
                path = path,
                color = PathColor,
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
            )

            // Draw animated active point (simplified for now as a dot moving along the curve idea,
            // or just a static decorative element that matches the design "active" node)
            // For true path animation we need PathMeasure.
            // Here we'll draw the white active node at a specific point for visual fidelity to design.
            
            val activePoint = Offset(width * 0.25f, height * 0.38f) // Approx position based on design
            
            drawCircle(
                color = PathColor,
                radius = 8.dp.toPx(),
                center = activePoint
            )
            drawCircle(
                color = PathActiveColor,
                radius = 4.dp.toPx(),
                center = activePoint
            )

            // Another node
             drawCircle(
                color = PathColor,
                radius = 4.dp.toPx(),
                center = Offset(width * 0.65f, height * 0.38f)
            )
        }

        Text(
            text = "track\nyour habit.",
            color = Color.White.copy(alpha = 0.7f),
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 56.sp,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 32.dp, bottom = 64.dp)
        )
    }
}
