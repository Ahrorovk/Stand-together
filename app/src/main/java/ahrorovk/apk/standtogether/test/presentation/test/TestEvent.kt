package ahrorovk.apk.standtogether.test.presentation.test

sealed class TestEvent {
    data class GoToDetailScreen(val testType: Int) : TestEvent()
    data class OnTestIdChange(val id: Int) : TestEvent()
    object GoToCallBottomSheet : TestEvent()
}