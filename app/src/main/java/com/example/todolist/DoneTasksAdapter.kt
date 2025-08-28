package com.example.todolist

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DoneTasksAdapter(
    private var tasks: List<Task>
) : RecyclerView.Adapter<DoneTasksAdapter.DoneViewHolder>() {

    inner class DoneViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTaskTitle: TextView = itemView.findViewById(R.id.tvDoneTitle)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DoneViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_done_task, parent, false)
        return DoneViewHolder(view)
    }

    override fun getItemCount() = tasks.size

    override fun onBindViewHolder(holder: DoneViewHolder, position: Int) {
        val task = tasks[position]
        holder.tvTaskTitle.text = task.title
    }

    fun updateList(newTasks: List<Task>) {
        tasks = newTasks
        notifyDataSetChanged()
    }
}