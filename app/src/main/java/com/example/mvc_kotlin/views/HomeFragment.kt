package com.example.mvc_kotlin.views

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mvc_kotlin.R
import com.example.mvc_kotlin.controllers.TaskController
import com.example.mvc_kotlin.models.Task
import com.example.mvc_kotlin.views.home.adapter.DateAdapter
import com.example.mvc_kotlin.views.home.adapter.TaskAdapter
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.example.mvc_kotlin.views.add.AddProjectFragment


class HomeFragment : Fragment() {

    private val taskController = TaskController
    private lateinit var taskAdapter: TaskAdapter
    private lateinit var dateAdapter: DateAdapter
    private var selectedDateIndex = 2 // May 25 highlighted

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // RecyclerView for tasks
        val rvTasks = view.findViewById<RecyclerView>(R.id.rvTasks)
        taskAdapter = TaskAdapter(taskController.getAll())
        rvTasks.layoutManager = LinearLayoutManager(requireContext())
        rvTasks.adapter = taskAdapter

        // RecyclerView for dates
        val rvDates = view.findViewById<RecyclerView>(R.id.rvDates)
        val dates = generateDates()
        dateAdapter = DateAdapter(dates, selectedDateIndex) { position ->
            selectedDateIndex = position
            dateAdapter.selectedIndex = position
            dateAdapter.notifyDataSetChanged()
        }
        rvDates.layoutManager = LinearLayoutManager(requireContext(), RecyclerView.HORIZONTAL, false)
        rvDates.adapter = dateAdapter

        // FAB to add project
        val fabAdd = view.findViewById<FloatingActionButton>(R.id.fabAdd)
        fabAdd.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, com.example.mvc_kotlin.views.add.AddProjectFragment())
                .addToBackStack(null)
                .commit()
        }
    }

    private fun generateDates(): List<String> {
        return listOf("May 23", "May 24", "May 25", "May 26", "May 27")
    }

    fun refreshTasks() {
        taskAdapter.update(taskController.getAll())
    }
}
