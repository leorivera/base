package com.lcermeno.reddit.baseproject.data.remoto

import com.lcermeno.reddit.baseproject.data.remoto.dto.CharacterDto
import kotlinx.coroutines.flow.Flow
import retrofit2.http.GET

interface CharacterService {
    @GET("character")
  suspend  fun gentCharacter(): CharacterDto
}