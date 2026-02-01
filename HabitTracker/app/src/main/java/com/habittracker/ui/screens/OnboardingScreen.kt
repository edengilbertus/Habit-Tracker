package com.habittracker.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.habittracker.ui.theme.DarkBackground
import com.habittracker.ui.theme.TrackTextGray
import kotlinx.coroutines.delay
import kotlin.math.pow

@Composable
fun OnboardingScreen(
    onGetStarted: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "path_animation")
    
    // Animate the path progress
    val pathProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "path_progress"
    )
    
    // Animate dot positions along the path with staggered delays
    val dot1Progress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "dot1_progress"
    )
    
    val dot2Progress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3500, delayMillis = 600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "dot2_progress"
    )
    
    val dot3Progress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3500, delayMillis = 1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "dot3_progress"
    )
    
    // Text animations
    val textAlpha by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "text_alpha"
    )

    // Auto navigate after delay
    LaunchedEffect(Unit) {
        delay(4500)
        onGetStarted()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(horizontal = 32.dp)
    ) {
        // Animated Path Canvas
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(420.dp)
                .padding(top = 100.dp)
                .align(Alignment.TopCenter)
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val width = size.width
                val height = size.height
                
                // Define the path points matching the design curve
                // Creating a smooth S-curve path
                val startPoint = Offset(width * 0.08f, height * 0.05f)
                val controlPoint1 = Offset(width * 0.6f, height * 0.0f)
                val midPoint1 = Offset(width * 0.25f, height * 0.35f)
                val controlPoint2 = Offset(width * 0.0f, height * 0.45f)
                val midPoint2 = Offset(width * 0.65f, height * 0.4f)
                val controlPoint3 = Offset(width * 0.9f, height * 0.35f)
                val endPoint = Offset(width * 0.92f, height * 0.75f)
                
                // Draw the full path (subtle background line)
                drawSmoothPath(
                    points = listOf(startPoint, midPoint1, midPoint2, endPoint),
                    controlPoints = listOf(controlPoint1, controlPoint2, controlPoint3),
                    progress = 1f,
                    color = Color.White.copy(alpha = 0.12f),
                    strokeWidth = 2f
                )
                
                // Draw animated path
                drawSmoothPath(
                    points = listOf(startPoint, midPoint1, midPoint2, endPoint),
                    controlPoints = listOf(controlPoint1, controlPoint2, controlPoint3),
                    progress = pathProgress,
                    color = Color.White,
                    strokeWidth = 2.5f
                )
                
                // Draw animated dots along the path
                val allPoints = listOf(startPoint, midPoint1, midPoint2, endPoint)
                val allControls = listOf(controlPoint1, controlPoint2, controlPoint3)
                
                // Dot 1 - small trailing dot
                if (dot1Progress > 0.02f) {
                    val dot1Pos = calculateSmoothPathPoint(
                        dot1Progress.coerceIn(0.001f, 0.999f),
                        allPoints,
                        allControls
                    )
                    drawCircle(
                        color = Color.White.copy(alpha = 0.7f),
                        radius = 5f,
                        center = dot1Pos
                    )
                }
                
                // Dot 2 - main dot with glow effect
                if (dot2Progress > 0.02f) {
                    val dot2Pos = calculateSmoothPathPoint(
                        dot2Progress.coerceIn(0.001f, 0.999f),
                        allPoints,
                        allControls
                    )
                    // Outer glow
                    drawCircle(
                        color = Color.White.copy(alpha = 0.15f),
                        radius = 24f,
                        center = dot2Pos
                    )
                    // Middle glow
                    drawCircle(
                        color = Color.White.copy(alpha = 0.3f),
                        radius = 14f,
                        center = dot2Pos
                    )
                    // Core dot
                    drawCircle(
                        color = Color.White,
                        radius = 7f,
                        center = dot2Pos
                    )
                }
                
                // Dot 3 - small leading dot
                if (dot3Progress > 0.02f) {
                    val dot3Pos = calculateSmoothPathPoint(
                        dot3Progress.coerceIn(0.001f, 0.999f),
                        allPoints,
                        allControls
                    )
                    drawCircle(
                        color = Color.White.copy(alpha = 0.5f),
                        radius = 4f,
                        center = dot3Pos
                    )
                }
            }
        }
        
        // Title text at bottom with fade animation
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(bottom = 100.dp)
        ) {
            Text(
                text = "track",
                fontSize = 52.sp,
                fontWeight = FontWeight.SemiBold,
                color = TrackTextGray.copy(alpha = textAlpha),
                letterSpacing = (-1.5).sp
            )
            Text(
                text = "your habit.",
                fontSize = 52.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                letterSpacing = (-1.5).sp
            )
        }
    }
}

