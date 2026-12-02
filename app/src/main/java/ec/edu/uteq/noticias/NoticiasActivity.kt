package ec.edu.uteq.noticias

import android.os.Bundle
import android.util.Log
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import ec.edu.uteq.noticias.adapters.NoticiaAdapter
import ec.edu.uteq.noticias.data.SupabaseService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class NoticiasActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_noticias)

        val listView = findViewById<ListView>(R.id.listView)

        lifecycleScope.launch {
            try {
                // La consulta de red se hace en un hilo de fondo
                val datos = withContext(Dispatchers.IO) { SupabaseService.obtenerNoticias() }
                listView.adapter = NoticiaAdapter(this@NoticiasActivity, datos)
            } catch (e: Exception) {
                Log.e("UTEQ", "Error cargando noticias", e)
                Toast.makeText(this@NoticiasActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}
