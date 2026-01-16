package com.myproject.summonerstoolkit.presentation.viewmodel

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.myproject.summonerstoolkit.analytics.AnalyticsManager
import com.myproject.summonerstoolkit.domain.model.CounterChampion
import com.myproject.summonerstoolkit.domain.model.CounterData
import com.myproject.summonerstoolkit.domain.model.CounterDifficulty
import com.myproject.summonerstoolkit.domain.model.SynergyChampion
import com.myproject.summonerstoolkit.domain.repository.CounterRepository
import com.myproject.summonerstoolkit.testutil.TestDispatcherRule
import com.myproject.summonerstoolkit.util.Resource
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CounterViewModelTest {

    @get:Rule
    val testDispatcherRule = TestDispatcherRule()

    private lateinit var viewModel: CounterViewModel
    private lateinit var counterRepository: CounterRepository
    private lateinit var analyticsManager: AnalyticsManager

    private val testChampionId = "Ahri"
    private val testCounterData = CounterData(
        championId = testChampionId,
        championName = "Ahri",
        counters = listOf(
            createTestCounterChampion("Zed", "Zed", 54.5f),
            createTestCounterChampion("Fizz", "Fizz", 53.2f)
        ),
        strongAgainst = listOf(
            createTestCounterChampion("Veigar", "Veigar", 45.3f),
            createTestCounterChampion("Lux", "Lux", 46.1f)
        ),
        synergies = listOf(
            createTestSynergyChampion("Jinx", "Jinx", "ADC"),
            createTestSynergyChampion("Nautilus", "Nautilus", "Support")
        )
    )

    @Before
    fun setup() {
        counterRepository = mockk()
        analyticsManager = mockk(relaxed = true)
    }

    private fun createViewModel(): CounterViewModel {
        return CounterViewModel(
            counterRepository = counterRepository,
            analyticsManager = analyticsManager
        )
    }

    @Test
    fun `initial state should have default values`() = runTest {
        viewModel = createViewModel()

        viewModel.uiState.test {
            val state = awaitItem()
            assertThat(state.isLoading).isFalse()
            assertThat(state.counterData).isNull()
            assertThat(state.error).isNull()
            assertThat(state.selectedTab).isEqualTo(0)
        }
    }

    @Test
    fun `loadCounterData sets loading state then success`() = runTest {
        coEvery { counterRepository.getCounterData(testChampionId) } returns Resource.Success(testCounterData)
        viewModel = createViewModel()

        viewModel.loadCounterData(testChampionId)
        advanceUntilIdle()

        viewModel.uiState.test {
            val state = awaitItem()
            assertThat(state.isLoading).isFalse()
            assertThat(state.counterData).isEqualTo(testCounterData)
            assertThat(state.error).isNull()
        }
    }

    @Test
    fun `loadCounterData logs analytics on success`() = runTest {
        coEvery { counterRepository.getCounterData(testChampionId) } returns Resource.Success(testCounterData)
        viewModel = createViewModel()

        viewModel.loadCounterData(testChampionId)
        advanceUntilIdle()

        verify { analyticsManager.logCounterPickView(testChampionId) }
    }

    @Test
    fun `loadCounterData sets error state on failure`() = runTest {
        val errorMessage = "Network error"
        coEvery { counterRepository.getCounterData(testChampionId) } returns Resource.Error(errorMessage)
        viewModel = createViewModel()

        viewModel.loadCounterData(testChampionId)
        advanceUntilIdle()

        viewModel.uiState.test {
            val state = awaitItem()
            assertThat(state.isLoading).isFalse()
            assertThat(state.counterData).isNull()
            assertThat(state.error).isEqualTo(errorMessage)
        }
    }

    @Test
    fun `selectTab updates selectedTab state`() = runTest {
        viewModel = createViewModel()

        viewModel.selectTab(1)

        viewModel.uiState.test {
            val state = awaitItem()
            assertThat(state.selectedTab).isEqualTo(1)
        }
    }

    @Test
    fun `selectTab can switch between all tabs`() = runTest {
        viewModel = createViewModel()

        // Tab 0 (Counters)
        viewModel.selectTab(0)
        viewModel.uiState.test {
            assertThat(awaitItem().selectedTab).isEqualTo(0)
        }

        // Tab 1 (Strong Against)
        viewModel.selectTab(1)
        viewModel.uiState.test {
            assertThat(awaitItem().selectedTab).isEqualTo(1)
        }

        // Tab 2 (Synergies)
        viewModel.selectTab(2)
        viewModel.uiState.test {
            assertThat(awaitItem().selectedTab).isEqualTo(2)
        }
    }

    @Test
    fun `hasCounterData delegates to repository`() = runTest {
        every { counterRepository.hasCounterData(testChampionId) } returns true
        viewModel = createViewModel()

        val result = viewModel.hasCounterData(testChampionId)

        assertThat(result).isTrue()
        verify { counterRepository.hasCounterData(testChampionId) }
    }

    @Test
    fun `hasCounterData returns false when repository returns false`() = runTest {
        every { counterRepository.hasCounterData(testChampionId) } returns false
        viewModel = createViewModel()

        val result = viewModel.hasCounterData(testChampionId)

        assertThat(result).isFalse()
    }

    @Test
    fun `counter data contains correct number of counters`() = runTest {
        coEvery { counterRepository.getCounterData(testChampionId) } returns Resource.Success(testCounterData)
        viewModel = createViewModel()

        viewModel.loadCounterData(testChampionId)
        advanceUntilIdle()

        viewModel.uiState.test {
            val state = awaitItem()
            assertThat(state.counterData?.counters).hasSize(2)
            assertThat(state.counterData?.strongAgainst).hasSize(2)
            assertThat(state.counterData?.synergies).hasSize(2)
        }
    }

    private fun createTestCounterChampion(
        id: String,
        name: String,
        winRate: Float
    ): CounterChampion {
        return CounterChampion(
            championId = id,
            championName = name,
            imageUrl = "https://test.com/$id.png",
            winRate = winRate,
            pickRate = 10.0f,
            difficulty = CounterDifficulty.MEDIUM,
            tips = listOf("Test tip 1", "Test tip 2")
        )
    }

    private fun createTestSynergyChampion(
        id: String,
        name: String,
        role: String
    ): SynergyChampion {
        return SynergyChampion(
            championId = id,
            championName = name,
            imageUrl = "https://test.com/$id.png",
            winRate = 55.0f,
            synergyScore = 8.5f,
            role = role
        )
    }
}
