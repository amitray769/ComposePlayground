package com.example.composeplayground.data.model

/**
 * Data class representing metadata for each Compose component in the playground.
 */
data class ComponentMeta(
    val route: String,
    val title: String,
    val description: String,
    val tags: List<String> = emptyList()
)
