package ec.edu.uteq.noticias.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// IMPORTANTE: el texto de @SerialName debe ser EXACTAMENTE el nombre
// de la columna en tu tabla de Supabase. Revísalo en el Table Editor.

@Serializable
data class Noticia(
    @SerialName("categoria") val categoria: String? = null,
    @SerialName("titulo") val titulo: String? = null,
    @SerialName("imagen") val imagenUrl: String? = null,
    @SerialName("fecha_publicacion") val fechaPublicacion: String? = null,
    @SerialName("url") val url: String? = null
)

@Serializable
data class Video(
    @SerialName("titulo") val titulo: String? = null,
    @SerialName("imagen") val imagenUrl: String? = null,
    @SerialName("fecha_publicacion") val fechaPublicacion: String? = null,
    @SerialName("url") val url: String? = null
)

@Serializable
data class Revista(
    @SerialName("titulo") val titulo: String? = null,
    @SerialName("anio") val anio: Int? = null,
    @SerialName("mes") val mes: Int? = null,
    @SerialName("imagen") val portadaUrl: String? = null,
    @SerialName("url") val url: String? = null
)
