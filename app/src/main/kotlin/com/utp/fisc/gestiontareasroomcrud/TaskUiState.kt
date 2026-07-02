package com.utp.fisc.gestiontareasroomcrud

import com.utp.fisc.gestiontareasroomcrud.data.Task

data class TaskUiState(
    val tasks: List<Task> = emptyList(),
    val formTitle: String = "",
    val editingTask: Task? = null
) {
    val totalCount: Int
        get() = tasks.size

    val completedCount: Int
        get() = tasks.count { it.completed }

    val pendingCount: Int
        get() = totalCount - completedCount
}
