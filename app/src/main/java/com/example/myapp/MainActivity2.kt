package com.example.myapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import com.example.myapp.databinding.ActivityMainBinding
import android.content.Intent
import android.widget.Button

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }
        val url="@drawable/unnamed"
        val nextButton: Button = findViewById(R.id.btn2)
        nextButton.setOnClickListener {
            val intent = Intent(this, design3::class.java)


            startActivity(intent)
        }
        val newButton: Button = findViewById(R.id.signup)
        newButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)


            startActivity(intent)
        }
    }
}