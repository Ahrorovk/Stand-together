package ahrorovk.apk.standtogether.settings.presentation.components

import ahrorovk.apk.standtogether.core.domain.model.Language
data class LanguagesState(
    val languages: List<Language> = getLanguages(),
    val selectedLanguage: Language? = null,
)

fun getLanguages() =
    listOf<Language>(
        Language(1, "Тоҷикӣ", "Таджикский", "tg"),
        Language(2, "Русӣ", "Русский", "ru")
    )
