package com.lcermeno.reddit.baseproject.presentation

import com.lcermeno.reddit.baseproject.domain.Character

sealed class CharacterListState {
    object Loading : CharacterListState()
    data class Success(val data: List<Character>) : CharacterListState()
    data class Error(val message: String) : CharacterListState()
}
