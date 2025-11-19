package com.lcermeno.reddit.baseproject.data.mapper

import com.lcermeno.reddit.baseproject.data.remoto.dto.ResultDto
import com.lcermeno.reddit.baseproject.domain.Character

fun ResultDto.toCharacter()=
    Character(
        id = id,
        name = name,
        image = image
    )