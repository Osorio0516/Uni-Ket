package com.example.uniket_app

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.provider.ContactsContract.Data
import android.util.Log
import android.widget.EditText
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import kotlin.math.log

class StudentInfoAct : AppCompatActivity() {

    private lateinit var email: EditText
    private lateinit var password: EditText
    private lateinit var loginBtn: Button
    private lateinit var database: DatabaseHelper

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_student_info)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        database = DatabaseHelper(this)

        email = findViewById(R.id.emailInput)
        password = findViewById(R.id.studentPassword)
        loginBtn = findViewById(R.id.nextBtn)

        loginBtn.setOnClickListener{
            val email = email.text.toString()
            val password = password.text.toString()
            login(email, password, this)

        }

        val backText = findViewById<TextView>(R.id.studentBack)
        backText.setOnClickListener {
            finish()
        }

        val enroll = findViewById<TextView>(R.id.signupTxt)
        enroll.setOnClickListener{
            val a = Intent(this, Enroll_Info_Act::class.java)
            startActivity(a)
        }

    }

    private fun login(email: String, password: String, context:Context){
        lifecycleScope.launch{
            val userExists = database.readUser(email, password)
            if(userExists){
                Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
                val a = Intent(context,QuestionAct::class.java)
                a.putExtra("EMAIL", email)
                a.putExtra("PASSWORD", password)
                startActivity(a)
            }
            else{
                Toast.makeText(context, "Invalid Email or Password", Toast.LENGTH_SHORT).show()
            }
        }

    }
    }