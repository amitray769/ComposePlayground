package com.example.composeplayground.ui.components.lazycolumn

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.composeplayground.ui.components.common.*
import com.example.composeplayground.ui.theme.ComposePlaygroundTheme
import com.example.composeplayground.ui.utils.PreviewData
import com.example.composeplayground.ui.utils.VArrangement

@Composable
fun LazyColumnScreen(
    navController: NavController,
    viewModel: LazyColumnViewModel = viewModel()
) {
    val params by viewModel.params.collectAsState()
    val isDarkMode by viewModel.darkMode.collectAsState()
    
    PlaygroundScaffold(
        title = "LazyColumn",
        isDarkMode = isDarkMode,
        onDarkModeToggle = viewModel::toggleDarkMode,
        onBackClick = { navController.popBackStack() },
        onResetClick = viewModel::resetParameters
    ) {
        Row(
            modifier = Modifier.fillMaxSize()
        ) {
            // Preview (left side)
            PlaygroundStage(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(16.dp)
            ) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(
                        horizontal = params.contentPaddingHorizontal.dp,
                        vertical = params.contentPaddingTop.dp,
                    ),
                    verticalArrangement = params.verticalArrangement.value
                ) {
                    itemsIndexed(List(params.itemCount) { it }) { index, item ->
                        ListItemDemo(
                            index = index,
                            alternatingHeight = params.alternatingHeights
                        )
                        
                        if (params.showDividers && index < params.itemCount - 1) {
                            HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        }
                    }
                }
            }
            
            // Controls (right side)
            Column(
                modifier = Modifier
                    .width(300.dp)
                    .fillMaxHeight()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                PlaygroundControlPanel {
                    ControlGroup(title = "Content") {
                        SliderControl(
                            label = "Item Count",
                            value = params.itemCount.toFloat(),
                            valueRange = 5f..50f,
                            onValueChange = { viewModel.updateItemCount(it.toInt()) }
                        )
                    }
                    
                    ControlGroup(title = "Layout") {
                        EnumRadioRow(
                            label = "Vertical Arrangement",
                            options = arrayOf(VArrangement.TOP, VArrangement.CENTER, VArrangement.BOTTOM, VArrangement.SPACE_BETWEEN),
                            selectedOption = params.verticalArrangement,
                            onSelectionChange = viewModel::updateVerticalArrangement,
                            getDisplayName = { it.displayName }
                        )
                    }
                    
                    ControlGroup(title = "Padding") {
                        SliderControl(
                            label = "Top Padding",
                            value = params.contentPaddingTop,
                            valueRange = 0f..48f,
                            unit = "dp",
                            onValueChange = viewModel::updateContentPaddingTop
                        )
                        
                        SliderControl(
                            label = "Bottom Padding",
                            value = params.contentPaddingBottom,
                            valueRange = 0f..48f,
                            unit = "dp",
                            onValueChange = viewModel::updateContentPaddingBottom
                        )
                        
                        SliderControl(
                            label = "Horizontal Padding",
                            value = params.contentPaddingHorizontal,
                            valueRange = 0f..32f,
                            unit = "dp",
                            onValueChange = viewModel::updateContentPaddingHorizontal
                        )
                    }
                    
                    ControlGroup(title = "Appearance") {
                        SwitchControl(
                            label = "Show Dividers",
                            checked = params.showDividers,
                            onCheckedChange = viewModel::updateShowDividers
                        )
                        
                        SwitchControl(
                            label = "Alternating Heights",
                            checked = params.alternatingHeights,
                            onCheckedChange = viewModel::updateAlternatingHeights
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ListItemDemo(
    index: Int,
    alternatingHeight: Boolean
) {
    val color = PreviewData.getColor(index)
    val height = if (alternatingHeight) {
        if (index % 3 == 0) 80.dp else if (index % 2 == 0) 60.dp else 50.dp
    } else {
        60.dp
    }
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(height)
            .padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .background(color.copy(alpha = 0.1f))
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(color),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${index + 1}",
                    color = androidx.compose.ui.graphics.Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column {
                Text(
                    text = "Item ${index + 1}",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = PreviewData.getText(index),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LazyColumnScreenPreview() {
    ComposePlaygroundTheme {
        LazyColumnScreen(navController = rememberNavController())
    }
}
