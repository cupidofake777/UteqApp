package ec.edu.uteq.noticias

import android.content.res.Configuration
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView

/** Única Activity: Toolbar + menú lateral (NavigationView) + NavHostFragment */
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val drawer = findViewById<DrawerLayout>(R.id.drawer_layout)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        val navView = findViewById<NavigationView>(R.id.nav_view)
        val host = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = host.navController

        // Destinos principales: muestran ☰. Los demás (Detalle) muestran ←
        val config = AppBarConfiguration(
            setOf(R.id.homeFragment,
                  R.id.clientesFragment,
                  R.id.productosFragment,
                  R.id.noticiasFragment,
                  R.id.revistasFragment,
                  R.id.videosFragment,
                  R.id.tiktokFragment),
            drawer
        )
        NavigationUI.setupWithNavController(toolbar, navController, config)
        NavigationUI.setupWithNavController(navView, navController)

        configurarAtrasConDrawer(drawer)
        configurarMenuToolbar(toolbar)
        configurarInsets()
    }

    /** Si el menú lateral está abierto, Atrás lo cierra antes de cambiar de pantalla */
    private fun configurarAtrasConDrawer(drawer: DrawerLayout) {
        val closeDrawer = object : OnBackPressedCallback(false) {
            override fun handleOnBackPressed() {
                drawer.closeDrawer(GravityCompat.START)
            }
        }
        onBackPressedDispatcher.addCallback(this, closeDrawer)
        drawer.addDrawerListener(object : DrawerLayout.SimpleDrawerListener() {
            override fun onDrawerSlide(drawerView: View, slideOffset: Float) {
                closeDrawer.isEnabled = slideOffset > 0f
                iconosBarraEstadoOscuros(slideOffset < 0.5f)
            }
            override fun onDrawerClosed(drawerView: View) {
                closeDrawer.isEnabled = false
                iconosBarraEstadoOscuros(true)
            }
        })
        closeDrawer.isEnabled = drawer.isDrawerVisible(GravityCompat.START)
        iconosBarraEstadoOscuros(!drawer.isDrawerOpen(GravityCompat.START))
    }

    /** Iconos oscuros sobre la Toolbar clara; blancos sobre la cabecera verde del menú */
    private fun iconosBarraEstadoOscuros(oscuros: Boolean) {
        val modoNoche = (resources.configuration.uiMode and
            Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
        WindowCompat.getInsetsController(window, window.decorView)
            .isAppearanceLightStatusBars = oscuros && !modoNoche
    }

    /** Acción adicional (opcional) en el menú de desbordamiento de la Toolbar */
    private fun configurarMenuToolbar(toolbar: MaterialToolbar) {
        toolbar.inflateMenu(R.menu.toolbar_menu)
        toolbar.setOnMenuItemClickListener { item ->
            if (item.itemId == R.id.action_info) {
                Toast.makeText(this, getString(R.string.app_name), Toast.LENGTH_SHORT).show()
                true
            } else false
        }
    }

    /** Edge-to-edge: evita que la barra de estado y de navegación tapen el contenido */
    private fun configurarInsets() {
        val content = findViewById<View>(R.id.main_content)
        ViewCompat.setOnApplyWindowInsetsListener(content) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                or WindowInsetsCompat.Type.displayCutout())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
    }
}
