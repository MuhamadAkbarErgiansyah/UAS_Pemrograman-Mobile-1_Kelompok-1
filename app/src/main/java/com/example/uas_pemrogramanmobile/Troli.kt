package com.example.uas_pemrogramanmobile

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class Troli : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_troli)

        val layoutItem1 = findViewById<LinearLayout>(R.id.layoutItem1)
        val layoutItem2 = findViewById<LinearLayout>(R.id.layoutItem2)
        val layoutItem3 = findViewById<LinearLayout>(R.id.layoutItem3)
        val layoutItem4 = findViewById<LinearLayout>(R.id.layoutItem4)
        val layoutItem5 = findViewById<LinearLayout>(R.id.layoutItem5)

        val btnDelete1 = findViewById<ImageButton>(R.id.btnDelete1)
        val btnDelete2 = findViewById<ImageButton>(R.id.btnDelete2)
        val btnDelete3 = findViewById<ImageButton>(R.id.btnDelete3)
        val btnDelete4 = findViewById<ImageButton>(R.id.btnDelete4)
        val btnDelete5 = findViewById<ImageButton>(R.id.btnDelete5)

        btnDelete1.setOnClickListener { layoutItem1.visibility = View.GONE }
        btnDelete2.setOnClickListener { layoutItem2.visibility = View.GONE }
        btnDelete3.setOnClickListener { layoutItem3.visibility = View.GONE }
        btnDelete4.setOnClickListener { layoutItem4.visibility = View.GONE }
        btnDelete5.setOnClickListener { layoutItem5.visibility = View.GONE }

        // ⬇⬇⬇ Tambahan logika tombol BELI
        val btnBeli = findViewById<Button>(R.id.btnBeli)
        btnBeli.setOnClickListener {
            val intent = Intent(this@Troli, Checkout::class.java)
            startActivity(intent)
        }

    }
}
