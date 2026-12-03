# Bitácora del Proyecto: Guía Turística Android

## Entrada 1 - 02/11/2026
* **Qué se avanzó:** Se inicializó el proyecto en Android Studio, se estructuraron los paquetes principales (datos, UI) y se programó la vista principal para cargar imágenes de lugares turísticos desde internet.
* **Qué dificultad apareció:** Al compilar y ejecutar la aplicación en el emulador, la app se cerraba inesperadamente (Crash). El Logcat arrojaba un error de seguridad: `SecurityException: Permission denied (missing INTERNET permission?)`.
* **Cómo se resolvió:** Se identificó que la app no tenía autorización para acceder a la red. Se solucionó agregando la línea `<uses-permission android:name="android.permission.INTERNET" />` dentro del archivo `AndroidManifest.xml`, justo antes de la etiqueta `<application>`.

## Entrada 2 - 04/11/2026
* **Qué se avanzó:** Se implementó un `RecyclerView` en la pantalla principal para mostrar la lista de destinos turísticos. Se programó el adaptador personalizado `LugarAdapter.java` y su respectivo `ViewHolder`.
* **Qué dificultad apareció:** La aplicación compilaba sin errores, pero la pantalla aparecía en blanco y no mostraba ningún elemento de la lista.
* **Cómo se resolvió:** Se encontraron dos errores lógicos. Primero, en el Adapter, el método `getItemCount()` estaba retornando `0` por defecto; se corrigió a `return listaLugares.size();`. Segundo, en el `MainActivity`, faltaba indicarle al RecyclerView cómo organizar los elementos, lo cual se solucionó agregando `recyclerView.setLayoutManager(new LinearLayoutManager(this));`.

## Entrada 3 - 05/11/2026
* **Qué se avanzó:** Se configuró el repositorio local de Git para el control de versiones y se preparó el entorno para empezar a integrar módulos y subir evidencias al repositorio remoto.
* **Qué dificultad apareció:** El entorno de desarrollo bloqueó la construcción del proyecto con un error de incompatibilidad de Gradle: *"The project is using an incompatible version (AGP 9.4.1) of the Android Gradle plugin. Latest supported version is AGP 9.1.1"*.
* **Cómo se resolvió:** Se ajustaron los archivos de configuración de construcción. Se editó la versión de AGP en el archivo correspondiente (`libs.versions.toml` o `build.gradle.kts`), reduciendo la versión de `9.4.1` a `9.1.1`. Finalmente, se sincronizó Gradle con la opción "Sync Now", permitiendo que el proyecto vuelva a compilar correctamente.

## Entrada 4 - 20/11/2026
* **Qué se avanzó:** Se unificó el catálogo de lugares en un único `RecyclerView` ordenado alfabéticamente. Se integraron los filtros desplegables (`Spinners`) por categoría (*Turístico*, *Gastronómico*, *Cultural*) y disponibilidad horaria en tiempo real, junto con la barra de búsqueda `SearchView`.
* **Qué dificultad apareció:** Al seleccionar el filtro de horario *"Abierto en este momento"*, los lugares que atendían en horarios extendidos no se filtraban de forma correcta.
* **Cómo se resolvió:** Se implementó el método `estaAbiertoAhora(horaActual)` en el modelo `LugarItem.java` para consultar en tiempo real la hora del sistema celular mediante `Calendar.getInstance().get(Calendar.HOUR_OF_DAY)` y verificar si se encontraba dentro del rango de atención del lugar.

## Entrada 5 - 23/11/2026
* **Qué se avanzó:** Se implementó la vista de detalle `DetalleLugarActivity.java` con el formulario colaborativo de reseñas, calificación por estrellas (`RatingBar`), campo para nombre de usuario y listado en tiempo real de opiniones del visitante.
* **Qué dificultad apareció:** Al publicar una nueva reseña, el listado de comentarios en pantalla no se actualizaba automáticamente.
* **Cómo se resolvió:** Se creó el método `mostrarResenas()` que limpia el contenedor con `removeAllViews()` y vuelve a generar dinámicamente las tarjetas de comentarios cada vez que el usuario ingresa una nueva opinión.

## Entrada 6 - 25/11/2026
* **Qué se avanzó:** Se programó el módulo de registro de lugares `AgregarLugarActivity.java` permitiendo a los usuarios seleccionar imágenes desde la galería interna de su dispositivo Android usando `ActivityResultLauncher`.
* **Qué dificultad apareció:** La aplicación arrojaba `SecurityException` al intentar visualizar la foto seleccionada tras cerrar la pantalla del selector de archivos.
* **Cómo se resolvió:** Se otorgó persistencia al permiso de lectura mediante la instrucción `getContentResolver().takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)` en el callback de recepción de la imagen.

## Entrada 7 - 27/11/2026
* **Qué se avanzó:** Se completó el módulo de gestión con las actividades `EditarLugarActivity.java` (para modificar parámetros preexistentes) y `EliminarLugarActivity.java` (para la remoción de destinos con cuadro de diálogo `AlertDialog`).
* **Qué dificultad apareció:** Al agregar, editar o eliminar un lugar, los cambios no se reflejaban de inmediato cuando el usuario regresaba a la pantalla del catálogo.
* **Cómo se resolvió:** Se sobreescribió el método `onResume()` en `LugaresActivity.java` para recargar la lista de lugares desde el repositorio y aplicar los filtros activos cada vez que la actividad vuelve al primer plano.

## Entrada 8 - 28/11/2026
* **Qué se avanzó:** Finalización al 100% del proyecto. Se acondicionó la pantalla principal `MainActivity.java` con el logo `logof.png` y la descripción temática de turismo, se realizó la limpieza del código y se prepararon los documentos para la entrega final.
* **Qué dificultad apareció:** En el sistema operativo Windows, Gradle interrumpió la compilación por un bloqueo de archivos temporales (`Unable to delete directory app/build/intermediates/packageDebug/tmp`).
* **Cómo se resolvió:** Se ejecutó el comando `./gradlew --stop` desde la terminal para liberar los procesos retenidos en segundo plano por el demonio de Gradle y se forzó la reconstrucción del proyecto.
