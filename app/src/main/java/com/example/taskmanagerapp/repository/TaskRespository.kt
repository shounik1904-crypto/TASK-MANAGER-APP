package com.example.taskmanagerapp.repository

import androidx.lifecycle.LiveData
import com.example.taskmanagerapp.data.dao.TaskDao
import com.example.taskmanagerapp.data.entity.TaskEntity
import com.example.taskmanagerapp.network.TaskApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TaskRepository(private val taskDao: TaskDao, private val apiService: TaskApiService) {

    val allTasks: LiveData<List<TaskEntity>> = taskDao.getAllTasks()

    suspend fun insert(task: TaskEntity) = withContext(Dispatchers.IO) {
        taskDao.insertTask(task)
    }

    suspend fun update(task: TaskEntity) = withContext(Dispatchers.IO) {
        taskDao.updateTask(task)
    }

    suspend fun delete(task: TaskEntity) = withContext(Dispatchers.IO) {
        taskDao.deleteTask(task)
    }

    suspend fun syncTasks() = withContext(Dispatchers.IO) {
        try {
            // 1. Fetch from network
            val remoteTasks = apiService.getTasks()
            // 2. Simple sync: add remote tasks to local (in a real app, logic would be more complex)
            remoteTasks.forEach { task ->
                taskDao.insertTask(task)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            throw e
        }
    }
}
