package com.example.characters.ui.screens.detailcharacter

import com.example.characters.domain.model.Character

sealed class DetailCharacterUiState {
    data class Success(val character: Character): DetailCharacterUiState()
}
