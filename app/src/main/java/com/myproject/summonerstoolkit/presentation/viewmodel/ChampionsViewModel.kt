package com.myproject.summonerstoolkit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myproject.summonerstoolkit.domain.model.Champion
import com.myproject.summonerstoolkit.domain.model.ChampionDetail
import com.myproject.summonerstoolkit.domain.model.FavoriteChampion
import com.myproject.summonerstoolkit.domain.repository.FavoriteRepository
import com.myproject.summonerstoolkit.domain.repository.VersionRepository
import com.myproject.summonerstoolkit.domain.usecase.GetChampionDetailUseCase
import com.myproject.summonerstoolkit.domain.usecase.GetChampionsUseCase
import com.myproject.summonerstoolkit.R
import com.myproject.summonerstoolkit.util.Constants
import com.myproject.summonerstoolkit.util.Resource
import com.myproject.summonerstoolkit.util.StringProvider
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(FlowPreview::class)
@HiltViewModel
class ChampionsViewModel @Inject constructor(
    private val getChampionsUseCase: GetChampionsUseCase,
    private val getChampionDetailUseCase: GetChampionDetailUseCase,
    private val versionRepository: VersionRepository,
    private val favoriteRepository: FavoriteRepository,
    private val stringProvider: StringProvider
) : ViewModel() {

    private val _championsState = MutableStateFlow<ChampionsState>(ChampionsState.Loading)
    val championsState: StateFlow<ChampionsState> = _championsState.asStateFlow()

    private val _championDetailState = MutableStateFlow<ChampionDetailState>(ChampionDetailState.Loading)
    val championDetailState: StateFlow<ChampionDetailState> = _championDetailState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedTag = MutableStateFlow("")
    val selectedTag: StateFlow<String> = _selectedTag.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    private var allChampions: List<Champion> = emptyList()

    companion object {
        private const val SEARCH_DEBOUNCE_MS = 300L
    }

    init {
        loadVersion()
        setupSearchDebounce()
    }

    /**
     * Sets up debounced search to prevent excessive filtering
     * during rapid typing. Waits 300ms after last keystroke.
     */
    private fun setupSearchDebounce() {
        _searchQuery
            .debounce(SEARCH_DEBOUNCE_MS)
            .distinctUntilChanged()
            .onEach { filterChampions() }
            .launchIn(viewModelScope)
    }

    private fun loadVersion() {
        viewModelScope.launch {
            versionRepository.getLatestVersion().collect { result ->
                when (result) {
                    is Resource.Success -> loadChampions()
                    is Resource.Error -> loadChampions()
                    is Resource.Loading -> {}
                }
            }
        }
    }

    fun loadChampions() {
        getChampionsUseCase().onEach { result ->
            when (result) {
                is Resource.Loading -> {
                    if (!_isRefreshing.value) {
                        _championsState.value = ChampionsState.Loading
                    }
                }
                is Resource.Success -> {
                    allChampions = result.data ?: emptyList()
                    filterChampions()
                    _isRefreshing.value = false
                }
                is Resource.Error -> {
                    _championsState.value = ChampionsState.Error(
                        result.message ?: stringProvider.getString(R.string.error_unknown)
                    )
                    _isRefreshing.value = false
                }
            }
        }.launchIn(viewModelScope)
    }

    fun refresh() {
        _isRefreshing.value = true
        loadChampions()
    }

    fun loadChampionDetail(championId: String) {
        getChampionDetailUseCase(championId).onEach { result ->
            when (result) {
                is Resource.Loading -> {
                    _championDetailState.value = ChampionDetailState.Loading
                }
                is Resource.Success -> {
                    result.data?.let {
                        _championDetailState.value = ChampionDetailState.Success(it)
                    }
                }
                is Resource.Error -> {
                    _championDetailState.value = ChampionDetailState.Error(
                        result.message ?: stringProvider.getString(R.string.error_unknown)
                    )
                }
            }
        }.launchIn(viewModelScope)
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        // filterChampions is called via debounced flow in setupSearchDebounce()
    }

    fun onTagSelected(tag: String) {
        _selectedTag.value = if (_selectedTag.value == tag) "" else tag
        filterChampions()
    }

    private fun filterChampions() {
        val query = _searchQuery.value
        val tag = _selectedTag.value

        val filtered = allChampions.filter { champion ->
            val matchesQuery = query.isBlank() ||
                    champion.name.contains(query, ignoreCase = true) ||
                    champion.title.contains(query, ignoreCase = true)

            val matchesTag = tag.isBlank() || champion.tags.contains(tag)

            matchesQuery && matchesTag
        }

        _championsState.value = ChampionsState.Success(filtered)
    }

    fun clearDetailState() {
        _championDetailState.value = ChampionDetailState.Loading
    }

    fun isFavorite(championId: String): Flow<Boolean> {
        return favoriteRepository.isFavorite(championId)
    }

    fun toggleFavorite(champion: ChampionDetail) {
        viewModelScope.launch {
            val favoriteChampion = FavoriteChampion(
                championId = champion.id,
                championName = champion.name,
                imageUrl = Constants.getChampionImageUrl(Constants.DEFAULT_GAME_VERSION, champion.id)
            )
            favoriteRepository.toggleFavorite(favoriteChampion)
        }
    }
}

sealed class ChampionsState {
    data object Loading : ChampionsState()
    data class Success(val champions: List<Champion>) : ChampionsState()
    data class Error(val message: String) : ChampionsState()
}

sealed class ChampionDetailState {
    data object Loading : ChampionDetailState()
    data class Success(val champion: ChampionDetail) : ChampionDetailState()
    data class Error(val message: String) : ChampionDetailState()
}
