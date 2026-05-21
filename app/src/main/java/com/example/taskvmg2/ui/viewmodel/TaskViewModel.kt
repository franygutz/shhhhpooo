package com.example.taskvmg2.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.taskvmg2.ui.repository.TaskRepository
import com.example.taskvmg2.ui.model.Task

class TaskViewModel : ViewModel() {
    private val repositorio = TaskRepository()

    var tasks by mutableStateOf(repositorio.getTasks())
        private set

    var id by mutableStateOf("")
        private set
    var titulo by mutableStateOf("")
        private set
    var prioridad by mutableStateOf("Media")
        private set
    var completado by mutableStateOf(false)
        private set

    fun alCambiarID(newId: String) {
        this.id = newId
    }
    fun alCambiarTitulo(newTitle: String) {
        this.titulo = newTitle
    }
    fun alFinalizarCambio(newCompleted: Boolean) {
        this.completado = newCompleted
    }
    fun alCambiarPrioridad(newPriority: String) {
        this.prioridad = newPriority
    }

    private fun refrescarTarea() {
        tasks = repositorio.getTasks()
    }

    fun loadTask(taskId: Int?) {
        if (taskId == null || taskId == -1) {
            limpiarFormulario()
        } else {
            val task = repositorio.getTaskId(taskId)
            task?.let {
                id = it.id.toString()
                titulo = it.title
                completado = it.completed
                prioridad = it.priority
            }
        }
    }
    fun anadirTarea(task: Task) {
        repositorio.addTask(task)
        refrescarTarea()
    }
    fun removerTarea(task: Task) {
        repositorio.removeTask(task)
        refrescarTarea()
    }
    fun toggleTask(task: Task) {
        repositorio.toggleTask(task)
        refrescarTarea()
    }
    private fun limpiarFormulario(){
        id=""
        titulo=""
        completado=false
        prioridad = "Media"
    }
}