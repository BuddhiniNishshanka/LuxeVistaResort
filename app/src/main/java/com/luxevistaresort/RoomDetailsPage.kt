package com.luxevistaresort

import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RoomDetailsPage : AppCompatActivity() {

    lateinit var db: DatabaseHelper

    lateinit var roomTypeSelected: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_room_details_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var imgRoom = findViewById<ImageView>(R.id.imgRoom)
        var textRoomTitle = findViewById<TextView>(R.id.textRoomTitle)
        var textRoomDescription = findViewById<TextView>(R.id.textRoomDescription)
        var btnBookNow = findViewById<Button>(R.id.btnBookNow)

        db = DatabaseHelper(this)

        val roomType = intent.getStringExtra("roomType")
        roomTypeSelected = roomType ?: "Room"

        when (roomTypeSelected) {
            "Deluxe Room" -> {
                imgRoom.setImageResource(R.drawable.deluxe_room)
                textRoomTitle.text = "Deluxe Room"
                textRoomDescription.text = "Enjoy a luxurious stay with modern amenities. Price: $120 per night."
            }
            "Suite Room" -> {
                imgRoom.setImageResource(R.drawable.suite_room)
                textRoomTitle.text = "Suite Room"
                textRoomDescription.text = "Our Suites offer spacious living with premium comfort. Price: $200 per night."
            }
            "Family Room" -> {
                imgRoom.setImageResource(R.drawable.family_room)
                textRoomTitle.text = "Family Room"
                textRoomDescription.text = "Perfect for families with multiple beds and facilities. Price: $180 per night."
            }
        }

        btnBookNow.setOnClickListener {
            val checkIn = "01/12/2025"   // Sample check-in date
            val checkOut = "03/12/2025"  // Sample check-out date

            val success = db.insertRoomBooking(roomTypeSelected, checkIn, checkOut)
            if (success) {
                Toast.makeText(this, "Room Booked Successfully!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, HomePage::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Booking Failed!", Toast.LENGTH_SHORT).show()
            }
        }

    }
}