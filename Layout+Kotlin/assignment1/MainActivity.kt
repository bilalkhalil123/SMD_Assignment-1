package com.example.assignment1

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        
        // Hide the action bar for a cleaner look
        supportActionBar?.hide()
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        // Set up navigation from login page
        try {
            // Login button -> SimpleLoginActivity (Note: login_button is a TextView, not Button)
            val loginButton = findViewById<TextView>(R.id.login_button)
            loginButton?.setOnClickListener {
                val intent = Intent(this, SimpleLoginActivity::class.java)
                startActivity(intent)
            }
            
            // Signup text -> SignupActivity
            val signupText = findViewById<TextView>(R.id.signup_text)
            signupText?.setOnClickListener {
                val intent = Intent(this, SignupActivity::class.java)
                startActivity(intent)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
        }
    }
}