package ahrorovk.apk.standtogether.test.presentation.test

data class TestState(
    val selectedItem: String = "",
    val ecologyCommonScore: Int = 0,
    val advicesCommonScore: Int = 0,
    val testId: Int = 0,
    val testType: Int = 0,
    val language:String = "tg"
)
