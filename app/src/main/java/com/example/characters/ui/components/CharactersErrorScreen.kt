package com.example.characters.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.example.characters.R
import com.example.characters.ui.theme.Dimens

@Composable
fun CharactersErrorScreen(
    modifier: Modifier = Modifier,
    errorMessage: String,
    clickOnRetry: () -> Unit = {}
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = errorMessage,
            color = Color.Red,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(Dimens.LargePadding)
        )

        Button(
            onClick = { clickOnRetry() }
        ) {
            Text(text = stringResource(R.string.retry))
        }
    }
}
