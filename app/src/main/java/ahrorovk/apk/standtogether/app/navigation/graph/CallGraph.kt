package ahrorovk.apk.standtogether.app.navigation.graph

import ahrorovk.apk.standtogether.core.presentation.callBottomsheet.CallBottomSheet
import ahrorovk.apk.standtogether.core.presentation.callBottomsheet.CallViewModel
import ahrorovk.apk.standtogether.core.util.BottomSheet
import ahrorovk.apk.standtogether.core.util.Constants
import ahrorovk.apk.standtogether.core.util.Graph
import ahrorovk.apk.standtogether.core.util.Routes
import ahrorovk.apk.standtogether.main.presentation.age.AgeEvent
import ahrorovk.apk.standtogether.main.presentation.age.AgeScreen
import ahrorovk.apk.standtogether.main.presentation.age.AgeViewModel
import ahrorovk.apk.standtogether.main.presentation.detail.DetailEvent
import ahrorovk.apk.standtogether.main.presentation.detail.DetailScreen
import ahrorovk.apk.standtogether.main.presentation.detail.DetailViewModel
import ahrorovk.apk.standtogether.main.presentation.main.MainEvent
import ahrorovk.apk.standtogether.main.presentation.main.MainScreen
import ahrorovk.apk.standtogether.main.presentation.main.MainViewModel
import ahrorovk.apk.standtogether.settings.presentation.SettingsEvent
import ahrorovk.apk.standtogether.settings.presentation.SettingsScreen
import ahrorovk.apk.standtogether.settings.presentation.SettingsViewModel
import ahrorovk.apk.standtogether.start.presentation.StartEvent
import ahrorovk.apk.standtogether.start.presentation.StartScreen
import ahrorovk.apk.standtogether.start.presentation.StartViewModel
import ahrorovk.apk.standtogether.test.presentation.detail.DetailTestEvent
import ahrorovk.apk.standtogether.test.presentation.detail.DetailTestScreen
import ahrorovk.apk.standtogether.test.presentation.detail.DetailTestViewModel
import ahrorovk.apk.standtogether.test.presentation.test.TestEvent
import ahrorovk.apk.standtogether.test.presentation.test.TestScreen
import ahrorovk.apk.standtogether.test.presentation.test.TestViewModel
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.google.accompanist.navigation.material.ExperimentalMaterialNavigationApi
import com.google.accompanist.navigation.material.bottomSheet
import kotlinx.coroutines.delay

