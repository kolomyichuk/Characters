package com.example.characters.domain.model

import androidx.compose.runtime.Immutable

@Immutable
data class Characters(
    val info: Info,
    val results: List<Character>
)
