package com.lcermeno.reddit.baseproject.viewmodel

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lcermeno.reddit.baseproject.model.Repository.CharacterRepository
import com.lcermeno.reddit.baseproject.model.Repository.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

class MainViewModel(val characterRepository: CharacterRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    init {
        Log.e("Hola", "AQUII VOYYYYYYYY")
        fetchCharacters()

    }

    fun fetchCharacters() {
        viewModelScope.launch {
            characterRepository
                .getCharacter()
                .onStart { _uiState.value = UiState(isLoading = true) }
                .catch { e ->
                    // Este bloque se ejecutará si ocurre una excepción INESPERADA
                    // en cualquier parte del flujo 'upstream' (en el repositorio,
                    // en el flow builder, etc.).
                    Log.e("Hola", "EXCEPCIÓN EN EL FLOW: ${e.message}")
                    _uiState.value= UiState(error = e.message)
                    // Opcionalmente, podrías emitir un último estado de error aquí
                    // si estuvieras actualizando un StateFlow.
                }
                .collect { result ->
                   val newState= when (result) {
                        is Resource.Loading -> {
                            Log.e("Hola", "LOADING")
                            UiState(isLoading = true)
                        }

                        is Resource.Success -> {
                            Log.e("Hola", "${result.data}")
                            UiState(characters = result.data ?: emptyList())
                        }

                        is Resource.Error -> {
                            Log.e("Hola", "${result.message}")
                            UiState(error = result.message)
                        }
                    }
                    _uiState.value=newState
                }
        }
    }
}