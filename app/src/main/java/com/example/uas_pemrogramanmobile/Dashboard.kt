package com.example.uas_pemrogramanmobile

import android.content.Intent
import android.os.Bundle
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class Dashboard : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // EditText Search (memunculkan keyboard otomatis saat klik)
        val etSearch = findViewById<EditText>(R.id.etSearch)
        etSearch.setOnFocusChangeListener { v, hasFocus ->
            if (hasFocus) {
                val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                imm.showSoftInput(v, InputMethodManager.SHOW_IMPLICIT)
            }
        }

        // Troli
        findViewById<ImageView>(R.id.icCart).setOnClickListener {
            val intent = Intent(this, Troli::class.java)
            startActivity(intent)
        }

        // --- PENTING: ID PRODUK INI HARUS SESUAI DENGAN ID DOKUMEN DI FIREBASE FIRESTORE ANDA ---
        // Jika Anda belum punya semua produk di Firebase, buat dulu dokumennya dan dapatkan ID-nya.
        // Untuk percobaan awal, Anda bisa fokus pada satu produk dulu (misal produk5/celana jeans)

        // Produk 1: Kemeja Pria
        findViewById<ImageView>(R.id.produk1).setOnClickListener {
            val intent = Intent(this, ProductDetail::class.java)
            intent.putExtra("product_id", "9G8IXbN55jQG4M4nJX3L") // GANTI DENGAN ID ASLI DARI FIREBASE
            startActivity(intent)
        }

        // Produk 2: Topi Baseball
        findViewById<ImageView>(R.id.produk2).setOnClickListener {
            val intent = Intent(this, ProductDetail::class.java)
            intent.putExtra("product_id", "eZSQwSfdNbTBO6fCjt4v") // GANTI DENGAN ID ASLI DARI FIREBASE
            startActivity(intent)
        }

        // Produk 3: Kacamata Hitam
        findViewById<ImageView>(R.id.produk3).setOnClickListener {
            val intent = Intent(this, ProductDetail::class.java)
            intent.putExtra("product_id", "RDG1uUJvvSlxh6eqwH0t") // GANTI DENGAN ID ASLI DARI FIREBASE
            startActivity(intent)
        }

        // Produk 4: Crimson Belle Dress
        findViewById<ImageView>(R.id.produk4).setOnClickListener {
            val intent = Intent(this, ProductDetail::class.java)
            intent.putExtra("product_id", "GjGwUfePKIyZeEjqLxKQ") // GANTI DENGAN ID ASLI DARI FIREBASE
            startActivity(intent)
        }

        // Produk 5: Celana Jeans Pendek (Ini contoh ID yang Anda berikan: 7PDQHDCKHCq8kmM5DVlQ)
        findViewById<ImageView>(R.id.produk5).setOnClickListener {
            val intent = Intent(this, ProductDetail::class.java)
            intent.putExtra("product_id", "7PDQHDCKHCq8kmM5DVlQ") // GANTI DENGAN ID ASLI DARI FIREBASE
            startActivity(intent)
        }

        // Produk 6: Romper Putih
        findViewById<ImageView>(R.id.produk6).setOnClickListener {
            val intent = Intent(this, ProductDetail::class.java)
            intent.putExtra("product_id", "V6QmfVmgXYk50tuyzACS") // GANTI DENGAN ID ASLI DARI FIREBASE
            startActivity(intent)
        }

        // Produk 7: Topi Motif
        findViewById<ImageView>(R.id.produk7).setOnClickListener {
            val intent = Intent(this, ProductDetail::class.java)
            intent.putExtra("product_id", "blw1rcGh0kssujq6uFsf") // GANTI DENGAN ID ASLI DARI FIREBASE
            startActivity(intent)
        }

        // Produk 8: Kacamata (yang bukan hitam, mungkin bening/minus)
        findViewById<ImageView>(R.id.produk8).setOnClickListener {
            val intent = Intent(this, ProductDetail::class.java)
            intent.putExtra("product_id", "VFX5ofLwW7jz7mYDance") // GANTI DENGAN ID ASLI DARI FIREBASE
            startActivity(intent)
        }

        // Produk 9: Rok Mini
        findViewById<ImageView>(R.id.produk9).setOnClickListener {
            val intent = Intent(this, ProductDetail::class.java)
            intent.putExtra("product_id", "02gCOArK7rf3N89Yi3Ry") // GANTI DENGAN ID ASLI DARI FIREBASE
            startActivity(intent)
        }

        // Produk 10: Classic Work Shirt
        findViewById<ImageView>(R.id.produk10).setOnClickListener {
            val intent = Intent(this, ProductDetail::class.java)
            intent.putExtra("product_id", "Mm2kVATSBknhPd7jiaET") // GANTI DENGAN ID ASLI DARI FIREBASE
            startActivity(intent)
        }

        // Navigasi bawah: Chat (ID: bottomchat)
        findViewById<ImageView>(R.id.bottomchat).setOnClickListener {
            val intent = Intent(this, ChatListActivity::class.java)
            startActivity(intent)
        }

        // Navigasi bawah: Chat (ID: bottomakun)
        findViewById<ImageView>(R.id.bottomakun).setOnClickListener {
            val intent = Intent(this, Akun::class.java)
            startActivity(intent)
        }

        // Navigasi bawah: Chat (ID: bottomwishlist)
        findViewById<ImageView>(R.id.botomwishlist).setOnClickListener {
            val intent = Intent(this, WishList::class.java)
            startActivity(intent)
        }

        // Navigasi bawah: Chat (ID: bottomtry)
        findViewById<ImageView>(R.id.Bottomtry).setOnClickListener {
            val intent = Intent(this, TryOn::class.java)
            startActivity(intent)
        }

    }

    // Pastikan fungsi onNavClicked juga ada jika Anda menggunakannya
    // Jika tidak digunakan atau hanya sebagai placeholder, Anda bisa hapus atau biarkan kosong.
    // Jika Anda ingin mengimplementasikan logika navigasi di sini, Anda bisa menggunakan switch/when
    // untuk mengidentifikasi ikon mana yang diklik.
    fun onNavClicked(view: android.view.View) {
        // Contoh: Jika ada lebih dari satu item yang menggunakan onClick="onNavClicked"
        when (view.id) {
            // R.id.bottomhome -> { /* Intent ke Home Activity */ }
            R.id.bottomchat -> {
                val intent = Intent(this, ChatListActivity::class.java)
                startActivity(intent)
            }

            R.id.bottomakun -> {
                val intent = Intent(this, Akun::class.java)
                startActivity(intent)
            }

            R.id.botomwishlist -> {
                val intent = Intent(this, WishList::class.java)
                startActivity(intent)
            }
            // R.id.bottomtryon -> { /* Intent ke TryOn Activity */ }
            // R.id.bottomwishlist -> { /* Intent ke Wishlist Activity */ }
            // R.id.bottomakun -> { /* Intent ke Akun Activity */ }
        }
    }
}