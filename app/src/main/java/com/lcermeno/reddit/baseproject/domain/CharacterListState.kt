package com.lcermeno.reddit.baseproject.domain

sealed class CharacterListState(){
    object Loading: CharacterListState()
    data class Success(val data: List<Character>): CharacterListState()
    data class Error(val message: String): CharacterListState()
}