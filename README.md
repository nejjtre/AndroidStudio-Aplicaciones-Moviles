# Guía Turística Huánuco - Desarrollo de Aplicaciones Moviles (UDH)

> **Desarrollado desde la rama `Dh-Alexander` para la entrega del Hito Final de Desarrollo de Aplicaciones Móviles (Universidad de Huánuco).**

Aplicación móvil nativa para Android enfocada en la consulta, filtrado, calificación y gestión colaborativa de destinos turísticos, gastronómicos y culturales de la ciudad de Huánuco.

---

## Módulos y Funcionalidades

- **Catálogo de Lugares (`LugaresActivity`, `LugarAdapter`):** Listado alfabético de destinos con fotografía, descripción, categoría y horario de atención.
- **Búsqueda y Filtrado en Tiempo Real:** Filtrado por coincidencia de nombre (`SearchView`), por categoría (*Turístico*, *Gastronómico*, *Cultural* mediante `Spinner`) y verificación de disponibilidad en tiempo real según el reloj del dispositivo.
- **Reseñas y Calificaciones (`DetalleLugarActivity`, `ResenaService`, `ResenaRepository`):** Visualización del detalle del destino, puntuación por estrellas (`RatingBar`), registro de comentarios y resumen de calificaciones.
- **Gestión CRUD de Lugares (`AgregarLugarActivity`, `EditarLugarActivity`, `EliminarLugarActivity`):** Registro de nuevos destinos con selección de imagen desde la galería del dispositivo Android (`OpenDocument`), edición de datos/horarios y eliminación con cuadro de confirmación `AlertDialog`.

---

## Stack Tecnológico y Dependencias

- **Lenguaje:** Java (Android Nativo)
- **SDK y Compilación:** Android SDK (`minSdk 24`, `targetSdk 37`), Gradle Kotlin DSL (`build.gradle.kts`)
- **Arquitectura:** Modelo - Vista - Controlador (MVC) + Repositorio + Servicio de Negocio
- **Persistencia:** SQLite local (`Database.java` / `SQLiteOpenHelper`)
- **Dependencias principales (AndroidX / Material):**
  - `androidx.appcompat:appcompat:1.8.0`
  - `com.google.android.material:material:1.14.0`
  - `androidx.recyclerview:recyclerview:1.4.0`
  - `androidx.recyclerview:recyclerview-selection:1.2.0`
- **Pruebas:** Pruebas unitarias de reglas de negocio (`ResenaServiceTest.java`)

---

## Estructura del Proyecto

- `app/src/main/java/com/udh/guiaturistica/`
  - `adapter/` — Adaptadores para listas (`LugarAdapter`).
  - `controller/` — Actividades de interfaz y flujo (`LugaresActivity`, `DetalleLugarActivity`, `AgregarLugarActivity`, `EditarLugarActivity`, `EliminarLugarActivity`).
  - `data/` — Conexión y acceso a datos SQLite (`Database`, `ResenaRepository`).
  - `datos/` — Repositorio local de lugares (`RepositorioLugares`).
  - `modelo/` — Entidades de dominio (`LugarItem`, `ResenaItem`).
  - `negocio/` — Reglas de negocio y validaciones (`ResenaService`).
- `app/src/main/res/` — Layouts XML, recursos gráficos (`drawable`), menús y valores (`strings.xml`, `colors.xml`, `themes.xml`).
- `app/src/test/java/com/udh/guiaturistica/` — Pruebas unitarias en JUnit.
- `documentacion/` — Informes técnicos del proyecto en Word (`.docx`).
- `base_de_datos/` — Scripts de la base de datos SQLite y datos de prueba.
- `evidencias/` — Capturas de avance y pruebas funcionales por módulo.

---

## Instalación y Ejecución

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/nejjtre/AndroidStudio-Aplicaciones-Moviles.git
   ```
2. **Abrir en Android Studio:** Seleccionar `File -> Open` y elegir la carpeta del proyecto.
3. **Sincronizar Gradle:** Esperar a que Android Studio descargue las dependencias (`Sync Project with Gradle Files`).
4. **Ejecutar:** Presionar el botón **Run (▶️)** para compilar e instalar la app en el emulador o dispositivo físico.

---

## Versión Publicada (Release v1.0)

La versión compilada lista para instalar (**`app-debug.apk`**) se encuentra disponible en la sección de **Releases** de este repositorio bajo la etiqueta **`v1.0`**.
