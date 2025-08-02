package com.example.uas_pemrogramanmobile

import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class TryOn : AppCompatActivity() { // CHANGE THIS LINE
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Pastikan nama layout ini sesuai dengan nama file XML yang Anda berikan
        setContentView(R.layout.activity_try_on)

        // Temukan tombol kembali dan atur OnClickListener-nya
        val backButton: ImageButton = findViewById(R.id.backButtonTry)
        backButton.setOnClickListener {
            // Mengakhiri activity ini dan kembali ke activity sebelumnya (Dashboard)
            finish()
        }
    }
}