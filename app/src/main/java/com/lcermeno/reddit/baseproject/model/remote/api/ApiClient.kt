package com.lcermeno.reddit.baseproject.model.remote.api

import android.util.Log
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


object ApiClient {

    // 1. Aquí colocas el Retrofit.Builder()
    // La propiedad 'lazy' asegura que este bloque de código solo se ejecute una vez,
    // la primera vez que se acceda a 'retrofit'.
    private val retrofit: Retrofit by lazy {
        Log.d("ApiClient", "Creando instancia de Retrofit...") // Esto solo se imprimirá una vez
        Retrofit.Builder()
            .baseUrl("https://rickandmortyapi.com/api/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // 2. Y aquí creas el ApiService, también de forma perezosa.
    val apiService: ApiService by lazy {
        Log.d("ApiClient", "Creando instancia de ApiService...") // Esto también, solo una vez
        retrofit.create(ApiService::class.java)
    }
}
