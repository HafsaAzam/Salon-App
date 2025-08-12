package com.example.glamx_salon_project

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SliderAdapter(
    private val images: List<Int>,
    private val listener: OnSliderButtonClickListener
) : RecyclerView.Adapter<SliderAdapter.SliderViewHolder>() {

    interface OnSliderButtonClickListener {
        fun onExploreButtonClicked()
    }

    inner class SliderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.imageView)
        val tvHeading: TextView = itemView.findViewById(R.id.txtHeading)
        val tvSubHeading: TextView = itemView.findViewById(R.id.txtSubHeading)
        val btnExplore: Button = itemView.findViewById(R.id.btnAppointment)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SliderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_slider, parent, false)
        return SliderViewHolder(view)
    }

    override fun onBindViewHolder(holder: SliderViewHolder, position: Int) {
        holder.imageView.setImageResource(images[position])
        holder.tvHeading.text = "REFINING BEAUTY WITH\nEVERY SUBTLE SHADE"
        holder.tvSubHeading.text = "Our expert stylists use premium products and cutting-edge techniques to ensure you leave feeling refreshed, confident, and absolutely stunning."
        holder.btnExplore.text = "Make an Appointment"

        holder.btnExplore.setOnClickListener {
            listener.onExploreButtonClicked()
        }
    }

    override fun getItemCount(): Int = images.size
}