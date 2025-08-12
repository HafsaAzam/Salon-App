package com.example.glamx_salon_project

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.fragment.app.Fragment

class ShowAppointmentFragment : Fragment() {

    private lateinit var dbHelper: DBHelper
    private lateinit var listView: ListView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.show_appointment_top, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        try {
            dbHelper = DBHelper(requireContext())
            listView = view.findViewById(R.id.listViewAppointments)

            val sharedPreferences = requireContext().getSharedPreferences("login_pref", Context.MODE_PRIVATE)
            val email = sharedPreferences.getString("email", null)

            if (email != null) {
                val appointments = dbHelper.getAppointmentsByEmail(email).reversed()
                val adapter = AppointmentAdapter(requireContext(), appointments)
                listView.adapter = adapter
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(requireContext(), "Error: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }
}
