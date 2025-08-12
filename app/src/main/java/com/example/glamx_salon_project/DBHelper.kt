package com.example.glamx_salon_project

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log

class DBHelper(context: Context) : SQLiteOpenHelper(context, "SignupDB.db", null, 3) {

    override fun onCreate(db: SQLiteDatabase) {
        // Create Users table with BLOB for profile image
        db.execSQL(
            """
            CREATE TABLE Users (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT,
                email TEXT,
                password TEXT,
                profile_image BLOB
            )
            """.trimIndent()
        )

        // Create Appointment table
        db.execSQL(
            """
            CREATE TABLE Appointment (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT,
                email TEXT,
                contact TEXT,
                services TEXT,
                date TEXT,
                time TEXT
            )
            """.trimIndent()
        )
        db.execSQL(
            """
            CREATE TABLE Review (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT,
                review TEXT,
                image BLOB
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // Drop tables and recreate them (destructive upgrade)
        db.execSQL("DROP TABLE IF EXISTS Users")
        db.execSQL("DROP TABLE IF EXISTS Appointment")
        db.execSQL("DROP TABLE IF EXISTS Review")

        onCreate(db)
    }

    // ─────── USERS ───────

    fun insertUser(name: String, email: String, password: String, profileImage: ByteArray? = null): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("name", name)
            put("email", email)
            put("password", password)
            profileImage?.let { put("profile_image", it) }
        }
        return db.insert("Users", null, values) != -1L
    }

    fun checkUser(email: String, password: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM Users WHERE email = ? AND password = ?", arrayOf(email, password))
        val exists = cursor.count > 0
        cursor.close()
        return exists
    }

    fun checkEmail(email: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM Users WHERE email = ?", arrayOf(email))
        val exists = cursor.count > 0
        cursor.close()
        return exists
    }

    fun updateUser(email: String, password: String): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("password", password)
        }
        return db.update("Users", values, "email = ?", arrayOf(email)) > 0
    }

    fun getNameByEmail(email: String): String? {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT name FROM Users WHERE email = ?", arrayOf(email))
        val name = if (cursor.moveToFirst()) cursor.getString(cursor.getColumnIndexOrThrow("name")) else null
        cursor.close()
        return name
    }

    fun updateProfileImage(email: String, image: ByteArray): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("profile_image", image)
        }
        return db.update("Users", values, "email = ?", arrayOf(email)) > 0
    }

    fun getProfileImage(email: String): ByteArray? {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT profile_image FROM Users WHERE email = ?", arrayOf(email))
        val image = if (cursor.moveToFirst()) cursor.getBlob(cursor.getColumnIndexOrThrow("profile_image")) else null
        cursor.close()
        return image
    }

    // ─────── APPOINTMENTS ───────

    fun insertAppointment(name: String, email: String, contact: String, services: String, date: String, time: String): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("name", name)
            put("email", email)
            put("contact", contact)
            put("services", services)
            put("date", date)
            put("time", time)
        }
        return db.insert("Appointment", null, values) != -1L
    }

    fun getAppointmentsByEmail(email: String): List<Appointment> {
        val appointments = mutableListOf<Appointment>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM Appointment WHERE email = ?", arrayOf(email))

        if (cursor.moveToFirst()) {
            do {
                val name = cursor.getString(cursor.getColumnIndexOrThrow("name"))
                val contact = cursor.getString(cursor.getColumnIndexOrThrow("contact"))
                val services = cursor.getString(cursor.getColumnIndexOrThrow("services"))
                val date = cursor.getString(cursor.getColumnIndexOrThrow("date"))
                val time = cursor.getString(cursor.getColumnIndexOrThrow("time"))

                appointments.add(
                    Appointment(name,services,email,contact,date,time)
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        return appointments
    }

    // ─────── REVIEWS ───────

    fun insertReviews(name: String, review: String, image: ByteArray? = null): Boolean {
        return try {
            val db = writableDatabase
            val values = ContentValues().apply {
                put("name", name)
                put("review", review)
                image?.let { put("image", image) }
            }
            val result = db.insert("Review", null, values)
            if (result == -1L) {
                Log.e("DBHelper", "Insert failed for Review")
                false
            } else {
                true
            }
        } catch (e: Exception) {
            Log.e("DBHelper", "Exception inserting review: ${e.message}", e)
            false
        }
    }

    fun getAllReviews(): List<Review> { // Changed return type to List<Review>
        val reviews = mutableListOf<Review>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM Review", null)

        if (cursor.moveToFirst()) {
            do {
                val name = cursor.getString(cursor.getColumnIndexOrThrow("name"))
                val reviewText = cursor.getString(cursor.getColumnIndexOrThrow("review"))
                val image = cursor.getBlob(cursor.getColumnIndexOrThrow("image"))

                reviews.add(Review(name, reviewText, image)) // Create Review object
            } while (cursor.moveToNext())
        }

        cursor.close()
        return reviews
    }
}
