package ahrorovk.apk.standtogether.core.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CustomButton(
    title: String,
    onValueChange: () -> Unit
) {
    Button(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .padding(horizontal = 12.dp),
        shape = RoundedCornerShape(12.dp),
        onClick = onValueChange,
        colors = ButtonDefaults
            .buttonColors(MaterialTheme.colorScheme.primary)
    ) {
        Text(text = title, color = MaterialTheme.colorScheme.background)
    }
}