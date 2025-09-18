package com.example.composeplayground.ui.components.column

import androidx.compose.runtime.Stable
import androidx.lifecycle.ViewModel
import com.example.composeplayground.ui.utils.HAlignment
import com.example.composeplayground.ui.utils.VArrangement
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Parameters for the Column component demonstration.
 */
@Stable
data class ColumnParams(
    val verticalArrangement: VArrangement = VArrangement.TOP,
    val horizontalAlignment: HAlignment = HAlignment.START,
    val spacing: Float = 8f,
    val itemCount: Int = 3,
    val childAWeight: Float = 0f,
    val childBWeight: Float = 0f,
    val childCWeight: Float = 0f,
    val showWeights: Boolean = false
)

/**
 * ViewModel for the Column component screen.
 */
class ColumnViewModel : ViewModel() {
    
    private val _params = MutableStateFlow(ColumnParams())
    val params: StateFlow<ColumnParams> = _params.asStateFlow()
    
    private val _darkMode = MutableStateFlow(false)
    val darkMode: StateFlow<Boolean> = _darkMode.asStateFlow()
    
    fun updateVerticalArrangement(arrangement: VArrangement) {
        _params.value = _params.value.copy(verticalArrangement = arrangement)
    }
    
    fun updateHorizontalAlignment(alignment: HAlignment) {
        _params.value = _params.value.copy(horizontalAlignment = alignment)
    }
    
    fun updateSpacing(spacing: Float) {
        _params.value = _params.value.copy(spacing = spacing)
    }
    
    fun updateItemCount(count: Int) {
        _params.value = _params.value.copy(itemCount = count)
    }
    
    fun updateChildAWeight(weight: Float) {
        _params.value = _params.value.copy(childAWeight = weight)
    }
    
    fun updateChildBWeight(weight: Float) {
        _params.value = _params.value.copy(childBWeight = weight)
    }
    
    fun updateChildCWeight(weight: Float) {
        _params.value = _params.value.copy(childCWeight = weight)
    }
    
    fun updateShowWeights(show: Boolean) {
        _params.value = _params.value.copy(showWeights = show)
    }
    
    fun toggleDarkMode() {
        _darkMode.value = !_darkMode.value
    }
    
    fun resetParameters() {
        _params.value = ColumnParams()
    }
}
