package com.example.todolist

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todolist.databinding.FragmentTasksBinding
class TasksFragment : Fragment() {
    private lateinit var binding: FragmentTasksBinding
    private lateinit var adapter: TasksAdapter
    companion object {
        val tasks = mutableListOf<Task>()
        var nextId = 1L
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentTasksBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
            adapter = TasksAdapter(emptyList()) { task, isChecked ->
            task.isDone = isChecked
            adapter.updateList(tasks.filter { !it.isDone })
            binding.tvEmpty.visibility =
                if (tasks.filter { !it.isDone }.isEmpty()) View.VISIBLE else View.GONE

            // done tasks ==> bundle ===> will be sent to another fragment
            val doneTasks = ArrayList(tasks.filter { it.isDone })
            val bundle = Bundle().apply {
                putParcelableArrayList("done_tasks", doneTasks)
            }
            parentFragmentManager.setFragmentResult("tasks_result", bundle)
        }

        binding.rvTasks.layoutManager = LinearLayoutManager(requireContext())
        binding.rvTasks.adapter = adapter

        //floating action button
        binding.fabAdd.setOnClickListener {
            showAddTaskDialog()
        }

        // اول ما يفتح الفراجمنت
        adapter.updateList(tasks.filter { !it.isDone })
        binding.tvEmpty.visibility =
            if (tasks.filter { !it.isDone }.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun showAddTaskDialog() {
        val input = EditText(requireContext())
        AlertDialog.Builder(requireContext())
            .setTitle("Add Task")
            .setView(input)
            .setPositiveButton("Add") { _, _ ->
                val title = input.text.toString().trim()
                if (title.isNotEmpty()) {
                    tasks.add(Task(id = nextId++, title = title))
                    adapter.updateList(tasks.filter { !it.isDone })
                    binding.tvEmpty.visibility =
                        if (tasks.filter { !it.isDone }.isEmpty()) View.VISIBLE else View.GONE
                } else {
                    Toast.makeText(requireContext(), "Task title cannot be empty", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}