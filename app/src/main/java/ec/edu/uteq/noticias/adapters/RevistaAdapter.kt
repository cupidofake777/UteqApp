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
import ec.edu.uteq.noticias.data.Revista

class RevistaAdapter(context: Context, private val items: List<Revista>) :
    ArrayAdapter<Revista>(context, 0, items) {

    private class Holder(v: View) {
        val portada: ImageView = v.findViewById(R.id.imgPortada)
        val titulo: TextView = v.findViewById(R.id.txtTitulo)
        val fecha: TextView = v.findViewById(R.id.txtFecha)
        val enlace: TextView = v.findViewById(R.id.txtEnlace)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_revista, parent, false).also { it.tag = Holder(it) }
        val h = view.tag as Holder
        val r = items[position]

        h.titulo.text = r.titulo
        h.fecha.text = "Año: ${r.anio ?: ""} Mes ${r.mes ?: ""}"
        h.enlace.text = r.url
        h.enlace.comoEnlace()
        h.enlace.setOnClickListener { context.abrirUrl(r.url) }

        Glide.with(context).load(r.portadaUrl)
            .placeholder(android.R.color.darker_gray)
            .into(h.portada)
        return view
    }
}
