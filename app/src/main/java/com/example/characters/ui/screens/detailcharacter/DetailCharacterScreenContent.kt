package com.example.characters.ui.screens.detailcharacter

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.characters.domain.model.Character

@Composable
fun DetailCharacterScreenContent(
    modifier: Modifier = Modifier,
    viewModel: DetailCharacterViewModel = hiltViewModel(),
    character: Character
) {
    val detailCharacterState by viewModel.detailCharacterState.collectAsStateWithLifecycle()

    LaunchedEffect(character) {
        viewModel.processIntent(DetailCharacterIntent.LoadCharacter(character))
    }

    detailCharacterState?.let { uiState ->
        when (uiState) {
            is DetailCharacterUiState.Success -> {
                CharacterInfo(
                    modifier = modifier,
                    character = uiState.character
                )
            }
        }
    }
}
