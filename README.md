# UteqApp – Noticias, videos y revistas UTEQ

Aplicación móvil nativa Android (Kotlin) que consulta y muestra información institucional de la
**Universidad Técnica Estatal de Quevedo** usando el **SDK de Supabase para Kotlin**, **ListView**
con adaptadores personalizados y **Glide** para cargar imágenes desde Internet.

## Capturas

| Menú principal | Noticias UTEQ | Videos resúmenes semanales | Revista Mensual UTEQ |
|:---:|:---:|:---:|:---:|
| <img src="capturas/01_menu.webp" width="200"> | <img src="capturas/02_noticias.webp" width="200"> | <img src="capturas/03_videos.webp" width="200"> | <img src="capturas/04_revistas.webp" width="200"> |

## Funcionalidades

| Interfaz | Tabla Supabase | Datos mostrados | Orden |
|---|---|---|---|
| Noticias UTEQ | `noticias` | Categoría (con su color), titular, imagen de portada, fecha y enlace a la noticia | Últimas 10 por `fecha_publicacion` desc. |
| Videos resúmenes semanales | `videos_youtube` | Título, portada, fecha y enlace al video | Últimos 10 por `fecha_publicacion` desc. |
| Revista Mensual UTEQ | `revistas` | Portada (izquierda), título, año, mes y enlace al PDF (derecha) | Últimas 10 por `anio` y `mes` desc. |

## Navegación (Tema 8 · Toolbar, NavigationView y Fragments)

La app usa **una sola Activity** (`MainActivity`) con un `DrawerLayout` que contiene una
`MaterialToolbar`, un `NavHostFragment` y un menú lateral (`NavigationView`) con cabecera
institucional y foto de perfil circular (`CircleImageView`).

| Destino | Tipo | Contenido |
|---|---|---|
| Inicio | principal (inicial) | Portada UTEQ con accesos directos a Noticias, Videos y Revistas |
| Clientes | principal | Texto centrado + botón **Ver Detalles** (acción `action_clientes_to_detalle`) |
| Productos | principal | Texto centrado |
| Noticias UTEQ / Revistas UTEQ / Videos UTEQ | principal | Listados desde Supabase |
| TikTok UTEQ | principal | Texto centrado |
| Detalle del cliente | secundario | Flecha Up (←) en la Toolbar + botón **Volver a Inicio** (`popBackStack`) |

- `NavigationUI` sincroniza el título de la Toolbar y la opción resaltada en el menú.
- Los 7 destinos principales muestran ☰; Detalle muestra ←.
- Atrás cierra primero el menú lateral (`OnBackPressedDispatcher`), luego retira el destino actual.
- Al rotar la pantalla se conserva el destino; los insets evitan que las barras del sistema tapen el contenido.
- Acción opcional **Información** en el menú ⋮ de la Toolbar.

## Detalles de las listas

- Al tocar un enlace se abre la noticia, el video (YouTube) o la revista (PDF) en el dispositivo.
- En los videos, tocar la portada también abre el video.

## Tecnologías

- Kotlin + Android Views (XML), `minSdk 26`
- Jetpack Navigation (`NavHostFragment`, `nav_graph.xml`, `NavigationUI`), `DrawerLayout`,
  `MaterialToolbar`, `NavigationView`, [CircleImageView](https://github.com/hdodenhof/CircleImageView)
- [Supabase Kotlin SDK](https://github.com/supabase-community/supabase-kt) (`postgrest-kt`) + Ktor
- `ListView` con `ArrayAdapter` personalizado y patrón ViewHolder
- [Glide](https://github.com/bumptech/glide) para imágenes remotas
- Corrutinas (`lifecycleScope`) para consultar la base de datos en segundo plano

## Estructura

```
app/src/main/java/ec/edu/uteq/noticias/
├── MainActivity.kt          # Única Activity: Toolbar + menú lateral + NavController
├── ui/                      # Home, Clientes, Productos, Noticias, Revistas, Videos,
│                            # TikTok y Detalle (Fragments)
├── Utils.kt                 # Abrir enlaces, formato de fecha
├── adapters/                # NoticiaAdapter, VideoAdapter, RevistaAdapter
└── data/
    ├── Modelos.kt           # Noticia, Video, Revista (@Serializable)
    └── SupabaseService.kt   # Cliente Supabase y consultas
app/src/main/res/
├── layout/                  # activity_main, nav_header, fragment_*.xml
├── menu/                    # drawer_menu.xml, toolbar_menu.xml
├── navigation/              # nav_graph.xml
└── drawable/                # header_uteq, me (foto de perfil), ic_home, ic_person, ...
supabase/                    # Scripts SQL: creación de tablas e inserción de datos
```

## Base de datos

Los scripts de la carpeta [`supabase/`](supabase) crean las tablas con acceso de solo lectura
(RLS + política `SELECT` para `anon`) y cargan los datos. Se ejecutan en orden desde el
**SQL Editor** de Supabase: `01_tablas.sql`, `02_noticias.sql`, `03_videos_youtube.sql`,
`04_revistas.sql`.
