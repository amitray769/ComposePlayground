package com.example.composeplayground.ui.components.row

import androidx.compose.runtime.Stable
import androidx.lifecycle.ViewModel
import com.example.composeplayground.ui.utils.HArrangement
import com.example.composeplayground.ui.utils.VAlignment
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Parameters for the Row component demonstration.
 */
@Stable
data class RowParams(
    val horizontalArrangement: HArrangement = HArrangement.START,
    val verticalAlignment: VAlignment = VAlignment.TOP,
    val spacing: Float = 8f,
    val itemCount: Int = 3,
    val childAWeight: Float = 0f,
    val childBWeight: Float = 0f,
    val childCWeight: Float = 0f,
    val showWeights: Boolean = false
)

/**
 * ViewModel for the Row component screen.
 */
class RowViewModel : ViewModel() {
    
    private val _params = MutableStateFlow(RowParams())
    val params: StateFlow<RowParams> = _params.asStateFlow()
    
    private val _darkMode = MutableStateFlow(false)
    val darkMode: StateFlow<Boolean> = _darkMode.asStateFlow()
    
    fun updateHorizontalArrangement(arrangement: HArrangement) {
        _params.value = _params.value.copy(horizontalArrangement = arrangement)
    }
    
    fun updateVerticalAlignment(alignment: VAlignment) {
        _params.value = _params.value.copy(verticalAlignment = alignment)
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
        _params.value = RowParams()
    }
}
