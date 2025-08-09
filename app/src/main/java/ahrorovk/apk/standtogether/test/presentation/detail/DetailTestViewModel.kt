package ahrorovk.apk.standtogether.test.presentation.detail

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
import kotlinx.coroutines.launch
import kotlinx.coroutines.plus
import javax.inject.Inject

@HiltViewModel
class DetailTestViewModel @Inject constructor(
    private val dataStoreManager: DataStoreManager
) : ViewModel() {
    private val _state = MutableStateFlow(DetailTestState())
    val state = _state.stateIn(
        viewModelScope + Dispatchers.IO,
        SharingStarted.WhileSubscribed(5000),
        DetailTestState()
    )


    init {
        dataStoreManager.getEcologyCommonScore.onEach { value ->
            _state.update {
                it.copy(
                    ecologyScore = value
                )
            }
        }.launchIn(viewModelScope)
        dataStoreManager.getEcologyTestId.onEach { value ->
            _state.update {
                it.copy(
                    ecologyTestId = value
                )
            }
        }.launchIn(viewModelScope)
        dataStoreManager.getAdvicesCommonScore.onEach { value ->
            _state.update {
                it.copy(
                    advicesScore = value
                )
            }
        }.launchIn(viewModelScope)
        dataStoreManager.getAdvicesTestId.onEach { value ->
            _state.update {
                it.copy(
                    advicesTestId = value
                )
            }
        }.launchIn(viewModelScope)
    }

    fun onEvent(event: DetailTestEvent) {
        when (event) {
            DetailTestEvent.OnPostChange -> {
            }

            is DetailTestEvent.OnTestIndChange -> {
                _state.update {
                    it.copy(
                        selectedEcologyTestNumber = event.testId,
                        testType = event.testType
                    )
                }
            }

            is DetailTestEvent.OnScoreChange -> {
                viewModelScope.launch {
                    if (_state.value.testType == 0)
                        dataStoreManager.updateEcologyCommonScore(event.score)
                    else
                        dataStoreManager.updateAdvicesCommonScore(event.score)
                }
            }

            is DetailTestEvent.OnTestIdChange -> {
                viewModelScope.launch {
                    if (_state.value.testType == 0)
                        dataStoreManager.updateEcologyTestId(event.id)
                    else
                        dataStoreManager.updateAdvicesTestId(event.id)
                }
            }

            is DetailTestEvent.OnIndChange -> {
                _state.update {
                    it.copy(
                        selectedIndex = event.ind
                    )
                }
            }


            else -> Unit
        }
    }
}