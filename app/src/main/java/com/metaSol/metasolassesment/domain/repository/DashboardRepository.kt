package com.metaSol.metasolassesment.domain.repository

import com.metaSol.metasolassesment.domain.model.DashboardData
import kotlinx.coroutines.flow.Flow

interface DashboardRepository {
    suspend fun getDashboardData(): DashboardData
}
