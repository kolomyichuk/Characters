package com.example.characters.ui.screens.characters

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.characters.R
import com.example.characters.ui.theme.Dimens

@Composable
fun CachedBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                top = Dimens.SmallPadding,
                start = Dimens.SmallPadding,
                end = Dimens.SmallPadding
            )
            .height(30.dp)
            .background(color = Color.Yellow, shape = RoundedCornerShape(10.dp))
    ) {
        Text(
            text = stringResource(R.string.data_is_from_cache),
            color = Color.DarkGray,
            fontSize = Dimens.SmallTextSize,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}
