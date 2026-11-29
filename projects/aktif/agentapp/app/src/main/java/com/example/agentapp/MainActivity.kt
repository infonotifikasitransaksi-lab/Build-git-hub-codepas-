package com.example.agentapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(TextView(this).apply {
            text = "AgentApp\n\nProyek dibuat oleh AI Software Engineering Studio."
            textSize = 20f
            setPadding(48, 48, 48, 48)
        })
    }
}
