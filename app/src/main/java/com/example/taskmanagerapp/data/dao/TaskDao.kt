package com.example.taskmanagerapp.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.taskmanagerapp.data.entity.TaskEntity

@Dao
interface TaskDao {

    @Query("SELECT * FROM tasks")
    fun getAllTasks(): LiveData<List<TaskEntity>>

    @Insert
    fun insertTask(task: TaskEntity): Long

    @Update
    fun updateTask(task: TaskEntity): Int

    @Delete
    fun deleteTask(task: TaskEntity): Int
}
