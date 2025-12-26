package com.example.characters.ui.screens.characters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.characters.domain.repository.CharactersRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharactersViewModel @Inject constructor(
    private val repository: CharactersRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<CharactersUiState>(CharactersUiState.Loading)
    val uiState: StateFlow<CharactersUiState> = _uiState.asStateFlow()

    private var currentPage = 1
    private var totalPages = Int.MAX_VALUE
    private var isLoadingPage = false

    init {
        loadCharacters()
    }

    fun processIntent(intent: CharactersIntent) {
        when (intent) {
            is CharactersIntent.LoadCharacters -> loadCharacters()
            is CharactersIntent.Search -> searchCharacters(intent.name)
            is CharactersIntent.ResetSearch -> resetSearch()
            is CharactersIntent.ChangeFilter -> changeFilter(intent.filter)
        }
    }

    private fun changeFilter(filter: CharactersFilter) {
        val currentFilter = (_uiState.value as? CharactersUiState.Success)?.currentFilter
        if (currentFilter == filter) return

        _uiState.value = CharactersUiState.Loading

        if (filter == CharactersFilter.ALL) {
            currentPage = 1
            totalPages = Int.MAX_VALUE
            loadCharacters()
            return
        }

        viewModelScope.launch(Dispatchers.IO) {
            runCatching {
                repository.getCharactersByGender(filter.name.lowercase())
            }.onSuccess { response ->
                val characters = response.results
                _uiState.value = if (characters.isEmpty()) {
                    CharactersUiState.Empty
                } else {
                    CharactersUiState.Success(
                        characters = characters,
                        shouldLoadMore = false,
                        currentFilter = filter,
                        isCached = false
                    )
                }
            }.onFailure {
                loadCachedCharacters(filter = filter)
            }
        }
    }

    private fun searchCharacters(name: String) {
        if (name.isBlank()) return

        viewModelScope.launch(Dispatchers.IO) {
            runCatching {
                repository.searchCharactersByName(name)
            }.onSuccess { response ->
                val characters = response.results
                _uiState.value = if (characters.isEmpty()) {
                    CharactersUiState.Empty
                } else {
                    CharactersUiState.Success(
                        characters = characters,
                        shouldLoadMore = false,
                        isCached = false
                    )
                }
            }.onFailure {
                loadCachedCharacters(
                    nameQuery = name
                )
            }
        }
    }

    private fun loadCharacters() {
        if (isLoadingPage || currentPage > totalPages) return

        viewModelScope.launch(Dispatchers.IO) {
            isLoadingPage = true

            val currentCharacters =
                (_uiState.value as? CharactersUiState.Success)?.characters ?: emptyList()

            runCatching {
                repository.getCharactersPage(currentPage)
            }.onSuccess { response ->
                totalPages = response.info.pages
                currentPage++

                val updatedList = currentCharacters + response.results

                _uiState.value = if (updatedList.isEmpty()) {
                    CharactersUiState.Empty
                } else {
                    CharactersUiState.Success(
                        characters = updatedList,
                        shouldLoadMore = currentPage <= totalPages,
                        isCached = false
                    )
                }
            }.onFailure {
                loadCachedCharacters()
            }

            isLoadingPage = false
        }
    }

    private suspend fun loadCachedCharacters(
        filter: CharactersFilter = CharactersFilter.ALL,
        nameQuery: String? = null
    ) {
        val cached = repository.getCachedCharacters().let { list ->
            when {
                nameQuery != null -> {
                    list.filter { it.name.contains(nameQuery, ignoreCase = true) }
                }

                filter != CharactersFilter.ALL -> {
                    list.filter { it.gender.equals(filter.name, ignoreCase = true) }
                }

                else -> list
            }
        }

        if (cached.isNotEmpty()) {
            val currentFilter = (_uiState.value as? CharactersUiState
            .Success)?.currentFilter ?: filter

            _uiState.value = CharactersUiState.Success(
                characters = cached,
                shouldLoadMore = false,
                currentFilter = currentFilter,
                isCached = true
            )
        } else {
            _uiState.value = CharactersUiState.Empty
        }
    }

    private fun resetSearch() {
        currentPage = 1
        totalPages = Int.MAX_VALUE
        _uiState.value = CharactersUiState.Loading
        loadCharacters()
    }
}
