package ahrorovk.apk.standtogether.test.presentation.test

import ahrorovk.apk.standtogether.core.presentation.components.CustomFloatingActionButton
import ahrorovk.apk.standtogether.core.presentation.components.PostItem
import ahrorovk.apk.standtogether.core.util.listOfPosts
import ahrorovk.apk.standtogether.core.util.listOfTjPosts
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun TestScreen(
    state: TestState,
    onEvent: (TestEvent) -> Unit
) {
    val coroutine = rememberCoroutineScope()
    Scaffold(floatingActionButton = {
        CustomFloatingActionButton {
            onEvent(TestEvent.GoToCallBottomSheet)
        }
    }) { it_ ->
        LazyColumn {
            item() {
                (if (state.language == "tg") listOfTjPosts else listOfPosts).forEachIndexed { ind, it ->
                    PostItem(
                        title = it.title,
                        picture = it.picture,
                        tag = if (ind == 0) {
                            if (state.ecologyCommonScore > 0)
                                "${state.ecologyCommonScore * 10} очков"
                            else ""
                        } else {
                            if (state.advicesCommonScore > 0)
                                "${state.advicesCommonScore * 10} очков"
                            else
                                ""
                        }
                    ) {
                        coroutine.launch {
                            onEvent(TestEvent.OnTestIdChange(ind))
                            delay(100)
                            onEvent(TestEvent.GoToDetailScreen(ind))
                        }
                    }
                }
            }
        }
    }
}