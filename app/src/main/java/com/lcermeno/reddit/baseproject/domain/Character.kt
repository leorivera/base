package com.lcermeno.reddit.baseproject.domain

import kotlinx.serialization.Serializable


@Serializable
data class Character(
    val id: Int,
    val name: String,
    val image: String,
)