package com.example.recetasapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavHost
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.recetasapp.models.Receta
import com.example.recetasapp.ui.DetalleScreen
import com.example.recetasapp.ui.theme.RecetasAppTheme
import com.example.recetasapp.ui.theme.RecetaScreen
import com.example.recetasapp.ui.theme.RecetasAppTheme

class MainActivity : ComponentActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecetasAppTheme{
                val navController = rememberNavController()
                var recetaSeleccioada by remember {mutableStateOf<Receta?>(null)}

                NavHost(navController = navController, startDestination = "lista"){
                    composable("lista"){
                        RecetaScreen(
                            onRecetaClick = { receta ->
                                recetaSeleccioada = receta
                                navController.navigate("detalle")
                            }
                        )
                    }
                    composable("detalle"){
                        recetaSeleccioada?.let { receta ->
                            DetalleScreen(
                                receta = receta,
                                onVolver = {navController.popBackStack()}
                            )
                        }

                    }
                }
            }
        }
    }
}

