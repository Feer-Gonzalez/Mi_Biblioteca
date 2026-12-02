
package com.example.mibiblioteca.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mibiblioteca.data.model.Book
import com.example.mibiblioteca.data.remote.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException
import retrofit2.HttpException

// Estados que puede presentar la aplicación
sealed interface BookUiState {

    // Estado inicial
    data object Idle : BookUiState

    // Mientras se realiza la búsqueda
    data object Loading : BookUiState

    // Cuando se encuentran libros
    data class Success(
        val books: List<Book>
    ) : BookUiState

    // Cuando no existen resultados
    data object Empty : BookUiState

    // Cuando ocurre un error
    data class Error(
        val message: String
    ) : BookUiState
}

class BookViewModel : ViewModel() {

    // Estado privado que puede modificarse
    private val _state = MutableStateFlow<BookUiState>(
        BookUiState.Idle
    )

    // Estado que puede observar la interfaz
    val state = _state.asStateFlow()

    // Función para buscar libros
    fun searchBooks(query: String) {

        // Comprueba que el texto no esté vacío
        if (query.isBlank()) {
            _state.value = BookUiState.Error(
                "Escribe el nombre de un libro para buscar."
            )
            return
        }

        // Inicia una corrutina
        viewModelScope.launch {

            // Muestra el estado de carga
            _state.value = BookUiState.Loading

            try {

                // Realiza la petición a Open Library
                val response = RetrofitClient.api.searchBooks(
                    query.trim()
                )

                // Comprueba si existen libros
                if (response.docs.isEmpty()) {

                    _state.value = BookUiState.Empty

                } else {

                    // Guarda los libros encontrados
                    _state.value = BookUiState.Success(
                        response.docs
                    )
                }

            } catch (e: IOException) {

                // Error de conexión
                _state.value = BookUiState.Error(
                    "No se pudo conectar a Internet. Comprueba tu conexión."
                )

            } catch (e: HttpException) {

                // Error del servidor
                _state.value = BookUiState.Error(
                    "Error del servidor: ${e.code()}"
                )

            } catch (e: Exception) {

                // Otros errores
                _state.value = BookUiState.Error(
                    "Ocurrió un error al buscar los libros."
                )
            }
        }
    }
}
