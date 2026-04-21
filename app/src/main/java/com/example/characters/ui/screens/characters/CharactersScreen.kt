@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.characters.ui.screens.characters

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.characters.R
import com.example.characters.ui.components.CharactersErrorScreen
import com.example.characters.ui.components.EmptyScreen
import com.example.characters.ui.components.LoadingScreen
import com.example.characters.ui.navigation.Screen
import com.example.characters.ui.theme.Dimens

@Composable
fun CharactersScreen(
    onNavigate: (Screen) -> Unit,
    viewModel: CharactersViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()

    LaunchedEffect(state.isRefreshing) {
        listState.scrollToItem(0)
    }

    LaunchedEffect(Unit) {
        viewModel.onIntent(CharactersIntent.LoadNextPage)
    }

    if (state.isFilterVisible) {
        BottomSheetFilters(
            currentStatus = state.queryParams.status,
            currentGender = state.queryParams.gender,
            hideSheetFilter = {
                viewModel.onIntent(CharactersIntent.HideFilters)
            },
            changeStatus = {
                viewModel.onIntent(CharactersIntent.ChangeStatus(it))
            },
            changeGender = {
                viewModel.onIntent(CharactersIntent.ChangeGender(it))
            }
        )
    }

    PullToRefreshBox(
        isRefreshing = state.isRefreshing,
        onRefresh = { viewModel.onIntent(CharactersIntent.Refresh) }
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            OutlinedTextField(
                value = state.queryParams.searchQuery,
                onValueChange = { newText ->
                    viewModel.onIntent(CharactersIntent.SearchChanged(newText))
                },
                label = { Text(text = stringResource(R.string.search_characters)) },
                maxLines = 1,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = Dimens.SmallPadding,
                        end = Dimens.SmallPadding,
                    )
            )
            when {
                state.isInitialLoading -> {
                    LoadingScreen()
                }

                state.errorMessage != null -> {
                    state.errorMessage?.let { message ->
                        CharactersErrorScreen(
                            modifier = Modifier
                                .fillMaxSize(),
                            errorMessage = message,
                            clickOnRetry = {
                                viewModel.onIntent(CharactersIntent.LoadNextPage)
                            }
                        )
                    }
                }

                state.isEmpty -> {
                    EmptyScreen(
                        text = stringResource(R.string.not_characters_found)
                    )
                }

                else -> {
                    CharactersList(
                        listState = listState,
                        characters = state.characters,
                        isPaginationLoading = state.isPaginationLoading,
                        lastPage = state.isLastPage,
                        isCached = state.isCached,
                        loadMoreCharacters = {
                            viewModel.onIntent(CharactersIntent.LoadNextPage)
                        },
                        onCharacterClick = { clickedCharacter ->
                            onNavigate(Screen.Detail(clickedCharacter))
                        },
                    )
                }
            }
        }
    }
}
