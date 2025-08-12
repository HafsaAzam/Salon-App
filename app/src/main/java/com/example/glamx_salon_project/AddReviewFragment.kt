package com.example.glamx_salon_project

import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import java.io.ByteArrayOutputStream
import java.io.InputStream
import java.util.regex.Pattern

class AddReviewFragment : Fragment() {
    private lateinit var txtName: TextView
    private lateinit var txtReview: TextView
    private lateinit var btnSubmit: Button
    private lateinit var btnReset: Button

    private lateinit var img: ImageView
    private lateinit var btnUploadImage: Button
    private lateinit var dbHelper: DBHelper

    private var selectedImageUri: Uri? = null

    private val pickImageLauncher: ActivityResultLauncher<String> =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                img.setImageURI(it)
                selectedImageUri = it
                Log.d("AddReviewFragment", "Image selected: $it")
            } ?: run {
                Log.d("AddReviewFragment", "Image selection cancelled.")
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.add_review_fragment, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        txtName = view.findViewById(R.id.txtname)
        txtReview = view.findViewById(R.id.txtreview)
        img = view.findViewById(R.id.image)
        btnUploadImage = view.findViewById(R.id.btnimage)
        btnSubmit = view.findViewById(R.id.btnSubmit)
        btnReset = view.findViewById(R.id.btnReset)

        dbHelper = DBHelper(requireContext())

        btnUploadImage.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        btnSubmit.setOnClickListener {
            submitForm()
        }

        btnReset.setOnClickListener {
            resetForm()
        }
    }

    private fun resetForm() {
        txtName.setText("")
        txtReview.setText("")
        img.setImageDrawable(null)
        selectedImageUri = null
    }

    private fun uriToByteArray(uri: Uri): ByteArray? {
        return try {
            val inputStream: InputStream? = requireContext().contentResolver.openInputStream(uri)
            inputStream?.let {
                val byteBuffer = ByteArrayOutputStream()
                val bufferSize = 1024
                val buffer = ByteArray(bufferSize)

                var len: Int
                while (it.read(buffer).also { length -> len = length } != -1) {
                    byteBuffer.write(buffer, 0, len)
                }
                it.close()
                byteBuffer.toByteArray()
            }
        } catch (e: Exception) {
            Log.e("AddReviewFragment", "Error converting URI to ByteArray: ${e.message}")
            null
        }
    }

    private fun submitForm() {
        val name = txtName.text.toString().trim()
        val review = txtReview.text.toString().trim()
        var imageByteArray: ByteArray? = null

        selectedImageUri?.let { uri ->
            imageByteArray = uriToByteArray(uri)
            if (imageByteArray == null) {
                Toast.makeText(requireContext(), "Failed to load image. Please try again.", Toast.LENGTH_SHORT).show()
                return
            }
        }

        val namePattern = "^[A-Za-z ]+$"
        if (!Pattern.matches(namePattern, name) || name.isEmpty()) {
            txtName.error = "Only alphabets and spaces allowed, and cannot be empty"
            Toast.makeText(requireContext(), "Please enter a valid name", Toast.LENGTH_SHORT).show()
            return
        }

        if (review.isEmpty()) {
            txtReview.error = "Review cannot be empty"
            Toast.makeText(requireContext(), "Please enter your review", Toast.LENGTH_SHORT).show()
            return
        }

        val inserted = dbHelper.insertReviews(name, review, imageByteArray)

        if (inserted) {
            Toast.makeText(requireContext(), "Review added successfully!", Toast.LENGTH_SHORT).show()
            resetForm()
        } else {
            Toast.makeText(requireContext(), "Error adding a review. Please try again later.", Toast.LENGTH_SHORT).show()
        }
    }
}