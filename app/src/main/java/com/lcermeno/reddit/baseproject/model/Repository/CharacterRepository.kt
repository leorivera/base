package com.lcermeno.reddit.baseproject.model.Repository

import com.lcermeno.reddit.baseproject.model.models.Character
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {
   fun getCharacter(): Flow<Resource<List<Character>>>
}