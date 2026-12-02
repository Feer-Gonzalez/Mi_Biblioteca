
package com.example.mibiblioteca.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    // Dirección principal de Open Library
    private const val BASE_URL = "https://openlibrary.org/"

    // Configuración de Retrofit
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    // Instancia para utilizar los métodos de la API
    val api: OpenLibraryApi =
        retrofit.create(OpenLibraryApi::class.java)
}
