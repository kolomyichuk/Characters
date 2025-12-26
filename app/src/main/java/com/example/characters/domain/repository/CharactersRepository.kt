package com.example.characters.domain.repository

import com.example.characters.domain.model.Character
import com.example.characters.domain.model.Characters

interface CharactersRepository {

    suspend fun getCharactersPage(page: Int): Characters
    suspend fun searchCharactersByName(name: String): Characters
    suspend fun getCharactersByGender(gender: String): Characters

    suspend fun getCachedCharacters(): List<Character>
    suspend fun cacheCharacters(characters: List<Character>)

}
