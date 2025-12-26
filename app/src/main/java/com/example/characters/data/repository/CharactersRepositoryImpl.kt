package com.example.characters.data.repository

import com.example.characters.data.network.mappers.toDomain
import com.example.characters.data.network.api.CharactersApi
import com.example.characters.data.room.dao.CharacterDao
import com.example.characters.data.room.mappers.toDomain
import com.example.characters.data.room.mappers.toEntity
import com.example.characters.domain.model.Character
import com.example.characters.domain.model.Characters
import com.example.characters.domain.repository.CharactersRepository

class CharactersRepositoryImpl(
    private val api: CharactersApi,
    private val dao: CharacterDao
) : CharactersRepository {

    override suspend fun getCharactersPage(page: Int): Characters {
        val response = api.getCharacters(page = page)
        val domainCharacters = response.toDomain().results
        cacheCharacters(domainCharacters)
        return response.toDomain()
    }

    override suspend fun searchCharactersByName(name: String): Characters {
        val response = api.getCharacters(name = name)
        return response.toDomain()
    }

    override suspend fun getCharactersByGender(gender: String): Characters {
        val response = api.getCharacters(gender = gender)
        return response.toDomain()
    }

    override suspend fun getCachedCharacters(): List<Character> {
        return dao.getAll().map { it.toDomain() }
    }

    override suspend fun cacheCharacters(characters: List<Character>) {
        dao.insertAll(characters.map { it.toEntity() })
    }

}
