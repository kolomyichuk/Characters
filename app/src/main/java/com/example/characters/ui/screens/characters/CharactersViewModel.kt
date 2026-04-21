@file:OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)

package com.example.characters.ui.screens.characters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.characters.core.resource.ResourceProvider
import com.example.characters.core.result.Result
import com.example.characters.domain.errors.DomainError
import com.example.characters.domain.repository.CharactersRepository
import com.example.characters.ui.screens.ext.toUiMessage
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class CharactersViewModel @Inject constructor(
    private val repository: CharactersRepository,
    private val resourceProvider: ResourceProvider
) : ViewModel() {

    private val _state = MutableStateFlow(CharactersUiState())
    val state: StateFlow<CharactersUiState> = _state.asStateFlow()

    private val refreshTrigger = MutableStateFlow(0)

    init {
        observeCharacters()
    }

    fun onIntent(intent: CharactersIntent) {
        when (intent) {
            is CharactersIntent.LoadNextPage -> {
                if (_state.value.isLastPage) return

                _state.update {
                    it.copy(
                        queryParams = it.queryParams.copy(
                            page = it.queryParams.page + 1
                        )
                    )
                }
            }

            is CharactersIntent.SearchChanged -> {
                _state.update {
                    it.copy(
                        characters = persistentListOf(),
                        queryParams = it.queryParams.copy(
                            searchQuery = intent.query,
                            page = 1
                        )
                    )
                }
            }

            is CharactersIntent.ChangeStatus -> {
                _state.update {
                    it.copy(
                        characters = persistentListOf(),
                        queryParams = it.queryParams.copy(
                            status = intent.status
                        )
                    )
                }
            }

            is CharactersIntent.ChangeGender -> {
                _state.update {
                    it.copy(
                        characters = persistentListOf(),
                        queryParams = it.queryParams.copy(
                            gender = intent.gender
                        )
                    )
                }
            }

            is CharactersIntent.Refresh -> {
                _state.update {
                    it.copy(
                        isRefreshing = true,
                        queryParams = it.queryParams.copy(
                            page = 1
                        )
                    )
                }
                refreshTrigger.update { it + 1 }
            }

            is CharactersIntent.ShowFilters -> _state.update { it.copy(isFilterVisible = true) }
            is CharactersIntent.HideFilters -> _state.update { it.copy(isFilterVisible = false) }
        }
    }

    private fun observeCharacters() {
        combine(
            _state.map { it.queryParams }.distinctUntilChanged(),
            refreshTrigger
        ) { params, _ -> params }
            .debounce(timeoutMillis = 700)
            .flatMapLatest { params ->
                flow {
                    val isFirstPage = params.page == 1
                    _state.update {
                        it.copy(
                            isRefreshing = false,
                            isInitialLoading = isFirstPage,
                            isPaginationLoading = !isFirstPage,
                            errorMessage = null,
                            isEmpty = false
                        )
                    }

                    val result = repository.getCharacters(
                        page = params.page,
                        name = params.searchQuery,
                        status = params.status?.value,
                        gender = params.gender?.value
                    )

                    emit(params.page to result)
                }
            }.onEach { (page, result) ->
                when (result) {
                    is Result.Success -> {
                        val newData = result.data

                        _state.update {
                            val updatedList = if (page == 1) newData.results
                            else it.characters + newData.results
                            it.copy(
                                characters = updatedList.toImmutableList(),
                                isInitialLoading = false,
                                isPaginationLoading = false,
                                isLastPage = newData.info.next == null,
                                isCached = newData.isCached
                            )
                        }
                    }

                    is Result.Error -> {
                        if (result.error == DomainError.Network.NOT_FOUND) {
                            _state.update {
                                it.copy(
                                    isInitialLoading = false,
                                    isPaginationLoading = false,
                                    isEmpty = true
                                )
                            }
                        } else {
                            _state.update {
                                it.copy(
                                    isInitialLoading = false,
                                    isPaginationLoading = false,
                                    errorMessage = result.error.toUiMessage(resourceProvider)
                                )
                            }
                        }
                    }
                }
            }.launchIn(viewModelScope)
    }

}