private fun DrawScope.drawSmoothPath(
    points: List<Offset>,
    controlPoints: List<Offset>,
    progress: Float,
    color: Color,
    strokeWidth: Float
) {
    if (points.size < 2 || progress <= 0f) return
    
    val path = androidx.compose.ui.graphics.Path()
    path.moveTo(points[0].x, points[0].y)
    
    // Build the complete path with cubic bezier curves
    for (i in 0 until points.size - 1) {
        val start = points[i]
        val end = points[i + 1]
        val control = controlPoints.getOrNull(i) ?: Offset(
            (start.x + end.x) / 2f,
            (start.y + end.y) / 2f
        )
        
        // Calculate control points for smooth curve
        val cp1 = Offset(
            start.x + (control.x - start.x) * 0.5f,
            start.y + (control.y - start.y) * 0.5f
        )
        val cp2 = Offset(
            end.x - (end.x - control.x) * 0.5f,
            end.y - (end.y - control.y) * 0.5f
        )
        
        path.cubicTo(cp1.x, cp1.y, cp2.x, cp2.y, end.x, end.y)
    }
    
    // Draw partial path based on progress
    val measure = androidx.compose.ui.graphics.PathMeasure().apply {
        setPath(path, false)
    }
    val length = measure.length
    val partialPath = androidx.compose.ui.graphics.Path()
    measure.getSegment(0f, length * progress, partialPath, true)
    
    drawPath(
        path = partialPath,
        color = color,
        style = androidx.compose.ui.graphics.drawscope.Stroke(
            width = strokeWidth,
            cap = StrokeCap.Round
        )
    )
}

private fun calculateSmoothPathPoint(
    t: Float,
    points: List<Offset>,
    controlPoints: List<Offset>
): Offset {
    // Map t (0-1) to the appropriate segment
    val numSegments = points.size - 1
    val segmentT = t * numSegments
    val segmentIndex = segmentT.toInt().coerceIn(0, numSegments - 1)
    val localT = (segmentT - segmentIndex).coerceIn(0f, 1f)
    
    val start = points[segmentIndex]
    val end = points[segmentIndex + 1]
    val control = controlPoints.getOrNull(segmentIndex) ?: Offset(
        (start.x + end.x) / 2f,
        (start.y + end.y) / 2f
    )
    
    // Calculate control points
    val cp1 = Offset(
        start.x + (control.x - start.x) * 0.5f,
        start.y + (control.y - start.y) * 0.5f
    )
    val cp2 = Offset(
        end.x - (end.x - control.x) * 0.5f,
        end.y - (end.y - control.y) * 0.5f
    )
    
    // Cubic bezier formula
    val invT = 1 - localT
    return Offset(
        x = invT.pow(3) * start.x +
            3 * invT.pow(2) * localT * cp1.x +
            3 * invT * localT.pow(2) * cp2.x +
            localT.pow(3) * end.x,
        y = invT.pow(3) * start.y +
            3 * invT.pow(2) * localT * cp1.y +
            3 * invT * localT.pow(2) * cp2.y +
            localT.pow(3) * end.y
    )
}