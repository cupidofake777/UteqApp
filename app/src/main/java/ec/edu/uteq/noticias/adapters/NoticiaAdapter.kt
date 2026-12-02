package ec.edu.uteq.noticias.adapters

import android.content.Context
import android.graphics.Color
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
import ec.edu.uteq.noticias.data.Noticia
import ec.edu.uteq.noticias.soloFecha

class NoticiaAdapter(context: Context, private val items: List<Noticia>) :
    ArrayAdapter<Noticia>(context, 0, items) {

    // ViewHolder: guarda las referencias para no llamar findViewById en cada scroll
    private class Holder(v: View) {
        val categoria: TextView = v.findViewById(R.id.txtCategoria)
        val titulo: TextView = v.findViewById(R.id.txtTitulo)
        val imagen: ImageView = v.findViewById(R.id.imgPortada)
        val fecha: TextView = v.findViewById(R.id.txtFecha)
        val enlace: TextView = v.findViewById(R.id.txtEnlace)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_noticia, parent, false).also { it.tag = Holder(it) }
        val h = view.tag as Holder
        val n = items[position]

        h.categoria.text = n.categoria
        h.categoria.setTextColor(colorCategoria(n.categoria))
        h.titulo.text = n.titulo
        h.fecha.text = "Publicada el: ${n.fechaPublicacion.soloFecha()}"
        h.enlace.text = n.url
        h.enlace.comoEnlace()
        h.enlace.setOnClickListener { context.abrirUrl(n.url) }

        Glide.with(context).load(n.imagenUrl)
            .placeholder(android.R.color.darker_gray)
            .into(h.imagen)
        return view
    }

    private fun colorCategoria(c: String?): Int = when (c?.lowercase()) {
        // Colores oficiales de cada categoría (tomados de datos_api.objCategoriaNotc)
        "institucional" -> Color.parseColor("#5A884B")
        "académica", "academica" -> Color.parseColor("#D3D006")
        "investigación", "investigacion" -> Color.parseColor("#CA9E12")
        "social/cultural" -> Color.parseColor("#15633C")
        else -> Color.parseColor("#5A884B")
    }
}
