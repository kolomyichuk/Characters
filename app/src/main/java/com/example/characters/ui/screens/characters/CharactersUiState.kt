package com.example.characters.ui.screens.characters

import com.example.characters.domain.model.Character
import com.example.characters.domain.model.QueryParams
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

data class CharactersUiState(
    val isRefreshing: Boolean = false,
    val isInitialLoading: Boolean = false,
    val isPaginationLoading: Boolean = false,
    val characters: ImmutableList<Character> = persistentListOf(),
    val queryParams: QueryParams = QueryParams(),
    val isFilterVisible: Boolean = false,
    val errorMessage: String? = null,
    val isEmpty: Boolean = false,
    val isLastPage: Boolean = false,
    val isCached: Boolean = false,
)
