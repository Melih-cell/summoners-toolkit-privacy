package com.myproject.summonerstoolkit.util

import android.content.Context
import android.util.Base64
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import dagger.hilt.android.qualifiers.ApplicationContext
import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.IvParameterSpec
import javax.crypto.spec.PBEKeySpec
import javax.crypto.spec.SecretKeySpec
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Security utilities for handling sensitive data.
 * Uses Android's EncryptedSharedPreferences for secure storage.
 */
@Singleton
class SecurityUtils @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        private const val ENCRYPTED_PREFS_NAME = "secure_prefs"
        private const val ALGORITHM = "AES/CBC/PKCS7Padding"
        private const val KEY_ALGORITHM = "PBKDF2WithHmacSHA256"
        private const val KEY_LENGTH = 256
        private const val ITERATION_COUNT = 65536
        private const val IV_LENGTH = 16
        private const val SALT_LENGTH = 32
    }

    private val masterKey by lazy {
        MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()
    }

    private val encryptedPrefs by lazy {
        EncryptedSharedPreferences.create(
            context,
            ENCRYPTED_PREFS_NAME,
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }

    /**
     * Securely stores a sensitive string value.
     */
    fun storeSecurely(key: String, value: String) {
        encryptedPrefs.edit().putString(key, value).apply()
    }

    /**
     * Retrieves a securely stored string value.
     */
    fun retrieveSecurely(key: String): String? {
        return encryptedPrefs.getString(key, null)
    }

    /**
     * Removes a securely stored value.
     */
    fun removeSecurely(key: String) {
        encryptedPrefs.edit().remove(key).apply()
    }

    /**
     * Clears all securely stored data.
     */
    fun clearAllSecureData() {
        encryptedPrefs.edit().clear().apply()
    }

    /**
     * Checks if a key exists in secure storage.
     */
    fun hasSecureValue(key: String): Boolean {
        return encryptedPrefs.contains(key)
    }

    /**
     * Generates a random token for session management.
     */
    fun generateSecureToken(length: Int = 32): String {
        val random = SecureRandom()
        val bytes = ByteArray(length)
        random.nextBytes(bytes)
        return Base64.encodeToString(bytes, Base64.URL_SAFE or Base64.NO_WRAP)
    }

    /**
     * Hashes a string using SHA-256 for comparison purposes.
     * Note: For passwords, use proper password hashing like bcrypt.
     */
    fun hashString(input: String, salt: String = ""): String {
        val combined = input + salt
        val digest = java.security.MessageDigest.getInstance("SHA-256")
        val hash = digest.digest(combined.toByteArray(Charsets.UTF_8))
        return Base64.encodeToString(hash, Base64.NO_WRAP)
    }

    /**
     * Validates that a string doesn't contain potentially malicious content.
     */
    fun sanitizeInput(input: String): String {
        return input
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&#x27;")
            .replace("&", "&amp;")
            .trim()
    }

    /**
     * Validates URL to prevent open redirect attacks.
     */
    fun isValidUrl(url: String, allowedDomains: List<String> = emptyList()): Boolean {
        return try {
            val uri = java.net.URI(url)
            val host = uri.host ?: return false

            // Must be HTTPS
            if (uri.scheme != "https") return false

            // Check against allowed domains if specified
            if (allowedDomains.isNotEmpty()) {
                allowedDomains.any { domain ->
                    host == domain || host.endsWith(".$domain")
                }
            } else {
                true
            }
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Masks sensitive data for logging purposes.
     */
    fun maskSensitiveData(data: String, visibleChars: Int = 4): String {
        if (data.length <= visibleChars * 2) {
            return "*".repeat(data.length)
        }
        val start = data.take(visibleChars)
        val end = data.takeLast(visibleChars)
        val masked = "*".repeat(data.length - visibleChars * 2)
        return "$start$masked$end"
    }
}

/**
 * Secure storage keys
 */
object SecureStorageKeys {
    const val USER_TOKEN = "user_token"
    const val REFRESH_TOKEN = "refresh_token"
    const val SUBSCRIPTION_INFO = "subscription_info"
    const val PURCHASE_TOKEN = "purchase_token"
}
