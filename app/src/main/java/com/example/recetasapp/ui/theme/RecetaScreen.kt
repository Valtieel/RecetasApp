package com.example.recetasapp.ui.theme

import android.R
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recetasapp.models.Receta
import com.example.recetasapp.viewmodel.RecetaViewModel

@Composable
fun RecetaScreen(
    viewModel: RecetaViewModel = viewModel(),
    onRecetaClick: (Receta) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Recetas",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Button(
            onClick = {viewModel.cargarRecetas()},
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cargar Recetas")
        }
        Spacer(modifier = Modifier.height(16.dp))

        when{
            viewModel.isLoading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
            viewModel.error != null -> {
                Text(
                    text = viewModel.error!!,
                    color = MaterialTheme.colorScheme.error
                )
            }
            else -> {
                LazyColumn{
                    items(viewModel.recetas){
                         receta -> Card(
                        onClick = { onRecetaClick(receta) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)

                         ) {
                             Column(modifier = Modifier.padding(16.dp)) {
                                 Text(
                                     text = receta.nombre,
                                     style = MaterialTheme.typography.titleMedium
                                 )
                                 Text(text = "⏱ ${receta.tiempo} minutos")
                                 Text(text = "📊 ${receta.dificultad}")
                             }
                    }
                    }

                }
            }
        }
    }
}