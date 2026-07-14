package com.example.taskhub.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.taskhub.R
import com.example.taskhub.data.Task

class TaskAdapter(
    private var tasks: List<Task>,
    private val onEditClick: (Task) -> Unit, // បន្ថែមសម្រាប់ចាប់ការចុច Edit
    private val onDeleteClick: (Task) -> Unit // បន្ថែមសម្រាប់ចាប់ការចុច Delete
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    inner class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvDescription: TextView = itemView.findViewById(R.id.tvDescription)
        val btnEdit: ImageView = itemView.findViewById(R.id.btnEdit)
        val btnDelete: ImageView = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]
        holder.tvTitle.text = task.title
        holder.tvDescription.text = task.description

        // ចាប់ព្រឹត្តិការណ៍ពេលចុចប៊ូតុង Edit (ខ្មៅដៃ)
        holder.btnEdit.setOnClickListener { onEditClick(task) }

        // ចាប់ព្រឹត្តិការណ៍ពេលចុចប៊ូតុង Delete (ធុងសំរាម)
        holder.btnDelete.setOnClickListener { onDeleteClick(task) }
    }

    override fun getItemCount(): Int = tasks.size

    // មុខងារសម្រាប់ទាញយកទិន្នន័យថ្មីមកបង្ហាញឡើងវិញ (Refresh)
    fun updateData(newTasks: List<Task>) {
        this.tasks = newTasks
        notifyDataSetChanged()
    }
}