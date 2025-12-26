package com.example.characters.ui.screens.detailcharacter

import com.example.characters.domain.model.Character

sealed class DetailCharacterIntent {
    data class LoadCharacter(val character: Character) : DetailCharacterIntent()
}
