package com.example.clculator

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var input1: TextInputEditText
    private lateinit var input2: TextInputEditText
    private lateinit var resultAdd: TextView
    private lateinit var resultSub: TextView
    private lateinit var resultMul: TextView
    private lateinit var resultDiv: TextView
    private lateinit var resultMod: TextView
    private lateinit var button: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        input1 = findViewById(R.id.input1)
        input2 = findViewById(R.id.input2)
        resultAdd = findViewById(R.id.resultAdd)
        resultSub = findViewById(R.id.resultSub)
        resultMul = findViewById(R.id.resultMul)
        resultDiv = findViewById(R.id.resultDiv)
        resultMod = findViewById(R.id.resultMod)
       button = findViewById(R.id.calculateBtn)


     button.setOnClickListener { calculateResults() }
    }
    @SuppressLint("SetTextI18n")
    private fun calculateResults() {
        val num1 = input1.text.toString().trim()
        val num2 = input2.text.toString().trim()

        // Validate inputs
        if (num1.isEmpty() || num2.isEmpty()) {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show()
            return
        }

        val n1 = num1.toDoubleOrNull()
        val n2 = num2.toDoubleOrNull()

        if (n1 == null || n2 == null) {
            Toast.makeText(this, "Invalid input. Please enter numbers only.", Toast.LENGTH_SHORT).show()
            return
        }

        // Perform calculations
        val addition = n1 + n2
        val subtraction = n1 - n2
        val multiplication = n1 * n2

        val division: Double
        val modulus: Double

        if (n2 == 0.0) {
            division = Double.NaN
            modulus = Double.NaN
            Toast.makeText(this, "Division or Modulus by 0 not allowed.", Toast.LENGTH_SHORT).show()
        } else {
            division = n1 / n2
            modulus = n1 % n2
        }

        // Display results
        resultAdd.text = "Addition: $addition"
        resultSub.text = "Subtraction: $subtraction"
        resultMul.text = "Multiplication: $multiplication"
        resultDiv.text = "Division: ${if (division.isNaN()) "N/A" else division}"
        resultMod.text = "Modulus: ${if (modulus.isNaN()) "N/A" else modulus}"

    }
}


