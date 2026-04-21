package com.example.characters.domain.repository

import com.example.characters.core.result.Result
import com.example.characters.domain.errors.DomainError
import com.example.characters.domain.model.Character
import com.example.characters.domain.model.Characters

interface CharactersRepository {

    suspend fun getCharacters(
        page: Int,
        name: String,
        status: String?,
        gender: String?,
    ): Result<Characters, DomainError.Network>

}
