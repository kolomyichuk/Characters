package com.example.characters.ui.navigation

import androidx.navigation3.runtime.NavKey
import com.example.characters.domain.model.Character
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable

sealed interface Screen : NavKey{

    @Serializable
    data object Characters : Screen

    @Serializable
    data class DetailCharacter(@Contextual val character: Character) : Screen

}
