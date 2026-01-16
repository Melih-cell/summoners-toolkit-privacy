package com.myproject.summonerstoolkit.domain.model

enum class SubscriptionTier {
    FREE,
    PREMIUM_MONTHLY,
    PREMIUM_YEARLY
}

data class SubscriptionStatus(
    val tier: SubscriptionTier = SubscriptionTier.FREE,
    val isActive: Boolean = false,
    val expiryTime: Long? = null,
    val autoRenewing: Boolean = false
) {
    val isPremium: Boolean
        get() = tier != SubscriptionTier.FREE && isActive
}

data class PremiumFeatures(
    val adsRemoved: Boolean = false,
    val unlimitedChat: Boolean = false,
    val earlyTierListAccess: Boolean = false
) {
    companion object {
        val FREE = PremiumFeatures()
        val PREMIUM = PremiumFeatures(
            adsRemoved = true,
            unlimitedChat = true,
            earlyTierListAccess = true
        )
    }
}

data class SubscriptionProduct(
    val productId: String,
    val title: String,
    val description: String,
    val price: String,
    val priceMicros: Long,
    val billingPeriod: String
)

sealed class PurchaseState {
    data object Idle : PurchaseState()
    data object Loading : PurchaseState()
    data class Success(val productId: String) : PurchaseState()
    data class Error(val message: String) : PurchaseState()
}
