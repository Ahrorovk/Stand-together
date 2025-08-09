package ahrorovk.apk.standtogether.settings.presentation

sealed class SettingsEvent {
    data class OnLanguageItemClick(val shortCut: String) : SettingsEvent()

    object GoToCallBottomSheet : SettingsEvent()
}