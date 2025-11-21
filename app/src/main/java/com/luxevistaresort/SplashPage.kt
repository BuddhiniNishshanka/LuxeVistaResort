package com.luxevistaresort

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashPage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.page_splash)

        // Handler to delay 3 seconds then open LoginPage
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this@SplashPage, LoginPage::class.java)
            startActivity(intent)
            finish()
        }, 3000) // 3 seconds
    }

}