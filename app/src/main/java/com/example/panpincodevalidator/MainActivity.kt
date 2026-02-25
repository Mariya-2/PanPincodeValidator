package com.example.panpincodevalidator;

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etPan = findViewById<EditText>(R.id.etPan)
        val etPincode = findViewById<EditText>(R.id.etPincode)
        val btnValidate = findViewById<Button>(R.id.btnValidate)

        btnValidate.setOnClickListener {

            val pan = etPan.text.toString().trim()
            val pincode = etPincode.text.toString().trim()

            // 1. Check empty fields
            if (pan.isEmpty() || pincode.isEmpty()) {
                Toast.makeText(this, "Both fields should not be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 2. PAN Validation (Alphanumeric, exactly 10 characters)
            val panPattern = Regex("^[A-Za-z0-9]{10}$")

            if (!panPattern.matches(pan)) {
                Toast.makeText(this, "PAN must be 10 alphanumeric characters", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 3. Pincode Validation (Only 6 digits)
            val pinPattern = Regex("^[0-9]{6}$")

            if (!pinPattern.matches(pincode)) {
                Toast.makeText(this, "Pincode must be 6 digits only", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // If all validations pass
            Toast.makeText(this, "Validation Successful!", Toast.LENGTH_SHORT).show()
        }
    }
}