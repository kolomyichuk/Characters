package com.example.characters.ui.screens.detailcharacter

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class DetailCharacterViewModel @Inject constructor() : ViewModel() {

    private val _detailCharacterState = MutableStateFlow<DetailCharacterUiState?>(null)
    val detailCharacterState: StateFlow<DetailCharacterUiState?> = _detailCharacterState

    fun processIntent(intent: DetailCharacterIntent) {
        if (intent is DetailCharacterIntent.LoadCharacter) {
            _detailCharacterState.value =
                DetailCharacterUiState.Success(intent.character)
        }
    }
}
