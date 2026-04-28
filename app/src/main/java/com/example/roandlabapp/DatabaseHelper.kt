package com.example.roandlabapp

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

data class CartItem(
    val id: Int,
    val name: String,
    val description: String
)

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, "roandlab.db", null, 2) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE users (id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT UNIQUE, password TEXT)")
        db.execSQL("CREATE TABLE cart (id INTEGER PRIMARY KEY AUTOINCREMENT, product_name TEXT, product_description TEXT)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS users")
        db.execSQL("DROP TABLE IF EXISTS cart")
        onCreate(db)
    }

    // ====== ПОЛЬЗОВАТЕЛИ ======
    fun registerUser(username: String, password: String): Boolean {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put("username", username)
            put("password", password)
        }
        val result = db.insert("users", null, values)
        db.close()
        return result != -1L
    }

    fun checkUser(username: String, password: String): Boolean {
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM users WHERE username = ? AND password = ?", arrayOf(username, password))
        val exists = cursor.count > 0
        cursor.close()
        db.close()
        return exists
    }

    fun checkUsernameExists(username: String): Boolean {
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM users WHERE username = ?", arrayOf(username))
        val exists = cursor.count > 0
        cursor.close()
        db.close()
        return exists
    }

    // ====== КОРЗИНА ======
    fun addToCart(name: String, description: String): Boolean {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put("product_name", name)
            put("product_description", description)
        }
        val result = db.insert("cart", null, values)
        db.close()
        return result != -1L
    }

    fun getCartItems(): List<CartItem> {
        val list = mutableListOf<CartItem>()
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM cart", null)
        while (cursor.moveToNext()) {
            val id = cursor.getInt(0)
            val name = cursor.getString(1)
            val desc = cursor.getString(2)
            list.add(CartItem(id, name, desc))
        }
        cursor.close()
        db.close()
        return list
    }

    fun removeFromCart(id: Int) {
        val db = this.writableDatabase
        db.delete("cart", "id = ?", arrayOf(id.toString()))
        db.close()
    }

    fun clearCart() {
        val db = this.writableDatabase
        db.delete("cart", null, null)
        db.close()
    }

    fun getCartCount(): Int {
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT COUNT(*) FROM cart", null)
        var count = 0
        if (cursor.moveToFirst()) count = cursor.getInt(0)
        cursor.close()
        db.close()
        return count
    }
}