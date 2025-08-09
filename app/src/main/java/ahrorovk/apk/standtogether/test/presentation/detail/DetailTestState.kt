package ahrorovk.apk.standtogether.test.presentation.detail

import ahrorovk.apk.standtogether.core.util.models.PostModel
import ahrorovk.apk.standtogether.core.util.models.TestModel
import ahrorovk.apk.standtogether.core.util.testsAdvices
import ahrorovk.apk.standtogether.core.util.testsEcology
import ahrorovk.apk.standtogether.core.util.testsTjAdvices
import ahrorovk.apk.standtogether.core.util.testsTjEcology

data class DetailTestState(
    val state: Boolean = false,
    val selectedEcologyTestNumber: Int = 0,
    val selectedAdvicesTestNumber: Int = 0,
    val selectedPost: PostModel = PostModel(),
    val selectedAgeId: Int = 0,
    val selectedIndex: Int = -1,
    val testModel: TestModel = TestModel(),
    val ecologyTests: List<TestModel> = testsEcology,
    val ecologyTjTests: List<TestModel> = testsTjEcology,
    val advicesTests: List<TestModel> = testsAdvices,
    val advicesTjTests: List<TestModel> = testsTjAdvices,
    val ecologyScore: Int = 0,
    val advicesScore: Int = 0,
    val ecologyTestId: Int = 0,
    val advicesTestId: Int = 0,
    val testType: Int = 0,
    val language: String = "tg"
)
