package com.lcermeno.reddit.baseproject.data.remoto.dto

import com.google.gson.annotations.SerializedName

data class CharacterDto(val results: List<CharacterResponse>)

data class CharacterResponse(

    @SerializedName("id")
    val id: Int,

    @SerializedName("name")
    val name: String,

    @SerializedName("image")
    val image: String,
)