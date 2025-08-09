package ahrorovk.apk.standtogether.main.presentation.main

sealed class MainEvent {
    data class GoToDetailScreen(val tag: String) : MainEvent()
    object GoToCallBottomSheet : MainEvent()
}