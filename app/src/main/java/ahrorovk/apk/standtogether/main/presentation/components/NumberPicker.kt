package ahrorovk.apk.standtogether.main.presentation.components

import androidx.compose.runtime.Composable
import com.chargemap.compose.numberpicker.NumberPicker

@Composable
fun CustomNumberPicker(
    value: Int,
    onValueChange: (Int) -> Unit
) {
    NumberPicker(
        value = value,
        range = 12..60,
        onValueChange = onValueChange
    )
}