package com.example.composeplayground.ui.components.text

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.composeplayground.ui.components.common.*
import com.example.composeplayground.ui.theme.ComposePlaygroundTheme
import com.example.composeplayground.ui.utils.FontWeightType
import com.example.composeplayground.ui.utils.PreviewData
import com.example.composeplayground.ui.utils.TextAlignType

@Composable
fun TextScreen(
    navController: NavController,
    viewModel: TextViewModel = viewModel()
) {
    val params by viewModel.params.collectAsState()
    val isDarkMode by viewModel.darkMode.collectAsState()
    
    PlaygroundScaffold(
        title = "Text",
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
            PlaygroundStage {
                Text(
                    text = PreviewData.longText,
                    fontSize = params.fontSize.sp,
                    fontWeight = params.fontWeight.value,
                    textAlign = params.textAlign.value,
                    maxLines = if (params.maxLines == Int.MAX_VALUE) Int.MAX_VALUE else params.maxLines,
                    lineHeight = params.lineHeight.sp,
                    softWrap = params.softWrap
                )
            }
            
            PlaygroundControlPanel {
                ControlGroup(title = "Typography") {
                    SliderControl(
                        label = "Font Size",
                        value = params.fontSize,
                        valueRange = 8f..48f,
                        unit = "sp",
                        onValueChange = viewModel::updateFontSize
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    DropdownControl(
                        label = "Font Weight",
                        options = FontWeightType.entries,
                        selectedOption = params.fontWeight,
                        onSelectionChange = viewModel::updateFontWeight,
                        getDisplayName = { it.displayName }
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    DropdownControl(
                        label = "Text Align",
                        options = TextAlignType.entries,
                        selectedOption = params.textAlign,
                        onSelectionChange = viewModel::updateTextAlign,
                        getDisplayName = { it.displayName }
                    )
                }
                
                ControlGroup(title = "Layout") {
                    SliderControl(
                        label = "Line Height",
                        value = params.lineHeight,
                        valueRange = 12f..48f,
                        unit = "sp",
                        onValueChange = viewModel::updateLineHeight
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    SliderControl(
                        label = "Max Lines",
                        value = if (params.maxLines == Int.MAX_VALUE) 0f else params.maxLines.toFloat(),
                        valueRange = 0f..10f,
                        onValueChange = { 
                            viewModel.updateMaxLines(if (it.toInt() == 0) Int.MAX_VALUE else it.toInt()) 
                        }
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    SwitchControl(
                        label = "Soft Wrap",
                        checked = params.softWrap,
                        onCheckedChange = viewModel::updateSoftWrap
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TextScreenPreview() {
    ComposePlaygroundTheme {
        TextScreen(navController = rememberNavController())
    }
}
