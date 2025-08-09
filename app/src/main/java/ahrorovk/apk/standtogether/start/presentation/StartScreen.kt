package ahrorovk.apk.standtogether.start.presentation

import ahrorovk.apk.standtogether.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun StartScreen(
    state: StartState,
    onEvent: (StartEvent) -> Unit
) {
    val textColor = Brush.horizontalGradient(listOf(Color(0xFF225A9A), Color(0xFFFFFFFF)))
    LaunchedEffect(key1 = state.firstOpenKey) {
        delay(2000)

        onEvent(StartEvent.OnIsLoadingStateChange)

        if (state.firstOpenKey) {
            onEvent(StartEvent.GoToMainScreen)
        } else {
            onEvent(StartEvent.GoToAgeScreen)
        }
    }
    Box(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.secondary)
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        if (state.isLoading) {
            Text(
                text = stringResource(id = R.string.app_name),
                fontSize = 24.sp,
                style = TextStyle(
                    brush = textColor
                )
            )
        }
    }
}