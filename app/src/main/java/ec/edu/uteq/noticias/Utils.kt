package ec.edu.uteq.noticias

import android.content.Context
import android.content.Intent
import android.graphics.Paint
import android.net.Uri
import android.widget.TextView
import android.widget.Toast

/** Abre una URL en el navegador (o en la app de YouTube si es un video) */
fun Context.abrirUrl(url: String?) {
    if (url.isNullOrBlank()) return
    try {
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    } catch (e: Exception) {
        Toast.makeText(this, "No se pudo abrir el enlace", Toast.LENGTH_SHORT).show()
    }
}

/** Subraya un TextView para que se vea como enlace */
fun TextView.comoEnlace() {
    paintFlags = paintFlags or Paint.UNDERLINE_TEXT_FLAG
}

/** "2025-07-09T00:00:00" -> "2025-07-09" */
fun String?.soloFecha(): String = this?.take(10) ?: ""
