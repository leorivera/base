package com.lcermeno.reddit.baseproject.data.remoto

import com.lcermeno.reddit.baseproject.data.remoto.dto.CharacterResponseDto
import retrofit2.http.GET

interface CharacterService {

    @GET("character")
    suspend fun getCharacter(): CharacterResponseDto
}