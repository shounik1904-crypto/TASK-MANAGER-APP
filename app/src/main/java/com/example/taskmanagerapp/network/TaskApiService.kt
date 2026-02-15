package com.example.taskmanagerapp.network

import com.example.taskmanagerapp.data.entity.TaskEntity
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*

interface TaskApiService {

    @GET("tasks")
    suspend fun getTasks(): List<TaskEntity>

    @POST("tasks")
    suspend fun createTask(@Body task: TaskEntity): TaskEntity

    @PUT("tasks/{id}")
    suspend fun updateTask(@Path("id") id: Int, @Body task: TaskEntity): TaskEntity

    @DELETE("tasks/{id}")
    suspend fun deleteTask(@Path("id") id: Int): Response<Unit>

    companion object {
        private const val BASE_URL = "https://api.example.com/"

        fun create(): TaskApiService {
            val retrofit = Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
            return retrofit.create(TaskApiService::class.java)
        }
    }
}
