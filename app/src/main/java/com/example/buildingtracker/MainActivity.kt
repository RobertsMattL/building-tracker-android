package com.example.buildingtracker

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var buildingCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val countTextView = findViewById<TextView>(R.id.countTextView)
        val addButton = findViewById<Button>(R.id.addButton)
        val resetButton = findViewById<Button>(R.id.resetButton)

        addButton.setOnClickListener {
            buildingCount++
            countTextView.text = "Buildings: $buildingCount"
        }

        resetButton.setOnClickListener {
            buildingCount = 0
            countTextView.text = "Buildings: $buildingCount"
        }
    }
}
