package com.example.assignment1

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SimpleLoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_simple_login)
        
        // Hide the action bar for a cleaner look
        supportActionBar?.hide()
        
        // Set up navigation from simple login page
        // Login button -> FeedActivity (Note: login_button is a TextView, not Button)
        val loginButton = findViewById<TextView>(R.id.login_button)
        loginButton.setOnClickListener {
            val intent = Intent(this, FeedActivity::class.java)
            startActivity(intent)
            finish() // Close login activity so user can't go back
        }
        
        // Set up navigation to signup page
        val signupText = findViewById<TextView>(R.id.signup_text)
        signupText.setOnClickListener {
            val intent = Intent(this, SignupActivity::class.java)
            startActivity(intent)
        }
    }
}
