package com.example.recetasapp.data

import com.example.recetasapp.models.Receta
import com.example.recetasapp.network.RetrofitClient

class RecetaRepository{
    private val api = RetrofitClient.api

    suspend fun getRecetaRandom(): Receta{
        return api.getRecetaRandom()
    }

    suspend fun getTodasLasRecetas(): List<Receta>{
        return api.getTodasLasRecetas()
    }
}