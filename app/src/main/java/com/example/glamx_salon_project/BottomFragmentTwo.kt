package com.example.glamx_salon_project

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.regex.Pattern


class BottomFragmentTwo : Fragment() {
    private lateinit var dbHelper: DBHelper
    private lateinit var etDate: EditText
    private lateinit var etTime: EditText
    private lateinit var btnSubmit: Button
    private lateinit var btnReset: Button
    private lateinit var calendar: Calendar
    private lateinit var etFirstName: EditText
    private lateinit var etLastName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etContact: EditText
    private lateinit var checkboxes: List<CheckBox>
    private lateinit var redDot: View

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.bottom_fragment_two, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        dbHelper = DBHelper(requireContext())

        etFirstName = view.findViewById(R.id.txtfirstname)
        etLastName = view.findViewById(R.id.txtlastname)
        etEmail = view.findViewById(R.id.txtemail)
        etContact = view.findViewById(R.id.txtcontact)
        etDate = view.findViewById(R.id.etDate)
        etTime = view.findViewById(R.id.etTime)
        btnSubmit = view.findViewById(R.id.btnSubmit)
        btnReset = view.findViewById(R.id.btnReset)
        calendar = Calendar.getInstance()

        checkboxes = listOf(
            R.id.checkbox1, R.id.checkbox2, R.id.checkbox3, R.id.checkbox4, R.id.checkbox5,
            R.id.checkbox6, R.id.checkbox7, R.id.checkbox8, R.id.checkbox9, R.id.checkbox10,
            R.id.checkbox11, R.id.checkbox12, R.id.checkbox13, R.id.checkbox14, R.id.checkbox15
        ).map { view.findViewById(it) as CheckBox }

        etDate.setOnClickListener { showDatePickerDialog() }
        etTime.setOnClickListener { showTimePickerDialog() }
        btnReset.setOnClickListener { resetForm() }
        btnSubmit.setOnClickListener { submitForm() }
    }

    private fun resetForm() {
        etFirstName.setText("")
        etLastName.setText("")
        etEmail.setText("")
        etContact.setText("")
        etDate.setText("")
        etTime.setText("")
        checkboxes.forEach { it.isChecked = false }
    }

    private fun submitForm() {
        val firstName = etFirstName.text.toString().trim()
        val lastName = etLastName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val contact = etContact.text.toString().trim()
        val date = etDate.text.toString()
        val time = etTime.text.toString()
        val name = "$firstName $lastName"

        val namePattern = "^[A-Za-z]+$"
        if (!Pattern.matches(namePattern, firstName)) {
            etFirstName.error = "Only alphabets allowed"
            Toast.makeText(requireContext(), "Please enter correct name", Toast.LENGTH_SHORT).show()
            return
        }
        if (!Pattern.matches(namePattern, lastName)) {
            etLastName.error = "Only alphabets allowed"
            Toast.makeText(requireContext(), "Please enter correct name", Toast.LENGTH_SHORT).show()
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Invalid email address"
            Toast.makeText(requireContext(), "Please valid email address", Toast.LENGTH_SHORT).show()
            return
        }
        if (!contact.matches(Regex("^\\d{11}\$"))) {
            etContact.error = "Enter valid 11-digit contact number without spaces"
            Toast.makeText(requireContext(), "Please enter valid 11-digit contact number", Toast.LENGTH_SHORT).show()
            return
        }
        if (date.isEmpty() || time.isEmpty()) {
            Toast.makeText(requireContext(), "Please select date and time", Toast.LENGTH_SHORT).show()
            return
        }

        val selectedServices = checkboxes
            .filter { it.isChecked }
            .joinToString(",") { it.text.toString() }

        val inserted = dbHelper.insertAppointment(name, email, contact, selectedServices, date, time)
        if (inserted) {
            Toast.makeText(requireContext(), "Appointment added", Toast.LENGTH_SHORT).show()
            resetForm()
            // Show red dot
            redDot = requireActivity().findViewById(R.id.redDot)
            redDot.visibility = View.VISIBLE
        }
        else{
            Toast.makeText(requireContext(), "Error making an Appointment. Try again later.", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showDatePickerDialog() {
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(
            requireContext(),
            { _, selectedYear, selectedMonth, selectedDay ->
                calendar.set(selectedYear, selectedMonth, selectedDay)
                val sdf = SimpleDateFormat("MM/dd/yyyy", Locale.US)
                etDate.setText(sdf.format(calendar.time))
            },
            year, month, day
        )

        val tomorrow = Calendar.getInstance().apply {
            add(Calendar.DAY_OF_YEAR, 1)
        }
        datePickerDialog.datePicker.minDate = tomorrow.timeInMillis
        datePickerDialog.show()
    }

    private fun showTimePickerDialog() {
        val hour = calendar.get(Calendar.HOUR_OF_DAY)
        val minute = calendar.get(Calendar.MINUTE)

        TimePickerDialog(requireContext(),
            { _, selectedHour, selectedMinute ->
                if (selectedHour in 9..20 || (selectedHour == 21 && selectedMinute == 0)) {
                    calendar.set(Calendar.HOUR_OF_DAY, selectedHour)
                    calendar.set(Calendar.MINUTE, selectedMinute)
                    val sdf = SimpleDateFormat("hh:mm a", Locale.US)
                    etTime.setText(sdf.format(calendar.time))
                } else {
                    Toast.makeText(requireContext(), "Please select a time between 09:00 AM and 09:00 PM", Toast.LENGTH_SHORT).show()
                }
            },
            hour, minute, false // false = 12-hour format with AM/PM
        ).show()
    }
}