package com.example.simplecalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Safely declare interface components with "lateinit"
    private lateinit var edtNumber1: EditText
    private lateinit var edtNumber2: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnSub: Button
    private lateinit var btnMul: Button
    private lateinit var btnDiv: Button
    private lateinit var btnClear: Button // Add Clear button
    private lateinit var txtResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // This line ensures the app uses the activity_main.xml file
        setContentView(R.layout.activity_main)

        // Map Views from XML layout
        edtNumber1 = findViewById(R.id.edtNumber1)
        edtNumber2 = findViewById(R.id.edtNumber2)
        btnAdd = findViewById(R.id.btnAdd)
        btnSub = findViewById(R.id.btnSub)
        btnMul = findViewById(R.id.btnMul)
        btnDiv = findViewById(R.id.btnDiv)
        btnClear = findViewById(R.id.btnClear) // Map Clear button
        txtResult = findViewById(R.id.txtResult)

        // Set click events for buttons using Kotlin syntax
        setupButtonClickListeners()
    }

    private fun setupButtonClickListeners() {
        // Lambda syntax in Kotlin, much more concise
        btnAdd.setOnClickListener { calculate('+') }
        btnSub.setOnClickListener { calculate('-') }
        btnMul.setOnClickListener { calculate('*') }
        btnDiv.setOnClickListener { calculate('/') }

        // Add event for Clear button
        btnClear.setOnClickListener {
            edtNumber1.text.clear()
            edtNumber2.text.clear()
            txtResult.text = "0"
            edtNumber1.requestFocus() // Move cursor to the first input field
        }
    }

    private fun calculate(operator: Char) {
        // Get value from EditText and convert to String
        val num1Str = edtNumber1.text.toString()
        val num2Str = edtNumber2.text.toString()

        // Check if the user has entered both numbers
        if (num1Str.isBlank() || num2Str.isBlank()) {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            // Convert String to Double
            val num1 = num1Str.toDouble()
            val num2 = num2Str.toDouble()
            var result = 0.0

            when (operator) {
                '+' -> result = num1 + num2
                '-' -> result = num1 - num2
                '*' -> result = num1 * num2
                '/' -> {
                    // Handle division by zero case
                    if (num2 == 0.0) {
                        Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show()
                        return
                    }
                    result = num1 / num2
                }
            }

            // =================== RESULT DISPLAY LOGIC CHANGED ===================
            // Check if the result is an integer
            if (result % 1.0 == 0.0) {
                // If it's an integer, display as an integer (no decimal part)
                txtResult.text = result.toLong().toString()
            } else {
                // If it's a decimal number, keep it as is and convert to a string
                txtResult.text = result.toString()
            }
            // =======================================================================

        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Invalid number format", Toast.LENGTH_SHORT).show()
        }
    }
}
