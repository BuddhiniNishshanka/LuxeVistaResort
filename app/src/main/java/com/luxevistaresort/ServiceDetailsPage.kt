package com.luxevistaresort

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ServiceDetailsPage : AppCompatActivity() {

    lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_service_details_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val textServiceTitle = findViewById<TextView>(R.id.textServiceTitle)
        val editDate = findViewById<EditText>(R.id.editServiceDate)
        val editTime = findViewById<EditText>(R.id.editServiceTime)
        val btnReserve = findViewById<Button>(R.id.btnReserveService)

        db = DatabaseHelper(this)

        val serviceType = intent.getStringExtra("serviceType") ?: "Service"
        textServiceTitle.text = serviceType

        btnReserve.setOnClickListener {
            val date = editDate.text.toString().trim()
            val time = editTime.text.toString().trim()

            if (date.isEmpty() || time.isEmpty()) {
                Toast.makeText(this, "Please enter date and time", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val success = db.insertServiceReservation(serviceType, date, time)
            if (success) {
                Toast.makeText(this, "Service Reserved Successfully!", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, HomePage::class.java))
                finish()
            } else {
                Toast.makeText(this, "Reservation Failed", Toast.LENGTH_SHORT).show()
            }
        }

    }
}