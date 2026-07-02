package com.utp.fisc.gestiontareasroomcrud

import android.app.Application
import com.utp.fisc.gestiontareasroomcrud.data.TaskDatabase
import com.utp.fisc.gestiontareasroomcrud.data.TaskRepository

class TaskApplication : Application() {
    private val database by lazy { TaskDatabase.getDatabase(this) }
    val repository by lazy { TaskRepository(database.taskDao()) }
}
