package com.example.bmicalculator

import android.app.Activity
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var weightInput: EditText
    private lateinit var heightInput: EditText
    private lateinit var resultText: TextView
    private lateinit var categoryText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val pad = (16 * resources.displayMetrics.density).toInt()

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad, pad, pad)
            gravity = Gravity.CENTER_HORIZONTAL
        }

        val title = TextView(this).apply {
            text = "BMI Calculator"
            textSize = 26f
            gravity = Gravity.CENTER
        }

        weightInput = numberField("Weight (kg)")
        heightInput = numberField("Height (cm)")

        val button = Button(this).apply {
            text = "Calculate"
            setOnClickListener { calculate() }
        }

        resultText = TextView(this).apply {
            textSize = 22f
            gravity = Gravity.CENTER
        }

        categoryText = TextView(this).apply {
            textSize = 16f
            gravity = Gravity.CENTER
        }

        listOf(title, weightInput, heightInput, button, resultText, categoryText)
            .forEach { root.addView(it) }

        setContentView(root)
    }

    private fun numberField(label: String) = EditText(this).apply {
        hint = label
        inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
    }

    private fun calculate() {
        val weight = weightInput.text.toString().toDoubleOrNull()
        val heightCm = heightInput.text.toString().toDoubleOrNull()

        if (weight == null || heightCm == null || weight <= 0 || heightCm <= 0) {
            resultText.text = "Please enter valid values"
            categoryText.text = ""
            return
        }

        val heightM = heightCm / 100.0
        val bmi = weight / (heightM * heightM)

        resultText.text = "BMI: %.1f".format(bmi)
        categoryText.text = categorize(bmi)
    }

    private fun categorize(bmi: Double): String = when {
        bmi < 18.5 -> "Underweight"
        bmi < 25.0 -> "Normal weight"
        bmi < 30.0 -> "Overweight"
        else -> "Obesity"
    }
}
