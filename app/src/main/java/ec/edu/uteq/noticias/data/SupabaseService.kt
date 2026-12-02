package ec.edu.uteq.noticias.data

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import io.github.jan.supabase.serializer.KotlinXSerializer
import kotlinx.serialization.json.Json

object SupabaseService {

    // TODO: reemplaza con los datos de tu proyecto (Supabase > Project Settings > API)
    private const val SUPABASE_URL = "https://rykxdxcoswntemjrevka.supabase.co"
    private const val SUPABASE_KEY = "sb_publishable_IeHQ7XUOUKCHkQ_gG0Pn7w_Q-6DYUqR"

    private val client = createSupabaseClient(SUPABASE_URL, SUPABASE_KEY) {
        defaultSerializer = KotlinXSerializer(Json { ignoreUnknownKeys = true })
        install(Postgrest)
    }

    /** Últimas 10 noticias, más recientes primero */
    suspend fun obtenerNoticias(): List<Noticia> =
        client.from("noticias").select {
            order("fecha_publicacion", Order.DESCENDING)
            limit(10)
        }.decodeList()

    /** Últimos 10 videos, más recientes primero */
    suspend fun obtenerVideos(): List<Video> =
        client.from("videos_youtube").select {
            order("fecha_publicacion", Order.DESCENDING)
            limit(10)
        }.decodeList()

    /** Últimas 10 revistas ordenadas por año y luego mes (desc) */
    suspend fun obtenerRevistas(): List<Revista> =
        client.from("revistas").select {
            order("anio", Order.DESCENDING)
            order("mes", Order.DESCENDING)
            limit(10)
        }.decodeList()
}
