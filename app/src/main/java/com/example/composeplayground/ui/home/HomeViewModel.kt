package com.example.composeplayground.ui.home

import androidx.lifecycle.ViewModel
import com.example.composeplayground.data.model.ComponentMeta
import com.example.composeplayground.ui.navigation.NavRoutes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel for the home screen that manages the list of available components
 * and search functionality.
 */
class HomeViewModel : ViewModel() {
    
    private val allComponents = listOf(
        ComponentMeta(
            route = NavRoutes.Row.route,
            title = "Row",
            description = "Horizontal layout that places children in a sequence",
            tags = listOf("Layout", "Linear", "Horizontal")
        ),
        ComponentMeta(
            route = NavRoutes.Column.route,
            title = "Column", 
            description = "Vertical layout that places children in a sequence",
            tags = listOf("Layout", "Linear", "Vertical")
        ),
        ComponentMeta(
            route = NavRoutes.Box.route,
            title = "Box",
            description = "Layout that stacks children on top of each other",
            tags = listOf("Layout", "Stack", "Overlay")
        ),
        ComponentMeta(
            route = NavRoutes.LazyColumn.route,
            title = "LazyColumn",
            description = "Vertically scrolling list that composes only visible items",
            tags = listOf("List", "Scrollable", "Lazy", "Vertical")
        ),
        ComponentMeta(
            route = NavRoutes.LazyRow.route,
            title = "LazyRow",
            description = "Horizontally scrolling list that composes only visible items", 
            tags = listOf("List", "Scrollable", "Lazy", "Horizontal")
        ),
        ComponentMeta(
            route = NavRoutes.Text.route,
            title = "Text",
            description = "Display text with various styling options",
            tags = listOf("Text", "Typography", "Content")
        ),
        ComponentMeta(
            route = NavRoutes.Button.route,
            title = "Button",
            description = "Material button with customizable appearance",
            tags = listOf("Button", "Interactive", "Material")
        ),
        ComponentMeta(
            route = NavRoutes.Image.route,
            title = "Image",
            description = "Display images with content scaling options",
            tags = listOf("Image", "Media", "Content")
        ),
        ComponentMeta(
            route = NavRoutes.Constraint.route,
            title = "ConstraintLayout",
            description = "Layout with flexible constraints between children",
            tags = listOf("Layout", "Constraint", "Complex")
        ),
        ComponentMeta(
            route = NavRoutes.FlowRow.route,
            title = "FlowRow", 
            description = "Horizontal layout that wraps children to new lines",
            tags = listOf("Layout", "Flow", "Wrap", "Horizontal")
        )
    )
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    
    private val _filteredComponents = MutableStateFlow(allComponents)
    val filteredComponents: StateFlow<List<ComponentMeta>> = _filteredComponents.asStateFlow()
    
    private val _darkMode = MutableStateFlow(false)
    val darkMode: StateFlow<Boolean> = _darkMode.asStateFlow()
    
    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        filterComponents(query)
    }
    
    fun toggleDarkMode() {
        _darkMode.value = !_darkMode.value
    }
    
    private fun filterComponents(query: String) {
        _filteredComponents.value = if (query.isBlank()) {
            allComponents
        } else {
            allComponents.filter { component ->
                component.title.contains(query, ignoreCase = true) ||
                component.description.contains(query, ignoreCase = true) ||
                component.tags.any { tag -> 
                    tag.contains(query, ignoreCase = true) 
                }
            }
        }
    }
}
