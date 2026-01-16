package com.myproject.summonerstoolkit.data.billing

import android.app.Activity
import android.content.Context
import android.util.Log
import com.android.billingclient.api.AcknowledgePurchaseParams
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.BillingFlowParams
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.ProductDetails
import com.android.billingclient.api.Purchase
import com.android.billingclient.api.PurchasesUpdatedListener
import com.android.billingclient.api.QueryProductDetailsParams
import com.android.billingclient.api.QueryPurchasesParams
import com.myproject.summonerstoolkit.data.local.PremiumPreferences
import com.myproject.summonerstoolkit.domain.model.PurchaseState
import com.myproject.summonerstoolkit.domain.model.SubscriptionProduct
import com.myproject.summonerstoolkit.domain.model.SubscriptionTier
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.coroutines.resume

@Singleton
class BillingManager @Inject constructor(
    @ApplicationContext private val context: Context,
    private val premiumPreferences: PremiumPreferences
) : PurchasesUpdatedListener, BillingClientStateListener {

    companion object {
        private const val TAG = "BillingManager"

        // Product IDs - these must match Google Play Console
        const val PREMIUM_MONTHLY = "premium_monthly"
        const val PREMIUM_YEARLY = "premium_yearly"

        val SUBSCRIPTION_PRODUCTS = listOf(PREMIUM_MONTHLY, PREMIUM_YEARLY)
    }

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val billingClient: BillingClient = BillingClient.newBuilder(context)
        .setListener(this)
        .enablePendingPurchases()
        .build()

    private val _purchaseState = MutableStateFlow<PurchaseState>(PurchaseState.Idle)
    val purchaseState: StateFlow<PurchaseState> = _purchaseState.asStateFlow()

    private val _isConnected = MutableStateFlow(false)
    val isConnected: StateFlow<Boolean> = _isConnected.asStateFlow()

    private var productDetailsList: List<ProductDetails> = emptyList()

    init {
        startConnection()
    }

    fun startConnection() {
        if (!billingClient.isReady) {
            billingClient.startConnection(this)
        }
    }

    override fun onBillingSetupFinished(billingResult: BillingResult) {
        if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
            Log.d(TAG, "Billing client connected successfully")
            _isConnected.value = true
            scope.launch {
                queryProductDetails()
                queryExistingPurchases()
            }
        } else {
            Log.e(TAG, "Billing setup failed: ${billingResult.debugMessage}")
            _isConnected.value = false
        }
    }

    override fun onBillingServiceDisconnected() {
        Log.d(TAG, "Billing client disconnected")
        _isConnected.value = false
        // Try to reconnect
        startConnection()
    }

    override fun onPurchasesUpdated(billingResult: BillingResult, purchases: List<Purchase>?) {
        when (billingResult.responseCode) {
            BillingClient.BillingResponseCode.OK -> {
                purchases?.forEach { purchase ->
                    scope.launch {
                        handlePurchase(purchase)
                    }
                }
            }
            BillingClient.BillingResponseCode.USER_CANCELED -> {
                Log.d(TAG, "User cancelled the purchase")
                _purchaseState.value = PurchaseState.Idle
            }
            else -> {
                Log.e(TAG, "Purchase failed: ${billingResult.debugMessage}")
                _purchaseState.value = PurchaseState.Error(
                    billingResult.debugMessage ?: "Satın alma başarısız"
                )
            }
        }
    }

    private suspend fun handlePurchase(purchase: Purchase) {
        if (purchase.purchaseState == Purchase.PurchaseState.PURCHASED) {
            // Acknowledge the purchase if not already acknowledged
            if (!purchase.isAcknowledged) {
                val acknowledgeParams = AcknowledgePurchaseParams.newBuilder()
                    .setPurchaseToken(purchase.purchaseToken)
                    .build()

                val result = suspendCancellableCoroutine { continuation ->
                    billingClient.acknowledgePurchase(acknowledgeParams) { result ->
                        continuation.resume(result)
                    }
                }

                if (result.responseCode != BillingClient.BillingResponseCode.OK) {
                    Log.e(TAG, "Failed to acknowledge purchase: ${result.debugMessage}")
                    _purchaseState.value = PurchaseState.Error("Satın alma onaylanamadı")
                    return
                }
            }

            // Update subscription status
            val productId = purchase.products.firstOrNull() ?: return
            val tier = when (productId) {
                PREMIUM_MONTHLY -> SubscriptionTier.PREMIUM_MONTHLY
                PREMIUM_YEARLY -> SubscriptionTier.PREMIUM_YEARLY
                else -> SubscriptionTier.FREE
            }

            premiumPreferences.updateSubscription(
                tier = tier,
                isActive = true,
                expiryTime = purchase.purchaseTime + getSubscriptionDuration(productId),
                autoRenewing = purchase.isAutoRenewing
            )

            _purchaseState.value = PurchaseState.Success(productId)
            Log.d(TAG, "Purchase successful: $productId")
        }
    }

    private fun getSubscriptionDuration(productId: String): Long {
        return when (productId) {
            PREMIUM_MONTHLY -> 30L * 24 * 60 * 60 * 1000 // 30 days
            PREMIUM_YEARLY -> 365L * 24 * 60 * 60 * 1000 // 365 days
            else -> 0L
        }
    }

    suspend fun queryProductDetails(): List<SubscriptionProduct> {
        if (!billingClient.isReady) {
            Log.e(TAG, "Billing client not ready")
            return emptyList()
        }

        val productList = SUBSCRIPTION_PRODUCTS.map { productId ->
            QueryProductDetailsParams.Product.newBuilder()
                .setProductId(productId)
                .setProductType(BillingClient.ProductType.SUBS)
                .build()
        }

        val params = QueryProductDetailsParams.newBuilder()
            .setProductList(productList)
            .build()

        return suspendCancellableCoroutine { continuation ->
            billingClient.queryProductDetailsAsync(params) { billingResult, productDetailsList ->
                if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                    this.productDetailsList = productDetailsList
                    val products = productDetailsList.mapNotNull { details ->
                        val offer = details.subscriptionOfferDetails?.firstOrNull()
                        val pricingPhase = offer?.pricingPhases?.pricingPhaseList?.firstOrNull()

                        if (pricingPhase != null) {
                            SubscriptionProduct(
                                productId = details.productId,
                                title = details.title,
                                description = details.description,
                                price = pricingPhase.formattedPrice,
                                priceMicros = pricingPhase.priceAmountMicros,
                                billingPeriod = pricingPhase.billingPeriod
                            )
                        } else null
                    }
                    continuation.resume(products)
                } else {
                    Log.e(TAG, "Failed to query products: ${billingResult.debugMessage}")
                    continuation.resume(emptyList())
                }
            }
        }
    }

    suspend fun launchPurchaseFlow(activity: Activity, productId: String): Boolean {
        val productDetails = productDetailsList.find { it.productId == productId }
        if (productDetails == null) {
            Log.e(TAG, "Product not found: $productId")
            _purchaseState.value = PurchaseState.Error("Ürün bulunamadı")
            return false
        }

        val offerToken = productDetails.subscriptionOfferDetails?.firstOrNull()?.offerToken
        if (offerToken == null) {
            Log.e(TAG, "No offer token found for: $productId")
            _purchaseState.value = PurchaseState.Error("Fiyatlandırma bilgisi bulunamadı")
            return false
        }

        _purchaseState.value = PurchaseState.Loading

        val productDetailsParams = BillingFlowParams.ProductDetailsParams.newBuilder()
            .setProductDetails(productDetails)
            .setOfferToken(offerToken)
            .build()

        val billingFlowParams = BillingFlowParams.newBuilder()
            .setProductDetailsParamsList(listOf(productDetailsParams))
            .build()

        val billingResult = billingClient.launchBillingFlow(activity, billingFlowParams)
        return billingResult.responseCode == BillingClient.BillingResponseCode.OK
    }

    suspend fun queryExistingPurchases() {
        if (!billingClient.isReady) {
            Log.e(TAG, "Billing client not ready for query purchases")
            return
        }

        val params = QueryPurchasesParams.newBuilder()
            .setProductType(BillingClient.ProductType.SUBS)
            .build()

        val result = suspendCancellableCoroutine { continuation ->
            billingClient.queryPurchasesAsync(params) { billingResult, purchasesList ->
                if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                    continuation.resume(purchasesList)
                } else {
                    continuation.resume(emptyList())
                }
            }
        }

        // Check if user has any active subscription
        val activePurchase = result.find { purchase ->
            purchase.purchaseState == Purchase.PurchaseState.PURCHASED
        }

        if (activePurchase != null) {
            handlePurchase(activePurchase)
        } else {
            // No active subscription, clear premium status
            premiumPreferences.clearSubscription()
        }
    }

    fun resetPurchaseState() {
        _purchaseState.value = PurchaseState.Idle
    }
}
