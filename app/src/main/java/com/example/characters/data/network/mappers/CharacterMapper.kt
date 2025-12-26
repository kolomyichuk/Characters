package com.example.characters.data.network.mappers

import com.example.characters.data.network.model.CharacterDto
import com.example.characters.data.network.model.CharactersDto
import com.example.characters.data.network.model.InfoDto
import com.example.characters.data.network.model.LocationInfoDto
import com.example.characters.domain.model.Character
import com.example.characters.domain.model.Characters
import com.example.characters.domain.model.Info
import com.example.characters.domain.model.LocationInfo

fun CharacterDto.toDomain(): Character {
    return Character(
        id = id,
        name = name,
        status = status,
        image = image,
        species = species,
        type = type,
        gender = gender,
        origin = origin.toDomain(),
        location = location.toDomain(),
        episode = episode,
        url = url,
        created = created
    )
}

fun CharactersDto.toDomain(): Characters {
    return Characters(
        info = infoDto.toDomain(),
        results = results.map { it.toDomain() }
    )
}

fun InfoDto.toDomain(): Info {
    return Info(
        count = count,
        pages = pages,
        prev = prev,
        next = next
    )
}

fun LocationInfoDto.toDomain(): LocationInfo {
    return LocationInfo(
        name = name,
        url = url
    )
}
