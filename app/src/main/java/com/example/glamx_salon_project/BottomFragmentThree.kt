package com.example.glamx_salon_project

import android.os.Bundle
import android.view.*
import android.widget.ListView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.floatingactionbutton.FloatingActionButton

class BottomFragmentThree : Fragment() {
    private lateinit var dbHelper: DBHelper
    private lateinit var listView: ListView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.bottom_fragment_three, container, false)

        val btnAddReview = view.findViewById<FloatingActionButton>(R.id.btnAddReview)
        btnAddReview.setOnClickListener {
            replaceFragment(AddReviewFragment())
        }

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        try {
            dbHelper = DBHelper(requireContext())
            listView = view.findViewById(R.id.listViewReviews)

            val reviews = dbHelper.getAllReviews()
            val adapter = ReviewAdapter(requireContext(), reviews)
            listView.adapter = adapter

        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(requireContext(), "Error: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        val transaction = parentFragmentManager.beginTransaction()
        transaction.replace(R.id.fragment_container, fragment)
        transaction.addToBackStack(null)
        transaction.commit()
    }
}