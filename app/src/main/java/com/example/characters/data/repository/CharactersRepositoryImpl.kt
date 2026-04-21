package com.example.characters.data.repository

import com.example.characters.core.result.Result
import com.example.characters.data.network.api.CharactersApi
import com.example.characters.data.network.mappers.toDomain
import com.example.characters.data.network.mappers.toNetworkError
import com.example.characters.data.room.dao.CharacterDao
import com.example.characters.data.room.mappers.toDomain
import com.example.characters.data.room.mappers.toEntity
import com.example.characters.domain.errors.DomainError
import com.example.characters.domain.model.Character
import com.example.characters.domain.model.Characters
import com.example.characters.domain.model.Info
import com.example.characters.domain.repository.CharactersRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class CharactersRepositoryImpl(
    private val api: CharactersApi,
    private val dao: CharacterDao
) : CharactersRepository {

    override suspend fun getCharacters(
        page: Int,
        name: String,
        status: String?,
        gender: String?,
    ): Result<Characters, DomainError.Network> {
        return withContext(Dispatchers.IO) {
            runCatching {
                api.getCharacters(
                    page = page,
                    name = name.takeIf { it.isNotBlank() },
                    status = status,
                    gender = gender,
                ).toDomain()
            }.fold(
                onSuccess = {
                    cacheCharacters(it.results)
                    Result.Success(
                        Characters(
                            info = Info(
                                next = it.info.next
                            ),
                            isCached = false,
                            results = it.results
                        )
                    )
                },
                onFailure = { throwable ->
                    val hasFilters = name.isNotBlank() || status != null || gender != null
                    val cached = if (!hasFilters) getCachedCharacters() else emptyList()
                    if (cached.isNotEmpty()) {
                        Result.Success(
                            Characters(
                                info = Info(next = null),
                                isCached = true,
                                results = cached
                            )
                        )
                    } else {
                        Result.Error(throwable.toNetworkError())
                    }
                }
            )
        }
    }

    private suspend fun getCachedCharacters(): List<Character> {
        return dao.getCachedCharacters().map { it.toDomain() }
    }

    private suspend fun cacheCharacters(characters: List<Character>) {
        dao.cacheCharacters(characters.map { it.toEntity() })
    }

}
