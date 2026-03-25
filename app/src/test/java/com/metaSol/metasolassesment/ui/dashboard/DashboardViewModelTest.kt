package com.metaSol.metasolassesment.ui.dashboard

import app.cash.turbine.test
import com.metaSol.metasolassesment.domain.model.DashboardData
import com.metaSol.metasolassesment.domain.model.DashboardStatus
import com.metaSol.metasolassesment.domain.usecase.GetDashboardDataUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DashboardViewModelTest {

    private val getDashboardDataUseCase: GetDashboardDataUseCase = mockk()
    private lateinit var viewModel: DashboardViewModel
    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `fetchDashboardData should update state to Success when data is fetched`() = runTest {
        // Given
        val expectedData = DashboardData(
            title = "Test AI",
            items = emptyList(),
            recommendation = "Everything is great",
            status = DashboardStatus.NORMAL
        )
        coEvery { getDashboardDataUseCase() } returns expectedData

        // When
        viewModel = DashboardViewModel(getDashboardDataUseCase)

        // Then
        viewModel.uiState.test {
            assertEquals(DashboardUiState.Success(expectedData), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `fetchDashboardData should update state to Error when exception occurs`() = runTest {
        // Given
        val errorMessage = "Network Error"
        coEvery { getDashboardDataUseCase() } throws Exception(errorMessage)

        // When
        viewModel = DashboardViewModel(getDashboardDataUseCase)

        // Then
        viewModel.uiState.test {
            assertEquals(DashboardUiState.Error(errorMessage), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }
}
