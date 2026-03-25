package com.metaSol.metasolassesment.domain.usecase

import com.metaSol.metasolassesment.domain.model.DashboardData
import com.metaSol.metasolassesment.domain.repository.DashboardRepository
import javax.inject.Inject

class GetDashboardDataUseCase @Inject constructor(
    private val repository: DashboardRepository
) {
    suspend operator fun invoke(): DashboardData {
        return repository.getDashboardData()
    }
}
