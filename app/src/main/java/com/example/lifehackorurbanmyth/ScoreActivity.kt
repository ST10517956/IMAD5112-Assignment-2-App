package com.example.lifehackorurbanmyth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ScoreActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_score)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvScore = findViewById<TextView>(R.id.tvscore)
        val tvScoreFeedback = findViewById<TextView>(R.id.tvscorefeedback)
        val btnReview = findViewById<Button>(R.id.btnReview)
        val btnPlayAgain = findViewById<Button>(R.id.btnPlayAgain)

        // Get score passed from FlashcardActivity
        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 5)

        tvScore.text = "$score/$total"

        // Personalised feedback based on score
        tvScoreFeedback.text = if (score >= 4) {
            "Master Hacker! You really know your stuff!"
        } else if (score >= 2) {
            "Not bad! Keep learning!"
        } else {
            "Stay Safe Online! You need more practice!"
        }

        // Review button goes back to flashcard
        btnReview.setOnClickListener {
            val intent = Intent(this, FlashcardActivity::class.java)
            startActivity(intent)
        }

        // Play again goes back to welcome screen
        btnPlayAgain.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}




















































































