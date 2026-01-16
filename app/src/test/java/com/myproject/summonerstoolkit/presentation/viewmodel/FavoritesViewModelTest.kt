package com.myproject.summonerstoolkit.presentation.viewmodel

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.myproject.summonerstoolkit.domain.model.FavoriteChampion
import com.myproject.summonerstoolkit.domain.repository.FavoriteRepository
import com.myproject.summonerstoolkit.testutil.TestDispatcherRule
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
class FavoritesViewModelTest {

    @get:Rule
    val testDispatcherRule = TestDispatcherRule()

    private lateinit var viewModel: FavoritesViewModel
    private lateinit var favoriteRepository: FavoriteRepository

    private val testFavorites = listOf(
        FavoriteChampion("Ahri", "Ahri", "https://test.com/Ahri.png", 1000L),
        FavoriteChampion("Yasuo", "Yasuo", "https://test.com/Yasuo.png", 2000L),
        FavoriteChampion("Jinx", "Jinx", "https://test.com/Jinx.png", 3000L)
    )

    @Before
    fun setup() {
        favoriteRepository = mockk()
        every { favoriteRepository.getAllFavorites() } returns flowOf(testFavorites)
    }

    private fun createViewModel(): FavoritesViewModel {
        return FavoritesViewModel(favoriteRepository)
    }

    @Test
    fun `favorites state emits repository data`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.favorites.test {
            // Skip empty initial state if present
            var favorites = awaitItem()
            if (favorites.isEmpty()) {
                favorites = awaitItem()
            }
            assertThat(favorites).hasSize(3)
            assertThat(favorites.map { it.championId }).containsExactlyElementsIn(listOf("Ahri", "Yasuo", "Jinx"))
        }
    }

    @Test
    fun `favorites state is empty when repository returns empty list`() = runTest {
        every { favoriteRepository.getAllFavorites() } returns flowOf(emptyList())
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.favorites.test {
            val favorites = awaitItem()
            assertThat(favorites).isEmpty()
        }
    }

    @Test
    fun `removeFavorite calls repository with correct id`() = runTest {
        coEvery { favoriteRepository.removeFavorite(any()) } returns Unit
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.removeFavorite("Ahri")
        advanceUntilIdle()

        coVerify { favoriteRepository.removeFavorite("Ahri") }
    }

    @Test
    fun `favorites are ordered by addedAt from repository`() = runTest {
        val orderedFavorites = listOf(
            FavoriteChampion("Jinx", "Jinx", "url", 3000L),
            FavoriteChampion("Yasuo", "Yasuo", "url", 2000L),
            FavoriteChampion("Ahri", "Ahri", "url", 1000L)
        )
        every { favoriteRepository.getAllFavorites() } returns flowOf(orderedFavorites)
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.favorites.test {
            // Skip empty initial state if present
            var favorites = awaitItem()
            if (favorites.isEmpty()) {
                favorites = awaitItem()
            }
            assertThat(favorites.first().championId).isEqualTo("Jinx")
            assertThat(favorites.last().championId).isEqualTo("Ahri")
        }
    }

    @Test
    fun `initial favorites value is empty list`() = runTest {
        every { favoriteRepository.getAllFavorites() } returns flowOf(testFavorites)
        viewModel = createViewModel()

        // Before collection completes, initial value should be empty
        assertThat(viewModel.favorites.value).isEmpty()
    }
}
