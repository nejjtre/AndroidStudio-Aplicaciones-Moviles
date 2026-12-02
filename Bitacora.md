# Bitácora de Desarrollo - Guía Turística Huánuco

## Entrada 1 — 02/11/2026
- **Avance:** Inicialización del proyecto en Android Studio e integración de permisos de red en `AndroidManifest.xml`.
- **Dificultad y solución:** La aplicación no tenía autorización para acceder a la red. Se solucionó agregando la línea `<uses-permission android:name="android.permission.INTERNET" />` dentro del archivo `AndroidManifest.xml`, justo antes de la etiqueta `<application>`.

## Entrada 2 — 04/11/2026
- **Avance:** Implementación de un `RecyclerView` en la pantalla principal para mostrar la lista de destinos turísticos mediante `LinearLayoutManager`. Se programó el adaptador personalizado `LugarAdapter.java` y su respectivo `ViewHolder`.
- **Dificultad y solución:** La aplicación compilaba sin errores, pero la pantalla aparecía en blanco y no mostraba ningún elemento de la lista. Se corrigió verificando la asignación del `LayoutManager` y la vinculación de la fuente de datos antes de notificar al adaptador.

## Entrada 3 — 05/11/2026
- **Avance:** Configuración del repositorio Git local y remoto en GitHub, y resolución de incompatibilidad de versiones entre Android Gradle Plugin (AGP) y Gradle.

## Entrada 4 — 20/11/2026
- **Avance:** Unificación del catálogo ordenado alfabéticamente, integración de la barra de búsqueda (`SearchView`) y desplegables (`Spinner`) para filtrado por categoría y disponibilidad según la hora real del dispositivo.

## Entrada 5 — 23/11/2026
- **Avance:** Implementación de `DetalleLugarActivity` con calificador de estrellas (`RatingBar`) y lista dinámica de reseñas persistentes.

## Entrada 6 — 25/11/2026
- **Avance:** Desarrollo del formulario `AgregarLugarActivity` con selección de fotografías desde la galería de Android mediante `OpenDocument` y permisos de lectura persistentes.

## Entrada 7 — 27/11/2026
- **Avance:** Implementación completa del módulo de gestión CRUD con `EditarLugarActivity`, `EliminarLugarActivity` y actualización automática de la lista mediante `onResume()`.

## Entrada 8 — 28/11/2026
- **Avance:** Acondicionamiento final de la pantalla de inicio con logotipo, solución al bloqueo de archivos temporales de caché de Gradle en Windows (`./gradlew --stop`) y preparación de entregables finales.
