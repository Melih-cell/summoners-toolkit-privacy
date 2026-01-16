package com.myproject.summonerstoolkit.data.repository

import android.app.Activity
import com.myproject.summonerstoolkit.data.billing.BillingManager
import com.myproject.summonerstoolkit.data.local.PremiumPreferences
import com.myproject.summonerstoolkit.domain.model.PremiumFeatures
import com.myproject.summonerstoolkit.domain.model.SubscriptionProduct
import com.myproject.summonerstoolkit.domain.model.SubscriptionStatus
import com.myproject.summonerstoolkit.domain.repository.SubscriptionRepository
import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SubscriptionRepositoryImpl @Inject constructor(
    private val billingManager: BillingManager,
    private val premiumPreferences: PremiumPreferences
) : SubscriptionRepository {

    override val subscriptionStatus: Flow<SubscriptionStatus> =
        premiumPreferences.subscriptionStatus

    override val premiumFeatures: Flow<PremiumFeatures> =
        premiumPreferences.isPremium.map { isPremium ->
            if (isPremium) PremiumFeatures.PREMIUM else PremiumFeatures.FREE
        }

    override fun isPremium(): Flow<Boolean> = premiumPreferences.isPremium

    override suspend fun purchaseSubscription(
        productId: String,
        activity: Activity
    ): Resource<Unit> {
        return try {
            val success = billingManager.launchPurchaseFlow(activity, productId)
            if (success) {
                Resource.Success(Unit)
            } else {
                Resource.Error("Satın alma başlatılamadı")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Satın alma hatası")
        }
    }

    override suspend fun restorePurchases(): Resource<Unit> {
        return try {
            billingManager.queryExistingPurchases()
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Satın almalar geri yüklenemedi")
        }
    }

    override suspend fun queryProducts(): Resource<List<SubscriptionProduct>> {
        return try {
            val products = billingManager.queryProductDetails()
            if (products.isNotEmpty()) {
                Resource.Success(products)
            } else {
                Resource.Error("Ürünler yüklenemedi")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Ürün sorgulama hatası")
        }
    }
}
