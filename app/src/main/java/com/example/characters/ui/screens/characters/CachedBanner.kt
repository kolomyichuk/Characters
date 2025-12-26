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
import androidx.compose.ui.unit.sp
import com.example.characters.R

@Composable
fun CachedBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
            .height(30.dp)
            .background(color = Color.Yellow, shape = RoundedCornerShape(10.dp))
    ) {
        Text(
            text = stringResource(R.string.no_connection_cached_data_swipe_down_to_refresh),
            color = Color.DarkGray,
            fontSize = 14.sp,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}
