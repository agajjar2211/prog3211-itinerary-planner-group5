package com.example.itineraryplanner.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class TripsDatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "trips.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        val createTableQuery = """
            CREATE TABLE trips (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT,
                destination TEXT,
                startDate TEXT,
                endDate TEXT,
                budget INTEGER,
                people INTEGER,
                notes TEXT
            )
        """.trimIndent()

        db.execSQL(createTableQuery)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS trips")
        onCreate(db)
    }

    fun insertTrip(
        name: String,
        destination: String,
        startDate: String,
        endDate: String,
        budget: Int,
        people: Int,
        notes: String
    ) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("name", name)
            put("destination", destination)
            put("startDate", startDate)
            put("endDate", endDate)
            put("budget", budget)
            put("people", people)
            put("notes", notes)
        }
        db.insert("trips", null, values)
    }

    fun getAllTrips(): List<Trip> {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM trips ORDER BY id DESC", null)
        val result = mutableListOf<Trip>()

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow("id"))
                val name = cursor.getString(cursor.getColumnIndexOrThrow("name"))
                val destination = cursor.getString(cursor.getColumnIndexOrThrow("destination"))
                val startDate = cursor.getString(cursor.getColumnIndexOrThrow("startDate"))
                val endDate = cursor.getString(cursor.getColumnIndexOrThrow("endDate"))
                val budget = cursor.getInt(cursor.getColumnIndexOrThrow("budget"))
                val people = cursor.getInt(cursor.getColumnIndexOrThrow("people"))
                val notes = cursor.getString(cursor.getColumnIndexOrThrow("notes"))

                result.add(
                    Trip(
                        id = id,
                        name = name,
                        destination = destination,
                        startDate = startDate,
                        endDate = endDate,
                        budget = budget,
                        people = people,
                        notes = notes
                    )
                )
            } while (cursor.moveToNext())
        }

        cursor.close()
        return result
    }

    fun updateTrip(
        id: Int,
        name: String,
        destination: String,
        startDate: String,
        endDate: String,
        budget: Int,
        people: Int,
        notes: String
    ) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("name", name)
            put("destination", destination)
            put("startDate", startDate)
            put("endDate", endDate)
            put("budget", budget)
            put("people", people)
            put("notes", notes)
        }
        db.update("trips", values, "id=?", arrayOf(id.toString()))
    }

    fun deleteTrip(id: Int) {
        val db = writableDatabase
        db.delete("trips", "id=?", arrayOf(id.toString()))
    }
}
