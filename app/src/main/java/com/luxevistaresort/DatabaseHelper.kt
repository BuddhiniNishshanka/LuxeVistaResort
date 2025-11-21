package com.luxevistaresort

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.content.ContentValues
import android.database.Cursor

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME = "luxevista.db"
        const val DATABASE_VERSION = 1

        // User Table
        const val TABLE_USER = "user"
        const val COLUMN_USER_ID = "id"
        const val COLUMN_USER_NAME = "name"
        const val COLUMN_USER_EMAIL = "email"
        const val COLUMN_USER_PASSWORD = "password"

        // Room Booking Table
        const val TABLE_ROOM_BOOKING = "room_booking"
        const val COLUMN_BOOKING_ID = "id"
        const val COLUMN_ROOM_TYPE = "room_type"
        const val COLUMN_CHECKIN_DATE = "checkin_date"
        const val COLUMN_CHECKOUT_DATE = "checkout_date"

        // Service Reservation Table
        const val TABLE_SERVICE_RESERVATION = "service_reservation"
        const val COLUMN_SERVICE_ID = "id"
        const val COLUMN_SERVICE_TYPE = "service_type"
        const val COLUMN_SERVICE_DATE = "service_date"
        const val COLUMN_SERVICE_TIME = "service_time"

    }

    override fun onCreate(db: SQLiteDatabase) {
        val CREATE_USER_TABLE = ("CREATE TABLE " + TABLE_USER + "("
                + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_USER_NAME + " TEXT,"
                + COLUMN_USER_EMAIL + " TEXT UNIQUE,"
                + COLUMN_USER_PASSWORD + " TEXT" + ")")

        val CREATE_ROOM_BOOKING_TABLE = ("CREATE TABLE " + TABLE_ROOM_BOOKING + "("
                + COLUMN_BOOKING_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_ROOM_TYPE + " TEXT,"
                + COLUMN_CHECKIN_DATE + " TEXT,"
                + COLUMN_CHECKOUT_DATE + " TEXT" + ")")

        val CREATE_SERVICE_RESERVATION_TABLE = ("CREATE TABLE " + TABLE_SERVICE_RESERVATION + "("
                + COLUMN_SERVICE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_SERVICE_TYPE + " TEXT,"
                + COLUMN_SERVICE_DATE + " TEXT,"
                + COLUMN_SERVICE_TIME + " TEXT" + ")")

        db.execSQL(CREATE_USER_TABLE)
        db.execSQL(CREATE_ROOM_BOOKING_TABLE)
        db.execSQL(CREATE_SERVICE_RESERVATION_TABLE)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USER")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_ROOM_BOOKING")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_SERVICE_RESERVATION")
        onCreate(db)
    }

    // Insert user (Registration)
    fun insertUser(name: String, email: String, password: String): Boolean {
        val db = this.writableDatabase
        val contentValues = ContentValues()
        contentValues.put(COLUMN_USER_NAME, name)
        contentValues.put(COLUMN_USER_EMAIL, email)
        contentValues.put(COLUMN_USER_PASSWORD, password)

        val result = db.insert(TABLE_USER, null, contentValues)
        db.close()
        return result != -1L
    }


    // Check user (Login)
    fun checkUser(email: String, password: String): Boolean {
        val db = this.readableDatabase
        val query = "SELECT * FROM $TABLE_USER WHERE $COLUMN_USER_EMAIL = ? AND $COLUMN_USER_PASSWORD = ?"
        val cursor: Cursor = db.rawQuery(query, arrayOf(email, password))

        val exists = cursor.count > 0
        cursor.close()
        db.close()
        return exists
    }

    // Insert Room Booking
    fun insertRoomBooking(roomType: String, checkIn: String, checkOut: String): Boolean {
        val db = this.writableDatabase
        val contentValues = ContentValues()
        contentValues.put(COLUMN_ROOM_TYPE, roomType)
        contentValues.put(COLUMN_CHECKIN_DATE, checkIn)
        contentValues.put(COLUMN_CHECKOUT_DATE, checkOut)

        val result = db.insert(TABLE_ROOM_BOOKING, null, contentValues)
        db.close()
        return result != -1L
    }

    // Insert Service Reservation
    fun insertServiceReservation(serviceType: String, serviceDate: String, serviceTime: String): Boolean {
        val db = this.writableDatabase
        val contentValues = ContentValues()
        contentValues.put(COLUMN_SERVICE_TYPE, serviceType)
        contentValues.put(COLUMN_SERVICE_DATE, serviceDate)
        contentValues.put(COLUMN_SERVICE_TIME, serviceTime)

        val result = db.insert(TABLE_SERVICE_RESERVATION, null, contentValues)
        db.close()
        return result != -1L
    }



}