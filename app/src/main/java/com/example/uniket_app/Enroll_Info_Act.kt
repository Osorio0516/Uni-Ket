package com.example.uniket_app

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.provider.ContactsContract.Data
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlinx.coroutines.selects.select


class Enroll_Info_Act : AppCompatActivity() {

   private lateinit var database: DatabaseHelper
    private lateinit var fullName: EditText
    private lateinit var password: EditText
    private lateinit var email: EditText

    private lateinit var courseSpinner: Spinner
    private lateinit var strandSpinner: Spinner

    private lateinit var yearSpinner: Spinner
    private lateinit var gradeSpinner: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_enroll_info)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val courseText: TextView = findViewById(R.id.courseText)
        val strandText: TextView = findViewById(R.id.strandText)
        courseText.visibility = View.GONE
        strandText.visibility = View.GONE

        val yearText: TextView = findViewById(R.id.yearText)
        val gradeText: TextView = findViewById(R.id.gradeText)
        yearText.visibility = View.GONE
        gradeText.visibility = View.GONE

        val nextSHS: Button = findViewById(R.id.enrollStrandContinueBtn)
        strandSpinner = findViewById(R.id.strandSpinner)

        database = DatabaseHelper(this)
        fullName = findViewById(R.id.fullNameInput)
        password = findViewById(R.id.enrollPasswordInput)
        email = findViewById(R.id.enrollEmailInput)

        val collegeBtn: Button = findViewById(R.id.collegeEnrollBtn)
        val nextCollege: Button = findViewById(R.id.enrollCourseContinueBtn)
        nextCollege.visibility = View.GONE
        courseSpinner = findViewById(R.id.courseSpinner)
        courseSpinner.visibility = View.GONE

        val courseAdapter = ArrayAdapter.createFromResource(this, R.array.course, android.R.layout.simple_spinner_item)
        courseAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        courseSpinner.adapter = courseAdapter

        val strandAdapter = ArrayAdapter.createFromResource(this, R.array.strand, android.R.layout.simple_spinner_item)
        strandAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        strandSpinner.adapter = strandAdapter

        yearSpinner = findViewById(R.id.yearSpinner)

        val yearAdapter = ArrayAdapter.createFromResource(this, R.array.year, android.R.layout.simple_spinner_item)
        yearAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        yearSpinner.adapter = yearAdapter
        yearSpinner.visibility = View.GONE

        gradeSpinner = findViewById(R.id.gradeSpinner)

        val gradeAdapter = ArrayAdapter.createFromResource(this, R.array.grade, android.R.layout.simple_spinner_item)
        gradeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        gradeSpinner.adapter = gradeAdapter

        collegeBtn.setOnClickListener {
            nextCollege.visibility = View.VISIBLE
            courseSpinner.visibility = View.VISIBLE
            courseText.visibility = View.VISIBLE
            yearText.visibility = View.VISIBLE
            yearSpinner.visibility = View.VISIBLE

            nextSHS.visibility = View.GONE
            strandText.visibility = View.GONE
            gradeText.visibility = View.GONE
            strandSpinner.visibility = View.GONE
            gradeSpinner.visibility = View.GONE
            strandSpinner.setSelection(0)
            gradeSpinner.setSelection(0)

            val name = fullName.text.toString()
            val email = email.text.toString()
            val password = password.text.toString()

            nextCollege.setOnClickListener {
                val selectedCourse = courseSpinner.selectedItem.toString()
                val selectYear = yearSpinner.selectedItem.toString()
                if(name.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty() && selectedCourse.isNotEmpty() && selectYear.isNotEmpty()){
                    signUp(selectedCourse, selectYear)
                    val a = Intent(this, MainActivity::class.java)
                    a.putExtra("USERNAME", name)
                    a.putExtra("SPECIALTY", selectedCourse)
                    a.putExtra("YEAR_GRADE", selectYear)
                    startActivity(a)
                }

                else{
                    Toast.makeText(this, "Please make an Input", Toast.LENGTH_SHORT).show()
                }
            }
        }

        val seniorHighBtn: Button = findViewById(R.id.shsEnrollBtn)
        nextSHS.visibility = View.GONE
        strandSpinner.visibility = View.GONE
        gradeSpinner.visibility = View.GONE

        seniorHighBtn.setOnClickListener {
            nextCollege.visibility = View.GONE
            courseSpinner.visibility = View.GONE
            yearSpinner.visibility = View.GONE
            courseText.visibility = View.GONE
            yearText.visibility = View.GONE
            yearSpinner.setSelection(0)
            courseSpinner.setSelection(0)

            nextSHS.visibility = View.VISIBLE
            strandSpinner.visibility = View.VISIBLE
            gradeSpinner.visibility = View.VISIBLE
            strandText.visibility = View.VISIBLE
            gradeText.visibility = View.VISIBLE

            val name = fullName.text.toString()
            val email = email.text.toString()
            val password = password.text.toString()

            nextSHS.setOnClickListener {
                val selectedStrand = strandSpinner.selectedItem.toString()
                val selectGrade = gradeSpinner.selectedItem.toString()
                if(name.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty() && selectedStrand.isNotEmpty() && selectGrade.isNotEmpty()){
                    signUp(selectedStrand, selectGrade)
                    val a = Intent(this, MainActivity::class.java)
                    a.putExtra("USERNAME", name)
                    a.putExtra("SPECIALTY", selectedStrand)
                    a.putExtra("YEAR_GRADE", selectGrade)
                    startActivity(a)
                }

                else{
                    Toast.makeText(this, "Please make an Input", Toast.LENGTH_SHORT).show()
                }

            }

        }

        val backText = findViewById<TextView>(R.id.enrollback)
        backText.setOnClickListener {
            finish()
        }
    }

    private fun signUp(specialty: String, grade: String){
        val name = fullName.text.toString()
        val email = email.text.toString()
        val password = password.text.toString()


            database.addUser(name, email, password, specialty, grade)
            Toast.makeText(this,"User Added Successfully", Toast.LENGTH_SHORT).show()
            finish()
    }

}