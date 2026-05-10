package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        sessionManager = SessionManager(this)

        // Auto-login: jika sudah punya sesi aktif, langsung ke MainActivity
        if (sessionManager.isLoggedIn()) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }

        val etUsername    = findViewById<EditText>(R.id.etUsername)
        val etPassword    = findViewById<EditText>(R.id.etPassword)
        val btnLogin      = findViewById<Button>(R.id.btnLogin)
        val btnRegistrasi = findViewById<Button>(R.id.btnRegistrasi)

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Username dan Password tidak boleh kosong!", Toast.LENGTH_SHORT).show()
            } else {
                // Simpan sesi ke SharedPreferences
                sessionManager.saveLoginSession(username)
                Toast.makeText(this, "Login berhasil!", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }

        btnRegistrasi.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}
