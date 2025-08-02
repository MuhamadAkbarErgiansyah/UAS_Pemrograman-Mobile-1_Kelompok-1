package com.example.uas_pemrogramanmobile

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.auth.api.signin.*
import com.google.android.gms.common.api.ApiException
import com.google.firebase.auth.*

class Login : AppCompatActivity() {

    private lateinit var usernameField: EditText // Corresponds to et_username in your XML, but you used "username"
    private lateinit var passwordField: EditText // Corresponds to et_password, but you used "password"
    private lateinit var loginButton: Button
    private lateinit var forgotPassword: TextView
    private lateinit var registerText: TextView
    private lateinit var googleLogin: ImageView
    private lateinit var teleponLogin: ImageView

    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var googleSignInClient: GoogleSignInClient

    private val RC_SIGN_IN = 1000

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Firebase Auth
        firebaseAuth = FirebaseAuth.getInstance()

        // Google Sign-In Config
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .build()

        googleSignInClient = GoogleSignIn.getClient(this, gso)

        // View Binding
        usernameField = findViewById(R.id.username) // Use the correct ID from your XML
        passwordField = findViewById(R.id.password) // Use the correct ID from your XML
        loginButton = findViewById(R.id.loginButton)
        forgotPassword = findViewById(R.id.forgotPassword)
        registerText = findViewById(R.id.registerText)
        googleLogin = findViewById(R.id.googleLogin)
        teleponLogin = findViewById(R.id.TeleponLogin)

        loginButton.setOnClickListener {
            loginWithEmail()
        }

        forgotPassword.setOnClickListener {
            startActivity(Intent(this, Forgot::class.java))
        }

        registerText.setOnClickListener {
            // Correctly redirects to the Register Activity
            startActivity(Intent(this, Register::class.java))
        }

        teleponLogin.setOnClickListener {
            val dialIntent = Intent(Intent.ACTION_DIAL)
            dialIntent.data = Uri.parse("tel:") // No number, just opens dialer
            startActivity(dialIntent)
        }

        googleLogin.setOnClickListener {
            signInWithGoogle()
        }
    }

    private fun loginWithEmail() {
        // Firebase Authentication typically uses email for user accounts,
        // so we'll use the "usernameField" as the email input for login.
        val email = usernameField.text.toString().trim()
        val password = passwordField.text.toString().trim()

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Harap isi email dan password", Toast.LENGTH_SHORT).show()
            return
        }

        firebaseAuth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(this, "Login berhasil!", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, Dashboard::class.java))
                    finish()
                } else {
                    Toast.makeText(this, "Login gagal: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }

    private fun signInWithGoogle() {
        val signInIntent = googleSignInClient.signInIntent
        startActivityForResult(signInIntent, RC_SIGN_IN)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == RC_SIGN_IN) {
            val task = GoogleSignIn.getSignedInAccountFromIntent(data)
            try {
                val account = task.getResult(ApiException::class.java)
                firebaseAuthWithGoogle(account.idToken!!)
            } catch (e: ApiException) {
                Toast.makeText(this, "Login Google gagal", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun firebaseAuthWithGoogle(idToken: String) {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        firebaseAuth.signInWithCredential(credential)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Toast.makeText(this, "Login Google berhasil", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, Dashboard::class.java))
                    finish()
                } else {
                    Toast.makeText(this, "Firebase auth gagal", Toast.LENGTH_SHORT).show()
                }
            }
    }
}