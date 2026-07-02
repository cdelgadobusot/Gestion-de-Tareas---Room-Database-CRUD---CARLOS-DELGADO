package com.utp.fisc.gestiontareasroomcrud

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.utp.fisc.gestiontareasroomcrud.data.Task
import com.utp.fisc.gestiontareasroomcrud.data.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TaskViewModel(private val repository: TaskRepository) : ViewModel() {

    private val formState = MutableStateFlow(TaskFormState())

    val uiState: StateFlow<TaskUiState> = combine(
        repository.tasks,
        formState
    ) { tasks, form ->
        TaskUiState(
            tasks = tasks,
            formTitle = form.title,
            editingTask = form.editingTask
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = TaskUiState()
    )

    fun onTitleChange(title: String) {
        formState.update { it.copy(title = title) }
    }

    fun saveTask() {
        val title = formState.value.title.trim()
        if (title.isEmpty()) return

        viewModelScope.launch {
            val taskBeingEdited = formState.value.editingTask

            if (taskBeingEdited == null) {
                repository.addTask(title)
            } else {
                val currentTask = uiState.value.tasks.firstOrNull { it.id == taskBeingEdited.id }
                    ?: taskBeingEdited
                repository.updateTask(currentTask.copy(title = title))
            }

            clearForm()
        }
    }

    fun startEditing(task: Task) {
        formState.value = TaskFormState(
            title = task.title,
            editingTask = task
        )
    }

    fun cancelEditing() {
        clearForm()
    }

    fun toggleCompleted(task: Task) {
        viewModelScope.launch {
            repository.toggleCompleted(task)
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            repository.deleteTask(task)
            if (formState.value.editingTask?.id == task.id) {
                clearForm()
            }
        }
    }

    private fun clearForm() {
        formState.value = TaskFormState()
    }
}

private data class TaskFormState(
    val title: String = "",
    val editingTask: Task? = null
)

class TaskViewModelFactory(
    private val repository: TaskRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TaskViewModel::class.java)) {
            return TaskViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
