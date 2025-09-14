package com.example.assignment1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class YouActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_you)
        
        // Hide the action bar for a cleaner look
        supportActionBar?.hide()
    }
}
