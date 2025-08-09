package ahrorovk.apk.standtogether.start.presentation


sealed class StartEvent {
    data class OnFirstOpenKeyChange(val state: Boolean) : StartEvent()
    object OnIsLoadingStateChange : StartEvent()
    object GoToMainScreen : StartEvent()
    object GoToAgeScreen : StartEvent()
}