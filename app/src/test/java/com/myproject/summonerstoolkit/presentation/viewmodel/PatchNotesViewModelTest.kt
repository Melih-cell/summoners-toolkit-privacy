package com.myproject.summonerstoolkit.presentation.viewmodel

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.myproject.summonerstoolkit.domain.model.PatchNote
import com.myproject.summonerstoolkit.domain.repository.PatchNotesRepository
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
class PatchNotesViewModelTest {

    @get:Rule
    val testDispatcherRule = TestDispatcherRule()

    private lateinit var viewModel: PatchNotesViewModel
    private lateinit var patchNotesRepository: PatchNotesRepository

    private val testPatchNotes = listOf(
        createPatchNote("25.1", "Patch 25.1"),
        createPatchNote("25.2", "Patch 25.2"),
        createPatchNote("25.3", "Patch 25.3")
    )

    @Before
    fun setup() {
        patchNotesRepository = mockk()
        every { patchNotesRepository.getPatchNotes() } returns flowOf(Resource.Success(testPatchNotes))
    }

    private fun createViewModel(): PatchNotesViewModel {
        return PatchNotesViewModel(patchNotesRepository)
    }

    @Test
    fun `initial state is loading then success`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.patchNotesState.test {
            val state = awaitItem()
            assertThat(state).isInstanceOf(PatchNotesState.Success::class.java)
        }
    }

    @Test
    fun `patch notes are loaded on initialization`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.patchNotesState.test {
            val state = awaitItem() as PatchNotesState.Success
            assertThat(state.patchNotes).hasSize(3)
            assertThat(state.patchNotes[0].version).isEqualTo("25.1")
        }
    }

    @Test
    fun `selectedPatch is null initially`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        assertThat(viewModel.selectedPatch.value).isNull()
    }

    @Test
    fun `selectPatch updates selected patch`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        val patch = testPatchNotes[0]
        viewModel.selectPatch(patch)

        assertThat(viewModel.selectedPatch.value).isEqualTo(patch)
    }

    @Test
    fun `selectPatch with null clears selection`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.selectPatch(testPatchNotes[0])
        assertThat(viewModel.selectedPatch.value).isNotNull()

        viewModel.selectPatch(null)
        assertThat(viewModel.selectedPatch.value).isNull()
    }

    @Test
    fun `error state is set when repository returns error`() = runTest {
        every { patchNotesRepository.getPatchNotes() } returns flowOf(Resource.Error("Network error"))
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.patchNotesState.test {
            val state = awaitItem()
            assertThat(state).isInstanceOf(PatchNotesState.Error::class.java)
            assertThat((state as PatchNotesState.Error).message).isEqualTo("Network error")
        }
    }

    @Test
    fun `error state with null message uses default message`() = runTest {
        every { patchNotesRepository.getPatchNotes() } returns flowOf(Resource.Error(null))
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.patchNotesState.test {
            val state = awaitItem() as PatchNotesState.Error
            assertThat(state.message).isEqualTo("Yama notları yüklenemedi")
        }
    }

    @Test
    fun `loadPatchNotes reloads data`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        val newPatchNotes = listOf(createPatchNote("26.1", "Patch 26.1"))
        every { patchNotesRepository.getPatchNotes() } returns flowOf(Resource.Success(newPatchNotes))

        viewModel.loadPatchNotes()
        advanceUntilIdle()

        viewModel.patchNotesState.test {
            val state = awaitItem() as PatchNotesState.Success
            assertThat(state.patchNotes).hasSize(1)
            assertThat(state.patchNotes[0].version).isEqualTo("26.1")
        }
    }

    @Test
    fun `loading state is emitted before success`() = runTest {
        every { patchNotesRepository.getPatchNotes() } returns flowOf(
            Resource.Loading(),
            Resource.Success(testPatchNotes)
        )
        viewModel = createViewModel()

        viewModel.patchNotesState.test {
            val loading = awaitItem()
            assertThat(loading).isInstanceOf(PatchNotesState.Loading::class.java)

            advanceUntilIdle()
            val success = awaitItem()
            assertThat(success).isInstanceOf(PatchNotesState.Success::class.java)
        }
    }

    @Test
    fun `empty patch notes returns empty list`() = runTest {
        every { patchNotesRepository.getPatchNotes() } returns flowOf(Resource.Success(emptyList()))
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.patchNotesState.test {
            val state = awaitItem() as PatchNotesState.Success
            assertThat(state.patchNotes).isEmpty()
        }
    }

    @Test
    fun `success with null data returns empty list`() = runTest {
        every { patchNotesRepository.getPatchNotes() } returns flowOf(Resource.Success(null))
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.patchNotesState.test {
            val state = awaitItem() as PatchNotesState.Success
            assertThat(state.patchNotes).isEmpty()
        }
    }

    private fun createPatchNote(version: String, title: String): PatchNote {
        return PatchNote(
            version = version,
            title = title,
            date = "2025-01-15",
            highlights = listOf("Highlight 1", "Highlight 2"),
            championChanges = emptyList(),
            itemChanges = emptyList(),
            runeChanges = emptyList(),
            systemChanges = emptyList()
        )
    }
}
