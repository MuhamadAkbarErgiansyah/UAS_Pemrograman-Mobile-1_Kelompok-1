package com.example.uas_pemrogramanmobile

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.view.animation.AnimationUtils
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity




    class SplashScreen : AppCompatActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_splash_screen)

            val logo = findViewById<ImageView>(R.id.logoImage)
            val animation = AnimationUtils.loadAnimation(this, R.anim.fade_in)
            logo.startAnimation(animation)

            Handler().postDelayed({
                startActivity(Intent(this, Login::class.java))
                finish()
            }, 3000) // 3 detik
        }
    }

