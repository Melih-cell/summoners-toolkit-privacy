package com.myproject.summonerstoolkit.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged

/**
 * Utility class for debouncing search queries.
 * Prevents excessive API calls or filtering operations when user is typing.
 */
class SearchDebouncer(
    private val debounceTimeMs: Long = 300L
) {
    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    @OptIn(FlowPreview::class)
    val debouncedQuery = _query
        .debounce(debounceTimeMs)
        .distinctUntilChanged()

    fun updateQuery(newQuery: String) {
        _query.value = newQuery
    }
}

/**
 * Extension function to collect a debounced flow in Compose.
 */
@OptIn(FlowPreview::class)
@Composable
fun <T> rememberDebounced(
    value: T,
    debounceTimeMs: Long = 300L,
    onValueChange: (T) -> Unit
) {
    val flow = remember { MutableStateFlow(value) }

    LaunchedEffect(value) {
        flow.value = value
    }

    LaunchedEffect(Unit) {
        snapshotFlow { flow.value }
            .debounce(debounceTimeMs)
            .distinctUntilChanged()
            .collect { onValueChange(it) }
    }
}

/**
 * Utility object for list operations with performance optimizations.
 */
object ListUtils {

    /**
     * Efficiently filters a list with multiple criteria.
     * Uses lazy sequences for better performance with large lists.
     */
    fun <T> filterWithCriteria(
        items: List<T>,
        criteria: List<(T) -> Boolean>
    ): List<T> {
        if (criteria.isEmpty()) return items

        return items.asSequence()
            .filter { item ->
                criteria.all { criterion -> criterion(item) }
            }
            .toList()
    }

    /**
     * Sorts a list only if necessary (items changed).
     * Returns the original list if already sorted correctly.
     */
    inline fun <T, R : Comparable<R>> sortIfNeeded(
        items: List<T>,
        crossinline selector: (T) -> R,
        descending: Boolean = false
    ): List<T> {
        if (items.size <= 1) return items

        val sorted = if (descending) {
            items.sortedByDescending(selector)
        } else {
            items.sortedBy(selector)
        }

        // Check if list was already sorted
        return if (items == sorted) items else sorted
    }
}

/**
 * Memory-efficient string matching utilities.
 */
object StringMatcher {

    /**
     * Case-insensitive contains check with early termination.
     */
    fun containsIgnoreCase(text: String, query: String): Boolean {
        if (query.isEmpty()) return true
        if (query.length > text.length) return false

        return text.contains(query, ignoreCase = true)
    }

    /**
     * Checks if any of the tags contain the query.
     */
    fun anyTagContains(tags: List<String>, query: String): Boolean {
        if (query.isEmpty()) return true
        return tags.any { it.equals(query, ignoreCase = true) }
    }
}
