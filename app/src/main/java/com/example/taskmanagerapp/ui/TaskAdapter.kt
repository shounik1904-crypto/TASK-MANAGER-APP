package com.example.taskmanagerapp.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.taskmanagerapp.R
import com.example.taskmanagerapp.data.entity.TaskEntity

class TaskAdapter(
    private val onUpdateStatusClick: (TaskEntity) -> Unit,
    private val onDeleteClick: (TaskEntity) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    private var taskList = listOf<TaskEntity>()

    inner class TaskViewHolder(parent: ViewGroup) :
        RecyclerView.ViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_task, parent, false)
        ) {
        val title: TextView = itemView.findViewById(R.id.textViewTitle)
        val status: TextView = itemView.findViewById(R.id.textViewStatus)
        val updateButton: ImageButton = itemView.findViewById(R.id.buttonUpdateStatus)
        val deleteButton: ImageButton = itemView.findViewById(R.id.buttonDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        return TaskViewHolder(parent)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = taskList[position]
        holder.title.text = task.title
        holder.status.text = task.status

        holder.updateButton.setOnClickListener {
            onUpdateStatusClick(task)
        }

        holder.deleteButton.setOnClickListener {
            onDeleteClick(task)
        }
    }

    override fun getItemCount(): Int = taskList.size

    fun submitList(list: List<TaskEntity>) {
        taskList = list
        notifyDataSetChanged()
    }
}