@ExperimentalMaterialNavigationApi
fun NavGraphBuilder.CallNavGraph(navController: NavController, topBarTitle: MutableState<String>) {
    navigation(
        route = Graph.MainGraph.route,
        startDestination = Routes.StartScreen.route
    ) {
        composable(Routes.StartScreen.route) {
            val viewModel = hiltViewModel<StartViewModel>()
            val state = viewModel.state.collectAsState()

            StartScreen(state.value) { startEvent ->
                when (startEvent) {
                    StartEvent.GoToAgeScreen -> {
                        navController.navigate(Routes.AgeScreen.route) {
                            popUpTo(Routes.StartScreen.route) {
                                inclusive = true
                            }
                        }
                    }

                    StartEvent.GoToMainScreen -> {
                        navController.navigate(Routes.MainScreen.route) {
                            popUpTo(Routes.StartScreen.route) {
                                inclusive = true
                            }
                        }
                    }

                    else -> viewModel.onEvent(startEvent)
                }
            }

        }

        composable(Routes.MainScreen.route) {
            val viewModel = hiltViewModel<MainViewModel>()
            val state = viewModel.state.collectAsState()
            MainScreen(state = state.value) { event ->
                when (event) {
                    is MainEvent.GoToDetailScreen -> {
                        navController.navigate(
                            Routes.DetailScreen.route.replace(
                                "{${Constants.DETAIL_ID_ARG}}",
                                event.tag,
                            )
                        )
                    }

                    MainEvent.GoToCallBottomSheet -> {
                        navController.navigate(
                            BottomSheet.CallBottomSheet.route
                        )
                    }

                    else -> viewModel.onEvent(event)
                }
            }
        }
        composable(Routes.AgeScreen.route) {
            val viewModel = hiltViewModel<AgeViewModel>()
            val state = viewModel.state.collectAsState()
            AgeScreen(state = state.value) { event ->
                when (event) {
                    AgeEvent.ToMainScreen -> {
                        navController.navigate(Routes.MainScreen.route) {
                            popUpTo(Routes.AgeScreen.route) {
                                inclusive = true
                            }
                        }
                    }

                    else -> viewModel.onEvent(event)
                }
            }
        }
        composable(Routes.SettingsScreen.route) {
            val viewModel = hiltViewModel<SettingsViewModel>()
            val state = viewModel.state.collectAsState()

            SettingsScreen(state = state.value) { settingsEvent ->
                when (settingsEvent) {
                    SettingsEvent.GoToCallBottomSheet -> {
                        navController.navigate(
                            BottomSheet.CallBottomSheet.route
                        )
                    }

                    else -> viewModel.onEvent(settingsEvent)
                }
            }
        }
        composable(Routes.TestScreen.route) {
            val viewModel = hiltViewModel<TestViewModel>()
            val state = viewModel.state.collectAsState()

            TestScreen(state = state.value) { testEvent ->
                when (testEvent) {
                    is TestEvent.GoToDetailScreen -> {
                        navController.navigate(
                            Routes.DetailTestScreen.route.replace(
                                "{${Constants.DETAIL_TEST_ID_ARG}}/{${Constants.DETAIL_TEST_TYPE_ARG}}",
                                "${state.value.testId}/${testEvent.testType}",
                            )
                        )
                    }

                    TestEvent.GoToCallBottomSheet -> {
                        navController.navigate(BottomSheet.CallBottomSheet.route)
                    }

                    else -> viewModel.onEvent(testEvent)
                }
            }
        }
        composable(
            route = Routes.DetailScreen.route,
            arguments = listOf(
                navArgument(Constants.DETAIL_ID_ARG) {
                    type = NavType.StringType
                })
        ) { backstackEntry ->
            val detailId = backstackEntry.arguments?.getString(Constants.DETAIL_ID_ARG) ?: ""

            val viewModel = hiltViewModel<DetailViewModel>()
            val state = viewModel.state.collectAsState()

            LaunchedEffect(key1 = true) {
                viewModel.onEvent(DetailEvent.OnTagChange(detailId))
                delay(200)
                viewModel.onEvent(DetailEvent.OnPostChange)
                delay(100)
                topBarTitle.value = state.value.selectedPost.title
            }
            DetailScreen(state = state.value) { detailEvent ->
                when (detailEvent) {
                    else -> viewModel.onEvent(detailEvent)
                }
            }
        }
        composable(
            route = Routes.DetailTestScreen.route,
            arguments = listOf(
                navArgument(Constants.DETAIL_TEST_ID_ARG) {
                    type = NavType.IntType
                }, navArgument(Constants.DETAIL_TEST_TYPE_ARG) {
                    type = NavType.IntType
                }
            )
        ) { backstackEntry ->
            val testInd = backstackEntry.arguments?.getInt(Constants.DETAIL_TEST_ID_ARG) ?: 0
            val testType = backstackEntry.arguments?.getInt(Constants.DETAIL_TEST_TYPE_ARG) ?: 0

            val viewModel = hiltViewModel<DetailTestViewModel>()
            val state = viewModel.state.collectAsState()

            LaunchedEffect(key1 = true) {
                viewModel.onEvent(DetailTestEvent.OnTestIndChange(testInd, testType))
                delay(200)
                viewModel.onEvent(DetailTestEvent.OnPostChange)
                delay(100)
                topBarTitle.value =
                    "${(if (testType == 0) state.value.ecologyScore else state.value.advicesScore) * 10} ${if (state.value.language == "tg") "хол" else "очков"}"
            }
            DetailTestScreen(state = state.value) { detailEvent ->
                when (detailEvent) {
                    is DetailTestEvent.OnTestIndChange -> {
                        navController.navigate(
                            Routes.DetailTestScreen.route.replace(
                                "{${Constants.DETAIL_TEST_ID_ARG}}/{${Constants.DETAIL_TEST_TYPE_ARG}}",
                                "${detailEvent.testId}/${testType}",
                            )
                        ) {
                            popUpTo(Routes.DetailTestScreen.route) {
                                inclusive = true
                            }
                        }
                    }

                    DetailTestEvent.GoToTestScreen -> {
                        navController.navigate(Routes.TestScreen.route) {
                            popUpTo(Routes.DetailTestScreen.route) {
                                inclusive = true
                            }
                        }
                    }

                    else -> viewModel.onEvent(detailEvent)
                }
            }
        }
        bottomSheet(BottomSheet.CallBottomSheet.route) {
            val viewModel = hiltViewModel<CallViewModel>()
            val state = viewModel.state.collectAsState()
            CallBottomSheet(state = state.value) { event ->
                when (event) {
                    else -> viewModel.onEvent(event)
                }
            }
        }
    }
}