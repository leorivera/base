package com.lcermeno.reddit.baseproject.model.mappers

import com.lcermeno.reddit.baseproject.model.models.Character
import com.lcermeno.reddit.baseproject.model.remote.dto.ResultDTO

fun ResultDTO.toCharacter()= Character(id=id,name= name, image = image)