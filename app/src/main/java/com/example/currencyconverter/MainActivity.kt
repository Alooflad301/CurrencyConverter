package com.example.currencyconverter

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var usdToRub = 75.0
    private var eurToRub = 85.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputAmount = findViewById<EditText>(R.id.inputAmount)
        val spinnerSource = findViewById<Spinner>(R.id.spinnerSource)
        val spinnerTarget = findViewById<Spinner>(R.id.spinnerTarget)
        val buttonConvert = findViewById<Button>(R.id.buttonConvert)
        val textResult = findViewById<TextView>(R.id.textResult)
        val textRates = findViewById<TextView>(R.id.textRates)

        val currencies = arrayOf("RUB", "USD", "EUR")

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, currencies)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        spinnerSource.adapter = adapter
        spinnerTarget.adapter = adapter

        fun updateRatesDisplay() {
            textRates.text = "Курсы:\nUSD→RUB: $usdToRub\nEUR→RUB: $eurToRub"
        }

        updateRatesDisplay()

        buttonConvert.setOnClickListener {
            val inputText = inputAmount.text.toString()
            if (inputText.isEmpty()) {
                Toast.makeText(this, "Пожалуйста, введите сумму", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val amount = inputText.toDoubleOrNull()
            if (amount == null || amount < 0) {
                Toast.makeText(this, "Некорректный ввод", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val sourceCurrency = spinnerSource.selectedItem.toString()
            val targetCurrency = spinnerTarget.selectedItem.toString()

            val result = convertCurrency(amount, sourceCurrency, targetCurrency)
            textResult.text = "Результат: $result"
        }
    }

    private fun convertCurrency(amount: Double, source: String, target: String): Double {
        if (source == target) {
            return amount
        }

        val amountInRub = when (source) {
            "USD" -> amount * usdToRub
            "EUR" -> amount * eurToRub
            "RUB" -> amount
            else -> 0.0
        }

        return when (target) {
            "USD" -> {
                if (usdToRub != 0.0) amountInRub / usdToRub else 0.0
            }
            "EUR" -> {
                if (eurToRub != 0.0) amountInRub / eurToRub else 0.0
            }
            "RUB" -> amountInRub
            else -> amount
        }
    }
}
