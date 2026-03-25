package com.metaSol.metasolassesment.ui.dashboard

import com.metaSol.metasolassesment.domain.model.DashboardData

sealed class DashboardUiState {
    object Loading : DashboardUiState()
    data class Success(val data: DashboardData) : DashboardUiState()
    data class Error(val message: String) : DashboardUiState()
}
