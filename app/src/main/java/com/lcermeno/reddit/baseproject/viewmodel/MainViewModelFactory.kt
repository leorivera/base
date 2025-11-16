package com.lcermeno.reddit.baseproject.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.lcermeno.reddit.baseproject.model.Repository.CharacterRepository
import kotlin.jvm.Throws

class MainViewModelFactory(val characterRepository: CharacterRepository): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)){
            return MainViewModel(characterRepository) as T
        }
        throw IllegalStateException("Error in Factory")
    }
}