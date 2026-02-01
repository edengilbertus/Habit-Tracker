package com.carthigan.opus.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.carthigan.opus.ui.theme.BlackBg

import androidx.compose.foundation.clickable

@Composable
fun SplashScreen(onContinue: () -> Unit = {}) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BlackBg)
            .clickable { onContinue() }
            .padding(40.dp)
    ) {
        // Organic path graphic
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height
            
            val path = Path().apply {
                moveTo(0f, height * 0.3f)
                cubicTo(
                    width * 0.3f, height * 0.3f,
                    width * 0.2f, height * 0.45f,
                    width * 0.5f, height * 0.4f
                )
                cubicTo(
                    width * 0.8f, height * 0.35f,
                    width * 0.7f, height * 0.55f,
                    width * 1.2f, height * 0.5f
                )
            }
            
            drawPath(
                path = path,
                color = Color.White.copy(alpha = 0.5f),
                style = Stroke(width = 2.dp.toPx())
            )
            
            // Draw small circles on the path nodes as seen in design
            drawCircle(
                color = Color.White,
                radius = 4.dp.toPx(),
                center = androidx.compose.ui.geometry.Offset(width * 0.15f, height * 0.31f)
            )
            
            // Highlighted node
            drawCircle(
                color = Color.White,
                radius = 12.dp.toPx(),
                center = androidx.compose.ui.geometry.Offset(width * 0.25f, height * 0.42f)
            )
            drawCircle(
                color = BlackBg,
                radius = 6.dp.toPx(),
                center = androidx.compose.ui.geometry.Offset(width * 0.25f, height * 0.42f)
            )
            drawCircle(
                color = Color.White,
                radius = 3.dp.toPx(),
                center = androidx.compose.ui.geometry.Offset(width * 0.25f, height * 0.42f)
            )

            drawCircle(
                color = Color.White.copy(alpha = 0.5f),
                radius = 4.dp.toPx(),
                center = androidx.compose.ui.geometry.Offset(width * 0.65f, height * 0.43f),
                style = Stroke(width = 1.dp.toPx())
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(bottom = 60.dp)
        ) {
            Text(
                text = "track",
                color = Color.Gray,
                fontSize = 32.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = "your habit.",
                color = Color.White,
                fontSize = 38.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
