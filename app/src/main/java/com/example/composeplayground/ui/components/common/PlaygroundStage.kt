package com.example.composeplayground.ui.components.common

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.dp

/**
 * Preview stage area with subtle grid background to visualize spacing and alignment.
 * Contains the actual compose layout being demonstrated.
 */
@Composable
fun PlaygroundStage(
    modifier: Modifier = Modifier,
    showGrid: Boolean = true,
    content: @Composable BoxScope.() -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 300.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            if (showGrid) {
                Canvas(
                    modifier = Modifier.fillMaxSize()
                ) {
                    drawGrid()
                }
            }
            
            content()
        }
    }
}

/**
 * Draws a subtle grid pattern on the canvas for better visualization.
 */
private fun DrawScope.drawGrid() {
    val gridSpacing = 20.dp.toPx()
    val gridColor = Color.Gray.copy(alpha = 0.1f)
    val pathEffect = PathEffect.dashPathEffect(floatArrayOf(5f, 5f), 0f)
    
    // Draw vertical lines
    var x = 0f
    while (x <= size.width) {
        drawLine(
            color = gridColor,
            start = Offset(x, 0f),
            end = Offset(x, size.height),
            pathEffect = pathEffect,
            strokeWidth = 1f
        )
        x += gridSpacing
    }
    
    // Draw horizontal lines
    var y = 0f
    while (y <= size.height) {
        drawLine(
            color = gridColor,
            start = Offset(0f, y),
            end = Offset(size.width, y),
            pathEffect = pathEffect,
            strokeWidth = 1f
        )
        y += gridSpacing
    }
}
