package com.example.feedback2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Initialize Firebase Auth
        auth = FirebaseAuth.getInstance()

        // UI Elements
        val unameLogin = findViewById<EditText>(R.id.uname_login)
        val pwdLogin = findViewById<EditText>(R.id.pwd_login)
        val loginBtn = findViewById<Button>(R.id.login_btn)
        val dontHaveLo = findViewById<TextView>(R.id.dontHavelo)

        // Login button click
        loginBtn.setOnClickListener {
            val email = unameLogin.text.toString().trim()
            val password = pwdLogin.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill in all details", Toast.LENGTH_SHORT).show()
            } else {
                login(email, password)
            }
        }

        // Navigate to Register
        dontHaveLo.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun login(email: String, password: String) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    val user = auth.currentUser
                    Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show()
                    updateUi(user)
                } else {
                    Toast.makeText(
                        this,
                        "Login failed. Please check your credentials or create an account.",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }

    private fun updateUi(user: FirebaseUser?) {
        if (user != null) {
            // Navigate to FeedbackActivity instead of MainActivity if needed
            val intent = Intent(this, FeedbackActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    override fun onStart() {
        super.onStart()
        // Auto-login if user is already signed in
        val currentUser = auth.currentUser
        if (currentUser != null) {
            val intent = Intent(this, FeedbackActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
