package com.example.recetasapp.network

import com.example.recetasapp.models.Receta
import retrofit2.http.GET

interface RecetaApiService{
    @GET("recetas/random")
    suspend fun getRecetaRandom(): Receta

    @GET("recetas")
    suspend fun getTodasLasRecetas(): List<Receta>
}

