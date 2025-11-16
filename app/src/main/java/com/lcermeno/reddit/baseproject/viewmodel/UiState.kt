package com.lcermeno.reddit.baseproject.viewmodel

import com.lcermeno.reddit.baseproject.model.models.Character

data class UiState(val isLoading: Boolean = false, val characters: List<Character> = emptyList(),val error: String? = null)