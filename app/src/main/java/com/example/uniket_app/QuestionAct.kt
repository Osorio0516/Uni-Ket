package com.example.uniket_app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class QuestionAct : AppCompatActivity() {

    private lateinit var data: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_question)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        data = DatabaseHelper(this)

        val email = intent.extras!!.getString("EMAIL")
        val password = intent.extras!!.getString("PASSWORD")

        val register: Button = findViewById(R.id.registerBtn)
        val accounting: Button = findViewById(R.id.accBtn)
        val backTextQuestion = findViewById<TextView>(R.id.backQuestion)

        register.setOnClickListener {
            val intent = Intent(this,TicketAct::class.java)
            data.addTicket(data.returnUserID(email!!, password!!), "REG")
            val reg = data.readTicketTotal()
            val userDetails = data.returnUser(email, password)
            intent.putExtra("NAME", userDetails[0])
            intent.putExtra("ID", userDetails[1])
            intent.putExtra("SPECIALTY", userDetails[2])
            intent.putExtra("YEAR_GRADE", userDetails[3])
            intent.putExtra("TICKET", "REG")
            intent.putExtra("TICKET_NUMBER", reg)
            startActivity(intent)
        }

        accounting.setOnClickListener {
            val intent = Intent(this, TicketAct::class.java)
            data.addTicket(data.returnUserID(email!!, password!!), "ACC")
            val reg = data.readTicketTotal()
            val userDetails = data.returnUser(email, password)
            intent.putExtra("NAME", userDetails[0])
            intent.putExtra("ID", userDetails[1])
            intent.putExtra("SPECIALTY", userDetails[2])
            intent.putExtra("YEAR_GRADE", userDetails[3])
            intent.putExtra("TICKET", "ACC")
            intent.putExtra("TICKET_NUMBER", reg)
            startActivity(intent)
        }

        backTextQuestion.setOnClickListener {
            val intent = Intent(this, StudentInfoAct::class.java)
            startActivity(intent)
            finish()
            
        }

    }
}