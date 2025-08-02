package com.example.uas_pemrogramanmobile

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import okhttp3.*
import java.io.IOException
import java.util.*

class Forgot : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPhone: EditText
    private lateinit var btnSend: Button
    private lateinit var ivBack: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot)

        etEmail = findViewById(R.id.et_email)
        etPhone = findViewById(R.id.et_phone)
        btnSend = findViewById(R.id.btn_send)
        ivBack = findViewById(R.id.iv_back)

        ivBack.setOnClickListener { onBackPressed() }

        btnSend.setOnClickListener {
            val email = etEmail.text.toString().trim()

            if (isValidEmail(email)) {
                val otp = generateOTP()
                sendOtpEmail(email, otp)

                // Pindah ke halaman OTP
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("email", email)
                intent.putExtra("otp", otp)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Masukkan email yang valid!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun isValidEmail(email: String): Boolean {
        return email.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    private fun generateOTP(): String {
        val random = Random()
        return (1000 + random.nextInt(9000)).toString()
    }

    private fun sendOtpEmail(email: String, otp: String) {
        val client = OkHttpClient()
        val requestBody = FormBody.Builder()
            .add("email", email)
            .add("otp", otp)
            .build()

        val request = Request.Builder()
            .url("https://yourdomain.com/send_otp.php") // Ganti dengan URL milikmu
            .post(requestBody)
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                runOnUiThread {
                    Toast.makeText(this@Forgot, "Gagal mengirim OTP", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onResponse(call: Call, response: Response) {
                runOnUiThread {
                    Toast.makeText(this@Forgot, "OTP dikirim ke email: $email", Toast.LENGTH_LONG).show()
                }
            }
        })
    }
}