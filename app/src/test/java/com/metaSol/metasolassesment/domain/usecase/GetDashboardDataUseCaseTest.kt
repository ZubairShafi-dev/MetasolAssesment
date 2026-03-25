package com.metaSol.metasolassesment.domain.usecase

import com.metaSol.metasolassesment.domain.model.DashboardData
import com.metaSol.metasolassesment.domain.model.DashboardStatus
import com.metaSol.metasolassesment.domain.repository.DashboardRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class GetDashboardDataUseCaseTest {

    private val repository: DashboardRepository = mockk()
    private val useCase = GetDashboardDataUseCase(repository)

    @Test
    fun `invoke should return data from repository`() = runBlocking {
        // Given
        val expectedData = DashboardData(
            title = "Test Title",
            items = emptyList(),
            recommendation = "Test Rec",
            status = DashboardStatus.NORMAL
        )
        coEvery { repository.getDashboardData() } returns expectedData

        // When
        val result = useCase()

        // Then
        assertEquals(expectedData, result)
    }
}
