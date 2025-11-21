package com.lcermeno.reddit.baseproject.data.repository

import com.lcermeno.reddit.baseproject.data.mapper.toCharacter
import com.lcermeno.reddit.baseproject.data.remoto.CharacterService
import com.lcermeno.reddit.baseproject.data.utils.Resource
import com.lcermeno.reddit.baseproject.domain.Character
import com.lcermeno.reddit.baseproject.domain.CharacterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(val characterService: CharacterService) : CharacterRepository {
    override fun gentCharacter(): Flow<Resource<List<Character>>> {
        return flow {
            try {
                emit(Resource.Loading())
                val characters = characterService.gentCharacter().results.map { characterDto ->
                    characterDto.toCharacter()
                }
                emit(Resource.Success(characters))
            } catch (e: Exception) {
                emit(Resource.Error(message = "Error"))
            }
        }
    }
}