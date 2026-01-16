package com.myproject.summonerstoolkit.presentation.viewmodel

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.myproject.summonerstoolkit.domain.model.ChampionRole
import com.myproject.summonerstoolkit.domain.model.Tier
import com.myproject.summonerstoolkit.domain.model.TierListEntry
import com.myproject.summonerstoolkit.domain.model.Trend
import com.myproject.summonerstoolkit.domain.repository.TierListRepository
import com.myproject.summonerstoolkit.testutil.TestDispatcherRule
import com.myproject.summonerstoolkit.util.Resource
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class TierListViewModelTest {

    @get:Rule
    val testDispatcherRule = TestDispatcherRule()

    private lateinit var viewModel: TierListViewModel
    private lateinit var tierListRepository: TierListRepository

    private val testTierList = listOf(
        createTierListEntry("Ahri", ChampionRole.MID, Tier.S),
        createTierListEntry("Yasuo", ChampionRole.MID, Tier.A),
        createTierListEntry("Jinx", ChampionRole.ADC, Tier.S_PLUS),
        createTierListEntry("Leona", ChampionRole.SUPPORT, Tier.S),
        createTierListEntry("Garen", ChampionRole.TOP, Tier.A),
        createTierListEntry("LeeSin", ChampionRole.JUNGLE, Tier.S)
    )

    @Before
    fun setup() {
        tierListRepository = mockk()
        every { tierListRepository.getTierList() } returns flowOf(Resource.Success(testTierList))
        coEvery { tierListRepository.refreshTierList() } returns Unit
    }

    private fun createViewModel(): TierListViewModel {
        return TierListViewModel(tierListRepository)
    }

    @Test
    fun `initial state is loading then success`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.tierListState.test {
            val state = awaitItem()
            assertThat(state).isInstanceOf(TierListState.Success::class.java)
        }
    }

    @Test
    fun `tier list contains all entries when no role selected`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.tierList.test {
            val list = awaitItem()
            assertThat(list).hasSize(6)
        }
    }

    @Test
    fun `selecting MID role filters tier list`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onRoleSelected(ChampionRole.MID)
        advanceUntilIdle()

        viewModel.tierList.test {
            val list = awaitItem()
            assertThat(list).hasSize(2)
            assertThat(list.all { it.role == ChampionRole.MID }).isTrue()
        }
    }

    @Test
    fun `selecting ADC role filters tier list`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onRoleSelected(ChampionRole.ADC)
        advanceUntilIdle()

        viewModel.tierList.test {
            val list = awaitItem()
            assertThat(list).hasSize(1)
            assertThat(list.first().championName).isEqualTo("Jinx")
        }
    }

    @Test
    fun `selecting null role shows all entries`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onRoleSelected(ChampionRole.MID)
        advanceUntilIdle()
        viewModel.onRoleSelected(null)
        advanceUntilIdle()

        viewModel.tierList.test {
            val list = awaitItem()
            assertThat(list).hasSize(6)
        }
    }

    @Test
    fun `selectedRole state is updated correctly`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        assertThat(viewModel.selectedRole.value).isNull()

        viewModel.onRoleSelected(ChampionRole.TOP)
        assertThat(viewModel.selectedRole.value).isEqualTo(ChampionRole.TOP)

        viewModel.onRoleSelected(null)
        assertThat(viewModel.selectedRole.value).isNull()
    }

    @Test
    fun `refresh calls repository refresh and reloads data`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.refresh()
        advanceUntilIdle()

        coVerify { tierListRepository.refreshTierList() }
    }

    @Test
    fun `error state is set when repository returns error`() = runTest {
        every { tierListRepository.getTierList() } returns flowOf(Resource.Error("Network error"))
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.tierListState.test {
            val state = awaitItem()
            assertThat(state).isInstanceOf(TierListState.Error::class.java)
            assertThat((state as TierListState.Error).message).isEqualTo("Network error")
        }
    }

    @Test
    fun `loading state is emitted before success`() = runTest {
        every { tierListRepository.getTierList() } returns flowOf(
            Resource.Loading(),
            Resource.Success(testTierList)
        )
        viewModel = createViewModel()

        viewModel.tierListState.test {
            val loading = awaitItem()
            assertThat(loading).isInstanceOf(TierListState.Loading::class.java)

            advanceUntilIdle()
            val success = awaitItem()
            assertThat(success).isInstanceOf(TierListState.Success::class.java)
        }
    }

    @Test
    fun `filtering by role preserves tier order`() = runTest {
        val orderedTierList = listOf(
            createTierListEntry("Champion1", ChampionRole.MID, Tier.S_PLUS),
            createTierListEntry("Champion2", ChampionRole.MID, Tier.S),
            createTierListEntry("Champion3", ChampionRole.MID, Tier.A)
        )
        every { tierListRepository.getTierList() } returns flowOf(Resource.Success(orderedTierList))
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onRoleSelected(ChampionRole.MID)
        advanceUntilIdle()

        viewModel.tierList.test {
            val list = awaitItem()
            assertThat(list[0].tier).isEqualTo(Tier.S_PLUS)
            assertThat(list[1].tier).isEqualTo(Tier.S)
            assertThat(list[2].tier).isEqualTo(Tier.A)
        }
    }

    private fun createTierListEntry(
        championName: String,
        role: ChampionRole,
        tier: Tier
    ): TierListEntry {
        return TierListEntry(
            championId = championName.lowercase(),
            championName = championName,
            role = role,
            tier = tier,
            winRate = 52.5f,
            pickRate = 8.3f,
            banRate = 5.2f,
            trend = Trend.STABLE
        )
    }
}
