package com.example.taskhub.data

import com.example.taskhub.network.ApiClient

class TaskRepository(private val taskDao: TaskDao) {

    // ១. មុខងារទាញទិន្នន័យពី API និង Local Database
    suspend fun refreshTasks(): List<Task> {
        return try {
            val apiTasks = ApiClient.apiService.getTasks()
            apiTasks.forEach { taskDao.insertTask(it) }
            taskDao.getAllTasks()
        } catch (e: Exception) {
            taskDao.getAllTasks()
        }
    }

    // ២. មុខងារបន្ថែមកិច្ចការងារថ្មី (Add Task)
    suspend fun addTask(title: String, description: String): Task {
        val newTask = Task(title = title, description = description)
        taskDao.insertTask(newTask)
        try {
            ApiClient.apiService.createTask(newTask)
        } catch (e: Exception) {
            // បើទោះបីជាផ្ញើទៅ Server បរាជ័យ ក៏ទិន្នន័យរក្សាទុកក្នុងទូរស័ព្ទរួចរាល់ហើយដែរ
        }
        return newTask
    }

    // 👉 ៣. បន្ថែមមុខងារធ្វើបច្ចុប្បន្នភាព (Update Task)
    suspend fun updateTask(task: Task) {
        taskDao.updateTask(task)
        try {
            // កន្លែងនេះទុកសម្រាប់ហៅទៅ API update ទៅថ្ងៃក្រោយ (បើមាន)
            // ApiClient.apiService.updateTask(task.id, task)
        } catch (e: Exception) {
            // រំលងចោលបើមានបញ្ហា Network
        }
    }

    // 👉 ៤. បន្ថែមមុខងារលុប (Delete Task)
    suspend fun deleteTask(task: Task) {
        taskDao.deleteTask(task)
        try {
            // កន្លែងនេះទុកសម្រាប់ហៅទៅ API delete ទៅថ្ងៃក្រោយ (បើមាន)
            // ApiClient.apiService.deleteTask(task.id)
        } catch (e: Exception) {
            // រំលងចោលបើមានបញ្ហា Network
        }
    }
}