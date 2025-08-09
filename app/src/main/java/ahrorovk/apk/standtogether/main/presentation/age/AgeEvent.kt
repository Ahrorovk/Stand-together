package ahrorovk.apk.standtogether.main.presentation.age

sealed class AgeEvent {
    data class OnAgeStateChange(val age: Int) : AgeEvent()
    data class OnFirstOpenKeyChange(val state: Boolean) : AgeEvent()
    object ToMainScreen : AgeEvent()
}