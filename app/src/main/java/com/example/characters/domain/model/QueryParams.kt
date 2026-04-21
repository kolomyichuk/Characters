package com.example.characters.domain.model

data class QueryParams(
    val searchQuery: String = "",
    val status: CharacterStatus? = null,
    val gender: CharacterGender? = null,
    val page: Int = 0
)
