package com.example.todolist

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todolist.databinding.FragmentDoneTasksBinding

class DoneTasksFragment : Fragment() {

    private lateinit var binding: FragmentDoneTasksBinding
    private lateinit var adapter: DoneTasksAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentDoneTasksBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        adapter = DoneTasksAdapter(emptyList())
        binding.rvDone.layoutManager = LinearLayoutManager(requireContext())
        binding.rvDone.adapter = adapter

        // هنا بنسمع لأي Bundle جاي من TasksFragment
        parentFragmentManager.setFragmentResultListener("tasks_result", viewLifecycleOwner) { _, bundle ->
            val doneTasks = bundle.getParcelableArrayList<Task>("done_tasks") ?: emptyList()
            adapter.updateList(doneTasks)

            binding.tvEmptyDone.visibility =
                if (doneTasks.isEmpty()) View.VISIBLE else View.GONE
        }

        // لو المستخدم رجع للفراجمنت بعد ما كان فيه داتا
        val initialDone = TasksFragment.tasks.filter { it.isDone }
        adapter.updateList(initialDone)
        binding.tvEmptyDone.visibility =
            if (initialDone.isEmpty()) View.VISIBLE else View.GONE
    }
}