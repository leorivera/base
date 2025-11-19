package com.lcermeno.reddit.baseproject.data.Repository

import com.lcermeno.reddit.baseproject.data.mapper.toCharacter
import com.lcermeno.reddit.baseproject.data.remoto.CharacterService
import com.lcermeno.reddit.baseproject.data.utils.Resource
import com.lcermeno.reddit.baseproject.domain.CharacterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import com.lcermeno.reddit.baseproject.domain.Character
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(val characterService: CharacterService) : CharacterRepository {

    override fun getCharacter(): Flow<Resource<List<Character>>> {
        return flow {
            try {
                emit(Resource.Loading())
                val characters: List<Character> = characterService
                    .getCharacter()
                    .results
                    .map { resultDto -> resultDto.toCharacter() }
                emit(Resource.Success(data = characters))
            } catch (e: Exception) {
                emit(Resource.Error(message = e.message ?: "Unknown Error"))
            }
        }
    }
}