package com.example.glamx_salon_project

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class forgetPasswordActivity : AppCompatActivity() {

    private lateinit var dbHelper: DBHelper
    private lateinit var txtemail: EditText
    private lateinit var txtpass: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.forgetpassword_activity)

        dbHelper = DBHelper(this)

        txtemail = findViewById(R.id.txtEmail)
        txtpass = findViewById(R.id.txtPassword)
        val signupButton: Button = findViewById(R.id.btnSignup)
        val resetButton: Button = findViewById(R.id.btnReset)

        resetButton.setOnClickListener {
            val email = txtemail.text.toString().trim()
            val password = txtpass.text.toString().trim()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                if (dbHelper.updateUser(email, password)) {
                    Toast.makeText(this, "Password reset successfully", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this, "Error resetting password. Try again later.", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please enter both email and new password", Toast.LENGTH_SHORT).show()
            }
        }

        signupButton.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }
    }
}
