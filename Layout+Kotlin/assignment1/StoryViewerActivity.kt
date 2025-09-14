package com.example.assignment1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class StoryViewerActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_story_viewer)
        
        // Hide the action bar for a cleaner look
        supportActionBar?.hide()
    }
}
