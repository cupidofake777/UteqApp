package ec.edu.uteq.noticias.ui

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import ec.edu.uteq.noticias.R

/** Pantalla inicial: accesos directos a Noticias, Videos y Revistas */
class HomeFragment : Fragment(R.layout.fragment_home) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Igual que al elegir la opción en el menú lateral: sin duplicar destinos en la pila
        val opciones = NavOptions.Builder()
            .setLaunchSingleTop(true)
            .setPopUpTo(R.id.homeFragment, false)
            .build()

        fun ir(destino: Int) = findNavController().navigate(destino, null, opciones)

        view.findViewById<View>(R.id.btnNoticias).setOnClickListener { ir(R.id.noticiasFragment) }
        view.findViewById<View>(R.id.btnVideos).setOnClickListener { ir(R.id.videosFragment) }
        view.findViewById<View>(R.id.btnRevistas).setOnClickListener { ir(R.id.revistasFragment) }
    }
}
