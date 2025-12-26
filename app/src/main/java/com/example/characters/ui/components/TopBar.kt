package com.example.characters.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.characters.ui.screens.characters.CharactersFilter
import com.example.characters.ui.screens.characters.CharactersFilterMenu

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarApp(
    title: String,
    onBackClick: (() -> Unit)? = null,
    showCharactersFilterMenu: Boolean = false,
    onFilterSelected: ((CharactersFilter) -> Unit)? = null,
    currentFilter: CharactersFilter = CharactersFilter.ALL
) {
    CenterAlignedTopAppBar(
        title = {
            Text(text = title, maxLines = 1)
        },
        colors = TopAppBarColors(
            containerColor = Color.LightGray,
            scrolledContainerColor = Color.LightGray,
            navigationIconContentColor = Color.Black,
            titleContentColor = Color.Black,
            actionIconContentColor = Color.Black,
            subtitleContentColor = Color.Black
        ),
        navigationIcon = {
            onBackClick?.let {
                IconButton(
                    onClick = it
                ) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBackIosNew,
                        contentDescription = null
                    )
                }
            }
        },
        actions = {
            if (showCharactersFilterMenu) {
                CharactersFilterMenu(
                    currentFilter = currentFilter,
                    onFilterSelected = onFilterSelected
                )
            }
        }
    )
}
