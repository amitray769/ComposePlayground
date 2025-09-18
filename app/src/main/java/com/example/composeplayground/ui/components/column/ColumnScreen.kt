package com.example.composeplayground.ui.components.column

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
import com.example.composeplayground.ui.utils.HAlignment
import com.example.composeplayground.ui.utils.PreviewData
import com.example.composeplayground.ui.utils.VArrangement

/**
 * Screen demonstrating Column component with adjustable parameters.
 */
@Composable
fun ColumnScreen(
    navController: NavController,
    viewModel: ColumnViewModel = viewModel()
) {
    val params by viewModel.params.collectAsState()
    val isDarkMode by viewModel.darkMode.collectAsState()
    
    PlaygroundScaffold(
        title = "Column",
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
                modifier = Modifier.height(400.dp)
            ) {
                DemoColumn(params = params)
            }
            
            // Controls
            PlaygroundControlPanel {
                ControlGroup(title = "Layout") {
                    EnumRadioRow(
                        label = "Vertical Arrangement",
                        options = VArrangement.entries.toTypedArray(),
                        selectedOption = params.verticalArrangement,
                        onSelectionChange = viewModel::updateVerticalArrangement,
                        getDisplayName = { it.displayName }
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    EnumRadioRow(
                        label = "Horizontal Alignment",
                        options = HAlignment.entries.toTypedArray(),
                        selectedOption = params.horizontalAlignment,
                        onSelectionChange = viewModel::updateHorizontalAlignment,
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
                            text = "Column Information",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Column arranges its children vertically. Use vertical arrangement to control spacing and horizontal alignment to control cross-axis positioning. Weights allow children to take proportional space.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CurrentParametersCard(params: ColumnParams) {
    Card {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = "Current Parameters",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Arrangement: ${params.verticalArrangement.displayName} | " +
                      "Alignment: ${params.horizontalAlignment.displayName} | " +
                      "Spacing: ${params.spacing.toInt()}dp | " +
                      "Items: ${params.itemCount}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun DemoColumn(params: ColumnParams) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = params.verticalArrangement.value.let { arrangement ->
            if (params.spacing > 0) {
                Arrangement.spacedBy(params.spacing.dp, alignment = Alignment.CenterVertically)
            } else {
                arrangement
            }
        },
        horizontalAlignment = params.horizontalAlignment.value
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
private fun ColumnScreenPreview() {
    ComposePlaygroundTheme {
        ColumnScreen(navController = rememberNavController())
    }
}
