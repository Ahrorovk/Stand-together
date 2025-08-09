package ahrorovk.apk.standtogether.app.navigation

import ahrorovk.apk.standtogether.app.navigation.components.StandTogetherBottomBar
import ahrorovk.apk.standtogether.app.navigation.graph.CallNavGraph
import ahrorovk.apk.standtogether.core.presentation.components.CustomIconButton
import ahrorovk.apk.standtogether.core.util.Graph
import ahrorovk.apk.standtogether.core.util.doesScreenHaveBottomBar
import ahrorovk.apk.standtogether.core.util.doesScreenHavePopBack
import ahrorovk.apk.standtogether.core.util.doesScreenHaveTopBar
import ahrorovk.apk.standtogether.core.util.getTopBarTitle
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.google.accompanist.navigation.material.ExperimentalMaterialNavigationApi
import com.google.accompanist.navigation.material.ModalBottomSheetLayout
import com.google.accompanist.navigation.material.rememberBottomSheetNavigator

@ExperimentalMaterialNavigationApi
@ExperimentalMaterial3Api
@Composable
fun Navigation() {
    val bottomSheetNavigator = rememberBottomSheetNavigator()
    val navController = rememberNavController(bottomSheetNavigator)

    val topBarTitle = remember { mutableStateOf("") }

    val currentScreen = navController.currentBackStackEntryAsState().value?.destination?.route ?: ""
    ModalBottomSheetLayout(bottomSheetNavigator) {
        Scaffold(
            bottomBar = {
                if (doesScreenHaveBottomBar(currentScreen)) {
                    StandTogetherBottomBar(navController)
                }
            },
            topBar = {
                if (doesScreenHaveTopBar(currentScreen))
                    TopAppBar(title = {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (getTopBarTitle(language = "tg",currentScreen).isNotEmpty())
                                    getTopBarTitle(language = "tg",currentScreen)
                                else topBarTitle.value,
                                color = MaterialTheme.colors.onBackground
                            )
                        }
                    },
                        navigationIcon = {
                            if (doesScreenHavePopBack(currentScreen))
                                CustomIconButton(icon = Icons.Filled.KeyboardArrowLeft) {
                                    navController.popBackStack()
                                }
                        }
                    )
            }
        ) { it ->
            NavHost(
                modifier = Modifier.padding(it),
                navController = navController,
                startDestination = Graph.MainGraph.route
            ) {
                CallNavGraph(navController, topBarTitle)
            }
        }
    }
}