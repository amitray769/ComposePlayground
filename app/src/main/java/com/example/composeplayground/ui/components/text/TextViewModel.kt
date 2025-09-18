package com.example.composeplayground.ui.components.text

import androidx.compose.runtime.Stable
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import com.example.composeplayground.ui.utils.FontWeightType
import com.example.composeplayground.ui.utils.TextAlignType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@Stable
data class TextParams(
    val fontSize: Float = 16f,
    val fontWeight: FontWeightType = FontWeightType.NORMAL,
    val textAlign: TextAlignType = TextAlignType.START,
    val maxLines: Int = Int.MAX_VALUE,
    val lineHeight: Float = 24f,
    val softWrap: Boolean = true
)

class TextViewModel : ViewModel() {
    private val _params = MutableStateFlow(TextParams())
    val params: StateFlow<TextParams> = _params.asStateFlow()
    
    private val _darkMode = MutableStateFlow(false)
    val darkMode: StateFlow<Boolean> = _darkMode.asStateFlow()
    
    fun updateFontSize(size: Float) {
        _params.value = _params.value.copy(fontSize = size)
    }
    
    fun updateFontWeight(weight: FontWeightType) {
        _params.value = _params.value.copy(fontWeight = weight)
    }
    
    fun updateTextAlign(align: TextAlignType) {
        _params.value = _params.value.copy(textAlign = align)
    }
    
    fun updateMaxLines(lines: Int) {
        _params.value = _params.value.copy(maxLines = lines)
    }
    
    fun updateLineHeight(height: Float) {
        _params.value = _params.value.copy(lineHeight = height)
    }
    
    fun updateSoftWrap(wrap: Boolean) {
        _params.value = _params.value.copy(softWrap = wrap)
    }
    
    fun toggleDarkMode() {
        _darkMode.value = !_darkMode.value
    }
    
    fun resetParameters() {
        _params.value = TextParams()
    }
}
