package ec.edu.uteq.noticias.ui

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ListView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import ec.edu.uteq.noticias.R
import ec.edu.uteq.noticias.adapters.VideoAdapter
import ec.edu.uteq.noticias.data.SupabaseService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Últimos videos cargadas desde Supabase (antes era VideosActivity) */
class VideosFragment : Fragment(R.layout.fragment_videos) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val listView = view.findViewById<ListView>(R.id.listView)

        viewLifecycleOwner.lifecycleScope.launch {
            try {
                // La consulta de red se hace en un hilo de fondo
                val datos = withContext(Dispatchers.IO) { SupabaseService.obtenerVideos() }
                listView.adapter = VideoAdapter(requireContext(), datos)
            } catch (e: Exception) {
                Log.e("UTEQ", "Error cargando videos", e)
                Toast.makeText(requireContext(), "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}
