package com.myproject.summonerstoolkit.util

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Network connectivity state
 */
sealed class NetworkStatus {
    data object Available : NetworkStatus()
    data object Unavailable : NetworkStatus()
    data object Losing : NetworkStatus()
    data object Lost : NetworkStatus()
}

/**
 * Monitors network connectivity status across the app.
 * Provides both synchronous and Flow-based access to network state.
 */
@Singleton
class NetworkMonitor @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

    private val _networkStatus = MutableStateFlow(getCurrentNetworkStatus())
    val networkStatus: StateFlow<NetworkStatus> = _networkStatus.asStateFlow()

    private val _isOnline = MutableStateFlow(isCurrentlyOnline())
    val isOnline: StateFlow<Boolean> = _isOnline.asStateFlow()

    private val networkCallback = object : ConnectivityManager.NetworkCallback() {
        override fun onAvailable(network: Network) {
            _networkStatus.value = NetworkStatus.Available
            _isOnline.value = true
        }

        override fun onLosing(network: Network, maxMsToLive: Int) {
            _networkStatus.value = NetworkStatus.Losing
        }

        override fun onLost(network: Network) {
            _networkStatus.value = NetworkStatus.Lost
            _isOnline.value = false
        }

        override fun onUnavailable() {
            _networkStatus.value = NetworkStatus.Unavailable
            _isOnline.value = false
        }
    }

    init {
        registerNetworkCallback()
    }

    private fun registerNetworkCallback() {
        val networkRequest = NetworkRequest.Builder()
            .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
            .addTransportType(NetworkCapabilities.TRANSPORT_WIFI)
            .addTransportType(NetworkCapabilities.TRANSPORT_CELLULAR)
            .build()

        try {
            connectivityManager.registerNetworkCallback(networkRequest, networkCallback)
        } catch (e: Exception) {
            // Handle SecurityException on some devices
            _isOnline.value = isCurrentlyOnline()
        }
    }

    /**
     * Checks current network status synchronously.
     */
    fun isCurrentlyOnline(): Boolean {
        val activeNetwork = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(activeNetwork) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
                capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    }

    /**
     * Gets the current network status.
     */
    private fun getCurrentNetworkStatus(): NetworkStatus {
        return if (isCurrentlyOnline()) NetworkStatus.Available else NetworkStatus.Unavailable
    }

    /**
     * Returns a Flow that emits when network becomes available.
     */
    fun observeNetworkAvailability(): Flow<Boolean> = callbackFlow {
        val callback = object : ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: Network) {
                trySend(true)
            }

            override fun onLost(network: Network) {
                trySend(false)
            }

            override fun onUnavailable() {
                trySend(false)
            }
        }

        val request = NetworkRequest.Builder()
            .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
            .build()

        connectivityManager.registerNetworkCallback(request, callback)

        // Emit initial state
        trySend(isCurrentlyOnline())

        awaitClose {
            connectivityManager.unregisterNetworkCallback(callback)
        }
    }.distinctUntilChanged()

    /**
     * Checks if the connection is WiFi.
     */
    fun isWifiConnected(): Boolean {
        val activeNetwork = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(activeNetwork) ?: return false
        return capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)
    }

    /**
     * Checks if the connection is metered (cellular data).
     */
    fun isConnectionMetered(): Boolean {
        return connectivityManager.isActiveNetworkMetered
    }
}

/**
 * Extension function for offline-first data fetching strategy.
 * Returns cached data immediately, then fetches fresh data if online.
 */
suspend fun <T> offlineFirst(
    networkMonitor: NetworkMonitor,
    fetchFromCache: suspend () -> T?,
    fetchFromNetwork: suspend () -> T,
    saveToCache: suspend (T) -> Unit,
    onNetworkError: (Exception) -> Unit = {}
): T? {
    // Try cache first
    val cached = fetchFromCache()

    // If offline, return cache only
    if (!networkMonitor.isCurrentlyOnline()) {
        return cached
    }

    // If online, try to fetch fresh data
    return try {
        val fresh = fetchFromNetwork()
        saveToCache(fresh)
        fresh
    } catch (e: Exception) {
        onNetworkError(e)
        cached // Return cached on error
    }
}
