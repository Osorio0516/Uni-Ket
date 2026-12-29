package com.example.uniket_app

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AboutAppActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Enable edge-to-edge display
        setContentView(R.layout.activity_about_app)

        // Handle window insets for edge-to-edge UI
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Find the "Get Started" button by its ID
        val getStartedButton = findViewById<Button>(R.id.getStartedBtn)

        // Set a click listener for the "Get Started" button
        getStartedButton.setOnClickListener {
            Log.d("AboutAppActivity", "Get Started Button Clicked") // Debug log

            // Create an Intent to navigate to MainActivity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent) // Start MainActivity

            // Optional: Call finish() to close the current activity
            // If you don't want to close AboutAppActivity, remove this line
            finish()
        }
    }
}