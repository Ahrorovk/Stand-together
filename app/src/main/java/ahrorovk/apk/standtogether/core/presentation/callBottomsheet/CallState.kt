package ahrorovk.apk.standtogether.core.presentation.callBottomsheet

import ahrorovk.apk.standtogether.core.util.ecologyOrganizations
import ahrorovk.apk.standtogether.core.util.ecologyTjOrganizations
import ahrorovk.apk.standtogether.core.util.models.OrganizationModel

data class CallState(
    val language: String = "tg",
    val organizationTj: List<OrganizationModel> = ecologyTjOrganizations,
    val organization: List<OrganizationModel> = ecologyOrganizations
)
