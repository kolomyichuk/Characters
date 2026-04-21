package com.example.characters.ui.screens.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.characters.domain.model.Character
import com.example.characters.ui.theme.Dimens

@Composable
fun CharacterInfo(
    modifier: Modifier = Modifier,
    character: Character
) {
    Column(
        modifier = modifier
            .padding(Dimens.LargePadding)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        AsyncImage(
            model = ImageRequest.Builder(context = LocalContext.current)
                .data(character.image)
                .crossfade(true)
                .build(),
            contentScale = ContentScale.Crop,
            contentDescription = character.name,
            modifier = Modifier
                .size(Dimens.LargeImageSize)
                .clip(CircleShape)
        )

        Text(
            text = "Name: ${character.name}",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(top = Dimens.LargePadding)
        )
        Text(
            text = "Status: ${character.status}",
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = "Species: ${character.species}",
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = "Type: ${character.type}",
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = "Gender: ${character.gender}",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
