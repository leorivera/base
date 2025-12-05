package com.lcermeno.reddit.baseproject.routes

import androidx.navigation3.runtime.NavKey
import com.lcermeno.reddit.baseproject.domain.Character
import kotlinx.serialization.Serializable


@Serializable
sealed class Route: NavKey {

    @Serializable
    data object Main: Route()

    @Serializable
    data class Detail(val character: Character): Route()
}