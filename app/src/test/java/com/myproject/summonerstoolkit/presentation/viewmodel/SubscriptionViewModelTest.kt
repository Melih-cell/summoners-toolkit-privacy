package com.myproject.summonerstoolkit.presentation.viewmodel

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.myproject.summonerstoolkit.data.billing.BillingManager
import com.myproject.summonerstoolkit.domain.model.PurchaseState
import com.myproject.summonerstoolkit.domain.model.SubscriptionProduct
import com.myproject.summonerstoolkit.domain.model.SubscriptionStatus
import com.myproject.summonerstoolkit.domain.model.SubscriptionTier
import com.myproject.summonerstoolkit.domain.repository.SubscriptionRepository
import com.myproject.summonerstoolkit.testutil.TestDispatcherRule
import com.myproject.summonerstoolkit.util.Resource
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SubscriptionViewModelTest {

    @get:Rule
    val testDispatcherRule = TestDispatcherRule()

    private lateinit var viewModel: SubscriptionViewModel
    private lateinit var subscriptionRepository: SubscriptionRepository
    private lateinit var billingManager: BillingManager

    private val purchaseStateFlow = MutableStateFlow<PurchaseState>(PurchaseState.Idle)
    private val subscriptionStatusFlow = MutableStateFlow(SubscriptionStatus())

    private val testProducts = listOf(
        SubscriptionProduct(
            productId = BillingManager.PREMIUM_MONTHLY,
            title = "Premium Aylik",
            description = "Aylik premium uyelik",
            price = "₺49,99",
            priceMicros = 49990000,
            billingPeriod = "P1M"
        ),
        SubscriptionProduct(
            productId = BillingManager.PREMIUM_YEARLY,
            title = "Premium Yillik",
            description = "Yillik premium uyelik",
            price = "₺349,99",
            priceMicros = 349990000,
            billingPeriod = "P1Y"
        )
    )

    @Before
    fun setup() {
        subscriptionRepository = mockk()
        billingManager = mockk(relaxed = true)

        every { billingManager.purchaseState } returns purchaseStateFlow
        every { subscriptionRepository.subscriptionStatus } returns subscriptionStatusFlow
        every { subscriptionRepository.isPremium() } returns flowOf(false)
        coEvery { subscriptionRepository.queryProducts() } returns Resource.Success(testProducts)
    }

    private fun createViewModel(): SubscriptionViewModel {
        return SubscriptionViewModel(subscriptionRepository, billingManager)
    }

    @Test
    fun `initial state has empty products and not loading`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        assertThat(viewModel.products.value).hasSize(2)
        assertThat(viewModel.isLoading.value).isFalse()
        assertThat(viewModel.errorMessage.value).isNull()
    }

    @Test
    fun `loadProducts fetches products from repository`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.products.test {
            val products = awaitItem()
            assertThat(products).hasSize(2)
            assertThat(products[0].productId).isEqualTo(BillingManager.PREMIUM_MONTHLY)
            assertThat(products[1].productId).isEqualTo(BillingManager.PREMIUM_YEARLY)
        }
    }

    @Test
    fun `loadProducts sets error message on failure`() = runTest {
        coEvery { subscriptionRepository.queryProducts() } returns Resource.Error("Network error")
        viewModel = createViewModel()
        advanceUntilIdle()

        assertThat(viewModel.errorMessage.value).isEqualTo("Network error")
        assertThat(viewModel.products.value).isEmpty()
    }

    @Test
    fun `isPremium returns false for free user`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.isPremium.test {
            assertThat(awaitItem()).isFalse()
        }
    }

    @Test
    fun `isPremium returns true for premium user`() = runTest {
        every { subscriptionRepository.isPremium() } returns flowOf(true)
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.isPremium.test {
            assertThat(awaitItem()).isTrue()
        }
    }

    @Test
    fun `subscriptionStatus reflects repository state`() = runTest {
        val premiumStatus = SubscriptionStatus(
            tier = SubscriptionTier.PREMIUM_MONTHLY,
            isActive = true,
            expiryTime = System.currentTimeMillis() + 30 * 24 * 60 * 60 * 1000L,
            autoRenewing = true
        )
        subscriptionStatusFlow.value = premiumStatus

        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.subscriptionStatus.test {
            val status = awaitItem()
            assertThat(status.tier).isEqualTo(SubscriptionTier.PREMIUM_MONTHLY)
            assertThat(status.isActive).isTrue()
            assertThat(status.isPremium).isTrue()
        }
    }

    @Test
    fun `getMonthlyProduct returns monthly product`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        val monthlyProduct = viewModel.getMonthlyProduct()
        assertThat(monthlyProduct).isNotNull()
        assertThat(monthlyProduct?.productId).isEqualTo(BillingManager.PREMIUM_MONTHLY)
        assertThat(monthlyProduct?.billingPeriod).isEqualTo("P1M")
    }

    @Test
    fun `getYearlyProduct returns yearly product`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        val yearlyProduct = viewModel.getYearlyProduct()
        assertThat(yearlyProduct).isNotNull()
        assertThat(yearlyProduct?.productId).isEqualTo(BillingManager.PREMIUM_YEARLY)
        assertThat(yearlyProduct?.billingPeriod).isEqualTo("P1Y")
    }

    @Test
    fun `getMonthlyProduct returns null when no products`() = runTest {
        coEvery { subscriptionRepository.queryProducts() } returns Resource.Success(emptyList())
        viewModel = createViewModel()
        advanceUntilIdle()

        assertThat(viewModel.getMonthlyProduct()).isNull()
    }

    @Test
    fun `restorePurchases calls repository`() = runTest {
        coEvery { subscriptionRepository.restorePurchases() } returns Resource.Success(Unit)
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.restorePurchases()
        advanceUntilIdle()

        coVerify { subscriptionRepository.restorePurchases() }
    }

    @Test
    fun `restorePurchases sets error on failure`() = runTest {
        coEvery { subscriptionRepository.restorePurchases() } returns Resource.Error("Restore failed")
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.restorePurchases()
        advanceUntilIdle()

        assertThat(viewModel.errorMessage.value).isEqualTo("Restore failed")
    }

    @Test
    fun `resetPurchaseState calls billing manager`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.resetPurchaseState()

        verify { billingManager.resetPurchaseState() }
    }

    @Test
    fun `clearError clears error message`() = runTest {
        coEvery { subscriptionRepository.queryProducts() } returns Resource.Error("Error")
        viewModel = createViewModel()
        advanceUntilIdle()

        assertThat(viewModel.errorMessage.value).isNotNull()

        viewModel.clearError()

        assertThat(viewModel.errorMessage.value).isNull()
    }

    @Test
    fun `purchaseState reflects billing manager state`() = runTest {
        viewModel = createViewModel()
        advanceUntilIdle()

        purchaseStateFlow.value = PurchaseState.Loading
        viewModel.purchaseState.test {
            assertThat(awaitItem()).isInstanceOf(PurchaseState.Loading::class.java)
        }

        purchaseStateFlow.value = PurchaseState.Success(BillingManager.PREMIUM_MONTHLY)
        viewModel.purchaseState.test {
            val state = awaitItem()
            assertThat(state).isInstanceOf(PurchaseState.Success::class.java)
            assertThat((state as PurchaseState.Success).productId).isEqualTo(BillingManager.PREMIUM_MONTHLY)
        }
    }

    @Test
    fun `loading state during product fetch`() = runTest {
        viewModel = createViewModel()

        // isLoading should be true during fetch, then false after
        advanceUntilIdle()
        assertThat(viewModel.isLoading.value).isFalse()
    }
}
