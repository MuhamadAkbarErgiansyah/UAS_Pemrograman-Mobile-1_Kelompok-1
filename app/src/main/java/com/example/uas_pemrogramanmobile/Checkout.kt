package com.example.uas_pemrogramanmobile
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button

class Checkout : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_checkout2) // Pastikan ini menunjuk ke layout Checkout Anda

        // Apply insets to the main view
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main2)) { v, insets -> // Pastikan ID ini sesuai dengan root layout Anda
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Temukan ImageView tombol "Bayar Sekarang"
        val tombolBayar = findViewById<Button>(R.id.tombolBayarImage)

        // Set OnClickListener untuk tombol "Bayar Sekarang"
        tombolBayar.setOnClickListener {
            showPaymentSuccessDialog()
        }

        // Optional: Implementasi tombol kembali
        val backButton = findViewById<ImageView>(R.id.backButton)
        backButton.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun showPaymentSuccessDialog() {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_payment_success, null)

        val builder = AlertDialog.Builder(this)
        builder.setView(dialogView)

        val dialog = builder.create()

        // Penting: Hapus background default dialog agar sudut membulat dari custom background terlihat
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        // Opsional: Untuk mencegah dialog tertutup saat mengklik di luar area dialog
        dialog.setCancelable(false)
        dialog.setCanceledOnTouchOutside(false)

        dialog.show()

        // Opsional: Otomatis tutup dialog setelah beberapa detik atau tambahkan tombol OK di dialog_payment_success.xml
        // Misalnya, tutup setelah 2 detik:
        // Handler(Looper.getMainLooper()).postDelayed({
        //     dialog.dismiss()
        // }, 2000)
    }
}