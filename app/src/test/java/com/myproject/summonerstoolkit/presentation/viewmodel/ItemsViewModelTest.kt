package com.myproject.summonerstoolkit.presentation.viewmodel

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.myproject.summonerstoolkit.domain.model.GameMode
import com.myproject.summonerstoolkit.domain.model.Item
import com.myproject.summonerstoolkit.domain.model.ItemCategory
import com.myproject.summonerstoolkit.domain.model.ItemGold
import com.myproject.summonerstoolkit.domain.usecase.GetItemsUseCase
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
class ItemsViewModelTest {

    @get:Rule
    val testDispatcherRule = TestDispatcherRule()

    private lateinit var viewModel: ItemsViewModel
    private lateinit var getItemsUseCase: GetItemsUseCase

    private val testItems = listOf(
        createTestItem("1001", "Boots", listOf("Boots"), 300),
        createTestItem("3006", "Berserker's Greaves", listOf("Boots", "AttackSpeed"), 1100),
        createTestItem("3031", "Infinity Edge", listOf("Damage", "CriticalStrike"), 3400),
        createTestItem("3089", "Rabadon's Deathcap", listOf("SpellDamage"), 3600),
        createTestItem("3047", "Plated Steelcaps", listOf("Boots", "Armor"), 1100)
    )

    @Before
    fun setup() {
        getItemsUseCase = mockk()
        every { getItemsUseCase() } returns flowOf(Resource.Success(testItems))
        every { getItemsUseCase.byGameMode(any()) } returns flowOf(Resource.Success(testItems))
    }

    private fun createViewModel(): ItemsViewModel {
        return ItemsViewModel(
            getItemsUseCase = getItemsUseCase
        )
    }

    @Test
    fun `initial state should be loading then success`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.itemsState.test {
            val state = awaitItem()
            assertThat(state).isInstanceOf(ItemsState.Success::class.java)
            val successState = state as ItemsState.Success
            assertThat(successState.items).hasSize(5)
        }
    }

    @Test
    fun `search query filters items by name`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onSearchQueryChange("Boots")
        advanceUntilIdle()

        viewModel.itemsState.test {
            val state = awaitItem() as ItemsState.Success
            assertThat(state.items).hasSize(1)
            assertThat(state.items.first().name).isEqualTo("Boots")
        }
    }

    @Test
    fun `search query is case insensitive`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onSearchQueryChange("infinity")
        advanceUntilIdle()

        viewModel.itemsState.test {
            val state = awaitItem() as ItemsState.Success
            assertThat(state.items).hasSize(1)
            assertThat(state.items.first().name).isEqualTo("Infinity Edge")
        }
    }

    @Test
    fun `category filter shows only matching items`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onCategorySelected(ItemCategory.BOOTS)
        advanceUntilIdle()

        viewModel.itemsState.test {
            val state = awaitItem() as ItemsState.Success
            assertThat(state.items).hasSize(3) // Boots, Berserker's, Steelcaps
            assertThat(state.items.all { it.tags.contains("Boots") }).isTrue()
        }
    }

    @Test
    fun `selecting ALL category shows all items`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onCategorySelected(ItemCategory.BOOTS)
        advanceUntilIdle()
        viewModel.onCategorySelected(ItemCategory.ALL)
        advanceUntilIdle()

        viewModel.itemsState.test {
            val state = awaitItem() as ItemsState.Success
            assertThat(state.items).hasSize(5)
        }
    }

    @Test
    fun `search and category filter work together`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onCategorySelected(ItemCategory.BOOTS)
        viewModel.onSearchQueryChange("Greaves")
        advanceUntilIdle()

        viewModel.itemsState.test {
            val state = awaitItem() as ItemsState.Success
            assertThat(state.items).hasSize(1)
            assertThat(state.items.first().name).isEqualTo("Berserker's Greaves")
        }
    }

    @Test
    fun `empty search returns all filtered items`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onSearchQueryChange("test")
        advanceUntilIdle()
        viewModel.onSearchQueryChange("")
        advanceUntilIdle()

        viewModel.itemsState.test {
            val state = awaitItem() as ItemsState.Success
            assertThat(state.items).hasSize(5)
        }
    }

    @Test
    fun `error state is set when use case returns error`() = runTest {
        every { getItemsUseCase() } returns flowOf(Resource.Error("Network error"))
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.itemsState.test {
            val state = awaitItem()
            assertThat(state).isInstanceOf(ItemsState.Error::class.java)
            val errorState = state as ItemsState.Error
            assertThat(errorState.message).isEqualTo("Network error")
        }
    }

    @Test
    fun `refresh sets isRefreshing to true then false`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.isRefreshing.test {
            assertThat(awaitItem()).isFalse() // Initial state

            viewModel.refresh()
            assertThat(awaitItem()).isTrue() // Refreshing

            advanceUntilIdle()
            assertThat(awaitItem()).isFalse() // Done refreshing
        }
    }

    @Test
    fun `game mode selection changes state correctly`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.selectedGameMode.test {
            assertThat(awaitItem()).isEqualTo(GameMode.SUMMONERS_RIFT)
        }

        viewModel.onGameModeSelected(GameMode.ARAM)
        advanceUntilIdle()

        viewModel.selectedGameMode.test {
            assertThat(awaitItem()).isEqualTo(GameMode.ARAM)
        }
    }

    private fun createTestItem(
        id: String,
        name: String,
        tags: List<String>,
        totalPrice: Int
    ): Item {
        return Item(
            id = id,
            name = name,
            description = "Test description for $name",
            plaintext = "Test plaintext",
            gold = ItemGold(
                base = totalPrice / 2,
                total = totalPrice,
                sell = totalPrice / 2,
                purchasable = true
            ),
            tags = tags,
            stats = emptyMap(),
            imageUrl = "https://test.com/$id.png",
            from = emptyList(),
            into = emptyList(),
            isSummonersRift = true,
            isAram = true
        )
    }
}
