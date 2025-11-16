package com.lcermeno.reddit.baseproject.model.remote.dto

import com.google.gson.annotations.SerializedName

data class CharacterDTO(val results:List<ResultDTO>)

data class ResultDTO(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("image")
    val image: String
)