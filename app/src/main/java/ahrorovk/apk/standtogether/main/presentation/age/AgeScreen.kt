package ahrorovk.apk.standtogether.main.presentation.age

import ahrorovk.apk.standtogether.core.presentation.components.CustomButton
import ahrorovk.apk.standtogether.main.presentation.components.CustomNumberPicker
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AgeScreen(
    state: AgeState,
    onEvent: (AgeEvent) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.secondary),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (state.language == "tg") "Интихоб кунед ки \n" else "Выберите \n",
                    fontSize = 38.sp,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = if (state.language == "tg") "шумо чандсолаед" else "сколько вам лет",
                    fontSize = 38.sp,
                    color = MaterialTheme.colorScheme.primary
                )

            }

            Spacer(modifier = Modifier.height(15.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CustomNumberPicker(value = state.selectedAge) { selectedAge ->
                    onEvent(AgeEvent.OnAgeStateChange(selectedAge))
                }
            }

            Spacer(modifier = Modifier.height(15.dp))

            CustomButton(title = if (state.language == "tg") "Идома" else "Продолжить") {
                onEvent(AgeEvent.OnFirstOpenKeyChange(true))
                onEvent(AgeEvent.ToMainScreen)
            }
        }
    }
}