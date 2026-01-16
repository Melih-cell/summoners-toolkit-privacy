package com.myproject.summonerstoolkit.presentation.viewmodel

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.myproject.summonerstoolkit.data.local.ThemePreferences
import com.myproject.summonerstoolkit.testutil.TestDispatcherRule
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ThemeViewModelTest {

    @get:Rule
    val testDispatcherRule = TestDispatcherRule()

    private lateinit var viewModel: ThemeViewModel
    private lateinit var themePreferences: ThemePreferences

    private val isDarkModeFlow = MutableStateFlow(true)

    @Before
    fun setup() {
        themePreferences = mockk(relaxed = true)
        every { themePreferences.isDarkMode } returns isDarkModeFlow
    }

    private fun createViewModel(): ThemeViewModel {
        return ThemeViewModel(themePreferences)
    }

    @Test
    fun `initial state is dark mode true`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.isDarkMode.test {
            assertThat(awaitItem()).isTrue()
        }
    }

    @Test
    fun `initial state is dark mode false when preferences set to false`() = runTest {
        isDarkModeFlow.value = false
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.isDarkMode.test {
            assertThat(awaitItem()).isFalse()
        }
    }

    @Test
    fun `toggleTheme switches from dark to light`() = runTest {
        isDarkModeFlow.value = true
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.toggleTheme()
        advanceUntilIdle()

        coVerify { themePreferences.setDarkMode(false) }
    }

    @Test
    fun `toggleTheme switches from light to dark`() = runTest {
        isDarkModeFlow.value = false
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.toggleTheme()
        advanceUntilIdle()

        coVerify { themePreferences.setDarkMode(true) }
    }

    @Test
    fun `setDarkMode sets dark mode to true`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.setDarkMode(true)
        advanceUntilIdle()

        coVerify { themePreferences.setDarkMode(true) }
    }

    @Test
    fun `setDarkMode sets dark mode to false`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.setDarkMode(false)
        advanceUntilIdle()

        coVerify { themePreferences.setDarkMode(false) }
    }

    @Test
    fun `isDarkMode reacts to preference changes`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.isDarkMode.test {
            assertThat(awaitItem()).isTrue()

            isDarkModeFlow.value = false
            assertThat(awaitItem()).isFalse()

            isDarkModeFlow.value = true
            assertThat(awaitItem()).isTrue()
        }
    }

    @Test
    fun `multiple toggles work correctly`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        // First toggle: true -> false
        isDarkModeFlow.value = true
        viewModel.toggleTheme()
        advanceUntilIdle()
        coVerify { themePreferences.setDarkMode(false) }

        // Simulate preference change
        isDarkModeFlow.value = false

        // Second toggle: false -> true
        viewModel.toggleTheme()
        advanceUntilIdle()
        coVerify { themePreferences.setDarkMode(true) }
    }
}
