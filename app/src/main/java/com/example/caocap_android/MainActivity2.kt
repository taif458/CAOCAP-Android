package com.example.caocap_android

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        val projectName = intent.getStringExtra("PROJECT_NAME")
        val titleTextView = findViewById<TextView>(R.id.textView)
        titleTextView.text = "Tasks for: $projectName"
    }
}