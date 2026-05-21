package com.example.recetasapp.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient{

    //esto puede cambiar, verificar con ipconfig en la powershell que este correcto antes de ejecutar
    private const val BASE_URL = "http://192.168.1.8:3000/"

    val api: RecetaApiService by lazy{
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(RecetaApiService::class.java)
    }
}