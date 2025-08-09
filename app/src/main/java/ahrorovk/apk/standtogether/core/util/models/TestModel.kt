package ahrorovk.apk.standtogether.core.util.models

data class TestModel(
    val question: String = "",
    val variants: List<String> = listOf("A","B","C","D"),
    val rightInd: Int = 0
)
