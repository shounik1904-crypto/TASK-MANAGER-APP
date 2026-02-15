package com.example.taskmanagerapp.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.example.taskmanagerapp.data.database.TaskDatabase
import com.example.taskmanagerapp.data.entity.TaskEntity
import com.example.taskmanagerapp.network.TaskApiService
import com.example.taskmanagerapp.repository.TaskRepository
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: TaskRepository
    val allTasks: LiveData<List<TaskEntity>>

    init {
        val dao = TaskDatabase.getDatabase(application).taskDao()
        val apiService = TaskApiService.create()
        repository = TaskRepository(dao, apiService)
        allTasks = repository.allTasks
    }

    fun insert(task: TaskEntity) = viewModelScope.launch {
        repository.insert(task)
    }

    fun update(task: TaskEntity) = viewModelScope.launch {
        repository.update(task)
    }

    fun delete(task: TaskEntity) = viewModelScope.launch {
        repository.delete(task)
    }

    fun sync() = viewModelScope.launch {
        try {
            repository.syncTasks()
        } catch (e: Exception) {
            // Handle error (e.g., post a LiveData error state)
        }
    }
}
