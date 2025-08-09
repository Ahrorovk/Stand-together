package ahrorovk.apk.standtogether.settings.presentation

import ahrorovk.apk.standtogether.R
import ahrorovk.apk.standtogether.core.presentation.components.CustomFloatingActionButton
import ahrorovk.apk.standtogether.settings.presentation.components.LanguageItem
import ahrorovk.apk.standtogether.settings.presentation.components.LanguagesState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(
    state: LanguagesState,
    onEvent: (SettingsEvent) -> Unit
) {
    Scaffold(floatingActionButton = {
        CustomFloatingActionButton {
            onEvent(SettingsEvent.GoToCallBottomSheet)
        }
    }) { _it ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp)
                .padding(_it)
        ) {
            Text(text = stringResource(id = R.string.languages))

            Spacer(modifier = Modifier.padding(10.dp))
            LazyColumn() {
                items(state.languages) {
                    LanguageItem(
                        name = it.getByType(state.selectedLanguage?.shortCut ?: "tg"),
                        isActive = it.id == (state.selectedLanguage?.id ?: 1)
                    ) {
                        onEvent(SettingsEvent.OnLanguageItemClick(it.shortCut))
                    }
                }
            }
        }
    }
}