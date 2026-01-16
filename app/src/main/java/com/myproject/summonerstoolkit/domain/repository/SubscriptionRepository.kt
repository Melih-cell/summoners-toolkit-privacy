package com.myproject.summonerstoolkit.domain.repository

import android.app.Activity
import com.myproject.summonerstoolkit.domain.model.PremiumFeatures
import com.myproject.summonerstoolkit.domain.model.SubscriptionProduct
import com.myproject.summonerstoolkit.domain.model.SubscriptionStatus
import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.flow.Flow

interface SubscriptionRepository {
    val subscriptionStatus: Flow<SubscriptionStatus>
    val premiumFeatures: Flow<PremiumFeatures>

    fun isPremium(): Flow<Boolean>

    suspend fun purchaseSubscription(productId: String, activity: Activity): Resource<Unit>

    suspend fun restorePurchases(): Resource<Unit>

    suspend fun queryProducts(): Resource<List<SubscriptionProduct>>
}
