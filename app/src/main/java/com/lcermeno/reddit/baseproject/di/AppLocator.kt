package com.lcermeno.reddit.baseproject.di

import com.lcermeno.reddit.baseproject.model.Repository.CharacterRepository
import com.lcermeno.reddit.baseproject.model.Repository.CharacterRepositoryImpl
import com.lcermeno.reddit.baseproject.model.remote.api.ApiClient
import com.lcermeno.reddit.baseproject.viewmodel.MainViewModelFactory

object AppLocator {

    val characterRepository: CharacterRepository by lazy {
        CharacterRepositoryImpl(apiService = ApiClient.apiService)
    }

    val mainViewModelFactory: MainViewModelFactory by lazy {
        MainViewModelFactory(characterRepository = characterRepository)
    }
}