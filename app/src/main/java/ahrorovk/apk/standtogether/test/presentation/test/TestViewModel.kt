package ahrorovk.apk.standtogether.test.presentation.test

import ahrorovk.apk.standtogether.core.data.local.DataStoreManager
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.plus
import javax.inject.Inject

@HiltViewModel
class TestViewModel @Inject constructor(
    private val dataStoreManager: DataStoreManager
) : ViewModel() {
    private val _state = MutableStateFlow(TestState())
    val state = _state.stateIn(
        viewModelScope + Dispatchers.IO,
        SharingStarted.WhileSubscribed(5000),
        TestState()
    )

    init {
        dataStoreManager.getEcologyCommonScore.onEach { value ->
            _state.update {
                it.copy(
                    ecologyCommonScore = value
                )
            }
        }.launchIn(viewModelScope)
        dataStoreManager.getAdvicesCommonScore.onEach { value ->
            _state.update {
                it.copy(
                    advicesCommonScore = value
                )
            }
        }.launchIn(viewModelScope)

    }

    fun onEvent(event: TestEvent) {
        when (event) {
            is TestEvent.OnTestIdChange -> {
                if (event.id == 0)
                    dataStoreManager.getEcologyTestId.onEach { value ->
                        _state.update {
                            it.copy(
                                testId = value
                            )
                        }
                    }.launchIn(viewModelScope)
                else
                    dataStoreManager.getAdvicesTestId.onEach { value ->
                        _state.update {
                            it.copy(
                                testId = value
                            )
                        }
                    }.launchIn(viewModelScope)
            }

            else -> Unit
        }
    }
}