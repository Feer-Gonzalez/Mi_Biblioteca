
package com.example.mibiblioteca.data.remote

import com.example.mibiblioteca.data.model.BookResponse
import retrofit2.http.GET
import retrofit2.http.Query

// Interfaz para comunicarse con Open Library
interface OpenLibraryApi {

    // Dirección del servicio para buscar libros
    @GET("search.json")
    suspend fun searchBooks(

        // Texto que el usuario desea buscar
        @Query("q") query: String,

        // Datos que queremos recibir de la API
        @Query("fields")
        fields: String =
            "title,author_name,first_publish_year,cover_i,key",

        // Cantidad máxima de libros
        @Query("limit") limit: Int = 30

    ): BookResponse
}
