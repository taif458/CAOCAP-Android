package com.example.caocap_android

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.util.Date
import java.text.SimpleDateFormat
import java.util.Locale

class ProjectAdapter : RecyclerView.Adapter<ProjectAdapter.ProjectViewHolder>() {

    private val projects = listOf(
        "Caocap Project",
        "Mobile App Development",
        "UI/UX Design Task",
        "Database Setup",
        "Marketing Plan",
        "Android Refactoring",
        "Beta Testing",
        "Client Feedback",
        "Final Deployment",
        "Project Review"
    )

    class ProjectViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.title)
        val lastUpdated: TextView = view.findViewById(R.id.lastUpdated)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProjectViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.project_cell, parent, false)
        return ProjectViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProjectViewHolder, position: Int) {
        val projectName = projects[position]
        holder.title.text = projectName
        val sdf = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())
        holder.lastUpdated.text = "Last updated: " + sdf.format(Date())

        holder.itemView.setOnClickListener {
            val intent = Intent(it.context, MainActivity2::class.java)
            intent.putExtra("PROJECT_NAME", projectName)
            it.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = projects.size
}