package com.example.to_do_app

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.CheckBox
import com.google.gson.Gson

class TaskAdapter(
    context: Context,
    private val tasks: MutableList<Task>,
    private val saveCallback: () -> Unit
) : ArrayAdapter<Task>(context, 0, tasks) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var view = convertView
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_task, parent, false)
        }

        val task = tasks[position]
        val checkBox = view!!.findViewById<CheckBox>(R.id.checkBoxTask)

        checkBox.text = task.title
        checkBox.isChecked = task.isDone

        checkBox.setOnCheckedChangeListener { _, isChecked ->
            task.isDone = isChecked
            saveCallback()
        }

        return view
    }
}