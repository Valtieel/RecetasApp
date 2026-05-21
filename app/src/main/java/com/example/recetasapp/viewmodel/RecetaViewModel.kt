package com.example.recetasapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.recetasapp.data.RecetaRepository
import com.example.recetasapp.models.Receta
import kotlinx.coroutines.launch

class RecetaViewModel : ViewModel(){
    private val repository = RecetaRepository()

    var recetas by mutableStateOf<List<Receta>>(emptyList())
    var isLoading by mutableStateOf(false)
    var error by mutableStateOf<String?>(null)

    init{
        cargarRecetas()
    }

    fun cargarRecetas(){
        viewModelScope.launch {
            isLoading = true
            error = null
            try{
                recetas = repository.getTodasLasRecetas()

            } catch (e: Exception){
                error = "Error al cargar las recetas"
            } finally {
                isLoading = false
            }
        }
    }

}