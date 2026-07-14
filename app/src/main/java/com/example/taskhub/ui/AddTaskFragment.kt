package com.example.taskhub.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.taskhub.R
import com.example.taskhub.data.Task

class AddTaskFragment : Fragment() {

    private val viewModel: TaskViewModel by viewModels()
    private var editingTaskId: Int? = null // សម្រាប់ចំណាំថាជាការ Edit ឬ Add ថ្មី

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_add_task, container, false)

        val etTitle = view.findViewById<EditText>(R.id.etTitle)
        val etDesc = view.findViewById<EditText>(R.id.etDescription)

        // 🛠️ បានកែសម្រួលពី R.id.btnSaveTask ទៅជា R.id.btnSave ឱ្យត្រូវតាម XML របស់ប្អូនហើយ
        val btnSave = view.findViewById<Button>(R.id.btnSave)

        // ពិនិត្យមើលថាតើមានទិន្នន័យបញ្ជូនមក (ករណីចុចប៊ូតុង Edit) ដែរឬទេ
        arguments?.let {
            if (it.containsKey("taskId")) {
                editingTaskId = it.getInt("taskId")
                etTitle.setText(it.getString("taskTitle"))
                etDesc.setText(it.getString("taskDesc"))

                // ប្តូរអក្សរនៅលើប៊ូតុងឱ្យស្របតាមមុខងារកែសម្រួល
                btnSave.text = "ធ្វើបច្ចុប្បន្នភាពការងារ"
            }
        }

        // ចាប់ព្រឹត្តិការណ៍ពេលចុចប៊ូតុងរក្សាទុក (Save / Update)
        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val desc = etDesc.text.toString().trim()

            // ពិនិត្យក្រែងលោទុកប្រអប់ចោលទទេ
            if (title.isEmpty() || desc.isEmpty()) {
                Toast.makeText(requireContext(), "សូមបំពេញព័ត៌មានឱ្យបានគ្រប់គ្រាន់!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (editingTaskId != null) {
                // ករណីទី ១៖ កែសម្រួលទិន្នន័យចាស់ (Update)
                val updatedTask = Task(id = editingTaskId!!, title = title, description = desc)
                viewModel.updateTask(updatedTask)
                Toast.makeText(requireContext(), "ធ្វើបច្ចុប្បន្នភាពជោគជ័យ!", Toast.LENGTH_SHORT).show()
            } else {
                // ករណីទី ២៖ បន្ថែមកិច្ចការថ្មី (Add New Task)
                viewModel.addTask(title, desc)
                Toast.makeText(requireContext(), "រក្សាទុកកិច្ចការថ្មីជោគជ័យ!", Toast.LENGTH_SHORT).show()
            }

            // ត្រលប់ទៅអេក្រង់ដើម (Task List) វិញ
            findNavController().popBackStack()
        }

        return view
    }
}