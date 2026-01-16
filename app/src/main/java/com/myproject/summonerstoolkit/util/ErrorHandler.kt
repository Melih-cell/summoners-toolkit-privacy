package com.myproject.summonerstoolkit.util

import com.myproject.summonerstoolkit.R
import com.myproject.summonerstoolkit.analytics.AnalyticsManager
import kotlinx.coroutines.delay
import retrofit2.HttpException
import java.io.IOException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.inject.Inject
import javax.inject.Singleton
import javax.net.ssl.SSLException

/**
 * Sealed class representing different types of application errors.
 * Each error type includes a message resource ID for localization support.
 */
sealed class AppError(
    open val message: String,
    open val messageResId: Int,
    open val cause: Throwable? = null,
    open val isRetryable: Boolean = true
) {
    data class NetworkError(
        override val message: String = "Internet baglantisi yok",
        override val cause: Throwable? = null
    ) : AppError(message, R.string.error_no_internet, cause, true)

    data class ServerError(
        val code: Int,
        override val message: String = "Sunucu hatasi",
        override val cause: Throwable? = null
    ) : AppError(message, R.string.error_server, cause, true)

    data class TimeoutError(
        override val message: String = "Baglanti zaman asimina ugradi",
        override val cause: Throwable? = null
    ) : AppError(message, R.string.error_timeout, cause, true)

    data class UnknownError(
        override val message: String = "Beklenmeyen bir hata olustu",
        override val cause: Throwable? = null
    ) : AppError(message, R.string.error_unknown, cause, true)

    data class ApiError(
        val code: Int,
        override val message: String,
        override val cause: Throwable? = null
    ) : AppError(message, R.string.error_api, cause, false)

    data class RateLimitError(
        override val message: String = "Cok fazla istek gonderildi",
        override val cause: Throwable? = null
    ) : AppError(message, R.string.error_rate_limit, cause, true)

    data class AuthError(
        override val message: String = "Oturum suresi doldu",
        override val cause: Throwable? = null
    ) : AppError(message, R.string.error_auth, cause, false)

    data class NotFoundError(
        override val message: String = "Icerik bulunamadi",
        override val cause: Throwable? = null
    ) : AppError(message, R.string.error_not_found, cause, false)

    data class SSLError(
        override val message: String = "Guvenlik sertifikasi hatasi",
        override val cause: Throwable? = null
    ) : AppError(message, R.string.error_ssl, cause, false)

    data class CacheError(
        override val message: String = "Onbellek hatasi",
        override val cause: Throwable? = null
    ) : AppError(message, R.string.error_cache, cause, true)

    data class ParseError(
        override val message: String = "Veri isleme hatasi",
        override val cause: Throwable? = null
    ) : AppError(message, R.string.error_parse, cause, true)
}

