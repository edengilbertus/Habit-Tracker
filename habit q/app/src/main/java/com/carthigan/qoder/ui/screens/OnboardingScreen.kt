package com.carthigan.qoder.ui.screens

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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.carthigan.qoder.ui.theme.DarkBackground
import com.carthigan.qoder.ui.theme.QoderTheme
import com.carthigan.qoder.ui.theme.TrackTextGray

@Composable
fun OnboardingScreen(
    onNavigateToHome: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) { onNavigateToHome() }
    ) {
        // Curved path with nodes
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 40.dp)
        ) {
            val width = size.width
            val height = size.height
            
            // Define node positions
            val node1 = Offset(width * 0.25f, height * 0.28f)  // Top left - small dot
            val node2 = Offset(width * 0.45f, height * 0.42f)  // Center - large filled circle
            val node3 = Offset(width * 0.85f, height * 0.45f)  // Right - hollow circle
            
            // Draw the curved path
            val path = Path().apply {
                // Start from small dot
                moveTo(node1.x, node1.y)
                
                // Curve to center node
                cubicTo(
                    node1.x + 60f, node1.y + 100f,  // control point 1
                    node2.x - 80f, node2.y - 60f,   // control point 2
                    node2.x, node2.y                 // end point
                )
                
                // Curve from center to right node
                cubicTo(
                    node2.x + 80f, node2.y + 40f,   // control point 1
                    node3.x - 100f, node3.y - 20f,  // control point 2
                    node3.x, node3.y                 // end point
                )
            }
            
            drawPath(
                path = path,
                color = Color.White.copy(alpha = 0.3f),
                style = Stroke(
                    width = 2.dp.toPx(),
                    cap = StrokeCap.Round
                )
            )
            
            // Draw node 1 - small filled dot (top)
            drawCircle(
                color = Color.White,
                radius = 6.dp.toPx(),
                center = node1
            )
            
            // Draw node 2 - large circle with hollow center (main node)
            drawCircle(
                color = Color.White,
                radius = 28.dp.toPx(),
                center = node2,
                style = Stroke(width = 2.dp.toPx())
            )
            drawCircle(
                color = Color.White,
                radius = 8.dp.toPx(),
                center = node2
            )
            
            // Draw node 3 - hollow circle (right)
            drawCircle(
                color = Color.White.copy(alpha = 0.5f),
                radius = 8.dp.toPx(),
                center = node3,
                style = Stroke(width = 2.dp.toPx())
            )
        }
        
        // Bottom text
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 40.dp, bottom = 120.dp)
        ) {
            Text(
                text = "track",
                style = MaterialTheme.typography.headlineLarge,
                color = TrackTextGray
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "your habit.",
                style = MaterialTheme.typography.displaySmall,
                color = Color.White
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF121212)
@Composable
fun OnboardingScreenPreview() {
    QoderTheme(darkTheme = true) {
        OnboardingScreen()
    }
}
