package ahrorovk.apk.standtogether.main.presentation.main

import ahrorovk.apk.standtogether.core.presentation.components.CustomFloatingActionButton
import ahrorovk.apk.standtogether.core.presentation.components.PostItem
import ahrorovk.apk.standtogether.core.util.listOfPosts
import ahrorovk.apk.standtogether.core.util.listOfTjPosts
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun MainScreen(
    state: MainState,
    onEvent: (MainEvent) -> Unit
) {
    Scaffold(floatingActionButton = {
        CustomFloatingActionButton {
            onEvent(MainEvent.GoToCallBottomSheet)
        }
    }) { it_ ->
        LazyColumn(modifier = Modifier.padding(it_)) {
            items(if (state.language == "tg") listOfTjPosts else listOfPosts) {
                PostItem(
                    title = it.title,
                    picture = it.picture,
                    tag = it.tag
                ) {
                    onEvent(MainEvent.GoToDetailScreen(it.tag))
                }
            }
        }
    }
}