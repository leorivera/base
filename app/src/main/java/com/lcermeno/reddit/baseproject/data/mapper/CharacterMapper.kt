package com.lcermeno.reddit.baseproject.data.mapper

import com.lcermeno.reddit.baseproject.data.remoto.dto.CharacterDto
import com.lcermeno.reddit.baseproject.data.remoto.dto.CharacterResponse
import com.lcermeno.reddit.baseproject.domain.Character

fun CharacterResponse.toCharacter()=
    Character(id = id,name=name, image = image)