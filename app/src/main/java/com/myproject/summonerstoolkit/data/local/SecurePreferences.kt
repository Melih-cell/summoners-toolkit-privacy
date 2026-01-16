package com.myproject.summonerstoolkit.data.local

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SecurePreferences @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val masterKey: MasterKey by lazy {
        MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()
    }

    private val securePrefs: SharedPreferences by lazy {
        EncryptedSharedPreferences.create(
            context,
            SECURE_PREFS_FILE,
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }

    // API Keys
    fun saveApiKey(key: String, value: String) {
        securePrefs.edit().putString(key, value).apply()
    }

    fun getApiKey(key: String): String? {
        return securePrefs.getString(key, null)
    }

    // Premium status
    fun savePremiumToken(token: String) {
        securePrefs.edit().putString(KEY_PREMIUM_TOKEN, token).apply()
    }

    fun getPremiumToken(): String? {
        return securePrefs.getString(KEY_PREMIUM_TOKEN, null)
    }

    fun clearPremiumToken() {
        securePrefs.edit().remove(KEY_PREMIUM_TOKEN).apply()
    }

    // Purchase verification
    fun savePurchaseToken(orderId: String, purchaseToken: String) {
        securePrefs.edit().putString("purchase_$orderId", purchaseToken).apply()
    }

    fun getPurchaseToken(orderId: String): String? {
        return securePrefs.getString("purchase_$orderId", null)
    }

    // Session data
    fun saveSessionId(sessionId: String) {
        securePrefs.edit().putString(KEY_SESSION_ID, sessionId).apply()
    }

    fun getSessionId(): String? {
        return securePrefs.getString(KEY_SESSION_ID, null)
    }

    // Clear all secure data
    fun clearAll() {
        securePrefs.edit().clear().apply()
    }

    companion object {
        private const val SECURE_PREFS_FILE = "secure_prefs"
        private const val KEY_PREMIUM_TOKEN = "premium_token"
        private const val KEY_SESSION_ID = "session_id"
    }
}
