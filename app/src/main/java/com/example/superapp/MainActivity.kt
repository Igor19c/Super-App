package com.example.superapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.counter.MainActivityTest
import com.example.quiz_game.QuizMainActivity
import com.example.superapp.databinding.ActivityMainBinding
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        val quizButton = findViewById<Button>(R.id.quizButton)
        val counterButton = findViewById<Button>(R.id.counterButton)

        binding.quizButton.setOnClickListener {
            val intent = Intent(this, QuizMainActivity::class.java)
            startActivity(intent)
        }

        binding.counterButton.setOnClickListener {
            val intent = Intent(this, MainActivityTest::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}