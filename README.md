# Gestion de Tareas - Room Database CRUD

Aplicacion Android desarrollada en Kotlin con Jetpack Compose, Room Database, ViewModel y StateFlow.

## Funcionalidades

- Agregar nuevas tareas.
- Visualizar todas las tareas registradas.
- Editar el titulo de una tarea.
- Eliminar tareas.
- Marcar tareas como completadas o pendientes.
- Filtrar por todas, pendientes y completadas.

## Estructura principal

- `data/Task.kt`: Entity de Room para la tabla `tasks`.
- `data/TaskDao.kt`: DAO con consultas e instrucciones CRUD.
- `data/TaskDatabase.kt`: configuracion de Room Database.
- `data/TaskRepository.kt`: capa de acceso a datos para aislar la UI de Room.
- `TaskViewModel.kt`: administra el estado de pantalla con StateFlow.
- `MainActivity.kt`: interfaz hecha con Jetpack Compose.

## Ejecutar

```bash
./gradlew :app:assembleDebug --no-daemon
```

El APK debug queda en:

```text
app/build/outputs/apk/debug/app-debug.apk
```
