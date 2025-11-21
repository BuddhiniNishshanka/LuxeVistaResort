package com.luxevistaresort

import android.os.Bundle
import android.content.Intent
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HomePage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var btnBookRoom = findViewById<Button>(R.id.btnBookRoom)
        var btnReserveService = findViewById<Button>(R.id.btnReserveService)
        var btnMyBookings = findViewById<Button>(R.id.btnMyBookings)
        var btnProfile = findViewById<Button>(R.id.btnProfile)
        var btnLogout = findViewById<Button>(R.id.btnLogout)

        btnBookRoom.setOnClickListener {
            val intent = Intent(this, BookRoomPage::class.java)
            startActivity(intent)
        }

        btnReserveService.setOnClickListener {
            val intent = Intent(this, ReserveServicePage::class.java)
            startActivity(intent)
        }

        btnMyBookings.setOnClickListener {
            val intent = Intent(this, MyBookingsPage::class.java)
            startActivity(intent)
        }

        btnProfile.setOnClickListener {
            val intent = Intent(this, ProfilePage::class.java)
            startActivity(intent)
        }

        btnLogout.setOnClickListener {
            val intent = Intent(this, LoginPage::class.java)
            startActivity(intent)
            finish()
        }

    }
}