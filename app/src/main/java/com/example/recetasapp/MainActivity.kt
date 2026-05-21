package com.example.recetasapp

import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import com.example.recetasapp.ui.theme.RecetaScreen
import com.example.recetasapp.ui.theme.RecetasAppTheme

class MainActivity : ComponentActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecetasAppTheme{
                RecetaScreen()
            }
        }
    }
}

