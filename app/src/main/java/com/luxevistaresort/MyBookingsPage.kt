package com.luxevistaresort

import android.os.Bundle
import android.database.Cursor
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MyBookingsPage : AppCompatActivity() {

    lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_my_bookings_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var textRoomBookings = findViewById<TextView>(R.id.textRoomBookings)
        var textServiceReservations = findViewById<TextView>(R.id.textServiceReservations)

        db = DatabaseHelper(this)

        // Load Room Bookings
        val dbReadable = db.readableDatabase
        val cursorRoom: Cursor = dbReadable.rawQuery("SELECT * FROM ${DatabaseHelper.TABLE_ROOM_BOOKING}", null)

        if (cursorRoom.moveToFirst()) {
            val builder = StringBuilder()
            do {
                val roomType = cursorRoom.getString(cursorRoom.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ROOM_TYPE))
                val checkIn = cursorRoom.getString(cursorRoom.getColumnIndexOrThrow(DatabaseHelper.COLUMN_CHECKIN_DATE))
                val checkOut = cursorRoom.getString(cursorRoom.getColumnIndexOrThrow(DatabaseHelper.COLUMN_CHECKOUT_DATE))

                builder.append("Room: $roomType\nCheck-In: $checkIn\nCheck-Out: $checkOut\n\n")
            } while (cursorRoom.moveToNext())
            textRoomBookings.text = builder.toString()
        } else {
            textRoomBookings.text = "No Room Bookings Found."
        }
        cursorRoom.close()

        // Load Service Reservations
        val cursorService: Cursor = dbReadable.rawQuery("SELECT * FROM ${DatabaseHelper.TABLE_SERVICE_RESERVATION}", null)

        if (cursorService.moveToFirst()) {
            val builder = StringBuilder()
            do {
                val serviceType = cursorService.getString(cursorService.getColumnIndexOrThrow(DatabaseHelper.COLUMN_SERVICE_TYPE))
                val serviceDate = cursorService.getString(cursorService.getColumnIndexOrThrow(DatabaseHelper.COLUMN_SERVICE_DATE))
                val serviceTime = cursorService.getString(cursorService.getColumnIndexOrThrow(DatabaseHelper.COLUMN_SERVICE_TIME))

                builder.append("Service: $serviceType\nDate: $serviceDate\nTime: $serviceTime\n\n")
            } while (cursorService.moveToNext())
            textServiceReservations.text = builder.toString()
        } else {
            textServiceReservations.text = "No Service Reservations Found."
        }
        cursorService.close()

        dbReadable.close()

    }
}