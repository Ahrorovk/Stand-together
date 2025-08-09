package ahrorovk.apk.standtogether.settings.presentation

import ahrorovk.apk.standtogether.core.data.local.DataStoreManager
import ahrorovk.apk.standtogether.settings.presentation.components.LanguagesState
import ahrorovk.apk.standtogether.settings.presentation.components.getLanguages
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
class SettingsViewModel @Inject constructor(
    private val dataStoreManager: DataStoreManager
) : ViewModel() {
    private val _state = MutableStateFlow(LanguagesState())
    val state = _state.stateIn(
        viewModelScope + Dispatchers.IO,
        SharingStarted.WhileSubscribed(5000),
        LanguagesState()
    )

    init {
        dataStoreManager.getLanguageId.onEach { id ->
            _state.update {
                it.copy(selectedLanguage = getLanguages().filter { it.shortCut == id }[0])
            }
        }.launchIn(viewModelScope)
    }

    fun onEvent(event: SettingsEvent) {
        when (event) {
            is SettingsEvent.OnLanguageItemClick -> {
                viewModelScope.launch {
                    dataStoreManager.updateLanguage(event.shortCut)
                }
            }

            else -> Unit
        }
    }
}