package com.example.glamx_salon_project

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SignupActivity : AppCompatActivity() {
    private lateinit var dbHelper: DBHelper

    private lateinit var nameEditText: EditText
    private lateinit var emailEditText: EditText
    private lateinit var passwordEditText: EditText
    // Called when the activity is first created.
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        dbHelper = DBHelper(this)
        // Set the content view to the XML layout file for this activity.
        setContentView(R.layout.signup)

        nameEditText = findViewById(R.id.txtName)
        emailEditText = findViewById(R.id.txtEmail)
        passwordEditText = findViewById(R.id.txtPassword)

        val signupButton: Button = findViewById(R.id.btnSignup)
        val loginButton: Button = findViewById(R.id.btnLogin)

        loginButton.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
        signupButton.setOnClickListener {
            signupUser()
        }
    }
    private fun signupUser() {
        // Get the text input from the EditText fields.
        val name = nameEditText.text.toString().trim()
        val email = emailEditText.text.toString().trim()
        val password = passwordEditText.text.toString().trim()
        if (dbHelper.checkEmail(email)) {
            Toast.makeText(this, "User already exist", Toast.LENGTH_SHORT).show()
        } else {

            // Validate the name: only alphabets.
            if (!name.matches(Regex("^[a-zA-Z ]+\$"))) {
                nameEditText.error = "Name should contain only alphabets"
                return // Stop execution if validation fails.
            }

            // Validate the email format using a common regex pattern.
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                emailEditText.error = "Enter a valid email address"
                return // Stop execution if validation fails.
            }
            if (password.length < 8) {
                passwordEditText.error = "Password must be at least 8 characters long"
                return // Stop execution if validation fails.
            }

            saveUserDetailsToDatabase(name, email, password)

            // Display a success message.
            Toast.makeText(this, "Signup successful! Redirecting to login...", Toast.LENGTH_LONG)
                .show()

            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun saveUserDetailsToDatabase(name: String, email: String, password: String) {
         dbHelper.insertUser(name, email, password) // Password should be hashed before saving!
    }

}