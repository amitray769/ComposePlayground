package com.example.composeplayground.ui.components.row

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
import com.example.composeplayground.ui.utils.HArrangement
import com.example.composeplayground.ui.utils.PreviewData
import com.example.composeplayground.ui.utils.VAlignment

/**
 * Screen demonstrating Row component with adjustable parameters.
 */
@Composable
fun RowScreen(
    navController: NavController,
    viewModel: RowViewModel = viewModel()
) {
    val params by viewModel.params.collectAsState()
    val isDarkMode by viewModel.darkMode.collectAsState()
    
    PlaygroundScaffold(
        title = "Row",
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
            PlaygroundStage {
                DemoRow(params = params)
            }
            
            // Controls
            PlaygroundControlPanel {
                ControlGroup(title = "Layout") {
                    EnumRadioRow(
                        label = "Horizontal Arrangement",
                        options = HArrangement.entries.toTypedArray(),
                        selectedOption = params.horizontalArrangement,
                        onSelectionChange = viewModel::updateHorizontalArrangement,
                        getDisplayName = { it.displayName }
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    EnumRadioRow(
                        label = "Vertical Alignment",
                        options = VAlignment.entries.toTypedArray(),
                        selectedOption = params.verticalAlignment,
                        onSelectionChange = viewModel::updateVerticalAlignment,
                        getDisplayName = { it.displayName }
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    SliderControl(
                        label = "Spacing",
                        value = params.spacing,
                        valueRange = 0f..48f,
                        unit = "dp",
                        onValueChange = viewModel::updateSpacing
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    SliderControl(
                        label = "Item Count",
                        value = params.itemCount.toFloat(),
                        valueRange = 1f..5f,
                        onValueChange = { viewModel.updateItemCount(it.toInt()) }
                    )
                }
                
                ControlGroup(title = "Weights") {
                    SwitchControl(
                        label = "Show Weight Controls",
                        checked = params.showWeights,
                        onCheckedChange = viewModel::updateShowWeights
                    )
                    
                    if (params.showWeights && params.itemCount >= 1) {
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        SliderControl(
                            label = "Child A Weight",
                            value = params.childAWeight,
                            valueRange = 0f..2f,
                            onValueChange = viewModel::updateChildAWeight
                        )
                        
                        if (params.itemCount >= 2) {
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            SliderControl(
                                label = "Child B Weight",
                                value = params.childBWeight,
                                valueRange = 0f..2f,
                                onValueChange = viewModel::updateChildBWeight
                            )
                        }
                        
                        if (params.itemCount >= 3) {
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            SliderControl(
                                label = "Child C Weight",
                                value = params.childCWeight,
                                valueRange = 0f..2f,
                                onValueChange = viewModel::updateChildCWeight
                            )
                        }
                    }
                }
                
                // Help text
                Card {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Row Information",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Row arranges its children horizontally. Use horizontal arrangement to control spacing and vertical alignment to control cross-axis positioning. Weights allow children to take proportional space.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CurrentParametersCard(params: RowParams) {
    Card {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = "Current Parameters",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Arrangement: ${params.horizontalArrangement.displayName} | " +
                      "Alignment: ${params.verticalAlignment.displayName} | " +
                      "Spacing: ${params.spacing.toInt()}dp | " +
                      "Items: ${params.itemCount}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun DemoRow(params: RowParams) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = params.horizontalArrangement.value.let { arrangement ->
            if (params.spacing > 0) {
                Arrangement.spacedBy(params.spacing.dp, alignment = Alignment.CenterHorizontally)
            } else {
                arrangement
            }
        },
        verticalAlignment = params.verticalAlignment.value
    ) {
        repeat(params.itemCount) { index ->
            val color = PreviewData.getColor(index)
            val label = PreviewData.getLabel(index)
            
            val modifier = when {
                params.showWeights && index == 0 && params.childAWeight > 0f -> 
                    Modifier.weight(params.childAWeight)
                params.showWeights && index == 1 && params.childBWeight > 0f -> 
                    Modifier.weight(params.childBWeight)
                params.showWeights && index == 2 && params.childCWeight > 0f -> 
                    Modifier.weight(params.childCWeight)
                else -> Modifier
            }
            
            Box(
                modifier = modifier
                    .size(width = 60.dp, height = 40.dp)
                    .background(color)
                    .border(1.dp, Color.Gray),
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
private fun RowScreenPreview() {
    ComposePlaygroundTheme {
        RowScreen(navController = rememberNavController())
    }
}
