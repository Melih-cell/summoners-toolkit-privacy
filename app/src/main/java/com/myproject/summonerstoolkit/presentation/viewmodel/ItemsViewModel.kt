package com.myproject.summonerstoolkit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myproject.summonerstoolkit.domain.model.GameMode
import com.myproject.summonerstoolkit.domain.model.Item
import com.myproject.summonerstoolkit.domain.model.ItemCategory
import com.myproject.summonerstoolkit.domain.usecase.GetItemsUseCase
import com.myproject.summonerstoolkit.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class ItemsViewModel @Inject constructor(
    private val getItemsUseCase: GetItemsUseCase
) : ViewModel() {

    private val _itemsState = MutableStateFlow<ItemsState>(ItemsState.Loading)
    val itemsState: StateFlow<ItemsState> = _itemsState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow(ItemCategory.ALL)
    val selectedCategory: StateFlow<ItemCategory> = _selectedCategory.asStateFlow()

    private val _selectedGameMode = MutableStateFlow(GameMode.SUMMONERS_RIFT)
    val selectedGameMode: StateFlow<GameMode> = _selectedGameMode.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    private var allItems: List<Item> = emptyList()

    init {
        loadItems()
    }

    fun loadItems() {
        getItemsUseCase().onEach { result ->
            when (result) {
                is Resource.Loading -> {
                    if (!_isRefreshing.value) {
                        _itemsState.value = ItemsState.Loading
                    }
                }
                is Resource.Success -> {
                    allItems = result.data ?: emptyList()
                    filterItems()
                    _isRefreshing.value = false
                }
                is Resource.Error -> {
                    _itemsState.value = ItemsState.Error(
                        result.message ?: "Bilinmeyen hata"
                    )
                    _isRefreshing.value = false
                }
            }
        }.launchIn(viewModelScope)
    }

    fun refresh() {
        _isRefreshing.value = true
        loadItems()
    }

    fun onGameModeSelected(gameMode: GameMode) {
        if (_selectedGameMode.value == gameMode) return
        _selectedGameMode.value = gameMode
        _selectedCategory.value = ItemCategory.ALL
        _searchQuery.value = ""

        getItemsUseCase.byGameMode(gameMode).onEach { result ->
            when (result) {
                is Resource.Loading -> {
                    _itemsState.value = ItemsState.Loading
                }
                is Resource.Success -> {
                    allItems = result.data ?: emptyList()
                    filterItems()
                }
                is Resource.Error -> {
                    _itemsState.value = ItemsState.Error(
                        result.message ?: "Bilinmeyen hata"
                    )
                }
            }
        }.launchIn(viewModelScope)
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        filterItems()
    }

    fun onCategorySelected(category: ItemCategory) {
        _selectedCategory.value = category
        filterItems()
    }

    private fun filterItems() {
        val query = _searchQuery.value
        val category = _selectedCategory.value

        val filtered = allItems.filter { item ->
            val matchesQuery = query.isBlank() ||
                    item.name.contains(query, ignoreCase = true) ||
                    item.plaintext.contains(query, ignoreCase = true)

            val matchesCategory = category == ItemCategory.ALL ||
                    category.tags.any { tag -> item.tags.contains(tag) }

            matchesQuery && matchesCategory
        }

        _itemsState.value = ItemsState.Success(filtered)
    }
}

sealed class ItemsState {
    data object Loading : ItemsState()
    data class Success(val items: List<Item>) : ItemsState()
    data class Error(val message: String) : ItemsState()
}
