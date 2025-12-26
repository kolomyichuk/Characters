package com.example.characters.ui.screens.characters

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.characters.domain.model.Character
import com.example.characters.ui.components.LoadingScreen

@Composable
fun CharactersList(
    character: List<Character>,
    shouldLoadMore: Boolean,
    listState: LazyListState,
    onCharacterClick: (Character) -> Unit,
    isCached: Boolean
) {
    LazyColumn(
        state = listState,
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 8.dp, start = 16.dp, end = 16.dp),
    ) {
        if (isCached){
            item {
                CachedBanner()
            }
        }

        items(
            items = character,
            key = { character ->
                character.id
            }) { character ->
            CharacterItem(
                onItemClick = onCharacterClick,
                character = character
            )
        }

        if (shouldLoadMore) {
            item {
                LoadingScreen()
            }
        }
    }
}
