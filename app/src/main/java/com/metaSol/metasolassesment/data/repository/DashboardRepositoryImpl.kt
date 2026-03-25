package com.metaSol.metasolassesment.data.repository

import com.metaSol.metasolassesment.data.remote.DashboardApiService
import com.metaSol.metasolassesment.data.remote.DashboardResponseDto
import com.metaSol.metasolassesment.domain.model.DashboardData
import com.metaSol.metasolassesment.domain.model.DashboardItem
import com.metaSol.metasolassesment.domain.model.DashboardStatus
import com.metaSol.metasolassesment.domain.repository.DashboardRepository
import javax.inject.Inject

class DashboardRepositoryImpl @Inject constructor(
    private val apiService: DashboardApiService
) : DashboardRepository {

    override suspend fun getDashboardData(): DashboardData {
        val response = apiService.getDashboardData()
        return response.toDomain()
    }

    private fun DashboardResponseDto.toDomain(): DashboardData {
        return DashboardData(
            title = this.title,
            items = this.items.map { DashboardItem(it.id, it.label, it.value) },
            recommendation = this.recommendation,
            status = try {
                DashboardStatus.valueOf(this.status.uppercase())
            } catch (e: Exception) {
                DashboardStatus.NORMAL
            }
        )
    }
}
