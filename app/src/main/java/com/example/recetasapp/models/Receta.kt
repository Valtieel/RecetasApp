package com.example.recetasapp.models

data class Receta(
    val id: String,
    val nombre: String,
    val ingredientes: List<String>,
    val pasos: List<String>,
    val dificultad: String,
    val tiempo: Int
)