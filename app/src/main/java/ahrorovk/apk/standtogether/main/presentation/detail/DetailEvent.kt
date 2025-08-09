package ahrorovk.apk.standtogether.main.presentation.detail

sealed class DetailEvent {
    data class OnTagChange(val tag: String) : DetailEvent()
    object OnPostChange : DetailEvent()
}