
package com.example.mibiblioteca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.lightColorScheme
import com.example.mibiblioteca.ui.screens.BookSearchScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicia la interfaz de la aplicación
        setContent {

            MaterialTheme(
                colorScheme = lightColorScheme()
            ) {

                Surface(
                    color = MaterialTheme.colorScheme.background
                ) {

                    // Muestra la pantalla principal
                    BookSearchScreen()
                }
            }
        }
    }
}
