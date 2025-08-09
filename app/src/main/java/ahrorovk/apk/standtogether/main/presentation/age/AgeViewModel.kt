package ahrorovk.apk.standtogether.main.presentation.age

import ahrorovk.apk.standtogether.core.data.local.DataStoreManager
import ahrorovk.apk.standtogether.core.util.ageToId
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.plus
import javax.inject.Inject

@HiltViewModel
class AgeViewModel @Inject constructor(
    private val dataStoreManager: DataStoreManager
) : ViewModel() {
    private val _state = MutableStateFlow(AgeState())
    val state = _state.stateIn(
        viewModelScope + Dispatchers.IO,
        SharingStarted.WhileSubscribed(5000),
        AgeState()
    )

    fun onEvent(event: AgeEvent) {
        when (event) {
            is AgeEvent.OnAgeStateChange -> {
                _state.update {
                    it.copy(selectedAge = event.age)
                }
            }

            is AgeEvent.OnFirstOpenKeyChange -> {
                viewModelScope.launch {
                    dataStoreManager.updateFirstOpenKey(event.state)
                    dataStoreManager.updateAgeId(_state.value.selectedAge.ageToId())
                }
            }

            else -> Unit
        }
    }
}