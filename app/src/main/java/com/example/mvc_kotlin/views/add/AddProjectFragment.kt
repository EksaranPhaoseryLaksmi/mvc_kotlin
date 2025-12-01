package com.example.mvc_kotlin.views.add

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import com.example.mvc_kotlin.R
import com.example.mvc_kotlin.controllers.TaskController
import com.example.mvc_kotlin.models.Task
import com.example.mvc_kotlin.models.TaskStatus

class AddProjectFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_add_project, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Toolbar back button
        val toolbar = view.findViewById<Toolbar>(R.id.toolbarAddProject)
        toolbar.setNavigationOnClickListener {
            parentFragmentManager.popBackStack()
        }

        val etTitle = view.findViewById<EditText>(R.id.etProjectTitle)
        val etDescription = view.findViewById<EditText>(R.id.etProjectDescription)
        val etTime = view.findViewById<EditText>(R.id.etProjectTime)
        val btnAdd = view.findViewById<Button>(R.id.btnAddProject)

        btnAdd.setOnClickListener {
            val title = etTitle.text.toString()
            val desc = etDescription.text.toString()
            val time = etTime.text.toString()

            if (title.isNotEmpty() && desc.isNotEmpty() && time.isNotEmpty()) {
                TaskController.addTask(
                    Task(
                        id = System.currentTimeMillis().toString(),
                        title = title,
                        description = desc,
                        time = time,
                        status = TaskStatus.TODO
                    )
                )
                parentFragmentManager.popBackStack() // go back to HomeFragment
            } else {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
