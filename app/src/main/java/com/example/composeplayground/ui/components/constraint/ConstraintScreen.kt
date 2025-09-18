package com.example.composeplayground.ui.components.constraint

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.composeplayground.ui.components.common.PlaygroundScaffold

@Composable
fun ConstraintScreen(navController: NavController) {
    var isDarkMode by remember { mutableStateOf(false) }
    
    PlaygroundScaffold(
        title = "ConstraintLayout",
        isDarkMode = isDarkMode,
        onDarkModeToggle = { isDarkMode = !isDarkMode },
        onBackClick = { navController.popBackStack() }
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier.padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "ConstraintLayout Component",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Coming Soon!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
