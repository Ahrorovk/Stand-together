package ahrorovk.apk.standtogether.main.presentation.detail

import ahrorovk.apk.standtogether.core.util.models.PostModel

data class DetailState(
    val selectedAgeId: Int = 0,
    val selectedTag: String = "",
    val selectedPost: PostModel = PostModel(),
    val language: String = "tg"
)
