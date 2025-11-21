package com.lcermeno.reddit.baseproject.domain

import com.google.gson.annotations.SerializedName

data class Character(
    val id: Int,
    val name: String,
    val image: String,
)