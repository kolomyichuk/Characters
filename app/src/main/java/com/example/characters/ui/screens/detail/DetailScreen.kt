package com.example.characters.ui.screens.detail

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.characters.domain.model.Character

@Composable
fun DetailScreen(
    character: Character,
    viewModel: DetailViewModel= hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(character.id) {
        viewModel.onIntent(DetailIntent.Load(character))
    }

    state.character?.let {
        CharacterInfo(
            modifier = Modifier.fillMaxSize(),
            character = it
        )
    }

}
