package com.example.characters.ui.screens.characters

import com.example.characters.domain.model.Character

sealed class CharactersUiState {
    object Loading : CharactersUiState()
    data class Success(
        val characters: List<Character>,
        val shouldLoadMore: Boolean = false,
        val currentFilter: CharactersFilter = CharactersFilter.ALL,
        val isCached: Boolean = false
    ) : CharactersUiState()

    object Empty : CharactersUiState()
}
