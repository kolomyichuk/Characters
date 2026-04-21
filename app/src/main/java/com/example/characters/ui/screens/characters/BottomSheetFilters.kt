@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.characters.ui.screens.characters

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import com.example.characters.R
import com.example.characters.domain.model.CharacterGender
import com.example.characters.domain.model.CharacterStatus
import com.example.characters.ui.theme.Dimens

@Composable
fun BottomSheetFilters(
    currentStatus: CharacterStatus?,
    currentGender: CharacterGender?,
    changeStatus: (CharacterStatus?) -> Unit,
    changeGender: (CharacterGender?) -> Unit,
    hideSheetFilter: () -> Unit,
) {
    val selectedStatus = remember { mutableStateOf(currentStatus) }
    val selectedGender = remember { mutableStateOf(currentGender) }

    ModalBottomSheet(
        onDismissRequest = {
            hideSheetFilter()
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(Dimens.SmallPadding)
        ) {
            Text(
                text = stringResource(R.string.filters),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontFamily = FontFamily.Monospace
            )

            Text(
                text = stringResource(R.string.status),
                modifier = Modifier.padding(start = Dimens.LargePadding)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Dimens.SmallSpace)
            ) {
                FilterChip(
                    onClick = { selectedStatus.value = null; changeStatus(null) },
                    label = { Text(stringResource(R.string.all)) },
                    selected = selectedStatus.value == null
                )
                CharacterStatus.entries.forEach { status ->
                    val label = when (status) {
                        CharacterStatus.Alive -> stringResource(R.string.alive)
                        CharacterStatus.Dead -> stringResource(R.string.dead)
                    }
                    FilterChip(
                        onClick = { selectedStatus.value = status; changeStatus(status) },
                        label = { Text(text = label) },
                        selected = selectedStatus.value == status
                    )
                }
            }


            Text(
                text = stringResource(R.string.gender),
                modifier = Modifier.padding(start = Dimens.LargePadding)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Dimens.SmallSpace)
            ) {
                FilterChip(
                    onClick = { selectedGender.value = null; changeGender(null) },
                    label = {
                        Text(stringResource(R.string.all))
                    },
                    selected = selectedGender.value == null
                )
                CharacterGender.entries.forEach { gender ->
                    val label = when (gender) {
                        CharacterGender.Male -> stringResource(R.string.male)
                        CharacterGender.Female -> stringResource(R.string.female)
                    }
                    FilterChip(
                        onClick = { selectedGender.value = gender; changeGender(gender) },
                        label = { Text(text = label) },
                        selected = selectedGender.value == gender
                    )
                }
            }
        }
    }
}
