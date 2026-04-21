package com.example.characters.domain.model

import androidx.compose.runtime.Immutable

@Immutable
data class Characters(
    val info: Info,
    val isCached: Boolean = false,
    val results: List<Character>
)
