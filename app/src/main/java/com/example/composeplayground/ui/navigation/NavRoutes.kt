package com.example.composeplayground.ui.navigation

/**
 * Sealed class defining all navigation routes in the app.
 * Each route represents a destination in the navigation graph.
 */
sealed class NavRoutes(val route: String) {
    data object Home : NavRoutes("home")
    data object Row : NavRoutes("row")
    data object Column : NavRoutes("column")
    data object Box : NavRoutes("box")
    data object LazyColumn : NavRoutes("lazy_column")
    data object LazyRow : NavRoutes("lazy_row")
    data object Text : NavRoutes("text")
    data object Button : NavRoutes("button")
    data object Image : NavRoutes("image")
    data object Constraint : NavRoutes("constraint")
    data object FlowRow : NavRoutes("flow_row")
}
