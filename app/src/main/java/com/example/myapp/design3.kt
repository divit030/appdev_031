package com.example.myapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.widget.TextView
import android.widget.Toast
import android.content.Intent
import android.net.Uri
import android.widget.ImageView
import com.bumptech.glide.Glide
import com.google.android.material.imageview.ShapeableImageView

class design3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_design3)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val targetUrl = "www.linkedin.com/in/divit-pandey-768650381"


        val urlTextView: TextView = findViewById(R.id.linkedin)



        urlTextView.setOnClickListener {
            val url = "www.linkedin.com/in/divit-pandey-768650381"
            val intent = Intent(Intent.ACTION_VIEW)


            intent.data = Uri.parse(url)


            startActivity(intent)
        }
        val imageView: ImageView = findViewById(R.id.avatar)



        Glide.with(this)
            .load(R.drawable.newimage)
            .into(imageView)

    }
    }
