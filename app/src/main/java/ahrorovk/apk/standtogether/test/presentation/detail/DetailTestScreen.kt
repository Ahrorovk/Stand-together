package ahrorovk.apk.standtogether.test.presentation.detail

import ahrorovk.apk.standtogether.R
import ahrorovk.apk.standtogether.core.presentation.components.CustomButton
import ahrorovk.apk.standtogether.test.presentation.components.CustomVariantButton
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun DetailTestScreen(
    state: DetailTestState,
    onEvent: (DetailTestEvent) -> Unit
) {
    val scope = rememberCoroutineScope()
    Column {
        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            LazyColumn(modifier = Modifier.padding(horizontal = 12.dp)) {
                item {

                    if (state.selectedEcologyTestNumber <= if (state.testType == 0) state.ecologyTests.size - 1 else state.advicesTests.size - 1) {

                        (if (state.testType == 0) (
                                if (state.language == "tg") state.ecologyTjTests
                                else state.ecologyTests)
                        else (
                                if (state.language == "tg") state.advicesTjTests
                                else state.advicesTests))[state.selectedEcologyTestNumber].let { test ->
                            Text(
                                modifier = Modifier.padding(horizontal = 12.dp),
                                text = test.question, style =
                                TextStyle(
                                    fontFamily = FontFamily(
                                        Font(R.font.montserratsemibold),
                                        Font(R.font.montserratsemibold, FontWeight.W200)
                                    )
                                ),
                                fontSize = 20.sp
                            )

                            Spacer(modifier = Modifier.padding(12.dp))

                            test.variants.forEachIndexed { ind, it ->
                                CustomVariantButton(
                                    variant = it,
                                    onValueChange = {
                                        scope.launch {
                                            onEvent(DetailTestEvent.OnIndChange(it))
                                            delay(1000)
                                            onEvent(DetailTestEvent.OnTestIdChange(state.selectedEcologyTestNumber + 1))
                                            onEvent(
                                                DetailTestEvent.OnScoreChange(
                                                    if (state.testType == 0)
                                                        if (it == test.rightInd)
                                                            state.ecologyScore + 1 else state.ecologyScore
                                                    else {
                                                        if (it == test.rightInd)
                                                            state.advicesScore + 1 else state.advicesScore
                                                    }
                                                )
                                            )
                                            onEvent(
                                                DetailTestEvent.OnTestIndChange(
                                                    state.selectedEcologyTestNumber + 1,
                                                    state.testType
                                                )
                                            )
                                        }
                                    }, id = ind,
                                    value = state.selectedIndex,
                                    rightInd = test.rightInd
                                )

                                Spacer(modifier = Modifier.padding(6.dp))

                            }
                        }
                    } else {
                        Text(
                            text = "${if (state.testType == 0) state.ecologyScore else state.advicesScore}",
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center,
                            style =
                            TextStyle(
                                fontFamily = FontFamily(
                                    Font(R.font.axiformamedium),
                                    Font(R.font.axiformamedium, FontWeight.SemiBold)
                                )
                            ),
                            fontSize = 64.sp,
                        )
                        Spacer(modifier = Modifier.padding(10.dp))
                        Text(
                            text = if (state.language == "tg") "Ҷавобҳои дуруст" else "Правильных ответов",
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center,
                            style =
                            TextStyle(
                                fontFamily = FontFamily(
                                    Font(R.font.montserratregular),
                                    Font(R.font.montserratregular, FontWeight(200))
                                )
                            ),
                            fontSize = 20.sp,
                        )

                        Spacer(modifier = Modifier.padding(15.dp))

                        CustomButton(title = if (state.language == "tg") "Идома" else "Продолжить") {
                            onEvent(DetailTestEvent.GoToTestScreen)
                        }
                    }
                }
            }
        }
    }
}