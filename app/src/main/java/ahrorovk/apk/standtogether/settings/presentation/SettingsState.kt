package ahrorovk.apk.standtogether.settings.presentation

import ahrorovk.apk.standtogether.core.domain.model.Language

data class SettingsState(
    val languageState: String = "tg",
    val selectedLanguage: Language
)
