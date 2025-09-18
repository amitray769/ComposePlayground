package com.example.composeplayground.ui.components.lazycolumn

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Stable
import androidx.lifecycle.ViewModel
import com.example.composeplayground.ui.utils.VArrangement
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Parameters for the LazyColumn component demonstration.
 */
@Stable
data class LazyColumnParams(
    val itemCount: Int = 20,
    val verticalArrangement: VArrangement = VArrangement.TOP,
    val contentPaddingTop: Float = 16f,
    val contentPaddingBottom: Float = 16f,
    val contentPaddingHorizontal: Float = 16f,
    val showDividers: Boolean = false,
    val alternatingHeights: Boolean = true
)

/**
 * ViewModel for the LazyColumn component screen.
 */
class LazyColumnViewModel : ViewModel() {
    
    private val _params = MutableStateFlow(LazyColumnParams())
    val params: StateFlow<LazyColumnParams> = _params.asStateFlow()
    
    private val _darkMode = MutableStateFlow(false)
    val darkMode: StateFlow<Boolean> = _darkMode.asStateFlow()
    
    fun updateItemCount(count: Int) {
        _params.value = _params.value.copy(itemCount = count)
    }
    
    fun updateVerticalArrangement(arrangement: VArrangement) {
        _params.value = _params.value.copy(verticalArrangement = arrangement)
    }
    
    fun updateContentPaddingTop(padding: Float) {
        _params.value = _params.value.copy(contentPaddingTop = padding)
    }
    
    fun updateContentPaddingBottom(padding: Float) {
        _params.value = _params.value.copy(contentPaddingBottom = padding)
    }
    
    fun updateContentPaddingHorizontal(padding: Float) {
        _params.value = _params.value.copy(contentPaddingHorizontal = padding)
    }
    
    fun updateShowDividers(show: Boolean) {
        _params.value = _params.value.copy(showDividers = show)
    }
    
    fun updateAlternatingHeights(alternating: Boolean) {
        _params.value = _params.value.copy(alternatingHeights = alternating)
    }
    
    fun toggleDarkMode() {
        _darkMode.value = !_darkMode.value
    }
    
    fun resetParameters() {
        _params.value = LazyColumnParams()
    }
}
