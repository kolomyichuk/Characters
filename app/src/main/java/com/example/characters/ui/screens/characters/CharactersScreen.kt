package com.example.characters.ui.screens.characters

import android.content.res.Configuration
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.characters.R
import com.example.characters.ui.components.TopBarApp
import com.example.characters.ui.navigation.Screen

@Composable
fun CharactersScreen(
    backStack: MutableList<Screen>
) {
    val viewModel: CharactersViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val currentFilter = when(uiState){
        is CharactersUiState.Success -> (uiState as CharactersUiState.Success).currentFilter
        else -> CharactersFilter.ALL
    }

    Scaffold(
        topBar = {
            TopBarApp(
                title = stringResource(R.string.characters),
                showCharactersFilterMenu = true,
                currentFilter = currentFilter,
                onFilterSelected = { filter ->
                    viewModel.processIntent(CharactersIntent.ChangeFilter(filter))
                }
            )
        },
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { innerPadding ->
        val orientation = LocalConfiguration.current.orientation
        val landscapeModifier = if (orientation == Configuration.ORIENTATION_LANDSCAPE) {
            Modifier.windowInsetsPadding(WindowInsets.statusBars)
        } else {
            Modifier
        }

        CharactersScreenContent(
            modifier = Modifier
                .fillMaxSize()
                .then(landscapeModifier),
            backStack = backStack,
            contentPadding = innerPadding,
        )
    }
}
