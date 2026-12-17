package ec.edu.uteq.noticias.ui

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import ec.edu.uteq.noticias.R

/** Destino secundario: la Toolbar muestra la flecha Up (←) */
class DetalleFragment : Fragment(R.layout.fragment_detalle) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<Button>(R.id.btn_inicio).setOnClickListener {
            // Volver a Inicio sin duplicarlo: retira los destinos que están encima
            val nav = findNavController()
            if (nav.currentDestination?.id != R.id.homeFragment) {
                nav.popBackStack(R.id.homeFragment, false)
            }
        }
    }
}
