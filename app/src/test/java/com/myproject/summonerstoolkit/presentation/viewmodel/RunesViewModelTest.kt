package com.myproject.summonerstoolkit.presentation.viewmodel

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.myproject.summonerstoolkit.domain.model.Rune
import com.myproject.summonerstoolkit.domain.model.RunePath
import com.myproject.summonerstoolkit.domain.model.RuneSlot
import com.myproject.summonerstoolkit.domain.usecase.GetRunesUseCase
import com.myproject.summonerstoolkit.testutil.TestDispatcherRule
import com.myproject.summonerstoolkit.util.Resource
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
class RunesViewModelTest {

    @get:Rule
    val testDispatcherRule = TestDispatcherRule()

    private lateinit var viewModel: RunesViewModel
    private lateinit var getRunesUseCase: GetRunesUseCase

    private val testRunePaths = listOf(
        createRunePath(1, "Precision", "Hassasiyet"),
        createRunePath(2, "Domination", "Hakimiyet"),
        createRunePath(3, "Sorcery", "Buyuculuk"),
        createRunePath(4, "Resolve", "Kararlilik"),
        createRunePath(5, "Inspiration", "Ilham")
    )

    @Before
    fun setup() {
        getRunesUseCase = mockk()
        every { getRunesUseCase() } returns flowOf(Resource.Success(testRunePaths))
    }

    private fun createViewModel(): RunesViewModel {
        return RunesViewModel(getRunesUseCase)
    }

    @Test
    fun `initial state is loading then success with rune paths`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.runesState.test {
            val state = awaitItem()
            assertThat(state).isInstanceOf(RunesState.Success::class.java)
            val successState = state as RunesState.Success
            assertThat(successState.runePaths).hasSize(5)
        }
    }

    @Test
    fun `initial selected path index is 0`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        assertThat(viewModel.selectedPathIndex.value).isEqualTo(0)
    }

    @Test
    fun `onPathSelected updates selected path index`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onPathSelected(2)

        assertThat(viewModel.selectedPathIndex.value).isEqualTo(2)
    }

    @Test
    fun `onPathSelected with different indices`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onPathSelected(0)
        assertThat(viewModel.selectedPathIndex.value).isEqualTo(0)

        viewModel.onPathSelected(4)
        assertThat(viewModel.selectedPathIndex.value).isEqualTo(4)

        viewModel.onPathSelected(1)
        assertThat(viewModel.selectedPathIndex.value).isEqualTo(1)
    }

    @Test
    fun `error state is set when use case returns error`() = runTest {
        every { getRunesUseCase() } returns flowOf(Resource.Error("Network error"))
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.runesState.test {
            val state = awaitItem()
            assertThat(state).isInstanceOf(RunesState.Error::class.java)
            val errorState = state as RunesState.Error
            assertThat(errorState.message).isEqualTo("Network error")
        }
    }

    @Test
    fun `error state with null message uses default message`() = runTest {
        every { getRunesUseCase() } returns flowOf(Resource.Error(null))
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.runesState.test {
            val state = awaitItem() as RunesState.Error
            assertThat(state.message).isEqualTo("Bilinmeyen hata")
        }
    }

    @Test
    fun `loadRunes reloads data`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        val newRunePaths = listOf(createRunePath(1, "Precision", "Hassasiyet"))
        every { getRunesUseCase() } returns flowOf(Resource.Success(newRunePaths))

        viewModel.loadRunes()
        advanceUntilIdle()

        viewModel.runesState.test {
            val state = awaitItem() as RunesState.Success
            assertThat(state.runePaths).hasSize(1)
        }
    }

    @Test
    fun `loading state is emitted initially`() = runTest {
        every { getRunesUseCase() } returns flowOf(
            Resource.Loading(),
            Resource.Success(testRunePaths)
        )
        viewModel = createViewModel()

        viewModel.runesState.test {
            val loading = awaitItem()
            assertThat(loading).isInstanceOf(RunesState.Loading::class.java)

            advanceUntilIdle()
            val success = awaitItem()
            assertThat(success).isInstanceOf(RunesState.Success::class.java)
        }
    }

    @Test
    fun `empty rune paths returns empty list`() = runTest {
        every { getRunesUseCase() } returns flowOf(Resource.Success(emptyList()))
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.runesState.test {
            val state = awaitItem() as RunesState.Success
            assertThat(state.runePaths).isEmpty()
        }
    }

    @Test
    fun `success with null data returns empty list`() = runTest {
        every { getRunesUseCase() } returns flowOf(Resource.Success(null))
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.runesState.test {
            val state = awaitItem() as RunesState.Success
            assertThat(state.runePaths).isEmpty()
        }
    }

    private fun createRunePath(id: Int, key: String, name: String): RunePath {
        return RunePath(
            id = id,
            key = key,
            name = name,
            icon = "perk-images/Styles/$key.png",
            iconUrl = "https://ddragon.leagueoflegends.com/cdn/img/perk-images/Styles/$key.png",
            slots = listOf(
                RuneSlot(
                    runes = listOf(
                        Rune(
                            id = id * 100,
                            key = "${key}Keystone",
                            name = "$name Ana Rune",
                            shortDesc = "Ana rune aciklamasi",
                            longDesc = "Detayli ana rune aciklamasi",
                            iconUrl = "https://ddragon.leagueoflegends.com/cdn/img/perk-images/$key.png"
                        )
                    )
                )
            )
        )
    }
}
