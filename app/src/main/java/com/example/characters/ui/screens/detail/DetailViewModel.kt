package com.example.characters.ui.screens.detail

import androidx.lifecycle.ViewModel
import com.example.characters.domain.model.Character
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(DetailUiState(null))
    val state: StateFlow<DetailUiState> = _state.asStateFlow()

    fun onIntent(intent: DetailIntent) {
        when (intent) {
            is DetailIntent.Load -> loadCharacter(intent.character)
        }
    }

    private fun loadCharacter(character: Character) {
        _state.update {
            it.copy(character = character)
        }
    }

}
