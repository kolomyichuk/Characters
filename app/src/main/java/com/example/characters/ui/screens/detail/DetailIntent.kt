package com.example.characters.ui.screens.detail

import com.example.characters.domain.model.Character

sealed class DetailIntent {
    data class Load(val character: Character) : DetailIntent()
}
