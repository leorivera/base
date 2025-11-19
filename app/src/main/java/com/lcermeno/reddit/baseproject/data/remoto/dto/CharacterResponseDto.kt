package com.lcermeno.reddit.baseproject.data.remoto.dto

import com.google.gson.annotations.SerializedName

data class CharacterResponseDto(val results: List<ResultDto>)

data class ResultDto(
    @SerializedName("id")
    val id: Int,

    @SerializedName("name")
    val name: String,

    @SerializedName("image")
    val image: String
)