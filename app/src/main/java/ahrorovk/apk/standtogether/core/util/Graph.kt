package ahrorovk.apk.standtogether.core.util

sealed class Graph(val route: String) {
    object MainGraph : Graph("MainGraph")
}