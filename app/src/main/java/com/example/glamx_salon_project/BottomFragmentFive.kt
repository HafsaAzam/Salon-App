package com.example.glamx_salon_project

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.*
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class BottomFragmentFive : Fragment() {
    private lateinit var whatsapp: TextView
    private lateinit var instagram: TextView
    private lateinit var facebook: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.bottom_fragment_five, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        whatsapp = view.findViewById(R.id.txtWhatsapp)
        instagram = view.findViewById(R.id.txtInsta)
        facebook = view.findViewById(R.id.txtFacebook)

        whatsapp.setOnClickListener {
            openWhatsApp()
        }

        instagram.setOnClickListener {
            openInstagram()
        }

        facebook.setOnClickListener {
            openFacebook()
        }
    }

    private fun openWhatsApp() {
            val url = "https://whatsapp.com/channel/0029Va7UYJAFcow5d2e7FZ3v" // Format: country code + number, e.g., 15551234567
            try {
                val intent = Intent(Intent.ACTION_VIEW)
                intent.data = Uri.parse(url)
                intent.setPackage("com.whatsapp")
                startActivity(intent)
            } catch (e: ActivityNotFoundException) {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }
    }
    private fun openInstagram() {
        val url = "https://www.instagram.com/salon_divine33?igsh=MTQ0a3ZpczMwb2M1Zg=="
        try {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse(url)
            intent.setPackage("com.instagram.android")
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }
    }
    private fun openFacebook() {
        val url = "https://www.facebook.com/share/1HbiUawJeZ/"
        try {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse(url)
            intent.setPackage("com.facebook.katana")
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }
    }
}
