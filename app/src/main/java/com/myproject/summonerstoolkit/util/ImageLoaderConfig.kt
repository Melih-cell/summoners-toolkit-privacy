package com.myproject.summonerstoolkit.util

import android.content.Context
import coil.ImageLoader
import coil.disk.DiskCache
import coil.memory.MemoryCache
import coil.request.CachePolicy
import coil.util.DebugLogger
import com.myproject.summonerstoolkit.BuildConfig
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit

/**
 * Configures Coil ImageLoader with optimized caching settings
 * for champion images, items, and other game assets.
 */
object ImageLoaderConfig {

    private const val MEMORY_CACHE_SIZE_PERCENT = 0.25 // 25% of available memory
    private const val DISK_CACHE_SIZE_BYTES = 100L * 1024 * 1024 // 100 MB
    private const val DISK_CACHE_DIRECTORY = "image_cache"

    /**
     * Creates an optimized ImageLoader for the application.
     * Features:
     * - Memory caching with 25% of available RAM
     * - Disk caching with 100MB storage
     * - Network timeout configurations
     * - Crossfade animations enabled by default
     */
    fun createImageLoader(context: Context): ImageLoader {
        return ImageLoader.Builder(context)
            .memoryCache {
                MemoryCache.Builder(context)
                    .maxSizePercent(MEMORY_CACHE_SIZE_PERCENT)
                    .build()
            }
            .diskCache {
                DiskCache.Builder()
                    .directory(context.cacheDir.resolve(DISK_CACHE_DIRECTORY))
                    .maxSizeBytes(DISK_CACHE_SIZE_BYTES)
                    .build()
            }
            .okHttpClient {
                OkHttpClient.Builder()
                    .connectTimeout(15, TimeUnit.SECONDS)
                    .readTimeout(20, TimeUnit.SECONDS)
                    .writeTimeout(20, TimeUnit.SECONDS)
                    .build()
            }
            .crossfade(true)
            .crossfade(300)
            .respectCacheHeaders(false) // Ignore server cache headers, use our cache settings
            .apply {
                if (BuildConfig.DEBUG) {
                    logger(DebugLogger())
                }
            }
            .build()
    }

    /**
     * Default cache policy for champion images.
     * Champions rarely change, so aggressive caching is beneficial.
     */
    val championImageCachePolicy = CachePolicy.ENABLED

    /**
     * Cache policy for frequently changing content like tier lists.
     */
    val dynamicContentCachePolicy = CachePolicy.ENABLED
}

/**
 * Extension functions for image preloading
 */
object ImagePreloader {

    /**
     * Preloads a list of image URLs into cache.
     * Useful for preloading champion images when the list is first loaded.
     */
    suspend fun preloadImages(
        context: Context,
        imageLoader: ImageLoader,
        urls: List<String>
    ) {
        urls.forEach { url ->
            val request = coil.request.ImageRequest.Builder(context)
                .data(url)
                .memoryCachePolicy(CachePolicy.ENABLED)
                .diskCachePolicy(CachePolicy.ENABLED)
                .build()

            imageLoader.enqueue(request)
        }
    }
}
