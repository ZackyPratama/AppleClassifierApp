package com.example.p2

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.auth.FirebaseAuth

class RegisterActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val email: EditText = findViewById(R.id.email)
        val pswd: EditText = findViewById(R.id.pswd)
        val cpswd: EditText = findViewById(R.id.cpswd)
        val btnregister: Button = findViewById(R.id.btnregister)
        val btnback: Button = findViewById(R.id.btnback)

        // Inisialisasi Firebase Auth
        auth = FirebaseAuth.getInstance()

        btnregister.setOnClickListener {
            btnregister.setOnClickListener {
                val email = email.text.toString().trim()
                val password = pswd.text.toString().trim()
                val confirmPassword = cpswd.text.toString().trim()

                if (email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(this, "Email dan Password harus diisi!", Toast.LENGTH_SHORT)
                        .show()
                    return@setOnClickListener
                }

                if (password != confirmPassword) {
                    Toast.makeText(this, "Password tidak sesuai!", Toast.LENGTH_SHORT)
                        .show()
                    return@setOnClickListener
                } else {
                    if (password.length < 6) {
                        Toast.makeText(this, "Password minimal 6 karakter!", Toast.LENGTH_SHORT)
                            .show()
                        return@setOnClickListener
                    }

                    // Proses Registrasi
                    auth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener(this) { task ->
                            if (task.isSuccessful) {
                                // Registrasi berhasil
                                Toast.makeText(this, "Registrasi Berhasil!", Toast.LENGTH_SHORT)
                                    .show()
                                val intent = Intent(this, LoginActivity::class.java)
                                startActivity(intent)
                                finish()
                            } else {
                                // Registrasi gagal
                                Toast.makeText(
                                    this,
                                    "Registrasi Gagal: ${task.exception?.message}",
                                    Toast.LENGTH_LONG
                                ).show()
                            }
                        }
                }
            }
            btnback.setOnClickListener {
                val intent = Intent(this, LoginActivity::class.java)
                startActivity(intent)
                finish()
            }
        }
    }

    private fun showsnackbar(message: String) {
        val view = this.findViewById<View>(android.R.id.content)
        val snackbar = Snackbar.make(view, message, Snackbar.LENGTH_LONG)
        snackbar.setAction("undo") {
            Toast.makeText(this, "remember to fill the blank", Toast.LENGTH_SHORT).show()
        }
        snackbar.show()
    }
}
