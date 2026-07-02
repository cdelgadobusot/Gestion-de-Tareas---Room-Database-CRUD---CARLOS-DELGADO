# Documento breve del proyecto

## Arquitectura utilizada

El proyecto usa una arquitectura por capas sencilla:

- UI con Jetpack Compose.
- ViewModel con StateFlow para exponer el estado de la pantalla.
- Repository para centralizar las operaciones de datos.
- Room Database para persistencia local.

La pantalla observa `TaskUiState` desde `TaskViewModel`. Cuando el usuario agrega, edita, elimina o marca una tarea, la UI llama al ViewModel. El ViewModel ejecuta la operacion en una corrutina y el Repository delega en el DAO. Room emite nuevamente la lista mediante `Flow`, por lo que Compose se actualiza automaticamente.

## Implementacion de Room

La entidad `Task` representa la tabla `tasks`:

```kotlin
@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val completed: Boolean = false
)
```

`TaskDao` define:

- `insertTask()` para agregar.
- `updateTask()` para editar y marcar completada.
- `deleteTask()` para eliminar.
- `observeTasks()` para consultar todas las tareas como `Flow<List<Task>>`.

`TaskDatabase` crea la base local `tasks_database` con Room.

## Implementacion de Jetpack Compose

La interfaz se construye con composables:

- `TaskTopBar`: muestra titulo y contadores.
- `TaskForm`: permite agregar o editar una tarea.
- `TaskFilters`: filtra todas, pendientes y completadas.
- `TaskCard`: muestra cada tarea con checkbox, editar y eliminar.
- `EmptyState`: mensaje cuando no hay tareas en el filtro actual.

La UI usa `collectAsStateWithLifecycle()` para observar el estado de forma segura durante el ciclo de vida de la actividad.
