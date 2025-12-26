package com.example.characters.ui.screens.characters

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.characters.R
import com.example.characters.ui.components.EmptyScreen
import com.example.characters.ui.components.LoadingScreen
import com.example.characters.ui.navigation.Screen
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged

@OptIn(FlowPreview::class)
@Composable
fun CharactersScreenContent(
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues,
    backStack: MutableList<Screen>,
) {
    val viewModel: CharactersViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()

    var searchQuery by remember { mutableStateOf("") }
    var lastQuery by remember { mutableStateOf("") }

    LaunchedEffect(searchQuery) {
        snapshotFlow { searchQuery }
            .debounce(700)
            .distinctUntilChanged()
            .collect { query ->
                if (query.isNotBlank()) {
                    viewModel.processIntent(CharactersIntent.Search(query))
                } else if (lastQuery.isNotEmpty() && query.isEmpty()) {
                    viewModel.processIntent((CharactersIntent.ResetSearch))
                }
                lastQuery = query
            }
    }

    PullToRefreshBox(
        isRefreshing = uiState is CharactersUiState.Loading,
        onRefresh = { viewModel.processIntent(CharactersIntent.LoadCharacters) },
    ) {
        Column(
            modifier = modifier
                .padding(contentPadding)
        ) {
            CharactersSearchBar(
                searchQuery = searchQuery,
                onQueryChange = { query -> searchQuery = query },
                onSearch = { viewModel.processIntent(CharactersIntent.Search(it)) },
                onResetSearch = {
                    searchQuery = ""
                    viewModel.processIntent(CharactersIntent.ResetSearch)
                }
            )
            when (uiState) {
                is CharactersUiState.Loading -> {
                    LoadingScreen(modifier = modifier.padding(contentPadding))
                }

                is CharactersUiState.Empty -> {
                    EmptyScreen(
                        modifier = Modifier.padding(contentPadding),
                        text = stringResource(R.string.no_characters_found),
                        hint = stringResource(R.string.check_your_internet_connection)
                    )
                }

                is CharactersUiState.Success -> {
                    val isCached = (uiState as CharactersUiState.Success).isCached
                    CharactersList(
                        character = (uiState as CharactersUiState.Success).characters,
                        shouldLoadMore = (uiState as CharactersUiState.Success).shouldLoadMore,
                        listState = listState,
                        onCharacterClick = { clickedCharacter ->
                            backStack.add(Screen.DetailCharacter(clickedCharacter))
                        },
                        isCached = isCached
                    )
                }
            }

            LaunchedEffect(listState) {
                snapshotFlow { listState.layoutInfo }
                    .collect { layoutInfo ->
                        val characters =
                            (uiState as? CharactersUiState.Success)?.characters
                                ?: emptyList()
                        val totalItems = characters.size
                        val thresholdIndex = totalItems - 5
                        val lastVisibleIndex =
                            layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: -1
                        val isEndReached = lastVisibleIndex >= thresholdIndex
                        val hasNextPage =
                            (uiState as? CharactersUiState.Success)?.shouldLoadMore == true

                        if (isEndReached && hasNextPage) {
                            viewModel.processIntent(CharactersIntent.LoadCharacters)
                        }
                    }
            }

            LaunchedEffect(uiState, searchQuery) {
                if (searchQuery.isEmpty()) {
                    listState.scrollToItem(0)
                }
            }
        }
    }
}
