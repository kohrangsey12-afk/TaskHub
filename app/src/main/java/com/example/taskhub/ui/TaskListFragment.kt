package com.example.taskhub.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.taskhub.R
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class TaskListFragment : Fragment() {

    private val viewModel: TaskViewModel by viewModels()
    private lateinit var adapter: TaskAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_task_list, container, false)

        // ✅ នេះគឺជាកន្លែងដែលយើងបង្កើត (Declare) recyclerView
        // ✅ ធានាថានៅក្នុង fragment_task_list.xml ប្អូនដាក់ ID របស់ RecyclerView ថា recyclerView ដែរ
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // បង្កើត Adapter ជាមួយការចាប់ផ្ដើមព្រឹត្តិការណ៍ចុច Edit និង Delete
        adapter = TaskAdapter(
            tasks = emptyList(),
            onEditClick = { task ->
                // បញ្ជូនទិន្នន័យ Task ទៅកាន់ AddTaskFragment សម្រាប់កែសម្រួល
                val bundle = Bundle().apply {
                    putInt("taskId", task.id)
                    putString("taskTitle", task.title)
                    putString("taskDesc", task.description)
                }
                findNavController().navigate(R.id.action_taskListFragment_to_addTaskFragment, bundle)
            },
            onDeleteClick = { task ->
                // លុប Task
                viewModel.deleteTask(task)
            }
        )
        recyclerView.adapter = adapter

        // ស្តាប់ការផ្លាស់ប្តូរទិន្នន័យដើម្បី Update UI
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.tasks.collectLatest { taskList ->
                adapter.updateData(taskList)
            }
        }

        // ប៊ូតុង (+)
        view.findViewById<FloatingActionButton>(R.id.fabAddTask).setOnClickListener {
            findNavController().navigate(R.id.action_taskListFragment_to_addTaskFragment)
        }

        return view
    }

    override fun onResume() {
        super.onResume()
        viewModel.fetchTasks()
    }
}