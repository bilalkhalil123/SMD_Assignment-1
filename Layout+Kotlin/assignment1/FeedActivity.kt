package com.example.assignment1

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class FeedActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_feed)
        
        // Hide the action bar for a cleaner look
        supportActionBar?.hide()
        
        // Set up navigation to profile page (via heart icon for now)
        val heartIcon = findViewById<ImageView>(R.id.heart_icon)
        heartIcon.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }
}

