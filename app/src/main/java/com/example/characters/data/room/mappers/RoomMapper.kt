package com.example.characters.data.room.mappers

import com.example.characters.data.room.entity.CharacterEntity
import com.example.characters.data.room.entity.LocationInfoEmbedded
import com.example.characters.domain.model.Character
import com.example.characters.domain.model.LocationInfo

fun CharacterEntity.toDomain(): Character {
    return Character(
        id = id,
        name = name,
        status = status,
        species = species,
        type = type,
        gender = gender,
        origin = LocationInfo(origin.name, origin.url),
        location = LocationInfo(location.name, location.url),
        image = image,
        episode = episode.split(","),
        url = url,
        created = created
    )
}

fun Character.toEntity(): CharacterEntity {
    return CharacterEntity(
        id = id,
        name = name,
        status = status,
        species = species,
        type = type,
        gender = gender,
        origin = LocationInfoEmbedded(origin.name, origin.url),
        location = LocationInfoEmbedded(location.name, location.url),
        image = image,
        episode = episode.joinToString(","),
        url = url,
        created = created
    )
}
