@file:OptIn(FlowPreview::class)

package com.example.characters.ui.screens.characters

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.characters.domain.model.Character
import com.example.characters.ui.theme.Dimens
import kotlinx.collections.immutable.ImmutableList
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

@Composable
fun CharactersList(
    characters: ImmutableList<Character>,
    isCached: Boolean,
    listState: LazyListState,
    isPaginationLoading: Boolean,
    lastPage: Boolean,
    loadMoreCharacters: () -> Unit = {},
    onCharacterClick: (Character) -> Unit = {},
) {

    LaunchedEffect(listState) {
        snapshotFlow { listState.layoutInfo }
            .map { layoutInfo ->
                val totalItems = layoutInfo.totalItemsCount
                val lastVisibleItem = layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0

                totalItems >= 5 && lastVisibleItem >= totalItems - 3
            }
            .distinctUntilChanged()
            .collect { shouldLoad ->
                if (shouldLoad && !isPaginationLoading && !lastPage) {
                    loadMoreCharacters()
                }
            }
    }

    LazyColumn(
        state = listState,
        modifier = Modifier
            .fillMaxSize(),
        contentPadding = WindowInsets.navigationBars.asPaddingValues()
    ) {
        if (isCached) {
            item {
                CachedBanner()
            }
        }
        items(
            items = characters,
            key = { it.id }
        ) { character ->
            CharacterItem(
                onItemClick = onCharacterClick,
                character = character
            )
        }

        if (isPaginationLoading) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = Dimens.SmallPadding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        }
    }
}
