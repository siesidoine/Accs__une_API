package com.example.accs__une_api.model

import retrofit2.http.GET

interface RickMortyApi {

    @GET("rickandmorty/characters")
    suspend fun getCharacters(): List<Character>
}
