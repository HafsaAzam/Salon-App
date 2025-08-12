package com.example.glamx_salon_project

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    private lateinit var bottomNavigation: BottomNavigationView
    private lateinit var redDot: View
    private lateinit var notificationButton: ImageButton


    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()

        setContentView(R.layout.activity_main)
        bottomNavigation = findViewById(R.id.bottomNavigation)
        replaceFragment(BottomFragmentOne())

        bottomNavigation.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.bottombtn1 -> replaceFragment(BottomFragmentOne())
                R.id.bottombtn2 -> replaceFragment(BottomFragmentTwo())
                R.id.bottombtn3 -> replaceFragment(BottomFragmentThree())
                R.id.bottombtn4 -> replaceFragment(BottomFragmentFour())
                R.id.bottombtn5 -> replaceFragment(BottomFragmentFive())
            }
            true
        }
        notificationButton = findViewById(R.id.topbtn1)
        redDot = findViewById(R.id.redDot)

        notificationButton.setOnClickListener {
            redDot.visibility = View.GONE
            // Add other actions when notification is clicked
            replaceFragment(ShowAppointmentFragment())

        }
//
//        findViewById<ImageButton>(R.id.topbtn1).setOnClickListener {
//        }

        findViewById<ImageButton>(R.id.topbtn2).setOnClickListener {
            replaceFragment(ProfileFragmentTop())
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        val transaction = supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
        transaction.commit()
    }
}