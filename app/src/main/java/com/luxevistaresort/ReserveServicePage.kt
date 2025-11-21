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

class ReserveServicePage : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_reserve_service_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnSpa = findViewById<Button>(R.id.btnSpaService)
        val btnMassage = findViewById<Button>(R.id.btnMassageService)
        val btnYoga = findViewById<Button>(R.id.btnYogaService)

        btnSpa.setOnClickListener {
            val intent = Intent(this, ServiceDetailsPage::class.java)
            intent.putExtra("serviceType", "Spa Service")
            startActivity(intent)
        }

        btnMassage.setOnClickListener {
            val intent = Intent(this, ServiceDetailsPage::class.java)
            intent.putExtra("serviceType", "Massage Therapy")
            startActivity(intent)
        }

        btnYoga.setOnClickListener {
            val intent = Intent(this, ServiceDetailsPage::class.java)
            intent.putExtra("serviceType", "Yoga Session")
            startActivity(intent)
        }


    }
}