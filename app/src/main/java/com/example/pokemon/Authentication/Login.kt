package com.example.pokemon

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Create the main layout container
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(32, 32, 32, 32)

        // Create Username EditText
        val etUsername = EditText(this)
        etUsername.hint = "Username"
        layout.addView(etUsername)

        // Create Password EditText
        val etPassword = EditText(this)
        etPassword.hint = "Password"
        etPassword.inputType = android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
        layout.addView(etPassword)

        // Create Login Button
        val btnLogin = Button(this)
        btnLogin.text = "Login"
        btnLogin.setOnClickListener {
            val username = etUsername.text.toString()
            val password = etPassword.text.toString()

            // Check login credentials (simple example)
            if (username == "1" && password == "1") {
                val intent = Intent(this, HomePage::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Invalid Credentials", Toast.LENGTH_SHORT).show()
            }
        }

        layout.addView(btnLogin)

        // Set the layout as the content view
        setContentView(layout)
    }
}
