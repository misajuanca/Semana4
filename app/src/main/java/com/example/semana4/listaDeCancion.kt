package com.example.semana4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.semana4.ui.theme.Semana4Theme
import com.google.firebase.Firebase
import com.google.firebase.database.database

data class Cancion(val nombre: String = "", val artista: String = "")

class RealtimeDataBase : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = Firebase.database
        val cancionesRef = database.getReference("canciones")

        val canciones = listOf(
            Cancion("Bohemian Rhapsody", "Queen"),
            Cancion("Shape of You", "Ed Sheeran"),
            Cancion("Billie Jean", "Michael Jackson"),
            Cancion("Imagine", "John Lennon"),
            Cancion("Smells Like Teen Spirit", "Nirvana")
        )

        // Convertimos a mapa indexado manualmente
        val cancionesMap = canciones.mapIndexed { index, cancion ->
            index.toString() to cancion
        }.toMap()

        // Subimos como un mapa (estructura tipo { "0": {...}, "1": {...}, ... })
        cancionesRef.setValue(cancionesMap)

        setContent {
            Semana4Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "🎵 Lista de Canciones")
                    }
                }
            }
        }
    }
}
