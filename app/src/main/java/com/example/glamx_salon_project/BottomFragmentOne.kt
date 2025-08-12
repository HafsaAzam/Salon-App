package com.example.glamx_salon_project

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.*
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import android.content.Intent
import com.example.glamx_salon_project.R
import android.widget.TextView
import androidx.cardview.widget.CardView


class BottomFragmentOne : Fragment(), SliderAdapter.OnSliderButtonClickListener {

    private lateinit var viewPager: ViewPager2
    private val sliderHandler = Handler(Looper.getMainLooper())
    private lateinit var adapter: SliderAdapter

    private val sliderRunnable = object : Runnable {
        override fun run() {
            if (::viewPager.isInitialized && ::adapter.isInitialized && adapter.itemCount > 0) {
                val nextItem = (viewPager.currentItem + 1) % adapter.itemCount
                viewPager.setCurrentItem(nextItem, true)
                sliderHandler.postDelayed(this, 3000)
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.bottom_fragment_one, container, false)
        viewPager = view.findViewById(R.id.viewPager)

        val imageList = listOf(R.drawable.bg1, R.drawable.bg2, R.drawable.bg3)
        adapter = SliderAdapter(imageList, this) // ✅ Pass this as listener
        viewPager.adapter = adapter
        viewPager.isUserInputEnabled = true

        return view
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvAbout1 = view.findViewById<TextView>(R.id.tvAbout1)
        val tvAbout2 = view.findViewById<TextView>(R.id.tvAbout2)
        val tvAbout3 = view.findViewById<TextView>(R.id.tvAbout3)
        val tvAbout4 = view.findViewById<TextView>(R.id.tvAbout4)


        val tvToggle = view.findViewById<TextView>(R.id.tvToggle)

        val cardPro1 = view.findViewById<CardView>(R.id.cardPro1)
        val cardPro2 = view.findViewById<CardView>(R.id.cardPro2)
        val cardPro3 = view.findViewById<CardView>(R.id.cardPro3)

        val tvToggle1 = view.findViewById<TextView>(R.id.tvToggle1)
        tvToggle1.setOnClickListener {
            toggleVisibility(tvAbout1, tvToggle1)
        }

        val tvToggle2 = view.findViewById<TextView>(R.id.tvToggle2)
        tvToggle2.setOnClickListener {
            toggleVisibility(tvAbout2, tvToggle2)
        }
        val tvToggle3 = view.findViewById<TextView>(R.id.tvToggle3)
        tvToggle3.setOnClickListener {
            toggleVisibility(tvAbout3, tvToggle3)
        }

        val tvToggle4 = view.findViewById<TextView>(R.id.tvToggle4)
        tvToggle4.setOnClickListener {
            toggleVisibility(tvAbout4, tvToggle4)
        }
        var isExpanded2 = false

        tvToggle.setOnClickListener {
            isExpanded2 = !isExpanded2

            if (isExpanded2) {
                cardPro1.visibility = View.VISIBLE
                cardPro2.visibility = View.VISIBLE
                cardPro3.visibility = View.VISIBLE

                tvToggle.text = "Show Less"
                val params = tvToggle2.layoutParams as ViewGroup.MarginLayoutParams
                params.topMargin = 0
                tvToggle.layoutParams = params
                tvToggle.setCompoundDrawablesWithIntrinsicBounds(android.R.drawable.arrow_up_float, 0, 0, 0)
            } else {
                cardPro1.visibility = View.GONE
                cardPro2.visibility = View.GONE
                cardPro3.visibility = View.GONE
                tvToggle.text = "Show All"
                val params = tvToggle.layoutParams as ViewGroup.MarginLayoutParams
                params.topMargin = -15
                tvToggle.layoutParams = params
                tvToggle.setCompoundDrawablesWithIntrinsicBounds(android.R.drawable.arrow_down_float, 0, 0, 0)
            }
        }
    }
private fun toggleVisibility(tvAbout: TextView, tvToggle: TextView) {
    val isExpanded = tvAbout.visibility == View.VISIBLE

    if (isExpanded) {
        // Hide the about text
        tvAbout.visibility = View.GONE
        tvToggle.text = "Show More"

        val params = tvToggle.layoutParams as ViewGroup.MarginLayoutParams
        params.topMargin = -15
        tvToggle.layoutParams = params

        tvToggle.setCompoundDrawablesWithIntrinsicBounds(
            android.R.drawable.arrow_down_float, 0, 0, 0
        )
    } else {
        // Show the about text
        tvAbout.visibility = View.VISIBLE
        tvToggle.text = "Show Less"

        val params = tvToggle.layoutParams as ViewGroup.MarginLayoutParams
        params.topMargin = 0
        tvToggle.layoutParams = params

        tvToggle.setCompoundDrawablesWithIntrinsicBounds(
            android.R.drawable.arrow_up_float, 0, 0, 0
        )
    }
}

    override fun onExploreButtonClicked() {
        // ✅ Replace fragment when button is clicked
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, BottomFragmentTwo())
            .addToBackStack(null)
            .commit()
    }

    override fun onResume() {
        super.onResume()
        sliderHandler.postDelayed(sliderRunnable, 3000)
    }

    override fun onPause() {
        super.onPause()
        sliderHandler.removeCallbacks(sliderRunnable)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        sliderHandler.removeCallbacks(sliderRunnable)
    }
}
