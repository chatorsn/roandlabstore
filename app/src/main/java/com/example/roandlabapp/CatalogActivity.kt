package com.example.roandlabapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

data class Product(
    val name: String,
    val description: String,
    val line: String
)

class CatalogActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalog)

        dbHelper = DatabaseHelper(this)

        val products = listOf(
            Product("Пенка для умывания", "Мягкое очищение, 150 мл", "penka"),
            Product("Пенка с гиалуроном", "Увлажняющая, 150 мл", "penka"),
            Product("Увлажняющий тонер", "Восстановление pH, 200 мл", "toner"),
            Product("Тонер с витамином C", "Осветление, 200 мл", "toner"),
            Product("Сыворотка ниацинамид", "Выравнивание тона, 30 мл", "syvorotka"),
            Product("Сыворотка пептиды", "Антивозрастная, 30 мл", "syvorotka"),
            Product("Увлажняющий крем", "Лёгкий, 50 мл", "krem"),
            Product("Ночной крем", "Питательный, 50 мл", "krem")
        )

        val containerPenka = findViewById<LinearLayout>(R.id.containerPenka)
        val containerToner = findViewById<LinearLayout>(R.id.containerToner)
        val containerSyvorotka = findViewById<LinearLayout>(R.id.containerSyvorotka)
        val containerKrem = findViewById<LinearLayout>(R.id.containerKrem)

        products.forEach { product ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setBackgroundColor(android.graphics.Color.WHITE)
                setPadding(24, 24, 24, 24)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { setMargins(0, 0, 0, 16) }

                setOnClickListener {
                    dbHelper.addToCart(product.name, product.description)
                    Toast.makeText(context, "${product.name} добавлен в корзину!", Toast.LENGTH_SHORT).show()
                }
            }

            val nameText = TextView(this).apply {
                text = product.name
                textSize = 16f
                setTextColor(android.graphics.Color.BLACK)
            }

            val descText = TextView(this).apply {
                text = product.description
                textSize = 12f
                setTextColor(android.graphics.Color.DKGRAY)
                setPadding(0, 4, 0, 0)
            }

            card.addView(nameText)
            card.addView(descText)

            when (product.line) {
                "penka" -> containerPenka.addView(card)
                "toner" -> containerToner.addView(card)
                "syvorotka" -> containerSyvorotka.addView(card)
                "krem" -> containerKrem.addView(card)
            }
        }

        // Кнопка корзины
        findViewById<Button>(R.id.btnGoToCart).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
    }
}