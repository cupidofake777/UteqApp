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

- Al tocar un enlace se abre la noticia, el video (YouTube) o la revista (PDF) en el dispositivo.
- En los videos, tocar la portada también abre el video.

## Tecnologías

- Kotlin + Android Views (XML), `minSdk 26`
- [Supabase Kotlin SDK](https://github.com/supabase-community/supabase-kt) (`postgrest-kt`) + Ktor
- `ListView` con `ArrayAdapter` personalizado y patrón ViewHolder
- [Glide](https://github.com/bumptech/glide) para imágenes remotas
- Corrutinas (`lifecycleScope`) para consultar la base de datos en segundo plano

## Estructura

```
app/src/main/java/ec/edu/uteq/noticias/
├── MainActivity.kt          # Menú principal
├── NoticiasActivity.kt      # Listado de noticias
├── VideosActivity.kt        # Listado de videos
├── RevistasActivity.kt      # Listado de revistas
├── Utils.kt                 # Abrir enlaces, formato de fecha
├── adapters/                # NoticiaAdapter, VideoAdapter, RevistaAdapter
└── data/
    ├── Modelos.kt           # Noticia, Video, Revista (@Serializable)
    └── SupabaseService.kt   # Cliente Supabase y consultas
supabase/                    # Scripts SQL: creación de tablas e inserción de datos
```

## Base de datos

Los scripts de la carpeta [`supabase/`](supabase) crean las tablas con acceso de solo lectura
(RLS + política `SELECT` para `anon`) y cargan los datos. Se ejecutan en orden desde el
**SQL Editor** de Supabase: `01_tablas.sql`, `02_noticias.sql`, `03_videos_youtube.sql`,
`04_revistas.sql`.
