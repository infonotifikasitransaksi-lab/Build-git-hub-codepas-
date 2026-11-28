package com.example.abeliacalc

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var tvInput: TextView
    private var currentInput = ""
    private var operand1 = 0.0
    private var pendingOperator = ""
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvInput = findViewById(R.id.tvInput)

        val digitIds = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnDot
        )

        val listener = android.view.View.OnClickListener { view ->
            val button = view as Button
            val text = button.text.toString()

            if (isNewOperation) {
                currentInput = ""
                isNewOperation = false
            }

            if (text == "." && currentInput.contains(".")) return@OnClickListener

            currentInput += text
            tvInput.text = currentInput
        }

        digitIds.forEach { id ->
            findViewById<Button>(id).setOnClickListener(listener)
        }

        findViewById<Button>(R.id.btnClear).setOnClickListener {
            currentInput = ""
            operand1 = 0.0
            pendingOperator = ""
            isNewOperation = true
            tvInput.text = "0"
        }

        val opListener = android.view.View.OnClickListener { view ->
            val button = view as Button
            if (currentInput.isNotEmpty()) {
                operand1 = currentInput.toDouble()
            }
            pendingOperator = button.text.toString()
            isNewOperation = true
        }

        listOf(R.id.btnAdd, R.id.btnSub, R.id.btnMul, R.id.btnDiv).forEach { id ->
            findViewById<Button>(id).setOnClickListener(opListener)
        }

        findViewById<Button>(R.id.btnEquals).setOnClickListener {
            if (currentInput.isNotEmpty() && pendingOperator.isNotEmpty()) {
                val operand2 = currentInput.toDouble()
                val result = when (pendingOperator) {
                    "+" -> operand1 + operand2
                    "-" -> operand1 - operand2
                    "×" -> operand1 * operand2
                    "÷" -> if (operand2 != 0.0) operand1 / operand2 else Double.NaN
                    else -> operand2
                }

                if (result.isNaN()) {
                    tvInput.text = "Error"
                } else {
                    tvInput.text = if (result == result.toLong().toDouble()) {
                        result.toLong().toString()
                    } else {
                        result.toString()
                    }
                }
                currentInput = tvInput.text.toString()
                pendingOperator = ""
                isNewOperation = true
            }
        }
    }
}
