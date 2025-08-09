package ahrorovk.apk.standtogether.test.presentation.components

import android.util.Log
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun CustomVariantButton(
    variant: String,
    onValueChange: (Int) -> Unit,
    value: Int,
    id: Int,
    rightInd: Int
) {
    Button(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .padding(horizontal = 12.dp),
        shape = RoundedCornerShape(12.dp),
        onClick = {
            if (value == -1)
                onValueChange(id)
        },
        colors = ButtonDefaults
            .buttonColors(
                if (value != -1 && rightInd == id) Color.Green
                else if (value != -1 && value != rightInd) Color.Red
                else MaterialTheme.colorScheme.primary
            )
    ) {
        Text(text = variant, color = MaterialTheme.colorScheme.background)
    }
}