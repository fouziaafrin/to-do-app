package com.example.to_do_app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken


class MainActivity : AppCompatActivity() {

    private val taskList = mutableListOf<Task>()
    private lateinit var adapter: TaskAdapter
    private val sharedPrefName = "todo_prefs"
    private val tasksKey = "tasks"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextTask = findViewById<EditText>(R.id.editTextTask)
        val buttonAdd = findViewById<Button>(R.id.buttonAdd)
        val listViewTasks = findViewById<ListView>(R.id.listViewTasks)

        // Load saved tasks
        loadTasks()

        adapter = TaskAdapter(this, taskList) { saveTasks() }
        listViewTasks.adapter = adapter

        // Add new task
        buttonAdd.setOnClickListener {
            val title = editTextTask.text.toString().trim()
            if (title.isNotEmpty()) {
                taskList.add(Task(title))
                saveTasks()
                adapter.notifyDataSetChanged()
                editTextTask.text.clear()
            } else {
                Toast.makeText(this, "Enter a task!", Toast.LENGTH_SHORT).show()
            }
        }

        // Long press to delete
        listViewTasks.setOnItemLongClickListener { _, _, position, _ ->
            taskList.removeAt(position)
            saveTasks()
            adapter.notifyDataSetChanged()
            true
        }
    }

    private fun saveTasks() {
        val sharedPrefs = getSharedPreferences(sharedPrefName, MODE_PRIVATE)
        val editor = sharedPrefs.edit()
        val json = Gson().toJson(taskList)
        editor.putString(tasksKey, json)
        editor.apply()
    }

    private fun loadTasks() {
        val sharedPrefs = getSharedPreferences(sharedPrefName, MODE_PRIVATE)
        val json = sharedPrefs.getString(tasksKey, null)
        if (json != null) {
            val type = object : TypeToken<MutableList<Task>>() {}.type
            val savedList: MutableList<Task> = Gson().fromJson(json, type)
            taskList.clear()
            taskList.addAll(savedList)
        }
    }
}
