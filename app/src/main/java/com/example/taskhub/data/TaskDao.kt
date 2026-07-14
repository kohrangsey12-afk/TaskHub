package com.example.taskhub.data

import androidx.room.*

@Dao
interface TaskDao {
    // ទាញយកកិច្ចការងារទាំងអស់ រៀបតាម ID ពីធំទៅតូច (ថ្មីនៅខាងលើ)
    @Query("SELECT * FROM tasks ORDER BY id DESC")
    suspend fun getAllTasks(): List<Task>

    // បញ្ចូលកិច្ចការងារថ្មី (បើជាន់ ID គ្នា វានឹងជំនួសដោយស្វ័យប្រវត្តិ)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: Task)

    // 👉 បន្ថែមមុខងារកែសម្រួលទិន្នន័យ (Update)
    @Update
    suspend fun updateTask(task: Task)

    // 👉 បន្ថែមមុខងារលុបទិន្នន័យ (Delete)
    @Delete
    suspend fun deleteTask(task: Task)
}