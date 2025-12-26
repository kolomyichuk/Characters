package com.example.characters.data.network.model

import kotlinx.serialization.Serializable

@Serializable
data class LocationInfoDto(
    val name: String,
    val url: String
)
