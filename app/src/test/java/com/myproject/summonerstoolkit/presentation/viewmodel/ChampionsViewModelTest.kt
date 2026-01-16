package com.myproject.summonerstoolkit.presentation.viewmodel

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.myproject.summonerstoolkit.domain.model.Champion
import com.myproject.summonerstoolkit.domain.model.ChampionDetail
import com.myproject.summonerstoolkit.domain.model.ChampionInfo
import com.myproject.summonerstoolkit.domain.model.ChampionStats
import com.myproject.summonerstoolkit.domain.model.FavoriteChampion
import com.myproject.summonerstoolkit.domain.model.Passive
import com.myproject.summonerstoolkit.domain.repository.FavoriteRepository
import com.myproject.summonerstoolkit.domain.repository.VersionRepository
import com.myproject.summonerstoolkit.domain.usecase.GetChampionDetailUseCase
import com.myproject.summonerstoolkit.domain.usecase.GetChampionsUseCase
import com.myproject.summonerstoolkit.testutil.TestDispatcherRule
import com.myproject.summonerstoolkit.util.Resource
import com.myproject.summonerstoolkit.util.StringProvider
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
class ChampionsViewModelTest {

    @get:Rule
    val testDispatcherRule = TestDispatcherRule()

    private lateinit var viewModel: ChampionsViewModel
    private lateinit var getChampionsUseCase: GetChampionsUseCase
    private lateinit var getChampionDetailUseCase: GetChampionDetailUseCase
    private lateinit var versionRepository: VersionRepository
    private lateinit var favoriteRepository: FavoriteRepository
    private lateinit var stringProvider: StringProvider

    private val testChampions = listOf(
        createTestChampion("Ahri", "Ahri", listOf("Mage", "Assassin")),
        createTestChampion("Yasuo", "Yasuo", listOf("Fighter", "Assassin")),
        createTestChampion("Jinx", "Jinx", listOf("Marksman")),
        createTestChampion("Leona", "Leona", listOf("Tank", "Support"))
    )

    @Before
    fun setup() {
        getChampionsUseCase = mockk()
        getChampionDetailUseCase = mockk()
        versionRepository = mockk()
        favoriteRepository = mockk()
        stringProvider = mockk()

        every { versionRepository.getLatestVersion() } returns flowOf(Resource.Success("16.1.1"))
        every { getChampionsUseCase() } returns flowOf(Resource.Success(testChampions))
        every { stringProvider.getString(any()) } returns "Error"
    }

    private fun createViewModel(): ChampionsViewModel {
        return ChampionsViewModel(
            getChampionsUseCase = getChampionsUseCase,
            getChampionDetailUseCase = getChampionDetailUseCase,
            versionRepository = versionRepository,
            favoriteRepository = favoriteRepository,
            stringProvider = stringProvider
        )
    }

    @Test
    fun `initial state should be loading then success`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.championsState.test {
            val state = awaitItem()
            assertThat(state).isInstanceOf(ChampionsState.Success::class.java)
            val successState = state as ChampionsState.Success
            assertThat(successState.champions).hasSize(4)
        }
    }

    @Test
    fun `search query filters champions by name`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onSearchQueryChange("Ahri")
        advanceUntilIdle()

        viewModel.championsState.test {
            val state = awaitItem() as ChampionsState.Success
            assertThat(state.champions).hasSize(1)
            assertThat(state.champions.first().name).isEqualTo("Ahri")
        }
    }

    @Test
    fun `search query is case insensitive`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onSearchQueryChange("ahri")
        advanceUntilIdle()

        viewModel.championsState.test {
            val state = awaitItem() as ChampionsState.Success
            assertThat(state.champions).hasSize(1)
            assertThat(state.champions.first().name).isEqualTo("Ahri")
        }
    }

    @Test
    fun `tag filter shows only matching champions`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onTagSelected("Marksman")
        advanceUntilIdle()

        viewModel.championsState.test {
            val state = awaitItem() as ChampionsState.Success
            assertThat(state.champions).hasSize(1)
            assertThat(state.champions.first().name).isEqualTo("Jinx")
        }
    }

    @Test
    fun `selecting same tag twice clears filter`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onTagSelected("Marksman")
        advanceUntilIdle()
        viewModel.onTagSelected("Marksman")
        advanceUntilIdle()

        viewModel.championsState.test {
            val state = awaitItem() as ChampionsState.Success
            assertThat(state.champions).hasSize(4)
        }
    }

    @Test
    fun `search and tag filter work together`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onTagSelected("Assassin")
        viewModel.onSearchQueryChange("Yas")
        advanceUntilIdle()

        viewModel.championsState.test {
            val state = awaitItem() as ChampionsState.Success
            assertThat(state.champions).hasSize(1)
            assertThat(state.champions.first().name).isEqualTo("Yasuo")
        }
    }

    @Test
    fun `empty search returns all champions`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onSearchQueryChange("test")
        advanceUntilIdle()
        viewModel.onSearchQueryChange("")
        advanceUntilIdle()

        viewModel.championsState.test {
            val state = awaitItem() as ChampionsState.Success
            assertThat(state.champions).hasSize(4)
        }
    }

    @Test
    fun `error state is set when use case returns error`() = runTest {
        every { getChampionsUseCase() } returns flowOf(Resource.Error("Network error"))
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.championsState.test {
            val state = awaitItem()
            assertThat(state).isInstanceOf(ChampionsState.Error::class.java)
            val errorState = state as ChampionsState.Error
            assertThat(errorState.message).isEqualTo("Network error")
        }
    }

    private fun createTestChampion(id: String, name: String, tags: List<String>): Champion {
        return Champion(
            id = id,
            key = "1",
            name = name,
            title = "Test Title",
            blurb = "Test blurb",
            tags = tags,
            partype = "Mana",
            info = ChampionInfo(5, 5, 5, 5),
            stats = createTestStats(),
            imageUrl = "https://test.com/$id.png"
        )
    }

    private fun createTestStats(): ChampionStats {
        return ChampionStats(
            hp = 500.0, hpPerLevel = 85.0,
            mp = 300.0, mpPerLevel = 50.0,
            moveSpeed = 335.0,
            armor = 25.0, armorPerLevel = 3.5,
            spellBlock = 30.0, spellBlockPerLevel = 1.3,
            attackRange = 550.0,
            hpRegen = 5.5, hpRegenPerLevel = 0.6,
            mpRegen = 8.0, mpRegenPerLevel = 0.8,
            attackDamage = 55.0, attackDamagePerLevel = 3.0,
            attackSpeed = 0.668, attackSpeedPerLevel = 2.0
        )
    }
}
