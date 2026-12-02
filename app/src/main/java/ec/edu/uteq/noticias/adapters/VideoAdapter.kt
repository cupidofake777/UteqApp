package ec.edu.uteq.noticias.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import ec.edu.uteq.noticias.R
import ec.edu.uteq.noticias.abrirUrl
import ec.edu.uteq.noticias.comoEnlace
import ec.edu.uteq.noticias.data.Video
import ec.edu.uteq.noticias.soloFecha

class VideoAdapter(context: Context, private val items: List<Video>) :
    ArrayAdapter<Video>(context, 0, items) {

    private class Holder(v: View) {
        val titulo: TextView = v.findViewById(R.id.txtTitulo)
        val imagen: ImageView = v.findViewById(R.id.imgPortada)
        val fecha: TextView = v.findViewById(R.id.txtFecha)
        val enlace: TextView = v.findViewById(R.id.txtEnlace)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_video, parent, false).also { it.tag = Holder(it) }
        val h = view.tag as Holder
        val v = items[position]

        h.titulo.text = v.titulo
        h.fecha.text = "Publicado el: ${v.fechaPublicacion.soloFecha()}"
        h.enlace.text = v.url
        h.enlace.comoEnlace()

        // El enlace y la portada abren el video (app YouTube o navegador)
        h.enlace.setOnClickListener { context.abrirUrl(v.url) }
        h.imagen.setOnClickListener { context.abrirUrl(v.url) }

        Glide.with(context).load(v.imagenUrl)
            .placeholder(android.R.color.darker_gray)
            .into(h.imagen)
        return view
    }
}
