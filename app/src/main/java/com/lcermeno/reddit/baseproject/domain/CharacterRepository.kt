package com.lcermeno.reddit.baseproject.domain

import com.lcermeno.reddit.baseproject.data.utils.Resource
import kotlinx.coroutines.flow.Flow
//import java.lang.Character
import com.lcermeno.reddit.baseproject.domain.Character
interface CharacterRepository {

   fun getCharacter(): Flow<Resource<List<Character>>>

}