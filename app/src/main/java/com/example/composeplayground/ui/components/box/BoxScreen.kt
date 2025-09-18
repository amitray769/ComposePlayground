package com.example.composeplayground.ui.components.box

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.composeplayground.ui.components.common.*
import com.example.composeplayground.ui.theme.ComposePlaygroundTheme
import com.example.composeplayground.ui.utils.BoxAlignment
import com.example.composeplayground.ui.utils.PreviewData

/**
 * Screen demonstrating Box component with adjustable parameters.
 */
@Composable
fun BoxScreen(
    navController: NavController,
    viewModel: BoxViewModel = viewModel()
) {
    val params by viewModel.params.collectAsState()
    val isDarkMode by viewModel.darkMode.collectAsState()
    
    PlaygroundScaffold(
        title = "Box",
        isDarkMode = isDarkMode,
        onDarkModeToggle = viewModel::toggleDarkMode,
        onBackClick = { navController.popBackStack() },
        onResetClick = viewModel::resetParameters
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Current parameters display
            CurrentParametersCard(params = params)
            
            // Preview stage
            PlaygroundStage(
                modifier = Modifier.height(300.dp)
            ) {
                DemoBox(params = params)
            }
            
            // Controls
            PlaygroundControlPanel {
                ControlGroup(title = "Layout") {
                    EnumRadioRow(
                        label = "Alignment",
                        options = BoxAlignment.entries.toTypedArray(),
                        selectedOption = params.alignment,
                        onSelectionChange = viewModel::updateAlignment,
                        getDisplayName = { it.displayName }
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    SliderControl(
                        label = "Item Count",
                        value = params.itemCount.toFloat(),
                        valueRange = 1f..5f,
                        onValueChange = { viewModel.updateItemCount(it.toInt()) }
                    )
                }
                
                ControlGroup(title = "Advanced Options") {
                    SwitchControl(
                        label = "Show Match Parent Size",
                        checked = params.showMatchParent,
                        onCheckedChange = viewModel::updateShowMatchParent
                    )
                    
                    if (params.showMatchParent && params.itemCount > 1) {
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        SliderControl(
                            label = "Match Parent Child Index",
                            value = params.matchParentIndex.toFloat(),
                            valueRange = 0f..(params.itemCount - 1).toFloat(),
                            onValueChange = { viewModel.updateMatchParentIndex(it.toInt()) }
                        )
                    }
                    
                    SwitchControl(
                        label = "Propagate Min Constraints",
                        checked = params.propagateMinConstraints,
                        onCheckedChange = viewModel::updatePropagateMinConstraints
                    )
                }
                
                // Help text
                Card {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Box Information",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Box stacks its children on top of each other with Z-order based on declaration order. Use alignment to position all children, or individual alignment for specific children. MatchParentSize makes a child match the parent's size constraints.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CurrentParametersCard(params: BoxParams) {
    Card {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = "Current Parameters",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Alignment: ${params.alignment.displayName} | " +
                      "Items: ${params.itemCount} | " +
                      "Match Parent: ${if (params.showMatchParent) "Child ${params.matchParentIndex}" else "None"} | " +
                      "Propagate Min: ${params.propagateMinConstraints}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun DemoBox(params: BoxParams) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
        contentAlignment = params.alignment.value,
        propagateMinConstraints = params.propagateMinConstraints
    ) {
        repeat(params.itemCount) { index ->
            val color = PreviewData.getColor(index)
            val label = PreviewData.getLabel(index)
            val alpha = 1f - (index * 0.1f) // Slight transparency for stacking effect
            
            val size = when (index) {
                0 -> 80.dp
                1 -> 60.dp
                2 -> 40.dp
                else -> (60 - index * 5).dp
            }
            
            Box(
                modifier = if (params.showMatchParent && index == params.matchParentIndex) {
                    Modifier
                        .matchParentSize()
                        .background(color.copy(alpha = 0.3f))
                        .border(2.dp, color)
                } else {
                    Modifier
                        .size(size)
                        .background(color.copy(alpha = alpha))
                        .border(1.dp, Color.Gray)
                },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BoxScreenPreview() {
    ComposePlaygroundTheme {
        BoxScreen(navController = rememberNavController())
    }
}
