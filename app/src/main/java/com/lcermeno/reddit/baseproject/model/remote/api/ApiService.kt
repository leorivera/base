package com.lcermeno.reddit.baseproject.model.remote.api

import com.lcermeno.reddit.baseproject.model.remote.dto.CharacterDTO
import retrofit2.http.GET

interface ApiService {

    @GET("character")
    suspend fun getCharacter(): CharacterDTO

}