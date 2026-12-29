package com.example.uniket_app

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.provider.ContactsContract.Data
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.constraintlayout.widget.ConstraintSet.Constraint
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.get
import androidx.core.view.indices
import androidx.core.view.isGone
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.Recycler
import com.example.uniket_app.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var bind: ActivityMainBinding
    private lateinit var data: DatabaseHelper
    private lateinit var recycler: RecyclerView
    private lateinit var dataList: ArrayList<dataClass>
    private lateinit var user: MutableList<String>
    private lateinit var userID: MutableList<String>
    private lateinit var ticketNum: MutableList<String>
    private lateinit var ticketType: MutableList<String>
    private lateinit var timeAndDate: String


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        bind=ActivityMainBinding.inflate(layoutInflater)
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val studentButton = findViewById<Button>(R.id.studentBtn)
        val enrollButton = findViewById<Button>(R.id.enrollBtn)

        studentButton.setOnClickListener {
            val intent = Intent(this, StudentInfoAct::class.java)
            startActivity(intent)
        }

        enrollButton.setOnClickListener {
            val intent = Intent(this, Enroll_Info_Act::class.java)
            startActivity(intent)
        }

        val queueLists: ConstraintLayout = findViewById(R.id.queueLists)
        queueLists.visibility = View.GONE

        data = DatabaseHelper(this)

        recycler = findViewById(R.id.queueList)
        recycler.layoutManager = LinearLayoutManager(this)

        if(data.readTicketTotal() != 0) {
            userID = data.returnTicketForeignKeys()
            ticketNum = data.returnTicketNum()
            ticketType = data.returnTicketTypes()
            user = mutableListOf()

            for (foreignKey in userID) {
                user.add(data.returnUserName(foreignKey.toInt()))
            }

            dataList = arrayListOf()
            getData()

            val QueueBtn: Button = findViewById(R.id.queueBtn)
            QueueBtn.setOnClickListener{
                queueLists.visibility = if(queueLists.visibility == View.VISIBLE){
                    View.GONE
                }
                else{
                    View.VISIBLE
                }
            }
        }
    }

    private fun getData() {
        for (i in userID.indices){
            val timeDate = data.returnTicketTimeAndDate(ticketNum[i])
            val dataClass = dataClass(ticketType[i], ticketNum[i], userID[i], user[i], timeDate)
            dataList.add(dataClass)
        }

        recycler.adapter= adapterClass(dataList)
    }
}
