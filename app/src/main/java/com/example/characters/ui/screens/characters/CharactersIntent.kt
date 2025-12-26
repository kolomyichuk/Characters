package com.example.characters.ui.screens.characters

sealed class CharactersIntent {
    object LoadCharacters : CharactersIntent()
    data class Search(val name: String) : CharactersIntent()
    object ResetSearch : CharactersIntent()
    data class ChangeFilter(val filter: CharactersFilter) : CharactersIntent()
}
