package com.example.characters.ui.screens.characters

import com.example.characters.domain.model.CharacterGender
import com.example.characters.domain.model.CharacterStatus

sealed class CharactersIntent {
    object Refresh : CharactersIntent()
    object LoadNextPage : CharactersIntent()
    object ShowFilters : CharactersIntent()
    object HideFilters : CharactersIntent()
    data class SearchChanged(val query: String) : CharactersIntent()
    data class ChangeStatus(val status: CharacterStatus?) : CharactersIntent()
    data class ChangeGender(val gender: CharacterGender?) : CharactersIntent()
}
