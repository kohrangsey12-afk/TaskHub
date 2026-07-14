package com.example.taskhub.network

import com.example.taskhub.data.Task
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @GET("todos?_limit=10")
    suspend fun getTasks(): List<Task>

    @POST("todos")
    suspend fun createTask(@Body task: Task): Task
}