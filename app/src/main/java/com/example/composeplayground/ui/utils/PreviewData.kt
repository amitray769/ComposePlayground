package com.example.composeplayground.ui.utils

import androidx.compose.ui.graphics.Color

/**
 * Sample data for previews and demonstrations in the playground.
 */
object PreviewData {
    
    val sampleColors = listOf(
        Color(0xFFE57373), // Red
        Color(0xFF81C784), // Green  
        Color(0xFF64B5F6), // Blue
        Color(0xFFFFB74D), // Orange
        Color(0xFFBA68C8), // Purple
        Color(0xFF4DB6AC), // Teal
        Color(0xFFAED581), // Light Green
        Color(0xFFFF8A65)  // Deep Orange
    )
    
    val sampleLabels = listOf("A", "B", "C", "D", "E", "F", "G", "H")
    
    val sampleTexts = listOf(
        "Lorem ipsum dolor sit amet",
        "Consectetur adipiscing elit",
        "Sed do eiusmod tempor incididunt",
        "Ut labore et dolore magna aliqua",
        "Ut enim ad minim veniam",
        "Quis nostrud exercitation",
        "Ullamco laboris nisi",
        "Duis aute irure dolor"
    )
    
    val longText = """
        Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.
    """.trimIndent()
    
    fun getColor(index: Int): Color = sampleColors[index % sampleColors.size]
    
    fun getLabel(index: Int): String = sampleLabels[index % sampleLabels.size]
    
    fun getText(index: Int): String = sampleTexts[index % sampleTexts.size]
}
