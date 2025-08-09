package ahrorovk.apk.standtogether.core.presentation.callBottomsheet

import ahrorovk.apk.standtogether.core.presentation.components.CallItem
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CallBottomSheet(
    state: CallState,
    onEvent: (CallEvent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.padding(6.dp))

        Divider(modifier = Modifier.width(50.dp))

        Spacer(modifier = Modifier.padding(20.dp))

        LazyColumn() {

            items(if (state.language == "tg") state.organization else state.organizationTj) { orgModel ->

                CallItem(orgModel = orgModel)

            }
        }
    }
}