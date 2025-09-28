package com.example.pokemon

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Automatically navigate to LoginActivity
        val intent = Intent(this, HomePage::class.java)
        startActivity(intent)

        // Close MainActivity to prevent the user from going back to it
        finish()
    }
}
