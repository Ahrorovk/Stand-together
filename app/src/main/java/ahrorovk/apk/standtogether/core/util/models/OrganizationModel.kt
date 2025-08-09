package ahrorovk.apk.standtogether.core.util.models

data class OrganizationModel(
    val organization: String,
    val points: List<OrganizationPoints> = emptyList(),
    val description: String = "",
    val city: String = ""
)
data class OrganizationPoints(
    val address: String,
    val phoneNumber: String,
    val email: String = "",
    val site: String = ""
)
