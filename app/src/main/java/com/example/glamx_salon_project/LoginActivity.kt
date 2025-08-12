package com.example.glamx_salon_project

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Build
import android.os.Bundle
import android.view.PointerIcon
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    private lateinit var dbHelper: DBHelper

    private lateinit var txtemail: EditText
    private lateinit var txtpass: EditText
    private lateinit var checkRemember: CheckBox
    private lateinit var resetPass: TextView

    private lateinit var sharedPreferences: SharedPreferences
    private val PREF_NAME = "login_pref"
    private val KEY_EMAIL = "email"
    private val KEY_PASSWORD = "password"
    private val KEY_REMEMBER = "remember"
    private val KEY_NAME = "name"
    private val KEY_IS_LOGGED_IN = "isLoggedIn" // ✅ New key for login status

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        sharedPreferences = getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

        // ✅ If user is already logged in, skip login screen
        if (sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false)) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }

        setContentView(R.layout.login)

        txtemail = findViewById(R.id.txtEmail)
        txtpass = findViewById(R.id.txtPassword)
        checkRemember = findViewById(R.id.cbRemember)
        resetPass = findViewById(R.id.txtResetPass)

        val loginButton: Button = findViewById(R.id.btnLogin)
        val signupButton: Button = findViewById(R.id.btnSignup)

        loadPreferences()
        dbHelper = DBHelper(this)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            resetPass.setOnHoverListener { view, _ ->
                view.pointerIcon = PointerIcon.getSystemIcon(view.context, PointerIcon.TYPE_HAND)
                false
            }
        }

        resetPass.setOnClickListener {
            startActivity(Intent(this, forgetPasswordActivity::class.java))
            finish()
        }

        signupButton.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
            finish()
        }

        loginButton.setOnClickListener {
            val email = txtemail.text.toString().trim()
            val password = txtpass.text.toString().trim()
            val remember = checkRemember.isChecked

            if (email.isNotEmpty() && password.isNotEmpty()) {
                if (dbHelper.checkUser(email, password)) {
                    val name = dbHelper.getNameByEmail(email) ?: "Guest"
                    savePreferences(email, password, remember, name)
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(
                        this,
                        "Account doesn't exist. Redirecting to Signup...",
                        Toast.LENGTH_LONG
                    ).show()
                    startActivity(Intent(this, SignupActivity::class.java))
                    finish()
                }
            } else {
                Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // ✅ Save login status too
    private fun savePreferences(email: String, password: String, remember: Boolean, name: String?) {
        val editor = sharedPreferences.edit()
        editor.putString(KEY_EMAIL, email)
        editor.putString(KEY_PASSWORD, password)
        editor.putString(KEY_NAME, name)
        editor.putBoolean(KEY_REMEMBER, remember)
        editor.putBoolean(KEY_IS_LOGGED_IN, true) // ✅ Mark as logged in
        editor.apply()
    }

    private fun loadPreferences() {
        val remember = sharedPreferences.getBoolean(KEY_REMEMBER, false)
        if (remember) {
            val email = sharedPreferences.getString(KEY_EMAIL, "")
            val password = sharedPreferences.getString(KEY_PASSWORD, "")
            txtemail.setText(email)
            txtpass.setText(password)
            checkRemember.isChecked = true
        }
    }
}
