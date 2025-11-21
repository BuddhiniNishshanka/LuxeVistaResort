package com.luxevistaresort

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class BookRoomPage : AppCompatActivity() {

    lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_book_room_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var btnDeluxe = findViewById<Button>(R.id.btnDeluxeRoom)
        var btnSuite = findViewById<Button>(R.id.btnSuiteRoom)
        var btnFamily = findViewById<Button>(R.id.btnFamilyRoom)


        btnDeluxe.setOnClickListener {
            val intent = Intent(this, RoomDetailsPage::class.java)
            intent.putExtra("roomType", "Deluxe Room")
            startActivity(intent)
        }

        btnSuite.setOnClickListener {
            val intent = Intent(this, RoomDetailsPage::class.java)
            intent.putExtra("roomType", "Suite Room")
            startActivity(intent)
        }

        btnFamily.setOnClickListener {
            val intent = Intent(this, RoomDetailsPage::class.java)
            intent.putExtra("roomType", "Family Room")
            startActivity(intent)
        }


    }
}