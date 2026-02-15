package com.example.taskmanagerapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.taskmanagerapp.data.entity.TaskEntity
import com.example.taskmanagerapp.ui.TaskAdapter
import com.example.taskmanagerapp.viewmodel.TaskViewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText = findViewById<EditText>(R.id.editTextTask)
        val buttonAdd = findViewById<Button>(R.id.buttonAdd)
        val buttonSync = findViewById<Button>(R.id.buttonSync)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        val adapter = TaskAdapter(
            onUpdateStatusClick = { task ->
                val nextStatus = when (task.status) {
                    "Pending" -> "In Progress"
                    "In Progress" -> "Completed"
                    else -> "Pending"
                }
                viewModel.update(task.copy(status = nextStatus))
            },
            onDeleteClick = { task ->
                viewModel.delete(task)
                Toast.makeText(this, "Task Deleted", Toast.LENGTH_SHORT).show()
            }
        )

        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        viewModel.allTasks.observe(this) { tasks ->
            adapter.submitList(tasks)
        }

        buttonAdd.setOnClickListener {
            val text = editText.text.toString()
            if (text.isNotEmpty()) {
                val task = TaskEntity(
                    title = text,
                    description = "",
                    status = "Pending"
                )
                viewModel.insert(task)
                editText.text.clear()
            }
        }

        buttonSync.setOnClickListener {
            Toast.makeText(this, "Syncing with server...", Toast.LENGTH_SHORT).show()
            viewModel.sync()
        }
    }
}
