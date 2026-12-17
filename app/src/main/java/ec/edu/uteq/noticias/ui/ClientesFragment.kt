package ec.edu.uteq.noticias.ui

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import ec.edu.uteq.noticias.R

class ClientesFragment : Fragment(R.layout.fragment_clientes) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<Button>(R.id.btn_detalle)
            .setOnClickListener {
                // Navega mediante la acción del nav_graph: Detalle se apila sobre Clientes
                findNavController().navigate(
                    R.id.action_clientes_to_detalle
                )
            }
    }
}
