package com.example.composeplayground.ui.components.box

import androidx.compose.runtime.Stable
import androidx.lifecycle.ViewModel
import com.example.composeplayground.ui.utils.BoxAlignment
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Parameters for the Box component demonstration.
 */
@Stable
data class BoxParams(
    val alignment: BoxAlignment = BoxAlignment.TOP_START,
    val itemCount: Int = 3,
    val showMatchParent: Boolean = false,
    val matchParentIndex: Int = 0,
    val propagateMinConstraints: Boolean = false
)

/**
 * ViewModel for the Box component screen.
 */
class BoxViewModel : ViewModel() {
    
    private val _params = MutableStateFlow(BoxParams())
    val params: StateFlow<BoxParams> = _params.asStateFlow()
    
    private val _darkMode = MutableStateFlow(false)
    val darkMode: StateFlow<Boolean> = _darkMode.asStateFlow()
    
    fun updateAlignment(alignment: BoxAlignment) {
        _params.value = _params.value.copy(alignment = alignment)
    }
    
    fun updateItemCount(count: Int) {
        _params.value = _params.value.copy(itemCount = count)
    }
    
    fun updateShowMatchParent(show: Boolean) {
        _params.value = _params.value.copy(showMatchParent = show)
    }
    
    fun updateMatchParentIndex(index: Int) {
        _params.value = _params.value.copy(matchParentIndex = index)
    }
    
    fun updatePropagateMinConstraints(propagate: Boolean) {
        _params.value = _params.value.copy(propagateMinConstraints = propagate)
    }
    
    fun toggleDarkMode() {
        _darkMode.value = !_darkMode.value
    }
    
    fun resetParameters() {
        _params.value = BoxParams()
    }
}
