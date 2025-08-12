package com.example.glamx_salon_project

import android.content.Context
import android.graphics.BitmapFactory
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class ReviewAdapter(private val context: Context, private val reviews: List<Review>) : BaseAdapter() {
    override fun getCount(): Int {
        return reviews.size
    }
    override fun getItem(position: Int): Any {
        return reviews[position]
    }
    override fun getItemId(position: Int): Long {
        return position.toLong()
    }
    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        var view = convertView
        val holder: ViewHolder

        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_review, parent, false)
            holder = ViewHolder()
            holder.reviewerName = view.findViewById(R.id.textViewReviewerName)
            holder.reviewText = view.findViewById(R.id.textViewReviewText)
            holder.reviewerImage = view.findViewById(R.id.imageViewReviewer)
            view.tag = holder
        } else {
            holder = view.tag as ViewHolder
        }

        val review = reviews[position]
        holder.reviewerName.text = review.name
        holder.reviewText.text = review.reviewText

        review.image?.let {
            val bitmap = BitmapFactory.decodeByteArray(it, 0, it.size)
            holder.reviewerImage.setImageBitmap(bitmap)
        } ?: run {
            // Set a default image if no image is available
            holder.reviewerImage.setImageResource(R.drawable.profile3)
        }

        return view!!
    }

    private class ViewHolder {
        lateinit var reviewerName: TextView
        lateinit var reviewText: TextView
        lateinit var reviewerImage: ImageView
    }
}