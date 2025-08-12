package com.example.glamx_salon_project

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment

class ProfileFragmentTop : Fragment() {

    private lateinit var txtName: TextView
    private lateinit var txtEmail: TextView
    private lateinit var txtLogout: TextView
    private lateinit var imgProfile: ImageView
    private lateinit var btnUploadImage: ImageButton

    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var dbHelper: DBHelper

    private val IMAGE_PICK_CODE = 1001

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return try {
            val view = inflater.inflate(R.layout.profile_top, container, false)

            // Initialize views
            txtName = view.findViewById(R.id.txtName)
            txtEmail = view.findViewById(R.id.txtContact)
            txtLogout = view.findViewById(R.id.txtLogout)
            imgProfile = view.findViewById(R.id.profileImage)
            btnUploadImage = view.findViewById(R.id.btnUpload)
            sharedPreferences = requireContext().getSharedPreferences("login_pref", Context.MODE_PRIVATE)
            dbHelper = DBHelper(requireContext())

            val email = sharedPreferences.getString("email", null)

            if (email != null) {
                val name = dbHelper.getNameByEmail(email)
                txtName.text = name ?: "Guest"
                txtEmail.text = email

                val imageBytes = dbHelper.getProfileImage(email)
                if (imageBytes != null) {
                    val bitmap = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.size)
                    imgProfile.setImageBitmap(bitmap)
                }
            } else {
                txtName.text = "Guest"
                txtEmail.text = "Unknown"
            }

            txtLogout.setOnClickListener {
                logout()
//                startActivity(Intent(requireContext(), LoginActivity::class.java))
//                requireActivity().finish()
            }

            btnUploadImage.setOnClickListener {
                val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
                intent.type = "image/*"
                startActivityForResult(intent, IMAGE_PICK_CODE)
            }

            view

        } catch (e: Exception) {
            Log.e("ProfileFragmentTop", "Error in onCreateView", e)
            Toast.makeText(requireContext(), "Error: ${e.message}", Toast.LENGTH_LONG).show()
            null
        }
    }
    private fun logout() {
        val editor = requireContext().getSharedPreferences("login_pref", Context.MODE_PRIVATE).edit()
        editor.putBoolean("isLoggedIn", false) // ✅ Clear login status
        editor.apply()

        startActivity(Intent(requireContext(), LoginActivity::class.java))
        requireActivity().finish()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == IMAGE_PICK_CODE && resultCode == Activity.RESULT_OK && data != null) {
            val imageUri: Uri? = data.data
            imageUri?.let {
                val inputStream = requireContext().contentResolver.openInputStream(it)
                val imageBytes = inputStream?.readBytes()
                inputStream?.close()

                if (imageBytes != null) {
                    val email = sharedPreferences.getString("email", null)
                    if (email != null) {
                        val updated = dbHelper.updateProfileImage(email, imageBytes)
                        if (updated) {
                            val bitmap = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.size)
                            imgProfile.setImageBitmap(bitmap)
                            Toast.makeText(context, "Profile image updated", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(context, "Failed to update image", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }
        }
    }
}
