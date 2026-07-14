package com.example.taskhub.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.taskhub.data.AppDatabase
import com.example.taskhub.data.Task
import com.example.taskhub.data.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: TaskRepository
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks

    init {
        val taskDao = AppDatabase.getDatabase(application).taskDao()
        repository = TaskRepository(taskDao)
        fetchTasks()
    }

    // ទាញយកបញ្ជីការងារទាំងអស់ពី Repository
    fun fetchTasks() {
        viewModelScope.launch {
            val taskList = repository.refreshTasks()
            _tasks.value = taskList
        }
    }

    // បន្ថែមកិច្ចការងារថ្មី
    fun addTask(title: String, description: String) {
        viewModelScope.launch {
            repository.addTask(title, description)
            fetchTasks() // Refresh បញ្ជីឡើងវិញក្រោយបន្ថែម
        }
    }

    // 👉 បន្ថែម Function សម្រាប់កែសម្រួលការងារ (Update)
    fun updateTask(task: Task) {
        viewModelScope.launch {
            repository.updateTask(task)
            fetchTasks() // Refresh បញ្ជីឡើងវិញក្រោយកែសម្រួលរួច
        }
    }

    // 👉 បន្ថែម Function សម្រាប់លុបការងារ (Delete)
    fun deleteTask(task: Task) {
        viewModelScope.launch {
            repository.deleteTask(task)
            fetchTasks() // Refresh បញ្ជីឡើងវិញក្រោយលុបរួច
        }
    }
}