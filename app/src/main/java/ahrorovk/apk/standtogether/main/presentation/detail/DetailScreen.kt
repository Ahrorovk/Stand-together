@file:OptIn(ExperimentalMaterial3Api::class)

package ahrorovk.apk.standtogether.main.presentation.detail

import ahrorovk.apk.standtogether.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DetailScreen(
    state: DetailState,
    onEvent: (DetailEvent) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 15.dp)
    ) {
        item {

            Spacer(modifier = Modifier.padding(15.dp))

            Image(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.7f)
                    .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)),
                painter = painterResource(id = state.selectedPost.picture),
                contentDescription = "postItem"
            )

            Spacer(modifier = Modifier.padding(15.dp))

            Text(
                text = state.selectedPost.title,
                fontSize = 20.sp,
                style = TextStyle(
                    fontFamily = FontFamily(
                        Font(R.font.montserratregular),
                        Font(R.font.montserratregular, FontWeight.W200)
                    )
                )
            )

            Spacer(modifier = Modifier.padding(15.dp))

            Text(
                text = state.selectedPost.description,
                style = TextStyle(
                    fontFamily = FontFamily(
                        Font(R.font.montserratregular),
                        Font(R.font.montserratregular, FontWeight.W200)
                    )
                )
            )
        }
    }
}