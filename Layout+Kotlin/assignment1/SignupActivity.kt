package com.example.assignment1

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class SignupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)
        
        // Hide the action bar for a cleaner look
        supportActionBar?.hide()
        
        // Set up back button functionality
        val backArrow = findViewById<ImageView>(R.id.back_arrow)
        backArrow?.setOnClickListener {
            finish() // Go back to the previous activity (MainActivity with login page)
        }
    }
}

        val backArrow = findViewById<ImageView>(R.id.back_arrow)
        backArrow?.setOnClickListener {
            finish() // Go back to the previous activity (MainActivity with login page)
        }
    }
}
