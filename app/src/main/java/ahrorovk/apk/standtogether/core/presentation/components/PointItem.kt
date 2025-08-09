package ahrorovk.apk.standtogether.core.presentation.components

import ahrorovk.apk.standtogether.R
import ahrorovk.apk.standtogether.core.util.models.OrganizationPoints
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun PointItem(
    point: OrganizationPoints
) {
    val context = LocalContext.current
    val dialerLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) {}
    val openBrowser = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        // Handle the result if needed
    }
    Column(
        modifier = Modifier
            .padding(horizontal = 6.dp)
            .fillMaxWidth()
    ) {
        Text(
            text = point.site,
            modifier = Modifier.clickable {
                val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(point.site))
                openBrowser.launch(browserIntent)
            },
            fontSize = 16.sp,
            style = TextStyle(
                fontFamily = FontFamily(
                    Font(R.font.montserratlight),
                    Font(R.font.montserratlight, FontWeight(100)),
                )
            )
        )
    }
}