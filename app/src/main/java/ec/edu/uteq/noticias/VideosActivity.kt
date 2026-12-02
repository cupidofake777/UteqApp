package ec.edu.uteq.noticias

import android.os.Bundle
import android.util.Log
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import ec.edu.uteq.noticias.adapters.VideoAdapter
import ec.edu.uteq.noticias.data.SupabaseService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class VideosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_videos)

        val listView = findViewById<ListView>(R.id.listView)

        lifecycleScope.launch {
            try {
                val datos = withContext(Dispatchers.IO) { SupabaseService.obtenerVideos() }
                listView.adapter = VideoAdapter(this@VideosActivity, datos)
            } catch (e: Exception) {
                Log.e("UTEQ", "Error cargando videos", e)
                Toast.makeText(this@VideosActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}
