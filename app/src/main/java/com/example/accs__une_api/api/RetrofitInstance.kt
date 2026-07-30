package com.example.accs_une_api.api

import com.example.accs__une_api.model.Character
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

object RetrofitInstance {

    private const val BASE_URL = "https://api.sampleapis.com/"

    val api: RickMortyApi by lazy { // ← ici rouge
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(RickMortyApi::class.java)
    }

    // Interface API
    interface RickMortyApi {
        @GET("rickandmorty/character")
        suspend fun getCharacters(): ApiResponse
    }

    // Modèle de réponse
    data class ApiResponse(
        val results: List<Character>
    )
}


