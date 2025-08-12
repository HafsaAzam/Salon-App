package com.example.glamx_salon_project

import android.content.Context
import android.graphics.BitmapFactory
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class AppointmentAdapter (private val context: Context, private val appointments: List<Appointment>) : BaseAdapter() {
    override fun getCount(): Int {
        return appointments.size
    }
    override fun getItem(position: Int): Any {
        return appointments[position]
    }
    override fun getItemId(position: Int): Long {
        return position.toLong()
    }
    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        var view = convertView
        val holder: ViewHolder

        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_appointment, parent, false)
            holder = ViewHolder()
            holder.name = view.findViewById(R.id.txtName)
            holder.services = view.findViewById(R.id.txtServices)
            holder.email = view.findViewById(R.id.txtEmail)
            holder.contact = view.findViewById(R.id.txtContact)
            holder.date = view.findViewById(R.id.txtDate)
            holder.time = view.findViewById(R.id.txtTime)
            view.tag = holder
        } else {
            holder = view.tag as ViewHolder
        }

        val appointments = appointments[position]

        holder.name.text = appointments.name
        holder.services.text = appointments.services
        holder.email.text = appointments.email
        holder.contact.text = appointments.contact
        holder.date.text = appointments.date
        holder.time.text = appointments.time

        return view!!
    }

    private class ViewHolder {
        lateinit var name: TextView
        lateinit var services: TextView
        lateinit var email: TextView
        lateinit var contact: TextView
        lateinit var date: TextView
        lateinit var time: TextView
    }

}