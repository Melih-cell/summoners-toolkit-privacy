package com.myproject.summonerstoolkit.presentation.viewmodel

import com.google.common.truth.Truth.assertThat
import com.myproject.summonerstoolkit.analytics.AnalyticsManager
import com.myproject.summonerstoolkit.data.local.StatisticsDataProvider
import com.myproject.summonerstoolkit.domain.model.ChampionRole
import com.myproject.summonerstoolkit.domain.model.ChampionStatistics
import com.myproject.summonerstoolkit.domain.model.PatchStatistics
import com.myproject.summonerstoolkit.domain.model.RoleStatistics
import com.myproject.summonerstoolkit.domain.model.StatsTier
import com.myproject.summonerstoolkit.domain.model.StatsTrend
import com.myproject.summonerstoolkit.presentation.ui.screens.statistics.SortBy
import com.myproject.summonerstoolkit.testutil.TestDispatcherRule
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
class StatisticsViewModelTest {

    @get:Rule
    val testDispatcherRule = TestDispatcherRule()

    private lateinit var viewModel: StatisticsViewModel
    private lateinit var statisticsDataProvider: StatisticsDataProvider
    private lateinit var analyticsManager: AnalyticsManager

    private val testChampions = listOf(
        createChampionStats("ahri", "Ahri", ChampionRole.MID, StatsTier.S, 52.5f, 10.0f, 5.0f),
        createChampionStats("yasuo", "Yasuo", ChampionRole.MID, StatsTier.A, 49.5f, 15.0f, 12.0f),
        createChampionStats("jinx", "Jinx", ChampionRole.ADC, StatsTier.S_PLUS, 53.0f, 8.0f, 3.0f),
        createChampionStats("leona", "Leona", ChampionRole.SUPPORT, StatsTier.S, 51.0f, 6.0f, 2.0f),
        createChampionStats("garen", "Garen", ChampionRole.TOP, StatsTier.A_PLUS, 51.5f, 4.0f, 1.0f)
    )

    private val testPatchStatistics = PatchStatistics(
        patch = "25.1",
        date = "2025-01-15",
        roleStats = listOf(
            RoleStatistics(ChampionRole.MID, testChampions.filter { it.role == ChampionRole.MID }),
            RoleStatistics(ChampionRole.ADC, testChampions.filter { it.role == ChampionRole.ADC }),
            RoleStatistics(ChampionRole.SUPPORT, testChampions.filter { it.role == ChampionRole.SUPPORT }),
            RoleStatistics(ChampionRole.TOP, testChampions.filter { it.role == ChampionRole.TOP })
        ),
        topWinRate = testChampions[2], // Jinx
        topPickRate = testChampions[1], // Yasuo
        topBanRate = testChampions[1] // Yasuo
    )

    @Before
    fun setup() {
        statisticsDataProvider = mockk()
        analyticsManager = mockk(relaxed = true)

        every { statisticsDataProvider.getPatchStatistics() } returns testPatchStatistics
        every { statisticsDataProvider.getChampionStatistics(any()) } returns null
    }

    private fun createViewModel(): StatisticsViewModel {
        return StatisticsViewModel(statisticsDataProvider, analyticsManager)
    }

