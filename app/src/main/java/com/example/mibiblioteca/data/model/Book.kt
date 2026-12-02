
package com.example.mibiblioteca.data.model

import com.google.gson.annotations.SerializedName

// Representa la respuesta completa de Open Library
data class BookResponse(

    @SerializedName("numFound")
    val numFound: Int = 0,

    @SerializedName("docs")
    val docs: List<Book> = emptyList()
)

// Representa cada libro encontrado
data class Book(

    val title: String? = null,

    @SerializedName("author_name")
    val authorName: List<String>? = null,

    @SerializedName("first_publish_year")
    val firstPublishYear: Int? = null,

    @SerializedName("cover_i")
    val coverId: Int? = null,

    val key: String? = null

) {

    // Obtiene la dirección de la portada
    fun getCoverUrl(): String? {
        return coverId?.let {
            "https://covers.openlibrary.org/b/id/$it-M.jpg"
        }
    }

    // Obtiene los nombres de los autores
    fun getAuthors(): String {
        return authorName?.joinToString(", ")
            ?.takeIf { it.isNotBlank() }
            ?: "Autor desconocido"
    }
}
