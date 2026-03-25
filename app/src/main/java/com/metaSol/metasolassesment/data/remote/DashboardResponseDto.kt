package com.metaSol.metasolassesment.data.remote

import com.google.gson.annotations.SerializedName

data class DashboardResponseDto(
    @SerializedName("title") val title: String,
    @SerializedName("items") val items: List<DashboardItemDto>,
    @SerializedName("recommendation") val recommendation: String,
    @SerializedName("status") val status: String
)

data class DashboardItemDto(
    @SerializedName("id") val id: String,
    @SerializedName("label") val label: String,
    @SerializedName("value") val value: String
)
