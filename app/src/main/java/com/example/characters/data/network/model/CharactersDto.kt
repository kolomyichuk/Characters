package com.example.characters.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CharactersDto(
    @SerialName("info")
    val infoDto: InfoDto,
    val results: List<CharacterDto>
)
