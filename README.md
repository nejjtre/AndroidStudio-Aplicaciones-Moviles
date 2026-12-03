# SUBIDO DESDE LA RAMA Dh-Alexander DONDE SE DESARROLLO CADA UNO DEL PEDIDO DE LOS HITOS CONJUNTAMENTE CON SUS RESPECTIVAS ISSUIS, COMMITS, ARCHIVOS ,ETC.

# Guía Turística Huánuco - Aplicación Móvil

Aplicación móvil nativa para Android enfocada en la consulta, filtrado, calificación y gestión de destinos turísticos, gastronómicos y culturales de la ciudad de Huánuco.

## Módulos y Funcionalidades

- **Catálogo de Lugares (`LugaresActivity`, `LugarAdapter`):** Listado alfabético de destinos con fotografía, descripción, categoría y horario de atención.
- **Búsqueda y Filtrado:** Filtrado por coincidencia de nombre (`SearchView`), por categoría (*Turístico*, *Gastronómico*, *Cultural* mediante `Spinner`) y verificación de disponibilidad en tiempo real según la hora del dispositivo.
- **Reseñas y Calificaciones (`DetalleLugarActivity`, `ResenaService`, `ResenaRepository`):** Visualización de detalle del destino, puntuación por estrellas y registro de comentarios persistentes.
- **Gestión CRUD de Lugares (`AgregarLugarActivity`, `EditarLugarActivity`, `EliminarLugarActivity`):** Registro de nuevos destinos con selección de imagen desde la galería del dispositivo, edición de datos/horarios y eliminación con confirmación.

## Stack Tecnológico y Dependencias

- **Lenguaje:** Java
- **SDK y Compilación:** Android SDK (`minSdk 24`, `targetSdk 37`), Gradle Kotlin DSL (`build.gradle.kts`)
- **Persistencia:** SQLite local (`Database.java` / `SQLiteOpenHelper`)
- **Dependencias principales (AndroidX / Material):**
  - `androidx.appcompat:appcompat`
  - `com.google.android.material:material` (Material Design 3)
  - `androidx.recyclerview:recyclerview`
  - `androidx.constraintlayout:constraintlayout`
- **Pruebas:** JUnit (`ResenaServiceTest.java`)

## Estructura del Proyecto

- `app/src/main/java/com/udh/guiaturistica/`
  - `adapter/` — Adaptadores para listas (`LugarAdapter`).
  - `controller/` — Actividades de interfaz y flujo (`LugaresActivity`, `DetalleLugarActivity`, `AgregarLugarActivity`, `EditarLugarActivity`, `EliminarLugarActivity`).
  - `data/` — Conexión y acceso a datos SQLite (`Database`, `ResenaRepository`).
  - `datos/` — Carga inicial de datos del catálogo (`RepositorioLugares`).
  - `modelo/` — Entidades de dominio (`LugarItem`, `ResenaItem`).
  - `negocio/` — Reglas de negocio y validaciones (`ResenaService`).
- `app/src/main/res/` — Layouts XML, recursos gráficos (`drawable`), menús y valores (`strings.xml`, `colors.xml`, `themes.xml`).
- `app/src/test/java/com/udh/guiaturistica/` — Pruebas unitarias.
- `Documentacion/` — Informes técnicos y manuales del proyecto (`.docx`).
- `evidencias/` — Capturas de avance y pruebas funcionales por módulo.

## Instalación y Ejecución

1. Clonar el repositorio:
   ```bash
   git clone [https://github.com/nejjtre/AndroidStudio-Aplicaciones-Moviles.git](https://github.com/nejjtre/AndroidStudio-Aplicaciones-Moviles.git)
