package com.lcermeno.reddit.baseproject.model.Repository

import com.lcermeno.reddit.baseproject.model.mappers.toCharacter
import com.lcermeno.reddit.baseproject.model.models.Character
import com.lcermeno.reddit.baseproject.model.remote.api.ApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class CharacterRepositoryImpl(val apiService: ApiService) : CharacterRepository {

    override fun getCharacter(): Flow<Resource<List<Character>>> {
        return flow {
            emit(Resource.Loading())
            try {
                val characters = apiService
                    .getCharacter()
                    .results
                    .map { it.toCharacter() }
                emit(Resource.Success(data = characters))
            } catch (e: Exception) {
                emit(Resource.Error(message = e.message ?: "Error"))
            }
        }
    }

}