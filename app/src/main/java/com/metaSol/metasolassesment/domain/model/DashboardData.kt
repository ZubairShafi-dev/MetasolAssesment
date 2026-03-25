package com.metaSol.metasolassesment.domain.model

data class DashboardData(
    val title: String,
    val items: List<DashboardItem>,
    val recommendation: String,
    val status: DashboardStatus
)

data class DashboardItem(
    val id: String,
    val label: String,
    val value: String
)

enum class DashboardStatus {
    NORMAL, WARNING, CRITICAL
}
