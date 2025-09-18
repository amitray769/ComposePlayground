package com.example.composeplayground

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.composeplayground.ui.navigation.AppNavGraph
import com.example.composeplayground.ui.theme.ComposePlaygroundTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposePlaygroundApp()
        }
    }
}

@Composable
fun ComposePlaygroundApp() {
    val navController = rememberNavController()
    
    ComposePlaygroundTheme {
        AppNavGraph(navController = navController)
    }
}

@Preview(showBackground = true)
@Composable
fun ComposePlaygroundAppPreview() {
    ComposePlaygroundApp()
}
