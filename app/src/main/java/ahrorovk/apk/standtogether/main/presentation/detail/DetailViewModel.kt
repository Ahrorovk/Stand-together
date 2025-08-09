package ahrorovk.apk.standtogether.main.presentation.detail

import ahrorovk.apk.standtogether.core.data.local.DataStoreManager
import ahrorovk.apk.standtogether.core.util.listOfPosts
import ahrorovk.apk.standtogether.core.util.listOfTjPosts
import ahrorovk.apk.standtogether.core.util.models.PostModel
import ahrorovk.apk.standtogether.core.util.selectGenderInfo
import ahrorovk.apk.standtogether.core.util.selectInfo
import androidx.compose.runtime.mutableStateOf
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
class DetailViewModel @Inject constructor(
    private val dataStoreManager: DataStoreManager
) : ViewModel() {
    private val _state = MutableStateFlow(DetailState())
    val state = _state.stateIn(
        viewModelScope + Dispatchers.IO,
        SharingStarted.WhileSubscribed(5000),
        DetailState()
    )

    init {
        dataStoreManager.getAgeId.onEach { value ->
            _state.update { detailState ->
                detailState.copy(
                    selectedAgeId = value
                )
            }
        }.launchIn(viewModelScope)
    }

    fun onEvent(event: DetailEvent) {

        when (event) {
            is DetailEvent.OnTagChange -> {
                _state.update {
                    it.copy(
                        selectedTag = event.tag
                    )
                }
            }

            is DetailEvent.OnPostChange -> {
                _state.update { detailState ->
                    val selected = mutableStateOf(PostModel())
                    (if (state.value.language == "tg") listOfTjPosts else listOfPosts).forEach {
                        if (it.tag == _state.value.selectedTag) {
                            selected.value = it
                        }
                    }
                    detailState.copy(
                        selectedPost = selected.value.copy(
                            description = _state.value.selectedAgeId.selectInfo(_state.value.selectedTag)
                        )
                    )
                }
            }

            else -> Unit
        }
    }
}