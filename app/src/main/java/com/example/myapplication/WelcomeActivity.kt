package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val btnStartQuiz = findViewById<Button>(R.id.btn_start_quiz)
        btnStartQuiz.setOnClickListener {
            val input = EditText(this)
            input.hint = "Enter your name"
            
            AlertDialog.Builder(this)
                .setTitle("Start Quiz")
                .setMessage("Are you sure u want to continue?")
                .setView(input)
                .setPositiveButton("Yes") { _, _ ->
                    val username = input.text.toString().trim()
                    if (username.isEmpty()) {
                        Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show()
                    } else {
                        val intent = Intent(this, MainActivity::class.java)
                        intent.putExtra("USERNAME", username)
                        startActivity(intent)
                    }
                }
                .setNegativeButton("No", null)
                .show()
        }
    }
}
