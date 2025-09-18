package com.example.composeplayground.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.composeplayground.ui.home.HomeScreen
import com.example.composeplayground.ui.components.row.RowScreen
import com.example.composeplayground.ui.components.column.ColumnScreen
import com.example.composeplayground.ui.components.box.BoxScreen
import com.example.composeplayground.ui.components.lazycolumn.LazyColumnScreen
import com.example.composeplayground.ui.components.lazyrow.LazyRowScreen
import com.example.composeplayground.ui.components.text.TextScreen
import com.example.composeplayground.ui.components.button.ButtonScreen
import com.example.composeplayground.ui.components.image.ImageScreen
import com.example.composeplayground.ui.components.constraint.ConstraintScreen
import com.example.composeplayground.ui.components.flow.FlowRowScreen

/**
 * Main navigation graph for the app.
 * This will be expanded as component screens are implemented.
 */
@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = NavRoutes.Home.route
    ) {
        composable(NavRoutes.Home.route) {
            HomeScreen(navController = navController)
        }
        
        composable(NavRoutes.Row.route) {
            RowScreen(navController = navController)
        }
        
        composable(NavRoutes.Column.route) {
            ColumnScreen(navController = navController)
        }
        
        composable(NavRoutes.Box.route) {
            BoxScreen(navController = navController)
        }
        
        composable(NavRoutes.LazyColumn.route) {
            LazyColumnScreen(navController = navController)
        }
        
        composable(NavRoutes.LazyRow.route) {
            LazyRowScreen(navController = navController)
        }
        
        composable(NavRoutes.Text.route) {
            TextScreen(navController = navController)
        }
        
        composable(NavRoutes.Button.route) {
            ButtonScreen(navController = navController)
        }
        
        composable(NavRoutes.Image.route) {
            ImageScreen(navController = navController)
        }
        
        composable(NavRoutes.Constraint.route) {
            ConstraintScreen(navController = navController)
        }
        
        composable(NavRoutes.FlowRow.route) {
            FlowRowScreen(navController = navController)
        }
    }
}
