package com.example.characters.ui.navigation

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.characters.R
import com.example.characters.ui.components.TopBarAction
import com.example.characters.ui.components.TopBarApp
import com.example.characters.ui.screens.characters.CharactersIntent
import com.example.characters.ui.screens.characters.CharactersScreen
import com.example.characters.ui.screens.characters.CharactersViewModel
import com.example.characters.ui.screens.detail.DetailScreen
import com.example.characters.ui.screens.detail.DetailViewModel

@Composable
fun AppRoot() {
    val backStack = remember { mutableStateListOf<Screen>(Screen.Characters) }
    val charactersViewModel: CharactersViewModel = hiltViewModel()

    Scaffold(
        topBar = {
            TopBarApp(
                title = when (backStack.lastOrNull()) {
                    is Screen.Characters -> stringResource(R.string.characters)
                    is Screen.Detail -> stringResource(R.string.details)
                    null -> ""
                },
                showBackButton = backStack.size > 1,
                onBackClick = { backStack.removeLastOrNull() },
                action = when (backStack.lastOrNull()) {
                    is Screen.Characters -> TopBarAction(
                        image = Icons.Default.FilterList,
                        onClick = {
                            charactersViewModel.onIntent(CharactersIntent.ShowFilters)
                        }
                    )
                    is Screen.Detail -> null
                    else -> null
                }
            )
        },
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { paddingValues ->
        NavDisplay(
            modifier = Modifier.padding(paddingValues),
            backStack = backStack,
            entryProvider = entryProvider {
                entry<Screen.Characters> {
                    CharactersScreen(
                        onNavigate = { screen ->
                            backStack.add(screen)
                        },
                        viewModel = charactersViewModel
                    )
                }
                entry<Screen.Detail> { key ->
                    val viewModel: DetailViewModel = hiltViewModel()
                    DetailScreen(
                        character = key.character,
                        viewModel = viewModel
                    )
                }
            }
        )
    }
}
