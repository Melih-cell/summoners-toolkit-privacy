package com.myproject.summonerstoolkit.presentation.viewmodel

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.myproject.summonerstoolkit.domain.model.ChatMessage
import com.myproject.summonerstoolkit.domain.model.ChatState
import com.myproject.summonerstoolkit.domain.model.MessageRole
import com.myproject.summonerstoolkit.domain.repository.ChatLimitRepository
import com.myproject.summonerstoolkit.domain.repository.ChatRepository
import com.myproject.summonerstoolkit.domain.repository.SubscriptionRepository
import com.myproject.summonerstoolkit.testutil.TestDispatcherRule
import com.myproject.summonerstoolkit.util.Resource
import com.myproject.summonerstoolkit.util.StringProvider
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ChatViewModelTest {

    @get:Rule
    val testDispatcherRule = TestDispatcherRule()

    private lateinit var viewModel: ChatViewModel
    private lateinit var chatRepository: ChatRepository
    private lateinit var chatLimitRepository: ChatLimitRepository
    private lateinit var subscriptionRepository: SubscriptionRepository
    private lateinit var stringProvider: StringProvider

    @Before
    fun setup() {
        chatRepository = mockk()
        chatLimitRepository = mockk(relaxed = true)
        subscriptionRepository = mockk()
        stringProvider = mockk()
        every { stringProvider.getString(any()) } returns "Error"
        every { stringProvider.getString(any(), any()) } returns "Error: test"
        every { subscriptionRepository.isPremium() } returns flowOf(false)
        every { chatLimitRepository.canSendMessage() } returns flowOf(true)
        every { chatLimitRepository.getRemainingMessages() } returns flowOf(5)
    }

    private fun createViewModel(): ChatViewModel {
        return ChatViewModel(chatRepository, chatLimitRepository, subscriptionRepository, stringProvider)
    }

    @Test
    fun `initial state is idle with empty messages`() = runTest {
        viewModel = createViewModel()

        assertThat(viewModel.chatState.value).isEqualTo(ChatState.Idle)
        assertThat(viewModel.messages.value).isEmpty()
        assertThat(viewModel.inputText.value).isEmpty()
    }

    @Test
    fun `updateInputText updates input text state`() = runTest {
        viewModel = createViewModel()

        viewModel.updateInputText("Hello")

        assertThat(viewModel.inputText.value).isEqualTo("Hello")
    }

    @Test
    fun `sendMessage with blank message does nothing`() = runTest {
        viewModel = createViewModel()

        viewModel.sendMessage("   ")
        advanceUntilIdle()

        assertThat(viewModel.messages.value).isEmpty()
        verify(exactly = 0) { chatRepository.sendMessage(any(), any()) }
    }

    @Test
    fun `sendMessage adds user message and gets response`() = runTest {
        every { chatRepository.sendMessage(any(), any()) } returns flowOf(
            Resource.Success("AI response")
        )
        viewModel = createViewModel()

        viewModel.sendMessage("Hello")
        advanceUntilIdle()

        viewModel.messages.test {
            val messages = awaitItem()
            assertThat(messages).hasSize(2)
            assertThat(messages[0].role).isEqualTo(MessageRole.USER)
            assertThat(messages[0].content).isEqualTo("Hello")
            assertThat(messages[1].role).isEqualTo(MessageRole.ASSISTANT)
            assertThat(messages[1].content).isEqualTo("AI response")
        }
    }

    @Test
    fun `sendMessage clears input text after sending`() = runTest {
        every { chatRepository.sendMessage(any(), any()) } returns flowOf(
            Resource.Success("Response")
        )
        viewModel = createViewModel()
        viewModel.updateInputText("Hello")

        viewModel.sendMessage()
        advanceUntilIdle()

        assertThat(viewModel.inputText.value).isEmpty()
    }

    @Test
    fun `sendMessage handles error response`() = runTest {
        every { chatRepository.sendMessage(any(), any()) } returns flowOf(
            Resource.Error("Network error")
        )
        viewModel = createViewModel()

        viewModel.sendMessage("Hello")
        advanceUntilIdle()

        viewModel.messages.test {
            val messages = awaitItem()
            assertThat(messages).hasSize(2)
            assertThat(messages[1].isError).isTrue()
        }

        viewModel.chatState.test {
            val state = awaitItem()
            assertThat(state).isInstanceOf(ChatState.Error::class.java)
        }
    }

    @Test
    fun `clearChat removes all messages and resets state`() = runTest {
        every { chatRepository.sendMessage(any(), any()) } returns flowOf(
            Resource.Success("Response")
        )
        viewModel = createViewModel()
        viewModel.sendMessage("Hello")
        advanceUntilIdle()

        viewModel.clearChat()

        assertThat(viewModel.messages.value).isEmpty()
        assertThat(viewModel.chatState.value).isEqualTo(ChatState.Idle)
    }

    @Test
    fun `sendQuickPrompt sends the prompt message`() = runTest {
        every { chatRepository.sendMessage(any(), any()) } returns flowOf(
            Resource.Success("Build response")
        )
        viewModel = createViewModel()

        viewModel.sendQuickPrompt("Meta build önerisi ver")
        advanceUntilIdle()

        viewModel.messages.test {
            val messages = awaitItem()
            assertThat(messages[0].content).isEqualTo("Meta build önerisi ver")
        }
    }
}
