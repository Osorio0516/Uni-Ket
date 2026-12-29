package com.example.uniket_app

import android.content.ContentValues
import android.content.Context
import android.database.DatabaseUtils.queryNumEntries
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import kotlin.collections.MutableList
import kotlin.collections.MutableList as MutableList1

class DatabaseHelper (private val context: Context):
SQLiteOpenHelper (context, DATABASE_STUDENT, null, DATABASE_VERSION) {
    companion object {
        private const val DATABASE_STUDENT = "StudentDatabase.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_NAME = "data"
        private const val TABLE_TICKETS="tickets"
        private const val COLUMN_ID = "id"
        private const val COLUMN_NAME = "name"
        private const val COLUMN_EMAIL = "email"
        private const val COLUMN_PASSWORD = "password"
        private const val COLUMN_SPECIALTY = "specialty"
        private const val COLUMN_YEAR_GRADE = "year_grade"
        private const val COLUMN_TICKET = "ticket"
        private const val COLUMN_TYPE_TICKET = "ticket_total"
        private const val COLUMN_TIME_AND_DATE = "time_and_date"

    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createTableQuery = ("CREATE TABLE $TABLE_NAME(" +
                "$COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_NAME TEXT, " +
                "$COLUMN_EMAIL TEXT UNIQUE, " +
                "$COLUMN_PASSWORD TEXT, "+
                "$COLUMN_SPECIALTY TEXT, "+
                "$COLUMN_YEAR_GRADE TEXT)")
        db?.execSQL(createTableQuery)

        val createTableQuery2 = ("CREATE TABLE $TABLE_TICKETS("+
                "$COLUMN_TICKET INTEGER PRIMARY KEY AUTOINCREMENT, "+
                "$COLUMN_TYPE_TICKET TEXT, " +
                "$COLUMN_ID INT, "+
                "$COLUMN_TIME_AND_DATE TEXT)")

        db?.execSQL(createTableQuery2)

    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        val dropTableQuery = "DROP TABLE IF EXISTS $TABLE_NAME"
        db?.execSQL(dropTableQuery)
        onCreate(db)
    }

    fun addTicket(user: Int, typeTicket: String){

        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_ID, user)
            put(COLUMN_TYPE_TICKET, typeTicket)
            put(COLUMN_TIME_AND_DATE, System.currentTimeMillis())
        }
        db.insert(TABLE_TICKETS, null, values)
    }

    fun readTicketTotal(): Int{
        val db = writableDatabase
        val returnValue = queryNumEntries(db, TABLE_TICKETS)
        return returnValue.toInt()
    }

    fun returnTicketTimeAndDate(ticketNum: String): String {
        val db = readableDatabase
        val cursor = db.query(TABLE_TICKETS, arrayOf(COLUMN_TIME_AND_DATE), "$COLUMN_TICKET = ?", arrayOf(ticketNum), null, null, null)

        var returnValue = ""
        if (cursor.moveToFirst()) {
            val timestamp = cursor.getLong(0) // Get the timestamp in milliseconds
            returnValue = java.text.SimpleDateFormat("MM-dd-yyyy HH:mm:ss", java.util.Locale.getDefault()).format(java.util.Date(timestamp))
        }
        cursor.close()
        return returnValue
    }

    fun addUser(name: String, email: String, password: String ,specialty: String, year_Grade: String) {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_NAME, name)
            put(COLUMN_EMAIL, email)
            put(COLUMN_PASSWORD, password)
            put(COLUMN_SPECIALTY, specialty)
            put(COLUMN_YEAR_GRADE, year_Grade)
        }
        db.insert(TABLE_NAME, null, values)
        db.close()
    }

    fun returnUserID(email: String, password: String): Int{
        val db = readableDatabase
        val selection = "$COLUMN_EMAIL = ? AND $COLUMN_PASSWORD = ?"
        val selectionArgs = arrayOf(email, password)
        val cursor = db.query(TABLE_NAME, arrayOf(COLUMN_ID), selection, selectionArgs, null, null, null)

        var returnValue = 0
        if(cursor.moveToFirst()){
            returnValue = (cursor.getInt(0))
        }

        return returnValue

    }

    fun returnUser(email: String, password:String): MutableList1 <String>{
        val db = readableDatabase
        val selection = "$COLUMN_EMAIL = ? AND $COLUMN_PASSWORD = ?"
        val selectionArgs = arrayOf(email, password)
        val cursor = db.query(TABLE_NAME, arrayOf(COLUMN_NAME, COLUMN_ID, COLUMN_SPECIALTY, COLUMN_YEAR_GRADE), selection, selectionArgs, null, null, null)

        val returnValue = mutableListOf<String>()
        if(cursor.moveToFirst()){
            returnValue.add(cursor.getString(0))
            returnValue.add(cursor.getString(1))
            returnValue.add(cursor.getString(2))
            returnValue.add(cursor.getString(3))
        }

        return returnValue
    }

    fun returnUserName(ticketForeignKey: Int): String{
        val db = readableDatabase

        val cursor = db.query(TABLE_NAME, arrayOf(COLUMN_NAME), "$COLUMN_ID = ?", arrayOf(ticketForeignKey.toString()) , null, null, null)

        var returnValue = ""
        if (cursor.moveToFirst()){
                returnValue = (cursor.getString(0))

        }

        return returnValue
    }

    fun returnTicketForeignKeys(): MutableList<String>{
        val db = readableDatabase

        val cursor = db.query(TABLE_TICKETS, arrayOf(COLUMN_ID), null, null, null, null, null)

        val returnValue = mutableListOf<String>()
        if (cursor.moveToFirst()){
            while(!cursor.isAfterLast){
                returnValue.add(cursor.getString(0))
                cursor.moveToNext()
            }
        }

        return returnValue
    }

    fun returnTicketTypes(): MutableList<String>{
        val db = readableDatabase

        val cursor = db.query(TABLE_TICKETS, arrayOf(COLUMN_TYPE_TICKET), null, null, null, null, null)

        val returnValue = mutableListOf<String>()
        if (cursor.moveToFirst()){
            while(!cursor.isAfterLast){
                returnValue.add(cursor.getString(0))
                cursor.moveToNext()
            }
        }

        return returnValue
    }

    fun returnTicketNum(): MutableList<String>{
        val db = readableDatabase

        val cursor = db.query(TABLE_TICKETS, arrayOf(COLUMN_TICKET), null, null, null, null, null)

        val returnValue = mutableListOf<String>()
        if (cursor.moveToFirst()){
            while(!cursor.isAfterLast){
                returnValue.add(cursor.getString(0))
                cursor.moveToNext()
            }
        }

        return returnValue
    }

    fun readUser(email: String, password:String): Boolean{
        val db = readableDatabase
        val selection = "$COLUMN_EMAIL = ? AND $COLUMN_PASSWORD = ?"
        val selectionArgs = arrayOf(email, password)
        val cursor = db.query(TABLE_NAME, null, selection, selectionArgs, null, null, null)
        val userExists = cursor.count > 0
        cursor.close()
        return userExists
    }

}