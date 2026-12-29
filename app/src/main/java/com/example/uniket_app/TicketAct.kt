package com.example.uniket_app

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Text
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.LocalTime
import java.util.Calendar
import java.util.Date
import java.util.Locale
import kotlin.random.Random
import java.time.format.DateTimeFormatter


class TicketAct : AppCompatActivity() {

    private lateinit var displayDate: TextView

    private val handler = Handler()
    private lateinit var runnable: Runnable

    private lateinit var timeTextView: TextView
    private var time = object : Runnable {
        override fun run() {
            updateTime()
            handler.postDelayed(this, 1000)
        }
    }

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ticket)

        displayDate = findViewById(R.id.dateExpired)
        displayCurrentDate()
        startUpdatingDate()

        val name = intent.extras!!.getString("NAME")
        val ticket = intent.extras!!.getString("TICKET")
        val ticketNum = intent.extras!!.getInt("TICKET_NUMBER").toString()
        val specialty = intent.extras!!.getString("SPECIALTY")
        val year_grade = intent.extras!!.getString("YEAR_GRADE")

        val displayName: TextView = findViewById(R.id.displayName)
        val displaySpecialty: TextView = findViewById(R.id.displayInfoSpecialty)
        val displayTicketType: TextView = findViewById(R.id.ticketType)
        val displayTicketNumber: TextView = findViewById(R.id.ticketNumber)
        val displayYearGrade: TextView = findViewById(R.id.displayInfoYearGrade)

        displayName.text = name
        displaySpecialty.text = specialty
        displayTicketType.text = ticket
        displayTicketNumber.text = ticketNum
        displayYearGrade.text = year_grade

        timeTextView = findViewById(R.id.times)
        handler.post(time)

        val logOut: Button = findViewById(R.id.logOutBtn)
        logOut.setOnClickListener {
            val a = Intent(this, MainActivity::class.java)
            startActivity(a)
            finish()
        }

    }


    private fun startUpdatingDate() {
        runnable = object : Runnable {
            override fun run() {
                displayCurrentDate()
                handler.postDelayed(this, 86400000) // Update every 24 hours
            }
        }
        handler.post(runnable)
    }

    private fun displayCurrentDate() {
        // Get the current date
        val sdf = SimpleDateFormat("MM-dd-yyyy", Locale.getDefault())
        val currentDate = sdf.format(Date())

        // Set the current date to the TextView
        displayDate.text = currentDate
    }

    private fun updateTime() {
        val calendar = Calendar.getInstance()
        val currentTime = calendar.time
        val formatter = SimpleDateFormat("HH:mm", Locale.getDefault())
        val formattedTime = formatter.format(currentTime)
        timeTextView.text = formattedTime
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacks(runnable, time)
    }

}