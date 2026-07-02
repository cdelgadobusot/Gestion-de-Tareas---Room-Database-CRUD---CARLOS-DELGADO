package com.utp.fisc.gestiontareasroomcrud.data

import kotlinx.coroutines.flow.Flow

class TaskRepository(private val taskDao: TaskDao) {
    val tasks: Flow<List<Task>> = taskDao.observeTasks()

    suspend fun addTask(title: String) {
        val cleanTitle = title.trim()
        if (cleanTitle.isNotEmpty()) {
            taskDao.insertTask(Task(title = cleanTitle))
        }
    }

    suspend fun updateTask(task: Task) {
        val cleanTitle = task.title.trim()
        if (cleanTitle.isNotEmpty()) {
            taskDao.updateTask(task.copy(title = cleanTitle))
        }
    }

    suspend fun toggleCompleted(task: Task) {
        taskDao.updateTask(task.copy(completed = !task.completed))
    }

    suspend fun deleteTask(task: Task) {
        taskDao.deleteTask(task)
    }
}
