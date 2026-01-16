package com.myproject.summonerstoolkit.presentation.viewmodel

import android.app.Activity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myproject.summonerstoolkit.data.billing.BillingManager
import com.myproject.summonerstoolkit.domain.model.PurchaseState
import com.myproject.summonerstoolkit.domain.model.SubscriptionProduct
import com.myproject.summonerstoolkit.domain.model.SubscriptionStatus
import com.myproject.summonerstoolkit.domain.model.SubscriptionTier
import com.myproject.summonerstoolkit.domain.repository.SubscriptionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SubscriptionViewModel @Inject constructor(
    private val subscriptionRepository: SubscriptionRepository,
    private val billingManager: BillingManager
) : ViewModel() {

    val subscriptionStatus: StateFlow<SubscriptionStatus> = subscriptionRepository.subscriptionStatus
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            SubscriptionStatus()
        )

    val isPremium: StateFlow<Boolean> = subscriptionRepository.isPremium()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            false
        )

    val purchaseState: StateFlow<PurchaseState> = billingManager.purchaseState

    private val _products = MutableStateFlow<List<SubscriptionProduct>>(emptyList())
    val products: StateFlow<List<SubscriptionProduct>> = _products.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    init {
        loadProducts()
    }

    fun loadProducts() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            when (val result = subscriptionRepository.queryProducts()) {
                is com.myproject.summonerstoolkit.util.Resource.Success -> {
                    _products.value = result.data ?: emptyList()
                }
                is com.myproject.summonerstoolkit.util.Resource.Error -> {
                    _errorMessage.value = result.message
                }
                is com.myproject.summonerstoolkit.util.Resource.Loading -> {
                    // Loading
                }
            }

            _isLoading.value = false
        }
    }

    fun purchaseMonthly(activity: Activity) {
        purchase(activity, BillingManager.PREMIUM_MONTHLY)
    }

    fun purchaseYearly(activity: Activity) {
        purchase(activity, BillingManager.PREMIUM_YEARLY)
    }

    private fun purchase(activity: Activity, productId: String) {
        viewModelScope.launch {
            subscriptionRepository.purchaseSubscription(productId, activity)
        }
    }

    fun restorePurchases() {
        viewModelScope.launch {
            _isLoading.value = true
            when (val result = subscriptionRepository.restorePurchases()) {
                is com.myproject.summonerstoolkit.util.Resource.Success -> {
                    // Purchases restored
                }
                is com.myproject.summonerstoolkit.util.Resource.Error -> {
                    _errorMessage.value = result.message
                }
                is com.myproject.summonerstoolkit.util.Resource.Loading -> {
                    // Loading
                }
            }
            _isLoading.value = false
        }
    }

    fun resetPurchaseState() {
        billingManager.resetPurchaseState()
    }

    fun clearError() {
        _errorMessage.value = null
    }

    fun getMonthlyProduct(): SubscriptionProduct? =
        _products.value.find { it.productId == BillingManager.PREMIUM_MONTHLY }

    fun getYearlyProduct(): SubscriptionProduct? =
        _products.value.find { it.productId == BillingManager.PREMIUM_YEARLY }
}
