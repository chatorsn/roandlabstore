package com.example.roandlabapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var container: LinearLayout
    private lateinit var tvTotal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        dbHelper = DatabaseHelper(this)
        container = findViewById(R.id.containerCart)
        tvTotal = findViewById(R.id.tvTotal)

        findViewById<Button>(R.id.btnClearCart).setOnClickListener {
            dbHelper.clearCart()
            Toast.makeText(this, "Корзина очищена", Toast.LENGTH_SHORT).show()
            loadCart()
        }

        findViewById<Button>(R.id.btnBackToCatalog).setOnClickListener {
            startActivity(Intent(this, CatalogActivity::class.java))
            finish()
        }

        loadCart()
    }

    private fun loadCart() {
        container.removeAllViews()
        val items = dbHelper.getCartItems()

        if (items.isEmpty()) {
            val emptyText = TextView(this).apply {
                text = "Корзина пуста"
                textSize = 18f
                setTextColor(android.graphics.Color.GRAY)
                setPadding(0, 32, 0, 32)
            }
            container.addView(emptyText)
            tvTotal.text = "Итого: 0 товаров"
            return
        }

        items.forEach { item ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setBackgroundColor(android.graphics.Color.WHITE)
                setPadding(24, 24, 24, 24)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { setMargins(0, 0, 0, 16) }
            }

            val nameText = TextView(this).apply {
                text = item.name
                textSize = 16f
                setTextColor(android.graphics.Color.BLACK)
            }

            val descText = TextView(this).apply {
                text = item.description
                textSize = 12f
                setTextColor(android.graphics.Color.DKGRAY)
                setPadding(0, 4, 0, 12)
            }

            val btnDelete = Button(this).apply {
                text = "Удалить"
                textSize = 12f
                setBackgroundColor(android.graphics.Color.parseColor("#E8D5C4"))
                setTextColor(android.graphics.Color.parseColor("#5C4A3A"))
                setOnClickListener {
                    dbHelper.removeFromCart(item.id)
                    Toast.makeText(context, "Удалено", Toast.LENGTH_SHORT).show()
                    loadCart()
                }
            }

            card.addView(nameText)
            card.addView(descText)
            card.addView(btnDelete)
            container.addView(card)
        }

        tvTotal.text = "Итого: ${items.size} товаров"
    }
}