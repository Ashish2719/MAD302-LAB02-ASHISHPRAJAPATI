/**
 * Course: MAD302
 * Lab: Lab 2
 * Name: Ashish Prajapati
 * Student ID: A00194842
 * Date: April 7, 2026
 * Description: This activity receives product data from MainActivity using
 * Intent extras and displays the full product information on the screen.
 */
package com.example.productlistapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

/**
 * DetailActivity displays the selected product's full information.
 */
class DetailActivity : AppCompatActivity() {

    private lateinit var tvDetailName: TextView
    private lateinit var tvDetailPrice: TextView
    private lateinit var tvDetailDescription: TextView

    /**
     * Called when the activity is first created.
     *
     * @param savedInstanceState The previously saved state of the activity, if any.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        tvDetailName = findViewById(R.id.tvDetailName)
        tvDetailPrice = findViewById(R.id.tvDetailPrice)
        tvDetailDescription = findViewById(R.id.tvDetailDescription)

        // Null-safe receiving of product data from Intent
        val productName = intent.getStringExtra("product_name") ?: "No product name"
        val productPrice = intent.getStringExtra("product_price") ?: "No price available"
        val productDescription = intent.getStringExtra("product_description") ?: "No description available"

        tvDetailName.text = productName
        tvDetailPrice.text = productPrice
        tvDetailDescription.text = productDescription
    }
}