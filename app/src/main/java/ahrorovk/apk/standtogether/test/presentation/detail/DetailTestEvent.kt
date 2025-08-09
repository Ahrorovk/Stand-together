package ahrorovk.apk.standtogether.test.presentation.detail

sealed class DetailTestEvent {
    object OnPostChange : DetailTestEvent()
    object GoToTestScreen : DetailTestEvent()

    data class OnScoreChange(val score: Int) : DetailTestEvent()
    data class OnTestIdChange(val id: Int) : DetailTestEvent()
    data class OnTestIndChange(val testId: Int,val testType: Int) : DetailTestEvent()
    data class OnIndChange(val ind: Int) : DetailTestEvent()
}