package com.example.abeliacalc

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var tvInput: TextView
    private var currentInput = ""
    private var operator = ""
    private var firstValue = 0.0
    private var isNewOp = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvInput = findViewById(R.id.tvInput)

        val btnIds = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnDot
        )

        val listener = android.view.View.OnClickListener { v ->
            if (isNewOp) {
                currentInput = ""
                isNewOp = false
            }
            val b = v as Button
            currentInput += b.text.toString()
            tvInput.text = currentInput
        }

        for (id in btnIds) {
            findViewById<Button>(id).setOnClickListener(listener)
        }

        findViewById<Button>(R.id.btnClear).setOnClickListener {
            currentInput = ""
            operator = ""
            firstValue = 0.0
            isNewOp = true
            tvInput.text = "0"
        }

        val opListener = android.view.View.OnClickListener { v ->
            val b = v as Button
            operator = b.text.toString()
            if (currentInput.isNotEmpty()) {
                firstValue = currentInput.toDouble()
            }
            isNewOp = true
        }

        findViewById<Button>(R.id.btnAdd).setOnClickListener(opListener)
        findViewById<Button>(R.id.btnSub).setOnClickListener(opListener)
        findViewById<Button>(R.id.btnMul).setOnClickListener(opListener)
        findViewById<Button>(R.id.btnDiv).setOnClickListener(opListener)

        findViewById<Button>(R.id.btnEqual).setOnClickListener {
            if (currentInput.isNotEmpty() && operator.isNotEmpty()) {
                val secondValue = currentInput.toDouble()
                var result = 0.0
                when (operator) {
                    "+" -> result = firstValue + secondValue
                    "-" -> result = firstValue - secondValue
                    "*" -> result = firstValue * secondValue
                    "/" -> result = if (secondValue != 0.0) firstValue / secondValue else 0.0
                }
                tvInput.text = if (result % 1.0 == 0.0) result.toLong().toString() else result.toString()
                currentInput = tvInput.text.toString()
                isNewOp = true
                operator = ""
            }
        }
    }
}
