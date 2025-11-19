package com.lcermeno.reddit.baseproject.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lcermeno.reddit.baseproject.data.utils.Resource
import com.lcermeno.reddit.baseproject.domain.CharacterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MainViewModel @Inject constructor(val characterRepository: CharacterRepository) : ViewModel() {


    private val _uiState = MutableStateFlow<CharacterListState>(CharacterListState.Loading)
    val uiState: StateFlow<CharacterListState>
        get() = _uiState.asStateFlow()

    init {
        fetchCharacters()
    }

    fun fetchCharacters() {
        viewModelScope.launch {
            characterRepository
                .getCharacter()
                .collect { result ->
                    val state = when (result) {
                        is Resource.Loading -> {
                            CharacterListState.Loading
                        }

                        is Resource.Success -> {
                            CharacterListState.Success(result.data ?: emptyList())
                        }

                        is Resource.Error -> {
                            CharacterListState.Error(result.message ?: "Unknown Error")
                        }
                    }
                    _uiState.value = state
                }
        }
    }
}