    @Test
    fun `initial state loads statistics`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertThat(state.isLoading).isFalse()
        assertThat(state.patchStatistics).isNotNull()
        assertThat(state.patchStatistics?.patch).isEqualTo("25.1")
    }

    @Test
    fun `initial state has all champions when no role selected`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertThat(state.selectedRole).isNull()
        assertThat(state.filteredChampions).hasSize(5)
    }

    @Test
    fun `initial sortBy is TIER`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        assertThat(viewModel.uiState.value.sortBy).isEqualTo(SortBy.TIER)
    }

    @Test
    fun `selectRole filters champions by MID role`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.selectRole(ChampionRole.MID)

        val state = viewModel.uiState.value
        assertThat(state.selectedRole).isEqualTo(ChampionRole.MID)
        assertThat(state.filteredChampions).hasSize(2)
        assertThat(state.filteredChampions.all { it.role == ChampionRole.MID }).isTrue()
    }

    @Test
    fun `selectRole filters champions by ADC role`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.selectRole(ChampionRole.ADC)

        val state = viewModel.uiState.value
        assertThat(state.filteredChampions).hasSize(1)
        assertThat(state.filteredChampions.first().championName).isEqualTo("Jinx")
    }

    @Test
    fun `selectRole with null shows all champions`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.selectRole(ChampionRole.MID)
        assertThat(viewModel.uiState.value.filteredChampions).hasSize(2)

        viewModel.selectRole(null)
        assertThat(viewModel.uiState.value.filteredChampions).hasSize(5)
    }

    @Test
    fun `selectRole logs analytics event`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.selectRole(ChampionRole.TOP)

        verify { analyticsManager.logTierListView("TOP") }
    }

    @Test
    fun `setSortBy to WIN_RATE sorts champions by win rate descending`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.setSortBy(SortBy.WIN_RATE)

        val champions = viewModel.uiState.value.filteredChampions
        assertThat(champions.first().championName).isEqualTo("Jinx") // 53.0%
        assertThat(champions.last().championName).isEqualTo("Yasuo") // 49.5%
    }

    @Test
    fun `setSortBy to PICK_RATE sorts champions by pick rate descending`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.setSortBy(SortBy.PICK_RATE)

        val champions = viewModel.uiState.value.filteredChampions
        assertThat(champions.first().championName).isEqualTo("Yasuo") // 15.0%
    }

    @Test
    fun `setSortBy to BAN_RATE sorts champions by ban rate descending`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.setSortBy(SortBy.BAN_RATE)

        val champions = viewModel.uiState.value.filteredChampions
        assertThat(champions.first().championName).isEqualTo("Yasuo") // 12.0%
    }

    @Test
    fun `setSortBy to TIER sorts champions by tier rank`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        // First sort by something else
        viewModel.setSortBy(SortBy.WIN_RATE)
        // Then sort by tier
        viewModel.setSortBy(SortBy.TIER)

        val champions = viewModel.uiState.value.filteredChampions
        assertThat(champions.first().tier).isEqualTo(StatsTier.S_PLUS)
    }

    @Test
    fun `filter and sort work together`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.selectRole(ChampionRole.MID)
        viewModel.setSortBy(SortBy.WIN_RATE)

        val champions = viewModel.uiState.value.filteredChampions
        assertThat(champions).hasSize(2)
        assertThat(champions.first().championName).isEqualTo("Ahri") // 52.5%
        assertThat(champions.last().championName).isEqualTo("Yasuo") // 49.5%
    }

    @Test
    fun `getChampionStatistics returns champion from provider`() = runTest {
        val ahriStats = testChampions.first()
        every { statisticsDataProvider.getChampionStatistics("ahri") } returns ahriStats

        viewModel = createViewModel()
        advanceUntilIdle()

        val result = viewModel.getChampionStatistics("ahri")
        assertThat(result).isEqualTo(ahriStats)
    }

    @Test
    fun `getChampionStatistics returns null for unknown champion`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        val result = viewModel.getChampionStatistics("unknown")
        assertThat(result).isNull()
    }

    @Test
    fun `error state is set when data provider throws exception`() = runTest {
        every { statisticsDataProvider.getPatchStatistics() } throws RuntimeException("Data error")

        viewModel = createViewModel()
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertThat(state.isLoading).isFalse()
        assertThat(state.error).isEqualTo("Data error")
    }

    @Test
    fun `analytics screen view is logged on load`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        verify { analyticsManager.logScreenView("Statistics") }
    }

    @Test
    fun `analytics error is logged on exception`() = runTest {
        val exception = RuntimeException("Data error")
        every { statisticsDataProvider.getPatchStatistics() } throws exception

        viewModel = createViewModel()
        advanceUntilIdle()

        verify { analyticsManager.logError("StatisticsViewModel", "Failed to load statistics", exception) }
    }

    private fun createChampionStats(
        id: String,
        name: String,
        role: ChampionRole,
        tier: StatsTier,
        winRate: Float,
        pickRate: Float,
        banRate: Float
    ): ChampionStatistics {
        return ChampionStatistics(
            championId = id,
            championName = name,
            imageUrl = "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/${name}_0.jpg",
            role = role,
            tier = tier,
            winRate = winRate,
            pickRate = pickRate,
            banRate = banRate,
            kda = 2.5f,
            gamesPlayed = 10000,
            patch = "25.1",
            trend = StatsTrend.STABLE,
            counters = emptyList(),
            strongAgainst = emptyList()
        )
    }
}
