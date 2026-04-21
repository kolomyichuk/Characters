package com.example.characters.ui.screens.characters

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.characters.domain.model.Character
import com.example.characters.ui.theme.Dimens

@Composable
fun CharacterItem(
    onItemClick: (Character) -> Unit,
    character: Character
) {
    Box(
        modifier = Modifier
            .padding(
                top = Dimens.SmallPadding,
                start = Dimens.SmallPadding,
                end = Dimens.SmallPadding
            )
            .shadow(
                elevation = Dimens.SmallElevation,
                shape = RoundedCornerShape(Dimens.SmallCornerShape)
            )
            .background(
                color = Color.LightGray,
                shape = RoundedCornerShape(Dimens.SmallCornerShape)
            )
            .clickable { onItemClick(character) }
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(Dimens.LargePadding),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = ImageRequest.Builder(context = LocalContext.current)
                    .data(character.image)
                    .crossfade(true)
                    .build(),
                contentScale = ContentScale.Crop,
                contentDescription = character.name,
                modifier = Modifier
                    .size(Dimens.SmallImageSize)
                    .clip(CircleShape)
            )

            Column(
                modifier = Modifier.padding(start = Dimens.SmallPadding)
            ) {
                Text(
                    text = character.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "${character.species} | ${character.status}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
