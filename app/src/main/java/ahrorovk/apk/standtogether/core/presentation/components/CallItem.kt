package ahrorovk.apk.standtogether.core.presentation.components

import ahrorovk.apk.standtogether.R
import ahrorovk.apk.standtogether.core.util.models.OrganizationModel
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CallItem(
    orgModel: OrganizationModel
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = orgModel.organization,
            fontSize = 18.sp,
            style = TextStyle(
                fontFamily = FontFamily(
                    Font(R.font.montserratregular),
                    Font(R.font.montserratregular, FontWeight(200)),
                )
            )
        )
        Spacer(modifier = Modifier.padding(5.dp))

        Text(
            text = orgModel.description,
            fontSize = 16.sp,
            style = TextStyle(
                fontFamily = FontFamily(
                    Font(R.font.montserratregular),
                    Font(R.font.montserratregular, FontWeight(200)),
                )
            )
        )

        Spacer(modifier = Modifier.padding(5.dp))


        orgModel.points.forEach { point ->
            PointItem(point = point)
        }
        Divider(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        )
    }
}