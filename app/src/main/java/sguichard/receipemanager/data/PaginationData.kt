package sguichard.receipemanager.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Pagination(
    val page: Int,
    @SerialName("page_size") val pageSize: Int,
    @SerialName("next_page") val nextPage: Int,
    @SerialName("count_total") val countTotal: Int
)