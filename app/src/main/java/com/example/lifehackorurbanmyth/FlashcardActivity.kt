package com.example.lifehackorurbanmyth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class FlashcardActivity : AppCompatActivity() {

    private val questions = listOf(
        Triple("Drinking water can cure a headache.", true, "Dehydration is a common cause of headaches!"),
        Triple("You should wait 30 minutes after eating before swimming.", false, "This is an urban myth with no scientific backing."),
        Triple("Reading in dim light damages your eyes.", false, "It causes strain but no permanent damage."),
        Triple("Honey never expires.", true, "Archaeologists found 3000-year-old honey still edible!"),
        Triple("You only use 10% of your brain.", false, "We use virtually all parts of our brain.")
    )

    private var currentIndex = 0
    private var score = 0
    private var answered = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_flashcard)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvQuestion = findViewById<TextView>(R.id.tvQuestion)
        val btnHack = findViewById<Button>(R.id.btnHack)
        val btnMyth = findViewById<Button>(R.id.btnMyth)
        val tvFeedback = findViewById<TextView>(R.id.tvfeedback)
        val btnNext = findViewById<Button>(R.id.btnNext)

        loadQuestion(tvQuestion)

        btnHack.setOnClickListener {
            if (!answered) {
                answered = true
                if (questions[currentIndex].second == true) {
                    score++
                    tvFeedback.text = "Correct! That's a real time-saver!"
                } else {
                    tvFeedback.text = "Wrong! That's just an urban myth."
                }
            }
        }

        btnMyth.setOnClickListener {
            if (!answered) {
                answered = true
                if (questions[currentIndex].second == false) {
                    score++
                    tvFeedback.text = "Correct! That's just an urban myth."
                } else {
                    tvFeedback.text = "Wrong! That's a real life hack!"
                }
            }
        }

        btnNext.setOnClickListener {
            if (currentIndex < questions.size - 1) {
                currentIndex++
                answered = false
                tvFeedback.text = ""
                loadQuestion(tvQuestion)
            } else {
                val intent = Intent(this, ScoreActivity::class.java)
                intent.putExtra("SCORE", score)
                intent.putExtra("TOTAL", questions.size)
                startActivity(intent)
            }
        }
    }

    private fun loadQuestion(tvQuestion: TextView) {
        tvQuestion.text = questions[currentIndex].first
    }
}




















































