package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var btnSubmit: Button
    private lateinit var rgQ1: RadioGroup
    private lateinit var rgQ2: RadioGroup
    private lateinit var rgQ3: RadioGroup
    private lateinit var rgQ4: RadioGroup
    private lateinit var rgQ5: RadioGroup
    private lateinit var tvWelcome: TextView
    private var username: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        username = intent.getStringExtra("USERNAME")
        tvWelcome = findViewById(R.id.tv_welcome_user)
        tvWelcome.text = "Welcome $username"

        btnSubmit = findViewById(R.id.btn_submit)
        rgQ1 = findViewById(R.id.rg_q1)
        rgQ2 = findViewById(R.id.rg_q2)
        rgQ3 = findViewById(R.id.rg_q3)
        rgQ4 = findViewById(R.id.rg_q4)
        rgQ5 = findViewById(R.id.rg_q5)

        btnSubmit.setOnClickListener {
            val selectedId1 = rgQ1.checkedRadioButtonId
            val selectedId2 = rgQ2.checkedRadioButtonId
            val selectedId3 = rgQ3.checkedRadioButtonId
            val selectedId4 = rgQ4.checkedRadioButtonId
            val selectedId5 = rgQ5.checkedRadioButtonId

            if (selectedId1 == -1 || selectedId2 == -1 || selectedId3 == -1 || selectedId4 == -1 || selectedId5 == -1) {
                Toast.makeText(this, "Please answer all questions", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            AlertDialog.Builder(this)
                .setTitle("Submit Quiz")
                .setMessage("Are u sure u want to submit quiz")
                .setPositiveButton("Yes") { _, _ ->
                    var score = 0
                    if (selectedId1 == R.id.q1_opt3) score++
                    if (selectedId2 == R.id.q2_opt2) score++
                    if (selectedId3 == R.id.q3_opt2) score++
                    if (selectedId4 == R.id.q4_opt2) score++
                    if (selectedId5 == R.id.q5_opt2) score++

                    val intent = Intent(this, ResultActivity::class.java)
                    intent.putExtra("SCORE", score)
                    intent.putExtra("USERNAME", username)
                    startActivity(intent)
                    finish()
                }
                .setNegativeButton("No", null)
                .show()
        }
    }
}
