package com.example.characters.ui.screens.detailcharacter

import android.content.res.Configuration
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import com.example.characters.R
import com.example.characters.domain.model.Character
import com.example.characters.ui.components.TopBarApp

@Composable
fun DetailCharacterScreen(
    character: Character,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopBarApp(
                title = stringResource(R.string.details),
                onBackClick = {
                    onBack()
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
        DetailCharacterScreenContent(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .then(landscapeModifier),
            character = character
        )
    }
}