@Singleton
class ErrorHandler @Inject constructor(
    private val analyticsManager: AnalyticsManager
) {
    /**
     * Converts a throwable to an appropriate AppError type.
     * Also logs the error to analytics for monitoring.
     */
    fun handleException(throwable: Throwable, tag: String = "ErrorHandler"): AppError {
        val error = when (throwable) {
            is UnknownHostException,
            is ConnectException -> AppError.NetworkError(cause = throwable)

            is SocketTimeoutException -> AppError.TimeoutError(cause = throwable)

            is SSLException -> AppError.SSLError(cause = throwable)

            is com.google.gson.JsonParseException,
            is com.google.gson.JsonSyntaxException -> AppError.ParseError(cause = throwable)

            is IOException -> {
                // Check if it's a cache-related error
                if (throwable.message?.contains("cache", ignoreCase = true) == true) {
                    AppError.CacheError(cause = throwable)
                } else {
                    AppError.NetworkError(
                        message = "Baglanti hatasi: ${throwable.message}",
                        cause = throwable
                    )
                }
            }

            is HttpException -> handleHttpException(throwable)

            else -> AppError.UnknownError(
                message = throwable.message ?: "Bilinmeyen hata",
                cause = throwable
            )
        }

        // Log error to analytics
        analyticsManager.logError(tag, error.message, throwable)

        return error
    }

    private fun handleHttpException(exception: HttpException): AppError {
        return when (exception.code()) {
            401 -> AppError.AuthError(cause = exception)
            403 -> AppError.AuthError(message = "Erisim reddedildi", cause = exception)
            404 -> AppError.NotFoundError(cause = exception)
            429 -> AppError.RateLimitError(cause = exception)
            in 500..599 -> AppError.ServerError(
                exception.code(),
                "Sunucu hatasi (${exception.code()})",
                exception
            )
            else -> AppError.ApiError(
                exception.code(),
                "API hatasi: ${exception.message()}",
                exception
            )
        }
    }

    /**
     * Gets the error message from an AppError.
     * In production, use stringProvider to get localized message.
     */
    fun getErrorMessage(error: AppError): String {
        return error.message
    }

    /**
     * Gets a localized error message using StringProvider.
     */
    fun getLocalizedErrorMessage(error: AppError, stringProvider: StringProvider): String {
        val baseMessage = stringProvider.getString(error.messageResId)
        return when (error) {
            is AppError.ServerError -> "$baseMessage (${error.code})"
            is AppError.ApiError -> "$baseMessage (${error.code})"
            else -> baseMessage
        }
    }

    /**
     * Determines if the error is retryable based on its type.
     */
    fun shouldRetry(error: AppError): Boolean {
        return error.isRetryable
    }

    /**
     * Gets suggested retry delay based on error type.
     * Returns delay in milliseconds.
     */
    fun getRetryDelay(error: AppError, attemptNumber: Int): Long {
        val baseDelay = when (error) {
            is AppError.RateLimitError -> 5000L // 5 seconds for rate limit
            is AppError.ServerError -> 2000L   // 2 seconds for server errors
            is AppError.TimeoutError -> 3000L  // 3 seconds for timeout
            else -> 1000L                      // 1 second default
        }
        // Exponential backoff with max 30 seconds
        return (baseDelay * (1 shl attemptNumber)).coerceAtMost(30000L)
    }
}

// Retry utility with exponential backoff
suspend fun <T> retryWithBackoff(
    times: Int = 3,
    initialDelay: Long = 1000,
    maxDelay: Long = 10000,
    factor: Double = 2.0,
    shouldRetry: (Throwable) -> Boolean = { true },
    block: suspend () -> T
): T {
    var currentDelay = initialDelay
    repeat(times - 1) { attempt ->
        try {
            return block()
        } catch (e: Exception) {
            if (!shouldRetry(e)) throw e
        }
        delay(currentDelay)
        currentDelay = (currentDelay * factor).toLong().coerceAtMost(maxDelay)
    }
    return block() // Last attempt
}

// Extension for Resource with error handling
suspend fun <T> safeApiCall(
    errorHandler: ErrorHandler,
    tag: String = "API",
    apiCall: suspend () -> T
): Resource<T> {
    return try {
        Resource.Success(apiCall())
    } catch (e: Exception) {
        val error = errorHandler.handleException(e, tag)
        Resource.Error(error.message)
    }
}

// Extension for Resource with retry
suspend fun <T> safeApiCallWithRetry(
    errorHandler: ErrorHandler,
    tag: String = "API",
    maxRetries: Int = 3,
    apiCall: suspend () -> T
): Resource<T> {
    return try {
        val result = retryWithBackoff(
            times = maxRetries,
            shouldRetry = { throwable ->
                val error = errorHandler.handleException(throwable, tag)
                errorHandler.shouldRetry(error)
            }
        ) {
            apiCall()
        }
        Resource.Success(result)
    } catch (e: Exception) {
        val error = errorHandler.handleException(e, tag)
        Resource.Error(error.message)
    }
}
