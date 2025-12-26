package com.example.characters.ui.navigation

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.characters.ui.screens.characters.CharactersScreen
import com.example.characters.ui.screens.detailcharacter.DetailCharacterScreen

@Composable
fun AppRoot() {
    val backStack = remember { mutableStateListOf<Screen>(Screen.Characters) }

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { paddingValues ->
        NavDisplay(
            modifier = Modifier.padding(paddingValues),
            backStack = backStack,
            entryProvider = entryProvider {
                entry<Screen.Characters> {
                    CharactersScreen(
                        backStack = backStack
                    )
                }
                entry<Screen.DetailCharacter> { key ->
                    DetailCharacterScreen(
                        character = key.character,
                        onBack = { backStack.removeLastOrNull() }
                    )
                }
            }
        )
    }
}
