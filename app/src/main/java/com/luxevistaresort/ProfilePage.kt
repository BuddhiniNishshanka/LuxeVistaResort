package com.luxevistaresort

import android.os.Bundle
import android.database.Cursor
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProfilePage : AppCompatActivity() {

    lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var textName = findViewById<TextView>(R.id.textProfileName)
        var textEmail = findViewById<TextView>(R.id.textProfileEmail)

        db = DatabaseHelper(this)

        // Load the latest registered user profile (simple way)
        val dbReadable = db.readableDatabase
        val cursorUser: Cursor = dbReadable.rawQuery(
            "SELECT * FROM ${DatabaseHelper.TABLE_USER} ORDER BY ${DatabaseHelper.COLUMN_USER_ID} DESC LIMIT 1",
            null
        )

        if (cursorUser.moveToFirst()) {
            val name = cursorUser.getString(cursorUser.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_NAME))
            val email = cursorUser.getString(cursorUser.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_EMAIL))

            textName.text = "Name: $name"
            textEmail.text = "Email: $email"
        } else {
            textName.text = "Name: N/A"
            textEmail.text = "Email: N/A"
        }

        cursorUser.close()
        dbReadable.close()

    }
}