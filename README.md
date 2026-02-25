Peliapp - Catálogo de Películas 🎬
Peliapp es una aplicación nativa para Android desarrollada con Kotlin y Jetpack Compose. Permite a los usuarios gestionar categorías de cine y organizar sus películas de forma local utilizando una base de datos persistente.

🚀 Características
Gestión de Categorías: Crear y eliminar géneros cinematográficos.

Listado de Películas: Cada categoría filtra automáticamente sus películas relacionadas.

Persistencia Local: Uso de SQLite mediante la librería Room.

Arquitectura Moderna: Implementación de MVVM y flujos de datos reactivos.

🛠️ Stack Tecnológico
UI: Jetpack Compose (Diseño declarativo).

Base de Datos: Room Persistence Library.

Navegación: Compose Navigation.

Arquitectura: MVVM (Model-View-ViewModel).

Reactividad: Kotlin Coroutines & Flow.

Inyección de Dependencias: ViewModel Factory para la gestión del ciclo de vida.

📂 Estructura del Proyecto
data/: Contiene las entidades de Room, el DAO (Data Access Object) y la configuración de la base de datos (AppDatabase).

repository/: Clase mediadora que gestiona la lógica de datos entre la BD y la UI.

viewmodel/: Lógica de negocio que expone el estado a las pantallas.

ui/: Pantallas de la aplicación (CategoriaScreen y PeliculaScreen).

⚙️ Instalación y Uso
Clona este repositorio: git clone https://github.com/tu-usuario/peliapp.git

Abre el proyecto en Android Studio (Ladybug o superior).

Asegúrate de desactivar el Offline Mode en Gradle para descargar las dependencias necesarias.

Sincroniza el proyecto (Gradle Sync) y ejecuta la aplicación en un emulador o dispositivo físico.