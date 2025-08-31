package com.example.day28app

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.FrameLayout
import com.example.day28app.R
import com.example.day28app.ui.login.LoginFragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val but1 = findViewById<Button>(R.id.But1)
        val but2 = findViewById<Button>(R.id.But2)
        val but3 = findViewById<Button>(R.id.But3)
        val frame = findViewById<FrameLayout>(R.id.frame)

        but1.setOnClickListener {
            supportFragmentManager.beginTransaction()
                .replace(R.id.frame, LoginFragment())
                .commit()
        }
        but2.setOnClickListener {
            supportFragmentManager.beginTransaction()
                .replace(R.id.frame, but1())
                .commit()
        }
        but3.setOnClickListener {
            supportFragmentManager.beginTransaction()
                .replace(R.id.frame, but2())
                .commit()
        }




    }




}